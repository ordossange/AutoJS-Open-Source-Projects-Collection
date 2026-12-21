package org.apache.poi.poifs.nio;

import java.io.IOException;
import java.nio.ByteBuffer;

/**
 * Android replacement of the POI 5.5.1 class of the same name (roadmap P0.1).
 * <p>
 * The original looks up {@code sun.misc.Unsafe.invokeCleaner} with method handles and calls
 * {@code MethodHandle.invokeExact}, which D8 rejects below API 26 and which Android does not provide anyway. This
 * version keeps the public surface that {@link FileBackedDataSource} uses and reports unmapping as unsupported, so
 * mapped buffers are released by the garbage collector. Classes of the poi-shaded project precede the dependency jars
 * in the shaded jar, so this class replaces the original one.
 * <p>
 * zh-CN: POI 5.5.1 同名类的 Android 替代 (路线图 P0.1). 原类用方法句柄查找 {@code sun.misc.Unsafe.invokeCleaner} 并调用
 * {@code MethodHandle.invokeExact}, D8 在 API 26 以下拒绝该调用, Android 也没有这个方法. 本版本保留
 * {@link FileBackedDataSource} 使用的公开接口, 报告不支持解除映射, 映射缓冲由垃圾回收释放. poi-shaded 工程自身的类在合并
 * jar 中先于依赖 jar, 因此本类取代原类.
 */
public final class CleanerUtil {

    /**
     * Always false on Android.
     * <p>
     * zh-CN: 在 Android 上恒为 false.
     */
    public static final boolean UNMAP_SUPPORTED = false;

    /**
     * Logged at debug level by {@link FileBackedDataSource} instead of unmapping.
     * <p>
     * zh-CN: {@link FileBackedDataSource} 以 debug 级别记录此原因, 代替解除映射.
     */
    public static final String UNMAP_NOT_SUPPORTED_REASON =
            "Unmapping is not supported on Android; mapped buffers are released by the garbage collector.";

    private static final BufferCleaner CLEANER = buffer -> {
        throw new IOException(UNMAP_NOT_SUPPORTED_REASON);
    };

    private CleanerUtil() {
    }

    /**
     * Returns a cleaner that always fails, as in the original class when unmapping is unsupported.
     * <p>
     * zh-CN: 返回总是失败的清理器, 与原类在不支持解除映射时的行为一致.
     */
    public static BufferCleaner getCleaner() {
        return CLEANER;
    }

    /**
     * Same functional interface as in the original class.
     * <p>
     * zh-CN: 与原类相同的函数式接口.
     */
    @FunctionalInterface
    public interface BufferCleaner {
        void freeBuffer(ByteBuffer buffer) throws IOException;
    }
}
