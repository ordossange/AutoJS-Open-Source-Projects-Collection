package com.google.firebase.heartbeatinfo;

/* JADX INFO: loaded from: classes.dex */
public interface HeartBeatInfo {
    HeartBeat getHeartBeatCode(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class HeartBeat {
        private static final /* synthetic */ HeartBeat[] $VALUES;
        public static final HeartBeat COMBINED;
        public static final HeartBeat GLOBAL;
        public static final HeartBeat NONE;
        public static final HeartBeat SDK;
        private final int code;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat> r0 = com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat r1 = (com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.valueOf(java.lang.String):com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat[] r0 = com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat[] r0 = (com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.values():com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat[]");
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
                com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat r0 = new com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.NONE = r0
                com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat r1 = new com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat
                java.lang.String r2 = "SDK"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.SDK = r1
                com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat r2 = new com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat
                java.lang.String r3 = "GLOBAL"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.GLOBAL = r2
                com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat r3 = new com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat
                java.lang.String r4 = "COMBINED"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.COMBINED = r3
                com.google.firebase.heartbeatinfo.HeartBeatInfo$HeartBeat[] r0 = new com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat[]{r0, r1, r2, r3}
                com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private HeartBeat(java.lang.String r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                r1.code = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.<init>(java.lang.String, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getCode() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.code
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat.getCode():int");
        }
    }
}
