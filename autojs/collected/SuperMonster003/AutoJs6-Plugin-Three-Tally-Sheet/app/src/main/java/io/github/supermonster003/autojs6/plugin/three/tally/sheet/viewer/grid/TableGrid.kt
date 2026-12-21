package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid

import android.view.KeyEvent
import androidx.compose.animation.core.AnimationState
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.animation.core.animateDecay
import androidx.compose.animation.splineBasedDecay
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.isShiftPressed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.positionChangeIgnoreConsumed
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.SheetFrame
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerDocument
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.abs

/**
 * What the grid reports while editing (roadmap P3.2, P3.3): a long press that drags on extends the range, and a drag on
 * an edge in the header bars resizes the column or row.
 * zh-CN: 编辑时网格上报的操作 (路线图 P3.2, P3.3): 长按后继续拖动扩展所选区域, 拖动标题栏中的边线调整列宽或行高.
 */
internal interface GridEditing {

    /** A long press began on [hit]; the menu follows on release unless the touch drags. zh-CN: 在 [hit] 上开始长按; 松手时显示菜单, 除非随后拖动. */
    fun press(hit: GridHit)

    /** The long press dragged over [hit]. zh-CN: 长按拖动经过 [hit]. */
    fun extend(hit: GridHit)

    /** [edge] was dragged to [size] pixels. zh-CN: [edge] 被拖动到 [size] 像素. */
    fun resize(edge: GridEdge, size: Float)

    /**
     * Row edges can be dragged too; read-only content resizes only columns, in the view (roadmap P12.5, D176).
     * zh-CN: 行的边线也可拖动; 只读内容只能调整列宽, 只改视图 (路线图 P12.5, D176).
     */
    val resizesRows: Boolean get() = true

}

/**
 * `TableGrid` (roadmap P3.1): the virtualized grid with frozen header rows and columns, scrolling in both directions
 * with fling, a fast scroll thumb for long sheets, taps and long presses. Scrolling near the end of a paged sheet asks
 * [document] for the next page. Outside editing, a drag on the edge after a column header gives [onResizeColumn] the
 * new width in dp (roadmap D176). [onTap] learns whether Shift was held (roadmap D139, Q62): the touch itself carries it
 * from a keyboard on the device, and while [shiftKeys] is on the grid takes key focus to follow the Shift key, which is
 * how an injected touch (scrcpy) learns it. Pictures and charts (roadmap P8.4) take taps before the cells when
 * [onFloatTap] is given, and long presses when [onFloatLongPress] is given; a tap selects the float.
 * zh-CN: `TableGrid` (路线图 P3.1): 虚拟化网格, 冻结表头行与列, 双向滚动与惯性, 长表的快速滚动滑块, 点按与长按. 分页工作表滚动到接近末尾时向
 * [document] 请求下一页. 非编辑时拖动列标题之后的边线, 把新宽度 (dp) 交给 [onResizeColumn] (路线图 D176). [onTap] 会得知是否按住了 Shift
 * (路线图 D139, Q62): 设备上的键盘会把它带在触摸事件里; [shiftKeys] 为 true 时网格取得按键焦点并跟踪 Shift 键, 注入的触摸 (scrcpy) 靠这一路得知. 给出 [onFloatTap] 时图片与图表 (路线图 P8.4) 先于单元格接收点按, 给出 [onFloatLongPress] 时先于单元格接收长按;
 * 点按会选中该浮动对象.
 */
