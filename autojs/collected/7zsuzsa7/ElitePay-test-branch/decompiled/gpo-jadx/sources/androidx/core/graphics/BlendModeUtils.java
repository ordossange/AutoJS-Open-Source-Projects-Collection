package androidx.core.graphics;

/* JADX INFO: loaded from: classes.dex */
class BlendModeUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private BlendModeUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.BlendModeUtils.<init>():void");
    }

    static class Api29Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api29Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.BlendModeUtils.Api29Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static java.lang.Object obtainBlendModeFromCompat(androidx.core.graphics.BlendModeCompat r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int[] r0 = androidx.core.graphics.BlendModeUtils.AnonymousClass1.$SwitchMap$androidx$core$graphics$BlendModeCompat
                int r1 = r1.ordinal()
                r1 = r0[r1]
                switch(r1) {
                    case 1: goto L66;
                    case 2: goto L63;
                    case 3: goto L60;
                    case 4: goto L5d;
                    case 5: goto L5a;
                    case 6: goto L57;
                    case 7: goto L54;
                    case 8: goto L51;
                    case 9: goto L4e;
                    case 10: goto L4b;
                    case 11: goto L48;
                    case 12: goto L45;
                    case 13: goto L42;
                    case 14: goto L3f;
                    case 15: goto L3c;
                    case 16: goto L39;
                    case 17: goto L36;
                    case 18: goto L33;
                    case 19: goto L30;
                    case 20: goto L2d;
                    case 21: goto L2a;
                    case 22: goto L27;
                    case 23: goto L24;
                    case 24: goto L21;
                    case 25: goto L1e;
                    case 26: goto L1b;
                    case 27: goto L18;
                    case 28: goto L15;
                    case 29: goto L12;
                    default: goto L10;
                }
            L10:
                r1 = 0
                return r1
            L12:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.LUMINOSITY
                return r1
            L15:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR
                return r1
            L18:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SATURATION
                return r1
            L1b:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.HUE
                return r1
            L1e:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.MULTIPLY
                return r1
            L21:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.EXCLUSION
                return r1
            L24:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DIFFERENCE
                return r1
            L27:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SOFT_LIGHT
                return r1
            L2a:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.HARD_LIGHT
                return r1
            L2d:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR_BURN
                return r1
            L30:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR_DODGE
                return r1
            L33:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.LIGHTEN
                return r1
            L36:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DARKEN
                return r1
            L39:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.OVERLAY
                return r1
            L3c:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SCREEN
                return r1
            L3f:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.MODULATE
                return r1
            L42:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.PLUS
                return r1
            L45:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.XOR
                return r1
            L48:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_ATOP
                return r1
            L4b:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_ATOP
                return r1
            L4e:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_OUT
                return r1
            L51:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OUT
                return r1
            L54:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_IN
                return r1
            L57:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_IN
                return r1
            L5a:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_OVER
                return r1
            L5d:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OVER
                return r1
            L60:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST
                return r1
            L63:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC
                return r1
            L66:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.CLEAR
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.BlendModeUtils.Api29Impl.obtainBlendModeFromCompat(androidx.core.graphics.BlendModeCompat):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.BlendModeUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$core$graphics$BlendModeCompat;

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
                Method dump skipped, instruction units count: 354
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.BlendModeUtils.AnonymousClass1.<clinit>():void");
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
    static android.graphics.PorterDuff.Mode obtainPorterDuffFromCompat(androidx.core.graphics.BlendModeCompat r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r2 != 0) goto L9
            return r0
        L9:
            int[] r1 = androidx.core.graphics.BlendModeUtils.AnonymousClass1.$SwitchMap$androidx$core$graphics$BlendModeCompat
            int r2 = r2.ordinal()
            r2 = r1[r2]
            switch(r2) {
                case 1: goto L48;
                case 2: goto L45;
                case 3: goto L42;
                case 4: goto L3f;
                case 5: goto L3c;
                case 6: goto L39;
                case 7: goto L36;
                case 8: goto L33;
                case 9: goto L30;
                case 10: goto L2d;
                case 11: goto L2a;
                case 12: goto L27;
                case 13: goto L24;
                case 14: goto L21;
                case 15: goto L1e;
                case 16: goto L1b;
                case 17: goto L18;
                case 18: goto L15;
                default: goto L14;
            }
        L14:
            return r0
        L15:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.LIGHTEN
            return r2
        L18:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.DARKEN
            return r2
        L1b:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.OVERLAY
            return r2
        L1e:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SCREEN
            return r2
        L21:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.MULTIPLY
            return r2
        L24:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.ADD
            return r2
        L27:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.XOR
            return r2
        L2a:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.DST_ATOP
            return r2
        L2d:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_ATOP
            return r2
        L30:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.DST_OUT
            return r2
        L33:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_OUT
            return r2
        L36:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.DST_IN
            return r2
        L39:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            return r2
        L3c:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.DST_OVER
            return r2
        L3f:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_OVER
            return r2
        L42:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.DST
            return r2
        L45:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC
            return r2
        L48:
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.CLEAR
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.BlendModeUtils.obtainPorterDuffFromCompat(androidx.core.graphics.BlendModeCompat):android.graphics.PorterDuff$Mode");
    }
}
