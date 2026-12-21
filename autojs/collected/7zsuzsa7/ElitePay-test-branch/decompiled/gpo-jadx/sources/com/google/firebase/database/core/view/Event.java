package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Path;

/* JADX INFO: loaded from: classes.dex */
public interface Event {
    void fire();

    Path getPath();

    String toString();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class EventType {
        private static final /* synthetic */ EventType[] $VALUES;
        public static final EventType CHILD_ADDED;
        public static final EventType CHILD_CHANGED;
        public static final EventType CHILD_MOVED;
        public static final EventType CHILD_REMOVED;
        public static final EventType VALUE;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private EventType(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.Event.EventType.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.core.view.Event.EventType valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.core.view.Event$EventType> r0 = com.google.firebase.database.core.view.Event.EventType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.core.view.Event$EventType r1 = (com.google.firebase.database.core.view.Event.EventType) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.Event.EventType.valueOf(java.lang.String):com.google.firebase.database.core.view.Event$EventType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.core.view.Event.EventType[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.view.Event$EventType[] r0 = com.google.firebase.database.core.view.Event.EventType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.core.view.Event$EventType[] r0 = (com.google.firebase.database.core.view.Event.EventType[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.Event.EventType.values():com.google.firebase.database.core.view.Event$EventType[]");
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
                com.google.firebase.database.core.view.Event$EventType r0 = new com.google.firebase.database.core.view.Event$EventType
                java.lang.String r1 = "CHILD_REMOVED"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.core.view.Event.EventType.CHILD_REMOVED = r0
                com.google.firebase.database.core.view.Event$EventType r1 = new com.google.firebase.database.core.view.Event$EventType
                java.lang.String r2 = "CHILD_ADDED"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.core.view.Event.EventType.CHILD_ADDED = r1
                com.google.firebase.database.core.view.Event$EventType r2 = new com.google.firebase.database.core.view.Event$EventType
                java.lang.String r3 = "CHILD_MOVED"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.firebase.database.core.view.Event.EventType.CHILD_MOVED = r2
                com.google.firebase.database.core.view.Event$EventType r3 = new com.google.firebase.database.core.view.Event$EventType
                java.lang.String r4 = "CHILD_CHANGED"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.firebase.database.core.view.Event.EventType.CHILD_CHANGED = r3
                com.google.firebase.database.core.view.Event$EventType r4 = new com.google.firebase.database.core.view.Event$EventType
                java.lang.String r5 = "VALUE"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.firebase.database.core.view.Event.EventType.VALUE = r4
                com.google.firebase.database.core.view.Event$EventType[] r0 = new com.google.firebase.database.core.view.Event.EventType[]{r0, r1, r2, r3, r4}
                com.google.firebase.database.core.view.Event.EventType.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.Event.EventType.<clinit>():void");
        }
    }
}