@Composable
internal fun TableGrid(
    document: ViewerDocument,
    frame: SheetFrame,
    state: GridState,
    highlightRow: Boolean,
    onTap: (hit: GridHit, offset: Offset, shift: Boolean) -> Unit,
    onLongPress: (GridHit, Offset) -> Unit,
    modifier: Modifier = Modifier,
    editing: GridEditing? = null,
    onResizeColumn: ((column: Int, width: Float) -> Unit)? = null,
    shiftKeys: Boolean = false,
    onFloatTap: ((PlacedFloat, Offset) -> Unit)? = null,
    onFloatLongPress: ((PlacedFloat, Offset) -> Unit)? = null,
) {
    val density = LocalDensity.current.density
    val painter = remember(density) { GridPainter(density) }
    val tap by rememberUpdatedState(onTap)
    val longPress by rememberUpdatedState(onLongPress)
    val edit by rememberUpdatedState(editing)
    val resizeColumn by rememberUpdatedState(onResizeColumn)
    val keys by rememberUpdatedState(shiftKeys)
    val floatTap by rememberUpdatedState(onFloatTap)
    val floatLongPress by rememberUpdatedState(onFloatLongPress)
    val scope = rememberCoroutineScope()
    val focus = remember { FocusRequester() }
    val shift = remember { ShiftKey() }
    val windowFocused = LocalWindowInfo.current.isWindowFocused
    LaunchedEffect(shiftKeys) { if (shiftKeys) focus.requestFocus() }
    // A Shift released while another window (a dialog) has the keys never reaches the grid. zh-CN: 其他窗口 (对话框) 持有按键时松开的 Shift 不会到达网格.
    LaunchedEffect(windowFocused) { if (!windowFocused) shift.held = false }
    SideEffect { state.frame = frame }
    LaunchedEffect(frame) {
        state.frame = frame
        if (frame.complete || frame.sorted) return@LaunchedEffect
        snapshotFlow { state.scrollY to state.height }.collect {
            val g = state.geometry() ?: return@collect
            val last = g.frame.rowAxis.indexAt(state.scrollY + g.bodyHeight)
            if (last >= g.frame.rows - LOAD_AHEAD_ROWS) document.loadMore()
        }
    }
    Box(
        modifier = modifier
            .onSizeChanged { state.resize(it.width, it.height) }
            .onFocusChanged {
                shift.focused = it.isFocused
                if (!it.isFocused) shift.held = false
            }
            .focusRequester(focus)
            .onPreviewKeyEvent {
                val key = it.nativeKeyEvent
                val shiftKey = key.keyCode == KeyEvent.KEYCODE_SHIFT_LEFT || key.keyCode == KeyEvent.KEYCODE_SHIFT_RIGHT
                // An injected Shift key may come without the Shift meta state. zh-CN: 注入的 Shift 键可能不带 Shift 修饰状态.
                shift.held = key.isShiftPressed || shiftKey && key.action == KeyEvent.ACTION_DOWN
                false
            }
            .focusable(enabled = shiftKeys)
            .pointerInput(state) {
                val decay = splineBasedDecay<Float>(this)
                var fling: Job? = null
                gestures(
                    onDown = {
                        fling?.cancel()
                        // Focus that went elsewhere (keyboard navigation) comes back with the next touch. zh-CN: 移到别处的焦点 (键盘导航) 在下一次触摸时取回.
                        if (keys && !shift.focused) focus.requestFocus()
                    },
                    onTap = { position, pointerShift ->
                        // Pictures and charts lie above the cells (roadmap P8.4). zh-CN: 图片与图表位于单元格之上 (路线图 P8.4).
                        val float = floatTap?.let { state.floatAt(position.x, position.y) }
                        if (float != null) {
                            state.selectedFloat = float.float.index
                            floatTap?.invoke(float, position)
                        } else {
                            state.selectedFloat = null
                            state.hit(position.x, position.y)?.let { tap(it, position, pointerShift || shift.held) }
                        }
                    },
                    onLongPress = { position ->
                        val float = floatLongPress?.let { state.floatAt(position.x, position.y) }
                        if (float != null) {
                            state.selectedFloat = float.float.index
                            floatLongPress?.invoke(float, position)
                        } else {
                            state.hit(position.x, position.y)?.let { longPress(it, position) }
                        }
                    },
                    editing = { edit },
                    // Outside editing only column edges resize, in the view (roadmap D176). zh-CN: 非编辑时只有列的边线可调整, 只改视图 (路线图 D176).
                    edge = { position ->
                        when {
                            edit != null -> state.edge(position.x, position.y)?.takeIf { edit?.resizesRows != false || it is GridEdge.Column }
                            resizeColumn != null -> state.edge(position.x, position.y) as? GridEdge.Column
                            else -> null
                        }
                    },
                    onPress = { position -> state.hit(position.x, position.y)?.let { edit?.press(it) } },
                    onExtend = { position ->
                        val g = state.geometry()
                        if (g != null) {
                            // Dragging near a side scrolls toward it. zh-CN: 拖到边缘附近时朝该方向滚动.
                            val margin = AUTO_SCROLL_MARGIN * density
                            val step = AUTO_SCROLL_STEP * density
                            val dx = when {
                                position.x > g.width - margin -> step
                                position.x < g.rowHeader + g.frozenWidth + margin / 2 -> -step
                                else -> 0f
                            }
                            val dy = when {
                                position.y > g.height - margin -> step
                                position.y < g.header + g.frozenHeight + margin / 2 -> -step
                                else -> 0f
                            }
                            if (dx != 0f || dy != 0f) state.scrollBy(dx.toDouble(), dy.toDouble())
                        }
                        val x = position.x.coerceAtLeast((g?.rowHeader ?: 0f) + 1f)
                        val y = position.y.coerceAtLeast((g?.header ?: 0f) + 1f)
                        state.hit(x, y)?.let { edit?.extend(it) }
                    },
                    onResize = { edge, size, done ->
                        if (!done) {
                            state.showGuide(edge, size)
                        } else {
                            state.guide = null
                            if (size >= 0f) {
                                val current = edit
                                if (current != null) current.resize(edge, size) else if (edge is GridEdge.Column) resizeColumn?.invoke(edge.column, size / density)
                            }
                        }
                    },
                    minSize = MIN_RESIZE * density,
                    sizeOf = state::sizeOf,
                    thumb = { position ->
                        val g = state.geometry()
                        if (g != null && painter.hasThumb(g) && position.x >= g.width - THUMB_TOUCH * density && position.y > g.header + g.frozenHeight) g else null
                    },
                    onThumb = { g, y ->
                        val (top, travel) = painter.thumbTrack(g)
                        val fraction = ((y - top - GridPainter.THUMB_LENGTH * density / 2) / travel).coerceIn(0f, 1f)
                        state.scrollTo(state.scrollX, fraction * g.maxScrollY)
                    },
                    onDrag = { delta -> state.scrollBy(-delta.x.toDouble(), -delta.y.toDouble()) },
                    onFling = { vx, vy ->
                        fling = scope.launch {
                            launch { decayAxis(vx, decay) { state.scrollBy(-it.toDouble(), 0.0) } }
                            launch { decayAxis(vy, decay) { state.scrollBy(0.0, -it.toDouble()) } }
                        }
                    },
                )
            }
            .drawBehind {
                val g = state.geometry() ?: return@drawBehind
                @Suppress("UNUSED_VARIABLE")
                val version = document.version
                drawIntoCanvas { canvas -> painter.draw(canvas.nativeCanvas, g, state, document::row, highlightRow, document.pictures, document.charts) }
                document.flush()
                document.pictures.flush()
            },
    )
}

