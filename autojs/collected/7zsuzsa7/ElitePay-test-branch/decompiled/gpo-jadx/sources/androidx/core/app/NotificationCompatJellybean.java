package androidx.core.app;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
class NotificationCompatJellybean {
    static final String EXTRA_ALLOW_GENERATED_REPLIES = "android.support.allowGeneratedReplies";
    static final String EXTRA_DATA_ONLY_REMOTE_INPUTS = "android.support.dataRemoteInputs";
    private static final String KEY_ACTION_INTENT = "actionIntent";
    private static final String KEY_ALLOWED_DATA_TYPES = "allowedDataTypes";
    private static final String KEY_ALLOW_FREE_FORM_INPUT = "allowFreeFormInput";
    private static final String KEY_CHOICES = "choices";
    private static final String KEY_DATA_ONLY_REMOTE_INPUTS = "dataOnlyRemoteInputs";
    private static final String KEY_EXTRAS = "extras";
    private static final String KEY_ICON = "icon";
    private static final String KEY_LABEL = "label";
    private static final String KEY_REMOTE_INPUTS = "remoteInputs";
    private static final String KEY_RESULT_KEY = "resultKey";
    private static final String KEY_SEMANTIC_ACTION = "semanticAction";
    private static final String KEY_SHOWS_USER_INTERFACE = "showsUserInterface";
    private static final String KEY_TITLE = "title";
    public static final String TAG = "NotificationCompat";
    private static Field sActionIconField;
    private static Field sActionIntentField;
    private static Field sActionTitleField;
    private static boolean sActionsAccessFailed;
    private static Field sActionsField;
    private static final Object sActionsLock;
    private static Field sExtrasField;
    private static boolean sExtrasFieldAccessFailed;
    private static final Object sExtrasLock;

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
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.core.app.NotificationCompatJellybean.sExtrasLock = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.core.app.NotificationCompatJellybean.sActionsLock = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.util.SparseArray<android.os.Bundle> buildActionExtrasMap(java.util.List<android.os.Bundle> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.size()
            r1 = 0
            r2 = 0
        Lb:
            if (r2 >= r0) goto L22
            java.lang.Object r3 = r4.get(r2)
            android.os.Bundle r3 = (android.os.Bundle) r3
            if (r3 == 0) goto L1f
            if (r1 != 0) goto L1c
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
        L1c:
            r1.put(r2, r3)
        L1f:
            int r2 = r2 + 1
            goto Lb
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.buildActionExtrasMap(java.util.List):android.util.SparseArray");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.os.Bundle getExtras(android.app.Notification r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = androidx.core.app.NotificationCompatJellybean.sExtrasLock
            monitor-enter(r0)
            boolean r1 = androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed     // Catch: java.lang.Throwable -> L63
            r2 = 0
            if (r1 == 0) goto Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            return r2
        Lf:
            r1 = 1
            java.lang.reflect.Field r3 = androidx.core.app.NotificationCompatJellybean.sExtrasField     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            if (r3 != 0) goto L38
            java.lang.Class<android.app.Notification> r3 = android.app.Notification.class
            java.lang.String r4 = "extras"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            java.lang.Class<android.os.Bundle> r4 = android.os.Bundle.class
            java.lang.Class r5 = r3.getType()     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            boolean r4 = r4.isAssignableFrom(r5)     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            if (r4 != 0) goto L33
            java.lang.String r6 = "NotificationCompat"
            java.lang.String r3 = "Notification.extras field is not of type Bundle"
            android.util.Log.e(r6, r3)     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed = r1     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            return r2
        L33:
            r3.setAccessible(r1)     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            androidx.core.app.NotificationCompatJellybean.sExtrasField = r3     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
        L38:
            java.lang.reflect.Field r3 = androidx.core.app.NotificationCompatJellybean.sExtrasField     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            java.lang.Object r3 = r3.get(r6)     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            if (r3 != 0) goto L4c
            android.os.Bundle r3 = new android.os.Bundle     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            r3.<init>()     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            java.lang.reflect.Field r4 = androidx.core.app.NotificationCompatJellybean.sExtrasField     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
            r4.set(r6, r3)     // Catch: java.lang.NoSuchFieldException -> L4e java.lang.IllegalAccessException -> L57 java.lang.Throwable -> L63
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            return r3
        L4e:
            r6 = move-exception
            java.lang.String r3 = "NotificationCompat"
            java.lang.String r4 = "Unable to access notification extras"
            android.util.Log.e(r3, r4, r6)     // Catch: java.lang.Throwable -> L63
            goto L5f
        L57:
            r6 = move-exception
            java.lang.String r3 = "NotificationCompat"
            java.lang.String r4 = "Unable to access notification extras"
            android.util.Log.e(r3, r4, r6)     // Catch: java.lang.Throwable -> L63
        L5f:
            androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed = r1     // Catch: java.lang.Throwable -> L63
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            return r2
        L63:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.getExtras(android.app.Notification):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.app.NotificationCompat.Action readAction(int r13, java.lang.CharSequence r14, android.app.PendingIntent r15, android.os.Bundle r16) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = r16
            if (r4 == 0) goto L27
            java.lang.String r0 = "android.support.remoteInputs"
            android.os.Bundle[] r0 = getBundleArrayFromBundle(r4, r0)
            androidx.core.app.RemoteInput[] r0 = fromBundleArray(r0)
            java.lang.String r1 = "android.support.dataRemoteInputs"
            android.os.Bundle[] r1 = getBundleArrayFromBundle(r4, r1)
            androidx.core.app.RemoteInput[] r1 = fromBundleArray(r1)
            java.lang.String r2 = "android.support.allowGeneratedReplies"
            boolean r2 = r4.getBoolean(r2)
            r5 = r0
            r6 = r1
            r7 = r2
            goto L2c
        L27:
            r0 = 0
            r1 = 0
            r5 = r0
            r6 = r5
            r7 = r1
        L2c:
            androidx.core.app.NotificationCompat$Action r12 = new androidx.core.app.NotificationCompat$Action
            r10 = 0
            r11 = 0
            r8 = 0
            r9 = 1
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.readAction(int, java.lang.CharSequence, android.app.PendingIntent, android.os.Bundle):androidx.core.app.NotificationCompat$Action");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.os.Bundle writeActionAndGetExtras(android.app.Notification.Builder r3, androidx.core.app.NotificationCompat.Action r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.graphics.drawable.IconCompat r0 = r4.getIconCompat()
            if (r0 == 0) goto L10
            int r0 = r0.getResId()
            goto L11
        L10:
            r0 = 0
        L11:
            java.lang.CharSequence r1 = r4.getTitle()
            android.app.PendingIntent r2 = r4.getActionIntent()
            r3.addAction(r0, r1, r2)
            android.os.Bundle r3 = new android.os.Bundle
            android.os.Bundle r0 = r4.getExtras()
            r3.<init>(r0)
            androidx.core.app.RemoteInput[] r0 = r4.getRemoteInputs()
            if (r0 == 0) goto L38
            androidx.core.app.RemoteInput[] r0 = r4.getRemoteInputs()
            android.os.Bundle[] r0 = toBundleArray(r0)
            java.lang.String r1 = "android.support.remoteInputs"
            r3.putParcelableArray(r1, r0)
        L38:
            androidx.core.app.RemoteInput[] r0 = r4.getDataOnlyRemoteInputs()
            if (r0 == 0) goto L4b
            androidx.core.app.RemoteInput[] r0 = r4.getDataOnlyRemoteInputs()
            android.os.Bundle[] r0 = toBundleArray(r0)
            java.lang.String r1 = "android.support.dataRemoteInputs"
            r3.putParcelableArray(r1, r0)
        L4b:
            java.lang.String r0 = "android.support.allowGeneratedReplies"
            boolean r4 = r4.getAllowGeneratedReplies()
            r3.putBoolean(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.writeActionAndGetExtras(android.app.Notification$Builder, androidx.core.app.NotificationCompat$Action):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getActionCount(android.app.Notification r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = androidx.core.app.NotificationCompatJellybean.sActionsLock
            monitor-enter(r0)
            java.lang.Object[] r1 = getActionObjectsLocked(r1)     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto L10
            int r1 = r1.length     // Catch: java.lang.Throwable -> L13
            goto L11
        L10:
            r1 = 0
        L11:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return r1
        L13:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.getActionCount(android.app.Notification):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.app.NotificationCompat.Action getAction(android.app.Notification r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = androidx.core.app.NotificationCompatJellybean.sActionsLock
            monitor-enter(r0)
            r1 = 0
            java.lang.Object[] r2 = getActionObjectsLocked(r5)     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            if (r2 == 0) goto L50
            r2 = r2[r6]     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            android.os.Bundle r5 = getExtras(r5)     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            if (r5 == 0) goto L26
            java.lang.String r3 = "android.support.actionExtras"
            android.util.SparseArray r5 = r5.getSparseParcelableArray(r3)     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            if (r5 == 0) goto L26
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            android.os.Bundle r5 = (android.os.Bundle) r5     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            goto L27
        L26:
            r5 = r1
        L27:
            java.lang.reflect.Field r6 = androidx.core.app.NotificationCompatJellybean.sActionIconField     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            int r6 = r6.getInt(r2)     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            java.lang.reflect.Field r3 = androidx.core.app.NotificationCompatJellybean.sActionTitleField     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            java.lang.reflect.Field r4 = androidx.core.app.NotificationCompatJellybean.sActionIntentField     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            java.lang.Object r2 = r4.get(r2)     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            android.app.PendingIntent r2 = (android.app.PendingIntent) r2     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            androidx.core.app.NotificationCompat$Action r5 = readAction(r6, r3, r2, r5)     // Catch: java.lang.Throwable -> L43 java.lang.IllegalAccessException -> L45
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            return r5
        L43:
            r5 = move-exception
            goto L52
        L45:
            r5 = move-exception
            java.lang.String r6 = "NotificationCompat"
            java.lang.String r2 = "Unable to access notification actions"
            android.util.Log.e(r6, r2, r5)     // Catch: java.lang.Throwable -> L43
            r5 = 1
            androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = r5     // Catch: java.lang.Throwable -> L43
        L50:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            return r1
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.getAction(android.app.Notification, int):androidx.core.app.NotificationCompat$Action");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object[] getActionObjectsLocked(android.app.Notification r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = androidx.core.app.NotificationCompatJellybean.sActionsLock
            monitor-enter(r0)
            boolean r1 = ensureActionReflectionReadyLocked()     // Catch: java.lang.Throwable -> L28
            r2 = 0
            if (r1 != 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return r2
        L11:
            java.lang.reflect.Field r1 = androidx.core.app.NotificationCompatJellybean.sActionsField     // Catch: java.lang.IllegalAccessException -> L1b java.lang.Throwable -> L28
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.IllegalAccessException -> L1b java.lang.Throwable -> L28
            java.lang.Object[] r4 = (java.lang.Object[]) r4     // Catch: java.lang.IllegalAccessException -> L1b java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return r4
        L1b:
            r4 = move-exception
            java.lang.String r1 = "NotificationCompat"
            java.lang.String r3 = "Unable to access notification actions"
            android.util.Log.e(r1, r3, r4)     // Catch: java.lang.Throwable -> L28
            r4 = 1
            androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return r2
        L28:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.getActionObjectsLocked(android.app.Notification):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean ensureActionReflectionReadyLocked() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Unable to access notification actions"
            java.lang.String r1 = "NotificationCompat"
            boolean r2 = androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed
            if (r2 == 0) goto Lf
            r0 = 0
            return r0
        Lf:
            r2 = 1
            java.lang.reflect.Field r3 = androidx.core.app.NotificationCompatJellybean.sActionsField     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            if (r3 != 0) goto L4d
            java.lang.String r3 = "android.app.Notification$Action"
            java.lang.Class r3 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r3)     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            java.lang.String r4 = "icon"
            java.lang.reflect.Field r4 = r3.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            androidx.core.app.NotificationCompatJellybean.sActionIconField = r4     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            java.lang.String r4 = "title"
            java.lang.reflect.Field r4 = r3.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            androidx.core.app.NotificationCompatJellybean.sActionTitleField = r4     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            java.lang.String r4 = "actionIntent"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            androidx.core.app.NotificationCompatJellybean.sActionIntentField = r3     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            java.lang.Class<android.app.Notification> r3 = android.app.Notification.class
            java.lang.String r4 = "actions"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            androidx.core.app.NotificationCompatJellybean.sActionsField = r3     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            r3.setAccessible(r2)     // Catch: java.lang.NoSuchFieldException -> L40 java.lang.ClassNotFoundException -> L47
            goto L4d
        L40:
            r3 = move-exception
            android.util.Log.e(r1, r0, r3)
            androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = r2
            goto L4d
        L47:
            r3 = move-exception
            android.util.Log.e(r1, r0, r3)
            androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = r2
        L4d:
            boolean r0 = androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed
            r0 = r0 ^ r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.ensureActionReflectionReadyLocked():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.core.app.NotificationCompat.Action getActionFromBundle(android.os.Bundle r15) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "extras"
            android.os.Bundle r1 = r15.getBundle(r0)
            r2 = 0
            if (r1 == 0) goto L14
            java.lang.String r3 = "android.support.allowGeneratedReplies"
            boolean r2 = r1.getBoolean(r3, r2)
        L14:
            r10 = r2
            androidx.core.app.NotificationCompat$Action r1 = new androidx.core.app.NotificationCompat$Action
            java.lang.String r2 = "icon"
            int r4 = r15.getInt(r2)
            java.lang.String r2 = "title"
            java.lang.CharSequence r5 = r15.getCharSequence(r2)
            java.lang.String r2 = "actionIntent"
            android.os.Parcelable r2 = r15.getParcelable(r2)
            r6 = r2
            android.app.PendingIntent r6 = (android.app.PendingIntent) r6
            android.os.Bundle r7 = r15.getBundle(r0)
            java.lang.String r0 = "remoteInputs"
            android.os.Bundle[] r0 = getBundleArrayFromBundle(r15, r0)
            androidx.core.app.RemoteInput[] r8 = fromBundleArray(r0)
            java.lang.String r0 = "dataOnlyRemoteInputs"
            android.os.Bundle[] r0 = getBundleArrayFromBundle(r15, r0)
            androidx.core.app.RemoteInput[] r9 = fromBundleArray(r0)
            java.lang.String r0 = "semanticAction"
            int r11 = r15.getInt(r0)
            java.lang.String r0 = "showsUserInterface"
            boolean r12 = r15.getBoolean(r0)
            r13 = 0
            r14 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.getActionFromBundle(android.os.Bundle):androidx.core.app.NotificationCompat$Action");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static android.os.Bundle getBundleForAction(androidx.core.app.NotificationCompat.Action r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            androidx.core.graphics.drawable.IconCompat r1 = r4.getIconCompat()
            if (r1 == 0) goto L15
            int r1 = r1.getResId()
            goto L16
        L15:
            r1 = 0
        L16:
            java.lang.String r2 = "icon"
            r0.putInt(r2, r1)
            java.lang.String r1 = "title"
            java.lang.CharSequence r2 = r4.getTitle()
            r0.putCharSequence(r1, r2)
            java.lang.String r1 = "actionIntent"
            android.app.PendingIntent r2 = r4.getActionIntent()
            r0.putParcelable(r1, r2)
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto L3d
            android.os.Bundle r1 = new android.os.Bundle
            android.os.Bundle r2 = r4.getExtras()
            r1.<init>(r2)
            goto L42
        L3d:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
        L42:
            java.lang.String r2 = "android.support.allowGeneratedReplies"
            boolean r3 = r4.getAllowGeneratedReplies()
            r1.putBoolean(r2, r3)
            java.lang.String r2 = "extras"
            r0.putBundle(r2, r1)
            androidx.core.app.RemoteInput[] r1 = r4.getRemoteInputs()
            android.os.Bundle[] r1 = toBundleArray(r1)
            java.lang.String r2 = "remoteInputs"
            r0.putParcelableArray(r2, r1)
            java.lang.String r1 = "showsUserInterface"
            boolean r2 = r4.getShowsUserInterface()
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "semanticAction"
            int r4 = r4.getSemanticAction()
            r0.putInt(r1, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.getBundleForAction(androidx.core.app.NotificationCompat$Action):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.core.app.RemoteInput fromBundle(android.os.Bundle r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "allowedDataTypes"
            java.util.ArrayList r0 = r9.getStringArrayList(r0)
            java.util.HashSet r8 = new java.util.HashSet
            r8.<init>()
            if (r0 == 0) goto L26
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r8.add(r1)
            goto L16
        L26:
            androidx.core.app.RemoteInput r0 = new androidx.core.app.RemoteInput
            java.lang.String r1 = "resultKey"
            java.lang.String r2 = r9.getString(r1)
            java.lang.String r1 = "label"
            java.lang.CharSequence r3 = r9.getCharSequence(r1)
            java.lang.String r1 = "choices"
            java.lang.CharSequence[] r4 = r9.getCharSequenceArray(r1)
            java.lang.String r1 = "allowFreeFormInput"
            boolean r5 = r9.getBoolean(r1)
            java.lang.String r1 = "extras"
            android.os.Bundle r7 = r9.getBundle(r1)
            r6 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.fromBundle(android.os.Bundle):androidx.core.app.RemoteInput");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.os.Bundle toBundle(androidx.core.app.RemoteInput r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "resultKey"
            java.lang.String r2 = r3.getResultKey()
            r0.putString(r1, r2)
            java.lang.String r1 = "label"
            java.lang.CharSequence r2 = r3.getLabel()
            r0.putCharSequence(r1, r2)
            java.lang.String r1 = "choices"
            java.lang.CharSequence[] r2 = r3.getChoices()
            r0.putCharSequenceArray(r1, r2)
            java.lang.String r1 = "allowFreeFormInput"
            boolean r2 = r3.getAllowFreeFormInput()
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "extras"
            android.os.Bundle r2 = r3.getExtras()
            r0.putBundle(r1, r2)
            java.util.Set r3 = r3.getAllowedDataTypes()
            if (r3 == 0) goto L65
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L65
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r3.size()
            r1.<init>(r2)
            java.util.Iterator r3 = r3.iterator()
        L50:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L60
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            r1.add(r2)
            goto L50
        L60:
            java.lang.String r3 = "allowedDataTypes"
            r0.putStringArrayList(r3, r1)
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.toBundle(androidx.core.app.RemoteInput):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.core.app.RemoteInput[] fromBundleArray(android.os.Bundle[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            r3 = 0
            return r3
        L9:
            int r0 = r3.length
            androidx.core.app.RemoteInput[] r0 = new androidx.core.app.RemoteInput[r0]
            r1 = 0
        Ld:
            int r2 = r3.length
            if (r1 >= r2) goto L1b
            r2 = r3[r1]
            androidx.core.app.RemoteInput r2 = fromBundle(r2)
            r0[r1] = r2
            int r1 = r1 + 1
            goto Ld
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.fromBundleArray(android.os.Bundle[]):androidx.core.app.RemoteInput[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.os.Bundle[] toBundleArray(androidx.core.app.RemoteInput[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            r3 = 0
            return r3
        L9:
            int r0 = r3.length
            android.os.Bundle[] r0 = new android.os.Bundle[r0]
            r1 = 0
        Ld:
            int r2 = r3.length
            if (r1 >= r2) goto L1b
            r2 = r3[r1]
            android.os.Bundle r2 = toBundle(r2)
            r0[r1] = r2
            int r1 = r1 + 1
            goto Ld
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.toBundleArray(androidx.core.app.RemoteInput[]):android.os.Bundle[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.os.Bundle[] getBundleArrayFromBundle(android.os.Bundle r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Parcelable[] r0 = r3.getParcelableArray(r4)
            boolean r1 = r0 instanceof android.os.Bundle[]
            if (r1 != 0) goto L1d
            if (r0 != 0) goto L10
            goto L1d
        L10:
            int r1 = r0.length
            java.lang.Class<android.os.Bundle[]> r2 = android.os.Bundle[].class
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1, r2)
            android.os.Bundle[] r0 = (android.os.Bundle[]) r0
            r3.putParcelableArray(r4, r0)
            return r0
        L1d:
            android.os.Bundle[] r0 = (android.os.Bundle[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(android.os.Bundle, java.lang.String):android.os.Bundle[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private NotificationCompatJellybean() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatJellybean.<init>():void");
    }
}
