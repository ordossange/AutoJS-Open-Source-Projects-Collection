package kotlin.io.path;

import java.nio.file.Path;
import kotlin.Metadata;

/* JADX INFO: compiled from: PathUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\n \t*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lkotlin/io/path/PathRelativizer;", "", "<init>", "()V", "Ljava/nio/file/Path;", "path", "base", "tryRelativeTo", "(Ljava/nio/file/Path;Ljava/nio/file/Path;)Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "emptyPath", "Ljava/nio/file/Path;", "parentPath", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PathRelativizer {
    public static final PathRelativizer INSTANCE;
    private static final Path emptyPath;
    private static final Path parentPath;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PathRelativizer() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathRelativizer.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.io.path.PathRelativizer r0 = new kotlin.io.path.PathRelativizer
            r0.<init>()
            kotlin.io.path.PathRelativizer.INSTANCE = r0
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.String r2 = ""
            java.nio.file.Path r1 = java.nio.file.Paths.get(r2, r1)
            kotlin.io.path.PathRelativizer.emptyPath = r1
            java.lang.String r1 = ".."
            java.lang.String[] r0 = new java.lang.String[r0]
            java.nio.file.Path r0 = java.nio.file.Paths.get(r1, r0)
            kotlin.io.path.PathRelativizer.parentPath = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathRelativizer.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.nio.file.Path tryRelativeTo(java.nio.file.Path r7, java.nio.file.Path r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "base"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.nio.file.Path r8 = r8.normalize()
            java.nio.file.Path r7 = r7.normalize()
            java.nio.file.Path r0 = r8.relativize(r7)
            int r1 = r8.getNameCount()
            int r2 = r7.getNameCount()
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
            r3 = r2
        L29:
            if (r3 >= r1) goto L4c
            java.nio.file.Path r4 = r8.getName(r3)
            java.nio.file.Path r5 = kotlin.io.path.PathRelativizer.parentPath
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L4c
            java.nio.file.Path r4 = r7.getName(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L44
            int r3 = r3 + 1
            goto L29
        L44:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Unable to compute relative path"
            r7.<init>(r8)
            throw r7
        L4c:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r1 != 0) goto L5b
            java.nio.file.Path r1 = kotlin.io.path.PathRelativizer.emptyPath
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r8 == 0) goto L5b
            goto L90
        L5b:
            java.lang.String r7 = r0.toString()
            java.nio.file.FileSystem r8 = r0.getFileSystem()
            java.lang.String r8 = r8.getSeparator()
            java.lang.String r1 = "rn.fileSystem.separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
            r1 = 2
            r3 = 0
            boolean r8 = kotlin.text.StringsKt.endsWith$default(r7, r8, r2, r1, r3)
            if (r8 == 0) goto L8f
            java.nio.file.FileSystem r8 = r0.getFileSystem()
            java.nio.file.FileSystem r0 = r0.getFileSystem()
            java.lang.String r0 = r0.getSeparator()
            int r0 = r0.length()
            java.lang.String r7 = kotlin.text.StringsKt.dropLast(r7, r0)
            java.lang.String[] r0 = new java.lang.String[r2]
            java.nio.file.Path r7 = r8.getPath(r7, r0)
            goto L90
        L8f:
            r7 = r0
        L90:
            java.lang.String r8 = "r"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathRelativizer.tryRelativeTo(java.nio.file.Path, java.nio.file.Path):java.nio.file.Path");
    }
}
