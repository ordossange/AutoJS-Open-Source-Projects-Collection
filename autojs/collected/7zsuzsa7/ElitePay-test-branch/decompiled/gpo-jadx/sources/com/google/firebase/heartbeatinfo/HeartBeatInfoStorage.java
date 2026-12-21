package com.google.firebase.heartbeatinfo;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
class HeartBeatInfoStorage {
    private static final String GLOBAL = "fire-global";
    private static final String HEARTBEAT_PREFERENCES_NAME = "FirebaseHeartBeat";
    private static final int HEART_BEAT_COUNT_LIMIT = 30;
    private static final String HEART_BEAT_COUNT_TAG = "fire-count";
    private static final String LAST_STORED_DATE = "last-used-date";
    private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
    private static HeartBeatInfoStorage instance;
    private final SharedPreferences firebaseSharedPreferences;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public HeartBeatInfoStorage(android.content.Context r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FirebaseHeartBeat"
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            r0 = 0
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r4, r0)
            r2.firebaseSharedPreferences = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.<init>(android.content.Context, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    HeartBeatInfoStorage(android.content.SharedPreferences r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.firebaseSharedPreferences = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.<init>(android.content.SharedPreferences):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getHeartBeatCount() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r0 = r4.firebaseSharedPreferences
            java.lang.String r1 = "fire-count"
            r2 = 0
            long r0 = r0.getLong(r1, r2)
            int r0 = (int) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.getHeartBeatCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void deleteAllHeartBeats() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            android.content.SharedPreferences r0 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L42
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L42
            android.content.SharedPreferences r1 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L42
            java.util.Map r1 = r1.getAll()     // Catch: java.lang.Throwable -> L42
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L42
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L42
        L1a:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L38
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L42
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L42
            java.lang.Object r3 = r2.getValue()     // Catch: java.lang.Throwable -> L42
            boolean r3 = r3 instanceof java.util.Set     // Catch: java.lang.Throwable -> L42
            if (r3 == 0) goto L1a
            java.lang.Object r2 = r2.getKey()     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L42
            r0.remove(r2)     // Catch: java.lang.Throwable -> L42
            goto L1a
        L38:
            java.lang.String r1 = "fire-count"
            r0.remove(r1)     // Catch: java.lang.Throwable -> L42
            r0.commit()     // Catch: java.lang.Throwable -> L42
            monitor-exit(r4)
            return
        L42:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.deleteAllHeartBeats():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized java.util.List<com.google.firebase.heartbeatinfo.HeartBeatResult> getAllHeartBeats() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4f
            r0.<init>()     // Catch: java.lang.Throwable -> L4f
            android.content.SharedPreferences r1 = r5.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L4f
            java.util.Map r1 = r1.getAll()     // Catch: java.lang.Throwable -> L4f
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L4f
        L19:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L46
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L4f
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r3 = r2.getValue()     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r3 instanceof java.util.Set     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L19
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L4f
            java.util.Set r2 = (java.util.Set) r2     // Catch: java.lang.Throwable -> L4f
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L4f
            com.google.firebase.heartbeatinfo.HeartBeatResult r2 = com.google.firebase.heartbeatinfo.HeartBeatResult.create(r3, r4)     // Catch: java.lang.Throwable -> L4f
            r0.add(r2)     // Catch: java.lang.Throwable -> L4f
            goto L19
        L46:
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L4f
            r5.updateGlobalHeartBeat(r1)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r5)
            return r0
        L4f:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.getAllHeartBeats():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized java.lang.String getStoredUserAgentString(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            android.content.SharedPreferences r0 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L4f
            java.util.Map r0 = r0.getAll()     // Catch: java.lang.Throwable -> L4f
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L4f
        L14:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L4f
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r2 = r1.getValue()     // Catch: java.lang.Throwable -> L4f
            boolean r2 = r2 instanceof java.util.Set     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L14
            java.lang.Object r2 = r1.getValue()     // Catch: java.lang.Throwable -> L4f
            java.util.Set r2 = (java.util.Set) r2     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L4f
        L32:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L14
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r5.equals(r3)     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L32
            java.lang.Object r5 = r1.getKey()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)
            return r5
        L4c:
            monitor-exit(r4)
            r5 = 0
            return r5
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.getStoredUserAgentString(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void removeStoredDate(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            java.lang.String r0 = r4.getStoredUserAgentString(r5)     // Catch: java.lang.Throwable -> L44
            if (r0 != 0) goto Le
            monitor-exit(r4)
            return
        Le:
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Throwable -> L44
            android.content.SharedPreferences r2 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L44
            java.util.HashSet r3 = new java.util.HashSet     // Catch: java.lang.Throwable -> L44
            r3.<init>()     // Catch: java.lang.Throwable -> L44
            java.util.Set r2 = r2.getStringSet(r0, r3)     // Catch: java.lang.Throwable -> L44
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L44
            r1.remove(r5)     // Catch: java.lang.Throwable -> L44
            boolean r5 = r1.isEmpty()     // Catch: java.lang.Throwable -> L44
            if (r5 == 0) goto L35
            android.content.SharedPreferences r5 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L44
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L44
            android.content.SharedPreferences$Editor r5 = r5.remove(r0)     // Catch: java.lang.Throwable -> L44
            r5.commit()     // Catch: java.lang.Throwable -> L44
            goto L42
        L35:
            android.content.SharedPreferences r5 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L44
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L44
            android.content.SharedPreferences$Editor r5 = r5.putStringSet(r0, r1)     // Catch: java.lang.Throwable -> L44
            r5.commit()     // Catch: java.lang.Throwable -> L44
        L42:
            monitor-exit(r4)
            return
        L44:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L44
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.removeStoredDate(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void postHeartBeatCleanUp() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = r3.getFormattedDate(r0)     // Catch: java.lang.Throwable -> L22
            android.content.SharedPreferences r1 = r3.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L22
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "last-used-date"
            android.content.SharedPreferences$Editor r1 = r1.putString(r2, r0)     // Catch: java.lang.Throwable -> L22
            r1.commit()     // Catch: java.lang.Throwable -> L22
            r3.removeStoredDate(r0)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r3)
            return
        L22:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.postHeartBeatCleanUp():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized java.lang.String getFormattedDate(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.Date r0 = new java.util.Date     // Catch: java.lang.Throwable -> L23
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L23
            java.time.Instant r2 = r0.toInstant()     // Catch: java.lang.Throwable -> L23
            java.time.ZoneOffset r3 = java.time.ZoneOffset.UTC     // Catch: java.lang.Throwable -> L23
            java.time.OffsetDateTime r2 = r2.atOffset(r3)     // Catch: java.lang.Throwable -> L23
            java.time.LocalDateTime r2 = r2.toLocalDateTime()     // Catch: java.lang.Throwable -> L23
            java.time.format.DateTimeFormatter r3 = java.time.format.DateTimeFormatter.ISO_LOCAL_DATE     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = r2.format(r3)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r1)
            return r2
        L21:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            throw r2
        L23:
            r2 = move-exception
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.getFormattedDate(long):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void storeHeartBeat(long r12, java.lang.String r14) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r11)
            java.lang.String r12 = r11.getFormattedDate(r12)     // Catch: java.lang.Throwable -> L6a
            android.content.SharedPreferences r13 = r11.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "last-used-date"
            java.lang.String r1 = ""
            java.lang.String r13 = ucu082.iVZTT7.cO4yr1.getString(r13, r0, r1)     // Catch: java.lang.Throwable -> L6a
            boolean r13 = r13.equals(r12)     // Catch: java.lang.Throwable -> L6a
            if (r13 == 0) goto L1c
            monitor-exit(r11)
            return
        L1c:
            android.content.SharedPreferences r13 = r11.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "fire-count"
            r1 = 0
            long r3 = r13.getLong(r0, r1)     // Catch: java.lang.Throwable -> L6a
            r5 = 1
            long r7 = r3 + r5
            r9 = 30
            int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r13 != 0) goto L3b
            r11.cleanUpStoredHeartBeats()     // Catch: java.lang.Throwable -> L6a
            android.content.SharedPreferences r13 = r11.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "fire-count"
            long r3 = r13.getLong(r0, r1)     // Catch: java.lang.Throwable -> L6a
        L3b:
            java.util.HashSet r13 = new java.util.HashSet     // Catch: java.lang.Throwable -> L6a
            android.content.SharedPreferences r0 = r11.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L6a
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Throwable -> L6a
            r1.<init>()     // Catch: java.lang.Throwable -> L6a
            java.util.Set r0 = r0.getStringSet(r14, r1)     // Catch: java.lang.Throwable -> L6a
            r13.<init>(r0)     // Catch: java.lang.Throwable -> L6a
            r13.add(r12)     // Catch: java.lang.Throwable -> L6a
            long r3 = r3 + r5
            android.content.SharedPreferences r0 = r11.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L6a
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L6a
            android.content.SharedPreferences$Editor r13 = r0.putStringSet(r14, r13)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r14 = "fire-count"
            android.content.SharedPreferences$Editor r13 = r13.putLong(r14, r3)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r14 = "last-used-date"
            android.content.SharedPreferences$Editor r12 = r13.putString(r14, r12)     // Catch: java.lang.Throwable -> L6a
            r12.commit()     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r11)
            return
        L6a:
            r12 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L6a
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.storeHeartBeat(long, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void cleanUpStoredHeartBeats() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r9)
            android.content.SharedPreferences r0 = r9.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = "fire-count"
            r2 = 0
            long r0 = r0.getLong(r1, r2)     // Catch: java.lang.Throwable -> L86
            java.lang.String r2 = ""
            android.content.SharedPreferences r3 = r9.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L86
            java.util.Map r3 = r3.getAll()     // Catch: java.lang.Throwable -> L86
            java.util.Set r3 = r3.entrySet()     // Catch: java.lang.Throwable -> L86
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L86
            r4 = 0
        L21:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L86
            if (r5 == 0) goto L5b
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L86
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> L86
            java.lang.Object r6 = r5.getValue()     // Catch: java.lang.Throwable -> L86
            boolean r6 = r6 instanceof java.util.Set     // Catch: java.lang.Throwable -> L86
            if (r6 == 0) goto L21
            java.lang.Object r6 = r5.getValue()     // Catch: java.lang.Throwable -> L86
            java.util.Set r6 = (java.util.Set) r6     // Catch: java.lang.Throwable -> L86
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L86
        L3f:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> L86
            if (r7 == 0) goto L21
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L86
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L86
            if (r4 == 0) goto L53
            int r8 = r4.compareTo(r7)     // Catch: java.lang.Throwable -> L86
            if (r8 <= 0) goto L3f
        L53:
            java.lang.Object r2 = r5.getKey()     // Catch: java.lang.Throwable -> L86
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L86
            r4 = r7
            goto L3f
        L5b:
            java.util.HashSet r3 = new java.util.HashSet     // Catch: java.lang.Throwable -> L86
            android.content.SharedPreferences r5 = r9.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L86
            java.util.HashSet r6 = new java.util.HashSet     // Catch: java.lang.Throwable -> L86
            r6.<init>()     // Catch: java.lang.Throwable -> L86
            java.util.Set r5 = r5.getStringSet(r2, r6)     // Catch: java.lang.Throwable -> L86
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L86
            r3.remove(r4)     // Catch: java.lang.Throwable -> L86
            android.content.SharedPreferences r4 = r9.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L86
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch: java.lang.Throwable -> L86
            android.content.SharedPreferences$Editor r2 = r4.putStringSet(r2, r3)     // Catch: java.lang.Throwable -> L86
            java.lang.String r3 = "fire-count"
            r4 = 1
            long r0 = r0 - r4
            android.content.SharedPreferences$Editor r0 = r2.putLong(r3, r0)     // Catch: java.lang.Throwable -> L86
            r0.commit()     // Catch: java.lang.Throwable -> L86
            monitor-exit(r9)
            return
        L86:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L86
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.cleanUpStoredHeartBeats():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized long getLastGlobalHeartBeat() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            android.content.SharedPreferences r0 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "fire-global"
            r2 = -1
            long r0 = r0.getLong(r1, r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r4)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.getLastGlobalHeartBeat():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void updateGlobalHeartBeat(long r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            android.content.SharedPreferences r0 = r2.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L17
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L17
            java.lang.String r1 = "fire-global"
            android.content.SharedPreferences$Editor r3 = r0.putLong(r1, r3)     // Catch: java.lang.Throwable -> L17
            r3.commit()     // Catch: java.lang.Throwable -> L17
            monitor-exit(r2)
            return
        L17:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.updateGlobalHeartBeat(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized boolean isSameDateUtc(long r2, long r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r2 = r1.getFormattedDate(r2)     // Catch: java.lang.Throwable -> L14
            java.lang.String r3 = r1.getFormattedDate(r4)     // Catch: java.lang.Throwable -> L14
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            return r2
        L14:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.isSameDateUtc(long, long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized boolean shouldSendSdkHeartBeat(java.lang.String r5, long r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            android.content.SharedPreferences r0 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r0.contains(r5)     // Catch: java.lang.Throwable -> L3e
            r1 = 1
            if (r0 == 0) goto L2f
            android.content.SharedPreferences r0 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L3e
            r2 = -1
            long r2 = r0.getLong(r5, r2)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r4.isSameDateUtc(r2, r6)     // Catch: java.lang.Throwable -> L3e
            if (r0 != 0) goto L2c
            android.content.SharedPreferences r0 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L3e
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L3e
            android.content.SharedPreferences$Editor r5 = r0.putLong(r5, r6)     // Catch: java.lang.Throwable -> L3e
            r5.commit()     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r4)
            return r1
        L2c:
            monitor-exit(r4)
            r5 = 0
            return r5
        L2f:
            android.content.SharedPreferences r0 = r4.firebaseSharedPreferences     // Catch: java.lang.Throwable -> L3e
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L3e
            android.content.SharedPreferences$Editor r5 = r0.putLong(r5, r6)     // Catch: java.lang.Throwable -> L3e
            r5.commit()     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r4)
            return r1
        L3e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.shouldSendSdkHeartBeat(java.lang.String, long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized boolean shouldSendGlobalHeartBeat(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "fire-global"
            boolean r2 = r1.shouldSendSdkHeartBeat(r0, r2)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r1)
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.heartbeatinfo.HeartBeatInfoStorage.shouldSendGlobalHeartBeat(long):boolean");
    }
}
