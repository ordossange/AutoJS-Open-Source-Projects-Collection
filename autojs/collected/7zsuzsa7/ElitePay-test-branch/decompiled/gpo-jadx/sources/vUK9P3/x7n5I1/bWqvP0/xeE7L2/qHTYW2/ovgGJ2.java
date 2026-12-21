package vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2;

import io.reactivex.Observer;
import vUK9P3.x7n5I1.bWqvP0.ieuHR3.kOZnw1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ovgGJ2<T> implements Observer<T> {
    private kOZnw1 mDialog;

    /* JADX INFO: renamed from: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason;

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
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason = r0
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.CONNECT_ERROR     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason     // Catch: java.lang.NoSuchFieldError -> L22
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.CONNECT_TIMEOUT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason     // Catch: java.lang.NoSuchFieldError -> L2d
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.BAD_NETWORK     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason     // Catch: java.lang.NoSuchFieldError -> L38
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.TOO_MANY_ATTEMPT     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason     // Catch: java.lang.NoSuchFieldError -> L43
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.FORBIDDEN_ACCESS     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason     // Catch: java.lang.NoSuchFieldError -> L4e
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.PARSE_ERROR     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason     // Catch: java.lang.NoSuchFieldError -> L59
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.UNKNOWN_ERROR     // Catch: java.lang.NoSuchFieldError -> L59
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.<clinit>():void");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class cB4T22 {
        private static final /* synthetic */ cB4T22[] $VALUES;
        public static final cB4T22 BAD_NETWORK;
        public static final cB4T22 CONNECT_ERROR;
        public static final cB4T22 CONNECT_TIMEOUT;
        public static final cB4T22 FORBIDDEN_ACCESS;
        public static final cB4T22 PARSE_ERROR;
        public static final cB4T22 TOO_MANY_ATTEMPT;
        public static final cB4T22 UNKNOWN_ERROR;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static /* synthetic */ vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.PARSE_ERROR
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.BAD_NETWORK
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r2 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.CONNECT_ERROR
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r3 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.CONNECT_TIMEOUT
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r4 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.UNKNOWN_ERROR
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r5 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.TOO_MANY_ATTEMPT
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r6 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.FORBIDDEN_ACCESS
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22[] r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.$values():vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22[]");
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
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22
                java.lang.String r1 = "not"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.PARSE_ERROR = r0
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22
                java.lang.String r1 = "nox"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 1
                r0.<init>(r1, r2)
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.BAD_NETWORK = r0
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22
                java.lang.String r1 = "no2"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 2
                r0.<init>(r1, r2)
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.CONNECT_ERROR = r0
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22
                java.lang.String r1 = "noT"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 3
                r0.<init>(r1, r2)
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.CONNECT_TIMEOUT = r0
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22
                java.lang.String r1 = "noY"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 4
                r0.<init>(r1, r2)
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.UNKNOWN_ERROR = r0
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22
                java.lang.String r1 = "noE"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 5
                r0.<init>(r1, r2)
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.TOO_MANY_ATTEMPT = r0
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r0 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22
                java.lang.String r1 = "noA"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 6
                r0.<init>(r1, r2)
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.FORBIDDEN_ACCESS = r0
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22[] r0 = $values()
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private cB4T22(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22> r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22 r1 = (vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.valueOf(java.lang.String):vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22[] r0 = (vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22.values():vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22[]");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ovgGJ2() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observer
    public void onComplete() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.onComplete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observer
    public void onError(java.lang.Throwable r4) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.onError(java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onException(vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.cB4T22 r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.AnonymousClass1.$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason
            int r2 = r2.ordinal()
            r2 = r0[r2]
            switch(r2) {
                case 1: goto L58;
                case 2: goto L52;
                case 3: goto L4c;
                case 4: goto L48;
                case 5: goto L17;
                case 6: goto L11;
                default: goto L10;
            }
        L10:
            goto L5d
        L11:
            int r2 = vUK9P3.x7n5I1.bWqvP0.R.string.parse_error
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r2)
            goto L5d
        L17:
            int r2 = vUK9P3.x7n5I1.bWqvP0.R.string.forbidden_access
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r2)
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L3f
            android.content.Context r3 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.hDp6U6.getContext()     // Catch: java.lang.Exception -> L3f
            java.lang.String r0 = "vUK9P3.vj.teUXU7.ui.xL32i4.WelcomeActivity"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L3f
            r2.<init>(r3, r0)     // Catch: java.lang.Exception -> L3f
            java.lang.String r3 = "isForbiddenAccess"
            r0 = 1
            r2.putExtra(r3, r0)     // Catch: java.lang.Exception -> L3f
            r3 = 268468224(0x10008000, float:2.5342157E-29)
            r2.addFlags(r3)     // Catch: java.lang.Exception -> L3f
            android.content.Context r3 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.hDp6U6.getContext()     // Catch: java.lang.Exception -> L3f
            r3.startActivity(r2)     // Catch: java.lang.Exception -> L3f
            goto L5d
        L3f:
            r2 = move-exception
            java.lang.String r2 = r2.getLocalizedMessage()
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r2)
            goto L5d
        L48:
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r3)
            goto L5d
        L4c:
            int r2 = vUK9P3.x7n5I1.bWqvP0.R.string.bad_network
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r2)
            goto L5d
        L52:
            int r2 = vUK9P3.x7n5I1.bWqvP0.R.string.connect_timeout
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r2)
            goto L5d
        L58:
            int r2 = vUK9P3.x7n5I1.bWqvP0.R.string.connect_error
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r2)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.onException(vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2$cB4T22, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onFail(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nom"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 != 0) goto L20
            java.lang.String r0 = "noI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 != 0) goto L20
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.ynZIL3.sF5qg6(r2)
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.onFail(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onFinish() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.onFinish():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observer
    public void onNext(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.onSuccess(r2)     // Catch: java.lang.Exception -> Lc
            r1.onFinish()
            return
        Lc:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.onNext(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observer
    public void onSubscribe(io.reactivex.disposables.Disposable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.ovgGJ2.onSubscribe(io.reactivex.disposables.Disposable):void");
    }

    public abstract void onSuccess(T t) throws Exception;
}
