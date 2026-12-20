package org.lingZero.client.ui;

import com.mojang.blaze3d.platform.Window;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lingZero.AnnihilationProtocolMod;

/**
 * 把「光标现在指着屏幕的哪个像素」反投影成一条世界射线，再与该射线上的方块求交，
 * 得到光标下的 {@link BlockPos}。拖拽松手时的落点就取自这里。
 *
 * <p><b>为什么不直接用 {@code RenderSystem.getProjectionMatrix()}</b>：{@code GameRenderer#render} 在
 * {@code renderLevel} 之后会给 GUI 设一个正交投影（{@code setOrtho} 后立刻 {@code setProjectionMatrix}），
 * 而鼠标松手发生在帧与帧之间——此刻全局的投影矩阵是 GUI 的那一份，拿它反投影得到的射线完全错。
 * 所以这里在 {@link RenderLevelStageEvent.Stage#AFTER_LEVEL}（3D 相机矩阵还在手上、且是本帧真正渲染用的那一份）
 * 存一份快照，供之后任意时刻使用。
 *
 * <p><b>快照的组成</b>（与 {@code GameRenderer#renderLevel} 里成对构造的那两个矩阵同源）：
 * <ul>
 *   <li>{@code projectionMatrix}：投影矩阵，已含 {@code bobView}/{@code bobHurt} 等叠加进投影的姿态；</li>
 *   <li>{@code modelViewMatrix}：只含相机旋转的视图矩阵（平移量在相机位置上，见下）。</li>
 * </ul>
 * 于是 {@code clip = P * V * (world - cameraPos)}，反投影即 {@code (world - cameraPos) = inverse(P * V) * ndc}。
 *
 * <p>只做几何：命中什么方块、是不是部署格由调用方判断。本类不发任何请求。
 */
@OnlyIn(Dist.CLIENT)
@EventBusSubscriber(modid = AnnihilationProtocolMod.MODID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class CursorBlockPicker {

    /**
     * 射线最长能伸多远（格）。
     *
     * <p>特意**不**用玩家的交互距离（{@code blockInteractionRange}，生存 4.5 格）：服务端
     * {@code DeployService} 当下不校验距离，客户端先按自己的交互距离截断会平白丢掉本来合法的远距离落点。
     * 这里的 64 只是给射线一个上限，防止在一个方向上一路穿到未加载区块。
     */
    private static final double MAX_PICK_DISTANCE = 64.0;

    /** 本帧的 {@code P * V} 快照；单位矩阵表示"还没抓到过"。 */
    private static final Matrix4f PROJECTION_VIEW = new Matrix4f();
    /** 本帧的相机世界坐标（视图矩阵不含平移，所以反投影得到的是相对相机的偏移）。 */
    private static double cameraX;
    private static double cameraY;
    private static double cameraZ;
    private static boolean captured;

    private CursorBlockPicker() {
    }

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_LEVEL) {
            return;
        }
        PROJECTION_VIEW.set(event.getProjectionMatrix()).mul(event.getModelViewMatrix());
        Vec3 eye = event.getCamera().getPosition();
        cameraX = eye.x;
        cameraY = eye.y;
        cameraZ = eye.z;
        captured = true;
    }

    /**
     * 取光标当前指向的方块。
     *
     * @return 命中的方块坐标；世界/玩家未就绪、还没抓到过相机矩阵、或射线整条没打到方块时返回 {@code null}
     */
    @Nullable
    public static BlockPos pickBlockAtCursor() {
        Minecraft mc = Minecraft.getInstance();
        if (!captured || mc.level == null || mc.player == null) {
            return null;
        }
        Window window = mc.getWindow();
        // 光标用窗口物理像素：mouseHandler 的 x/y 就是这个坐标系（见 MouseHandler#onMove 与抓取鼠标时的居中赋值），
        // 与投影矩阵的窗口宽高同源，且比走 GUI 缩放坐标少一次 guiScale 取整。NDC 的 y 轴朝上，屏幕的 y 轴朝下，故翻号。
        float ndcX = (float) (2.0 * mc.mouseHandler.xpos() / window.getScreenWidth() - 1.0);
        float ndcY = (float) (1.0 - 2.0 * mc.mouseHandler.ypos() / window.getScreenHeight());

        Matrix4f inverse = new Matrix4f(PROJECTION_VIEW).invert();
        Vector4f near = inverse.transform(new Vector4f(ndcX, ndcY, -1.0f, 1.0f));
        Vector4f far = inverse.transform(new Vector4f(ndcX, ndcY, 1.0f, 1.0f));
        // 透视投影下 w 不为 1，必须自己做齐次除法
        near.div(near.w);
        far.div(far.w);

        Vec3 origin = new Vec3(cameraX + near.x, cameraY + near.y, cameraZ + near.z);
        Vec3 direction = new Vec3(far.x - near.x, far.y - near.y, far.z - near.z);
        double length = direction.length();
        if (length < 1.0E-6) {
            return null;
        }
        Vec3 end = origin.add(direction.scale(MAX_PICK_DISTANCE / length));
        // OUTLINE（getShape）而不是 COLLIDER：部署格是 noCollission 的，用碰撞箱永远打不中它。
        BlockHitResult hit = mc.level.clip(
                new ClipContext(origin, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, mc.player));
        return hit.getType() == HitResult.Type.MISS ? null : hit.getBlockPos();
    }
}
