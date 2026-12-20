package com.codefield.tiktokauto.control.execution

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PixelFormat
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.View
import android.view.WindowManager

class PointerIndicatorOverlay(private val context: Context) {
    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private val handler = Handler(Looper.getMainLooper())
    private var view: PointerIndicatorView? = null
    private var dismissRunnable: Runnable? = null

    fun showTap(x: Int, y: Int, label: String = "tap") {
        show(
            IndicatorState(
                points = listOf(IndicatorPoint(x, y, label, 0xFFFFD166.toInt())),
                line = null,
            ),
            durationMs = 850L,
        )
    }

    fun showDrag(startX: Int, startY: Int, endX: Int, endY: Int, label: String = "drag") {
        show(
            IndicatorState(
                points = listOf(
                    IndicatorPoint(startX, startY, "$label start", 0xFF06D6A0.toInt()),
                    IndicatorPoint(endX, endY, "$label end", 0xFFFFD166.toInt()),
                ),
                line = IndicatorLine(startX, startY, endX, endY),
            ),
            durationMs = 1100L,
        )
    }

    fun remove() {
        handler.post {
            dismissRunnable?.let { handler.removeCallbacks(it) }
            dismissRunnable = null
            val attached = view ?: return@post
            runCatching { windowManager.removeView(attached) }
            view = null
        }
    }

    private fun show(state: IndicatorState, durationMs: Long) {
        handler.post {
            val indicator = view ?: PointerIndicatorView(context).also { newView ->
                val params = WindowManager.LayoutParams(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT,
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                    } else {
                        @Suppress("DEPRECATION")
                        WindowManager.LayoutParams.TYPE_PHONE
                    },
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                        WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
                        WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                    PixelFormat.TRANSLUCENT,
                ).apply {
                    gravity = Gravity.TOP or Gravity.START
                }
                runCatching {
                    windowManager.addView(newView, params)
                    view = newView
                }.onFailure {
                    return@post
                }
            }

            indicator.state = state
            indicator.invalidate()
            dismissRunnable?.let { handler.removeCallbacks(it) }
            dismissRunnable = Runnable { remove() }.also {
                handler.postDelayed(it, durationMs)
            }
        }
    }

    private data class IndicatorState(
        val points: List<IndicatorPoint>,
        val line: IndicatorLine?,
    )

    private data class IndicatorPoint(
        val x: Int,
        val y: Int,
        val label: String,
        val color: Int,
    )

    private data class IndicatorLine(
        val startX: Int,
        val startY: Int,
        val endX: Int,
        val endY: Int,
    )

    private class PointerIndicatorView(context: Context) : View(context) {
        var state: IndicatorState? = null

        private val ringPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = dp(3).toFloat()
        }
        private val centerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
        }
        private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xCC06D6A0.toInt()
            style = Paint.Style.STROKE
            strokeWidth = dp(3).toFloat()
        }
        private val textBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xCC050812.toInt()
            style = Paint.Style.FILL
        }
        private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = dp(12).toFloat()
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val current = state ?: return
            current.line?.let { line ->
                canvas.drawLine(
                    line.startX.toFloat(),
                    line.startY.toFloat(),
                    line.endX.toFloat(),
                    line.endY.toFloat(),
                    linePaint,
                )
            }
            current.points.forEach { point ->
                drawPoint(canvas, point)
            }
        }

        private fun drawPoint(canvas: Canvas, point: IndicatorPoint) {
            val x = point.x.toFloat()
            val y = point.y.toFloat()
            ringPaint.color = point.color
            centerPaint.color = point.color

            canvas.drawCircle(x, y, dp(24).toFloat(), ringPaint)
            canvas.drawCircle(x, y, dp(9).toFloat(), centerPaint)
            canvas.drawLine(x - dp(34), y, x + dp(34), y, ringPaint)
            canvas.drawLine(x, y - dp(34), x, y + dp(34), ringPaint)

            val label = "${point.label} (${point.x},${point.y})"
            val paddingX = dp(8).toFloat()
            val paddingY = dp(5).toFloat()
            val textWidth = textPaint.measureText(label)
            val textHeight = textPaint.textSize
            val left = (x + dp(16)).coerceAtMost(width - textWidth - paddingX * 2 - dp(8))
            val top = (y - dp(42)).coerceAtLeast(dp(8).toFloat())
            canvas.drawRoundRect(
                left,
                top,
                left + textWidth + paddingX * 2,
                top + textHeight + paddingY * 2,
                dp(10).toFloat(),
                dp(10).toFloat(),
                textBgPaint,
            )
            canvas.drawText(label, left + paddingX, top + paddingY + textHeight * 0.82f, textPaint)
        }

        private fun dp(value: Int): Int {
            return (value * resources.displayMetrics.density).toInt()
        }
    }
}