private suspend fun decayAxis(velocity: Float, decay: DecayAnimationSpec<Float>, scroll: (Float) -> Boolean) {
    if (abs(velocity) < MIN_FLING_VELOCITY) return
    var last = 0f
    AnimationState(initialValue = 0f, initialVelocity = velocity).animateDecay(decay) {
        val delta = value - last
        last = value
        if (!scroll(delta)) cancelAnimation()
    }
}

/** Whether the grid has key focus, and whether its key events last showed Shift held. zh-CN: 网格是否持有按键焦点, 以及它最近的按键事件是否显示按住了 Shift. */
private class ShiftKey {
    var focused = false
    var held = false
}

/**
 * The gesture loop: a tap, a long press, a drag locked to one axis when it starts clearly along it, a fling at the
 * end, or a drag of the fast scroll thumb when the touch starts on it. A tap also reports whether the touch carried
 * Shift.
 * zh-CN: 手势循环: 点按, 长按, 起始方向明显时锁定单轴的拖动, 松手后的惯性, 或从滑块上开始的滑块拖动. 点按同时报告触摸事件是否带着 Shift.
 */
private suspend fun PointerInputScope.gestures(
    onDown: () -> Unit,
    onTap: (Offset, Boolean) -> Unit,
    onLongPress: (Offset) -> Unit,
    editing: () -> GridEditing?,
    edge: (Offset) -> GridEdge?,
    onPress: (Offset) -> Unit,
    onExtend: (Offset) -> Unit,
    onResize: (GridEdge, Float, Boolean) -> Unit,
    minSize: Float,
    sizeOf: (GridEdge) -> Float,
    thumb: (Offset) -> GridGeometry?,
    onThumb: (GridGeometry, Float) -> Unit,
    onDrag: (Offset) -> Unit,
    onFling: (Float, Float) -> Unit,
) {
    awaitEachGesture {
        val down = awaitFirstDown(requireUnconsumed = false)
        val downShift = currentEvent.keyboardModifiers.isShiftPressed
        onDown()
        val thumbGeometry = thumb(down.position)
        if (thumbGeometry != null) {
            down.consume()
            onThumb(thumbGeometry, down.position.y)
            while (true) {
                val event = awaitPointerEvent()
                val change = event.changes.firstOrNull { it.id == down.id } ?: break
                if (!change.pressed) break
                change.consume()
                onThumb(thumbGeometry, change.position.y)
            }
            return@awaitEachGesture
        }
        val downEdge = edge(down.position)
        val tracker = VelocityTracker()
        tracker.addPosition(down.uptimeMillis, down.position)
        val slop = viewConfiguration.touchSlop
        var moved = Offset.Zero
        val outcome = withTimeoutOrNull(viewConfiguration.longPressTimeoutMillis) {
            while (true) {
                val event = awaitPointerEvent(PointerEventPass.Main)
                val change = event.changes.firstOrNull { it.id == down.id } ?: return@withTimeoutOrNull OUTCOME_CANCEL
                if (!change.pressed) {
                    change.consume()
                    return@withTimeoutOrNull OUTCOME_TAP
                }
                tracker.addPosition(change.uptimeMillis, change.position)
                moved += change.positionChange()
                if (moved.getDistance() > slop) {
                    change.consume()
                    return@withTimeoutOrNull OUTCOME_DRAG
                }
            }
            @Suppress("UNREACHABLE_CODE")
            OUTCOME_CANCEL
        }
        when (outcome) {
            null -> if (editing() == null) {
                onLongPress(down.position)
                while (true) {
                    val event = awaitPointerEvent()
                    event.changes.forEach { it.consume() }
                    if (event.changes.none { it.pressed }) break
                }
            } else {
                // Editing: a drag after the long press extends the range; releasing in place shows the menu.
                // zh-CN: 编辑时: 长按之后拖动扩展所选区域; 原地松手显示菜单.
                onPress(down.position)
                var dragged = false
                var travel = Offset.Zero
                while (true) {
                    val event = awaitPointerEvent()
                    event.changes.forEach { it.consume() }
                    val change = event.changes.firstOrNull { it.id == down.id } ?: break
                    if (!change.pressed) break
                    // The change is consumed above, and positionChange() answers zero for a consumed change, so a drag never
                    // counted. zh-CN: 上面已消费该变化, 而 positionChange() 对已消费的变化返回零, 拖动因此从未被计入.
                    travel += change.positionChangeIgnoreConsumed()
                    if (!dragged && travel.getDistance() > slop) dragged = true
                    if (dragged) onExtend(change.position)
                }
                if (!dragged) onLongPress(down.position)
            }
            OUTCOME_TAP -> onTap(down.position, downShift)
            OUTCOME_DRAG -> if (downEdge != null && (if (downEdge is GridEdge.Column) abs(moved.x) >= abs(moved.y) else abs(moved.y) >= abs(moved.x))) {
                val start = sizeOf(downEdge)
                fun sized(position: Offset): Float {
                    val delta = if (downEdge is GridEdge.Column) position.x - down.position.x else position.y - down.position.y
                    return (start + delta).coerceAtLeast(minSize)
                }
                var last = sized(down.position + moved)
                onResize(downEdge, last, false)
                var finished = false
                while (true) {
                    val event = awaitPointerEvent()
                    val change = event.changes.firstOrNull { it.id == down.id } ?: break
                    change.consume()
                    if (!change.pressed) {
                        finished = true
                        break
                    }
                    last = sized(change.position)
                    onResize(downEdge, last, false)
                }
                // A cancelled gesture (another pointer took over) drops the resize. zh-CN: 被取消的手势 (其他指针接管) 放弃本次调整.
                onResize(downEdge, if (finished) last else -1f, true)
            } else {
                val lock = when {
                    abs(moved.x) > AXIS_LOCK * abs(moved.y) -> 1
                    abs(moved.y) > AXIS_LOCK * abs(moved.x) -> 2
                    else -> 0
                }
                fun locked(delta: Offset) = when (lock) {
                    1 -> Offset(delta.x, 0f)
                    2 -> Offset(0f, delta.y)
                    else -> delta
                }
                onDrag(locked(moved))
                while (true) {
                    val event = awaitPointerEvent()
                    val change = event.changes.firstOrNull { it.id == down.id } ?: break
                    if (!change.pressed) break
                    tracker.addPosition(change.uptimeMillis, change.position)
                    onDrag(locked(change.positionChange()))
                    change.consume()
                }
                val velocity = tracker.calculateVelocity()
                val fling = locked(Offset(velocity.x, velocity.y))
                onFling(fling.x, fling.y)
            }
        }
    }
}

