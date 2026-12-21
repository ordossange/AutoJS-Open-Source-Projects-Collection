package androidx.core.accessibilityservice;

/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityServiceInfoCompat {
    public static final int CAPABILITY_CAN_FILTER_KEY_EVENTS = 8;
    public static final int CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY = 4;
    public static final int CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION = 2;
    public static final int CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT = 1;
    public static final int FEEDBACK_ALL_MASK = -1;
    public static final int FEEDBACK_BRAILLE = 32;
    public static final int FLAG_INCLUDE_NOT_IMPORTANT_VIEWS = 2;
    public static final int FLAG_REPORT_VIEW_IDS = 16;
    public static final int FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY = 8;
    public static final int FLAG_REQUEST_FILTER_KEY_EVENTS = 32;
    public static final int FLAG_REQUEST_TOUCH_EXPLORATION_MODE = 4;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private AccessibilityServiceInfoCompat() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String loadDescription(android.accessibilityservice.AccessibilityServiceInfo r1, android.content.pm.PackageManager r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.loadDescription(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.loadDescription(android.accessibilityservice.AccessibilityServiceInfo, android.content.pm.PackageManager):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String feedbackTypeToString(int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "["
            r0.append(r1)
        Lf:
            if (r4 <= 0) goto L54
            int r1 = java.lang.Integer.numberOfTrailingZeros(r4)
            r2 = 1
            int r1 = r2 << r1
            int r3 = ~r1
            r4 = r4 & r3
            int r3 = r0.length()
            if (r3 <= r2) goto L25
            java.lang.String r3 = ", "
            r0.append(r3)
        L25:
            if (r1 == r2) goto L4e
            r2 = 2
            if (r1 == r2) goto L48
            r2 = 4
            if (r1 == r2) goto L42
            r2 = 8
            if (r1 == r2) goto L3c
            r2 = 16
            if (r1 == r2) goto L36
            goto Lf
        L36:
            java.lang.String r1 = "FEEDBACK_GENERIC"
            r0.append(r1)
            goto Lf
        L3c:
            java.lang.String r1 = "FEEDBACK_VISUAL"
            r0.append(r1)
            goto Lf
        L42:
            java.lang.String r1 = "FEEDBACK_AUDIBLE"
            r0.append(r1)
            goto Lf
        L48:
            java.lang.String r1 = "FEEDBACK_HAPTIC"
            r0.append(r1)
            goto Lf
        L4e:
            java.lang.String r1 = "FEEDBACK_SPOKEN"
            r0.append(r1)
            goto Lf
        L54:
            java.lang.String r4 = "]"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.feedbackTypeToString(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String flagToString(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r1 == r0) goto L2b
            r0 = 2
            if (r1 == r0) goto L28
            r0 = 4
            if (r1 == r0) goto L25
            r0 = 8
            if (r1 == r0) goto L22
            r0 = 16
            if (r1 == r0) goto L1f
            r0 = 32
            if (r1 == r0) goto L1c
            r1 = 0
            return r1
        L1c:
            java.lang.String r1 = "FLAG_REQUEST_FILTER_KEY_EVENTS"
            return r1
        L1f:
            java.lang.String r1 = "FLAG_REPORT_VIEW_IDS"
            return r1
        L22:
            java.lang.String r1 = "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY"
            return r1
        L25:
            java.lang.String r1 = "FLAG_REQUEST_TOUCH_EXPLORATION_MODE"
            return r1
        L28:
            java.lang.String r1 = "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS"
            return r1
        L2b:
            java.lang.String r1 = "DEFAULT"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.flagToString(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getCapabilities(android.accessibilityservice.AccessibilityServiceInfo r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.getCapabilities()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.getCapabilities(android.accessibilityservice.AccessibilityServiceInfo):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String capabilityToString(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r1 == r0) goto L1e
            r0 = 2
            if (r1 == r0) goto L1b
            r0 = 4
            if (r1 == r0) goto L18
            r0 = 8
            if (r1 == r0) goto L15
            java.lang.String r1 = "UNKNOWN"
            return r1
        L15:
            java.lang.String r1 = "CAPABILITY_CAN_FILTER_KEY_EVENTS"
            return r1
        L18:
            java.lang.String r1 = "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY"
            return r1
        L1b:
            java.lang.String r1 = "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION"
            return r1
        L1e:
            java.lang.String r1 = "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.capabilityToString(int):java.lang.String");
    }
}