private const val OUTCOME_TAP = 1

private const val OUTCOME_DRAG = 2

private const val OUTCOME_CANCEL = 3

/** A drag stays on one axis when it starts this many times more along it. zh-CN: 拖动起始时沿某轴的位移是另一轴的这么多倍时锁定该轴. */
private const val AXIS_LOCK = 2f

private const val MIN_FLING_VELOCITY = 50f

/** Rows before the end of a paged sheet at which the next page is read. zh-CN: 距分页工作表末尾这么多行时读取下一页. */
private const val LOAD_AHEAD_ROWS = 200

/** Width of the touch strip of the fast scroll thumb in dp. zh-CN: 快速滚动滑块触摸带的宽度 (dp). */
private const val THUMB_TOUCH = 28f

/** How near a side a range drag scrolls toward it, in dp. zh-CN: 区域拖动离边缘多近 (dp) 时朝该方向滚动. */
private const val AUTO_SCROLL_MARGIN = 32f

/** How far one move of a range drag near a side scrolls, in dp. zh-CN: 区域拖动在边缘附近每次移动滚动的距离 (dp). */
private const val AUTO_SCROLL_STEP = 12f

/** The smallest size a resize leaves, in dp. zh-CN: 调整尺寸后的最小尺寸 (dp). */
private const val MIN_RESIZE = 4f
