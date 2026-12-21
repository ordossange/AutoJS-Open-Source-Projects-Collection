package com.google.firebase.database.android;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.firebase.database.core.persistence.PersistenceStorageEngine;
import com.google.firebase.database.logging.LogWrapper;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class SqlPersistenceStorageEngine implements PersistenceStorageEngine {
    private static final int CHILDREN_NODE_SPLIT_SIZE_THRESHOLD = 16384;
    private static final String CREATE_SERVER_CACHE = "CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);";
    private static final String CREATE_TRACKED_KEYS = "CREATE TABLE trackedKeys (id INTEGER, key TEXT);";
    private static final String CREATE_TRACKED_QUERIES = "CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);";
    private static final String CREATE_WRITES = "CREATE TABLE writes (id INTEGER, path TEXT, type TEXT, part INTEGER, node BLOB, UNIQUE (id, part));";
    private static final String FIRST_PART_KEY = ".part-0000";
    private static final String LOGGER_COMPONENT = "Persistence";
    private static final String PART_KEY_FORMAT = ".part-%04d";
    private static final String PART_KEY_PREFIX = ".part-";
    private static final String PATH_COLUMN_NAME = "path";
    private static final String ROW_ID_COLUMN_NAME = "rowid";
    private static final int ROW_SPLIT_SIZE = 262144;
    private static final String SERVER_CACHE_TABLE = "serverCache";
    private static final String TRACKED_KEYS_ID_COLUMN_NAME = "id";
    private static final String TRACKED_KEYS_KEY_COLUMN_NAME = "key";
    private static final String TRACKED_KEYS_TABLE = "trackedKeys";
    private static final String TRACKED_QUERY_ACTIVE_COLUMN_NAME = "active";
    private static final String TRACKED_QUERY_COMPLETE_COLUMN_NAME = "complete";
    private static final String TRACKED_QUERY_ID_COLUMN_NAME = "id";
    private static final String TRACKED_QUERY_LAST_USE_COLUMN_NAME = "lastUse";
    private static final String TRACKED_QUERY_PARAMS_COLUMN_NAME = "queryParams";
    private static final String TRACKED_QUERY_PATH_COLUMN_NAME = "path";
    private static final String TRACKED_QUERY_TABLE = "trackedQueries";
    private static final Charset UTF8_CHARSET;
    private static final String VALUE_COLUMN_NAME = "value";
    private static final String WRITES_TABLE = "writes";
    private static final String WRITE_ID_COLUMN_NAME = "id";
    private static final String WRITE_NODE_COLUMN_NAME = "node";
    private static final String WRITE_PART_COLUMN_NAME = "part";
    private static final String WRITE_TYPE_COLUMN_NAME = "type";
    private static final String WRITE_TYPE_MERGE = "m";
    private static final String WRITE_TYPE_OVERWRITE = "o";
    private final SQLiteDatabase database;
    private boolean insideTransaction;
    private final LogWrapper logger;
    private long transactionStart;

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
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.firebase.database.android.SqlPersistenceStorageEngine.UTF8_CHARSET = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.<clinit>():void");
    }

    private static class PersistentCacheOpenHelper extends SQLiteOpenHelper {
        private static final int DATABASE_VERSION = 2;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public PersistentCacheOpenHelper(android.content.Context r3, java.lang.String r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1 = 2
                r2.<init>(r3, r4, r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.PersistentCacheOpenHelper.<init>(android.content.Context, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(android.database.sqlite.SQLiteDatabase r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);"
                r2.execSQL(r0)
                java.lang.String r0 = "CREATE TABLE writes (id INTEGER, path TEXT, type TEXT, part INTEGER, node BLOB, UNIQUE (id, part));"
                r2.execSQL(r0)
                java.lang.String r0 = "CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);"
                r2.execSQL(r0)
                java.lang.String r0 = "CREATE TABLE trackedKeys (id INTEGER, key TEXT);"
                r2.execSQL(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.PersistentCacheOpenHelper.onCreate(android.database.sqlite.SQLiteDatabase):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(android.database.sqlite.SQLiteDatabase r4, int r5, int r6) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 2
                r1 = 1
                if (r6 != r0) goto Lb
                r0 = r1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                java.lang.String r2 = "Why is onUpgrade() called with a different version?"
                com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r2)
                if (r5 > r1) goto L2d
                java.lang.String r5 = "serverCache"
                r3.dropTable(r4, r5)
                java.lang.String r5 = "CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);"
                r4.execSQL(r5)
                java.lang.String r5 = "complete"
                r3.dropTable(r4, r5)
                java.lang.String r5 = "CREATE TABLE trackedKeys (id INTEGER, key TEXT);"
                r4.execSQL(r5)
                java.lang.String r5 = "CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);"
                r4.execSQL(r5)
                return
            L2d:
                java.lang.AssertionError r4 = new java.lang.AssertionError
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "We don't handle upgrading to "
                r5.<init>(r0)
                java.lang.StringBuilder r5 = r5.append(r6)
                java.lang.String r5 = r5.toString()
                r4.<init>(r5)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.PersistentCacheOpenHelper.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void dropTable(android.database.sqlite.SQLiteDatabase r3, java.lang.String r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DROP TABLE IF EXISTS "
                r0.<init>(r1)
                java.lang.StringBuilder r4 = r0.append(r4)
                java.lang.String r4 = r4.toString()
                r3.execSQL(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.PersistentCacheOpenHelper.dropTable(android.database.sqlite.SQLiteDatabase, java.lang.String):void");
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
    public SqlPersistenceStorageEngine(android.content.Context r3, com.google.firebase.database.core.Context r4, java.lang.String r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.transactionStart = r0
            java.lang.String r0 = "utf-8"
            java.lang.String r5 = java.net.URLEncoder.encode(r5, r0)     // Catch: java.io.IOException -> L21
            java.lang.String r0 = "Persistence"
            com.google.firebase.database.logging.LogWrapper r4 = r4.getLogger(r0)
            r2.logger = r4
            android.database.sqlite.SQLiteDatabase r3 = r2.openDatabase(r3, r5)
            r2.database = r3
            return
        L21:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.<init>(android.content.Context, com.google.firebase.database.core.Context, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void saveUserOverwrite(com.google.firebase.database.core.Path r9, com.google.firebase.database.snapshot.Node r10, long r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 1
            java.lang.Object r10 = r10.getValue(r2)
            byte[] r7 = r8.serializeObject(r10)
            java.lang.String r6 = "o"
            r2 = r8
            r3 = r9
            r4 = r11
            r2.saveWrite(r3, r4, r6, r7)
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r0
            com.google.firebase.database.logging.LogWrapper r11 = r8.logger
            boolean r11 = r11.logsDebug()
            if (r11 == 0) goto L42
            com.google.firebase.database.logging.LogWrapper r11 = r8.logger
            java.util.Locale r12 = java.util.Locale.US
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r10 = "Persisted user overwrite in %dms"
            java.lang.String r9 = java.lang.String.format(r12, r10, r9)
            r10 = 0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r11.debug(r9, r10)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.saveUserOverwrite(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void saveUserMerge(com.google.firebase.database.core.Path r9, com.google.firebase.database.core.CompoundWrite r10, long r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 1
            java.util.Map r10 = r10.getValue(r2)
            byte[] r7 = r8.serializeObject(r10)
            java.lang.String r6 = "m"
            r2 = r8
            r3 = r9
            r4 = r11
            r2.saveWrite(r3, r4, r6, r7)
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r0
            com.google.firebase.database.logging.LogWrapper r11 = r8.logger
            boolean r11 = r11.logsDebug()
            if (r11 == 0) goto L42
            com.google.firebase.database.logging.LogWrapper r11 = r8.logger
            java.util.Locale r12 = java.util.Locale.US
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r10 = "Persisted user merge in %dms"
            java.lang.String r9 = java.lang.String.format(r12, r10, r9)
            r10 = 0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r11.debug(r9, r10)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.saveUserMerge(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void removeUserWrite(long r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            android.database.sqlite.SQLiteDatabase r2 = r7.database
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]
            java.lang.String r4 = java.lang.String.valueOf(r8)
            r5 = 0
            r3[r5] = r4
            java.lang.String r4 = "writes"
            java.lang.String r6 = "id = ?"
            int r2 = r2.delete(r4, r6, r3)
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            com.google.firebase.database.logging.LogWrapper r0 = r7.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L4c
            com.google.firebase.database.logging.LogWrapper r0 = r7.logger
            java.util.Locale r1 = java.util.Locale.US
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.Long r9 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r8 = new java.lang.Object[]{r2, r8, r9}
            java.lang.String r9 = "Deleted %d write(s) with writeId %d in %dms"
            java.lang.String r8 = java.lang.String.format(r1, r9, r8)
            java.lang.Object[] r9 = new java.lang.Object[r5]
            r0.debug(r8, r9)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.removeUserWrite(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public java.util.List<com.google.firebase.database.core.UserWriteRecord> loadUserWrites() {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.loadUserWrites():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void saveWrite(com.google.firebase.database.core.Path r15, long r16, java.lang.String r18, byte[] r19) {
        /*
            r14 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r14
            r1 = r18
            r2 = r19
            r14.verifyInsideTransaction()
            android.database.sqlite.SQLiteDatabase r3 = r0.database
            r4 = 1
            java.lang.String[] r4 = new java.lang.String[r4]
            java.lang.String r5 = java.lang.String.valueOf(r16)
            r6 = 0
            r4[r6] = r5
            java.lang.String r5 = "writes"
            java.lang.String r7 = "id = ?"
            r3.delete(r5, r7, r4)
            int r3 = r2.length
            r4 = 5
            java.lang.String r7 = "node"
            java.lang.String r8 = "part"
            java.lang.String r9 = "type"
            java.lang.String r10 = "path"
            java.lang.String r11 = "id"
            r12 = 0
            r13 = 262144(0x40000, float:3.67342E-40)
            if (r3 < r13) goto L69
            java.util.List r2 = splitBytes(r2, r13)
        L35:
            int r3 = r2.size()
            if (r6 >= r3) goto L8d
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.Long r13 = java.lang.Long.valueOf(r16)
            r3.put(r11, r13)
            java.lang.String r13 = pathToKey(r15)
            r3.put(r10, r13)
            r3.put(r9, r1)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r6)
            r3.put(r8, r13)
            java.lang.Object r13 = r2.get(r6)
            byte[] r13 = (byte[]) r13
            r3.put(r7, r13)
            android.database.sqlite.SQLiteDatabase r13 = r0.database
            r13.insertWithOnConflict(r5, r12, r3, r4)
            int r6 = r6 + 1
            goto L35
        L69:
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.Long r6 = java.lang.Long.valueOf(r16)
            r3.put(r11, r6)
            java.lang.String r6 = pathToKey(r15)
            r3.put(r10, r6)
            r3.put(r9, r1)
            r1 = r12
            java.lang.Integer r1 = (java.lang.Integer) r1
            r3.put(r8, r12)
            r3.put(r7, r2)
            android.database.sqlite.SQLiteDatabase r1 = r0.database
            r1.insertWithOnConflict(r5, r12, r3, r4)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.saveWrite(com.google.firebase.database.core.Path, long, java.lang.String, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public com.google.firebase.database.snapshot.Node serverCache(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r2 = r1.loadNested(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.serverCache(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void overwriteServerCache(com.google.firebase.database.core.Path r2, com.google.firebase.database.snapshot.Node r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.verifyInsideTransaction()
            r0 = 0
            r1.updateServerCache(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.overwriteServerCache(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void mergeIntoServerCache(com.google.firebase.database.core.Path r2, com.google.firebase.database.snapshot.Node r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.verifyInsideTransaction()
            r0 = 1
            r1.updateServerCache(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.mergeIntoServerCache(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void updateServerCache(com.google.firebase.database.core.Path r8, com.google.firebase.database.snapshot.Node r9, boolean r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = "serverCache"
            r3 = 0
            if (r10 != 0) goto L17
            int r10 = r7.removeNested(r2, r8)
            int r9 = r7.saveNested(r8, r9)
            goto L4a
        L17:
            java.util.Iterator r9 = r9.iterator()
            r10 = r3
            r4 = r10
        L1d:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L48
            java.lang.Object r5 = r9.next()
            com.google.firebase.database.snapshot.NamedNode r5 = (com.google.firebase.database.snapshot.NamedNode) r5
            com.google.firebase.database.snapshot.ChildKey r6 = r5.getName()
            com.google.firebase.database.core.Path r6 = r8.child(r6)
            int r6 = r7.removeNested(r2, r6)
            int r4 = r4 + r6
            com.google.firebase.database.snapshot.ChildKey r6 = r5.getName()
            com.google.firebase.database.core.Path r6 = r8.child(r6)
            com.google.firebase.database.snapshot.Node r5 = r5.getNode()
            int r5 = r7.saveNested(r6, r5)
            int r10 = r10 + r5
            goto L1d
        L48:
            r9 = r10
            r10 = r4
        L4a:
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r0
            com.google.firebase.database.logging.LogWrapper r0 = r7.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L7a
            com.google.firebase.database.logging.LogWrapper r0 = r7.logger
            java.util.Locale r1 = java.util.Locale.US
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r8 = r8.toString()
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r8 = new java.lang.Object[]{r9, r10, r8, r2}
            java.lang.String r9 = "Persisted a total of %d rows and deleted %d rows for a set at %s in %dms"
            java.lang.String r8 = java.lang.String.format(r1, r9, r8)
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r0.debug(r8, r9)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.updateServerCache(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void mergeIntoServerCache(com.google.firebase.database.core.Path r9, com.google.firebase.database.core.CompoundWrite r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            java.util.Iterator r10 = r10.iterator()
            r2 = 0
            r3 = r2
            r4 = r3
        L13:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L46
            java.lang.Object r5 = r10.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            com.google.firebase.database.core.Path r6 = (com.google.firebase.database.core.Path) r6
            com.google.firebase.database.core.Path r6 = r9.child(r6)
            java.lang.String r7 = "serverCache"
            int r6 = r8.removeNested(r7, r6)
            int r3 = r3 + r6
            java.lang.Object r6 = r5.getKey()
            com.google.firebase.database.core.Path r6 = (com.google.firebase.database.core.Path) r6
            com.google.firebase.database.core.Path r6 = r9.child(r6)
            java.lang.Object r5 = r5.getValue()
            com.google.firebase.database.snapshot.Node r5 = (com.google.firebase.database.snapshot.Node) r5
            int r5 = r8.saveNested(r6, r5)
            int r4 = r4 + r5
            goto L13
        L46:
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r0
            com.google.firebase.database.logging.LogWrapper r10 = r8.logger
            boolean r10 = r10.logsDebug()
            if (r10 == 0) goto L76
            com.google.firebase.database.logging.LogWrapper r10 = r8.logger
            java.util.Locale r0 = java.util.Locale.US
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r9 = r9.toString()
            java.lang.Long r4 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r3, r9, r4}
            java.lang.String r1 = "Persisted a total of %d rows and deleted %d rows for a merge at %s in %dms"
            java.lang.String r9 = java.lang.String.format(r0, r1, r9)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.debug(r9, r0)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.mergeIntoServerCache(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public long serverCacheEstimatedSizeInBytes() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "path"
            java.lang.String r1 = "serverCache"
            java.lang.String r2 = "value"
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0, r1}
            java.lang.String r1 = "SELECT sum(length(%s) + length(%s)) FROM %s"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            android.database.sqlite.SQLiteDatabase r1 = r3.database
            r2 = 0
            android.database.Cursor r0 = r1.rawQuery(r0, r2)
            boolean r1 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L2b
            r1 = 0
            long r1 = r0.getLong(r1)     // Catch: java.lang.Throwable -> L33
            r0.close()
            return r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L33
            java.lang.String r2 = "Couldn't read database result!"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L33
            throw r1     // Catch: java.lang.Throwable -> L33
        L33:
            r1 = move-exception
            r0.close()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.serverCacheEstimatedSizeInBytes():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void saveTrackedQuery(com.google.firebase.database.core.persistence.TrackedQuery r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            android.content.ContentValues r2 = new android.content.ContentValues
            r2.<init>()
            long r3 = r7.id
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "id"
            r2.put(r4, r3)
            com.google.firebase.database.core.view.QuerySpec r3 = r7.querySpec
            com.google.firebase.database.core.Path r3 = r3.getPath()
            java.lang.String r3 = pathToKey(r3)
            java.lang.String r4 = "path"
            r2.put(r4, r3)
            com.google.firebase.database.core.view.QuerySpec r3 = r7.querySpec
            com.google.firebase.database.core.view.QueryParams r3 = r3.getParams()
            java.lang.String r3 = r3.toJSON()
            java.lang.String r4 = "queryParams"
            r2.put(r4, r3)
            long r3 = r7.lastUse
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "lastUse"
            r2.put(r4, r3)
            boolean r3 = r7.complete
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r4 = "complete"
            r2.put(r4, r3)
            boolean r7 = r7.active
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r3 = "active"
            r2.put(r3, r7)
            android.database.sqlite.SQLiteDatabase r7 = r6.database
            r3 = 0
            r4 = 5
            java.lang.String r5 = "trackedQueries"
            r7.insertWithOnConflict(r5, r3, r2, r4)
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            com.google.firebase.database.logging.LogWrapper r7 = r6.logger
            boolean r7 = r7.logsDebug()
            if (r7 == 0) goto L89
            com.google.firebase.database.logging.LogWrapper r7 = r6.logger
            java.util.Locale r0 = java.util.Locale.US
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Saved new tracked query in %dms"
            java.lang.String r0 = java.lang.String.format(r0, r2, r1)
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r7.debug(r0, r1)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.saveTrackedQuery(com.google.firebase.database.core.persistence.TrackedQuery):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void deleteTrackedQuery(long r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.verifyInsideTransaction()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            android.database.sqlite.SQLiteDatabase r7 = r5.database
            r0 = 1
            java.lang.String[] r1 = new java.lang.String[r0]
            r2 = 0
            r1[r2] = r6
            java.lang.String r3 = "trackedQueries"
            java.lang.String r4 = "id = ?"
            r7.delete(r3, r4, r1)
            android.database.sqlite.SQLiteDatabase r7 = r5.database
            java.lang.String[] r0 = new java.lang.String[r0]
            r0[r2] = r6
            java.lang.String r6 = "trackedKeys"
            r7.delete(r6, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.deleteTrackedQuery(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public java.util.List<com.google.firebase.database.core.persistence.TrackedQuery> loadTrackedQueries() {
        /*
            r26 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r26
            r0 = 6
            java.lang.String[] r4 = new java.lang.String[r0]
            java.lang.String r0 = "id"
            r10 = 0
            r4[r10] = r0
            java.lang.String r0 = "path"
            r11 = 1
            r4[r11] = r0
            java.lang.String r0 = "queryParams"
            r12 = 2
            r4[r12] = r0
            java.lang.String r0 = "lastUse"
            r13 = 3
            r4[r13] = r0
            java.lang.String r0 = "complete"
            r14 = 4
            r4[r14] = r0
            java.lang.String r0 = "active"
            r15 = 5
            r4[r15] = r0
            long r16 = java.lang.System.currentTimeMillis()
            android.database.sqlite.SQLiteDatabase r2 = r1.database
            r8 = 0
            java.lang.String r9 = "id"
            java.lang.String r3 = "trackedQueries"
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L3f:
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> Lbc
            if (r3 == 0) goto L8b
            long r19 = r2.getLong(r10)     // Catch: java.lang.Throwable -> Lbc
            com.google.firebase.database.core.Path r3 = new com.google.firebase.database.core.Path     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = r2.getString(r11)     // Catch: java.lang.Throwable -> Lbc
            r3.<init>(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = r2.getString(r12)     // Catch: java.lang.Throwable -> Lbc
            java.util.Map r4 = com.google.firebase.database.util.JsonMapper.parseJson(r4)     // Catch: java.io.IOException -> L83 java.lang.Throwable -> Lbc
            com.google.firebase.database.core.view.QuerySpec r21 = com.google.firebase.database.core.view.QuerySpec.fromPathAndQueryObject(r3, r4)     // Catch: java.lang.Throwable -> Lbc
            long r22 = r2.getLong(r13)     // Catch: java.lang.Throwable -> Lbc
            int r3 = r2.getInt(r14)     // Catch: java.lang.Throwable -> Lbc
            if (r3 == 0) goto L6b
            r24 = r11
            goto L6d
        L6b:
            r24 = r10
        L6d:
            int r3 = r2.getInt(r15)     // Catch: java.lang.Throwable -> Lbc
            if (r3 == 0) goto L76
            r25 = r11
            goto L78
        L76:
            r25 = r10
        L78:
            com.google.firebase.database.core.persistence.TrackedQuery r3 = new com.google.firebase.database.core.persistence.TrackedQuery     // Catch: java.lang.Throwable -> Lbc
            r18 = r3
            r18.<init>(r19, r21, r22, r24, r25)     // Catch: java.lang.Throwable -> Lbc
            r0.add(r3)     // Catch: java.lang.Throwable -> Lbc
            goto L3f
        L83:
            r0 = move-exception
            r3 = r0
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lbc
            r0.<init>(r3)     // Catch: java.lang.Throwable -> Lbc
            throw r0     // Catch: java.lang.Throwable -> Lbc
        L8b:
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lbc
            long r3 = r3 - r16
            com.google.firebase.database.logging.LogWrapper r5 = r1.logger     // Catch: java.lang.Throwable -> Lbc
            boolean r5 = r5.logsDebug()     // Catch: java.lang.Throwable -> Lbc
            if (r5 == 0) goto Lb8
            com.google.firebase.database.logging.LogWrapper r5 = r1.logger     // Catch: java.lang.Throwable -> Lbc
            java.util.Locale r6 = java.util.Locale.US     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r7 = "Loaded %d tracked queries in %dms"
            int r8 = r0.size()     // Catch: java.lang.Throwable -> Lbc
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object[] r3 = new java.lang.Object[]{r8, r3}     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = java.lang.String.format(r6, r7, r3)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch: java.lang.Throwable -> Lbc
            r5.debug(r3, r4)     // Catch: java.lang.Throwable -> Lbc
        Lb8:
            r2.close()
            return r0
        Lbc:
            r0 = move-exception
            r2.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.loadTrackedQueries():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void resetPreviouslyActiveTrackedQueries(long r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            android.content.ContentValues r4 = new android.content.ContentValues
            r4.<init>()
            r8 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r8)
            java.lang.String r3 = "active"
            r4.put(r3, r2)
            java.lang.String r2 = "lastUse"
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            r4.put(r2, r10)
            android.database.sqlite.SQLiteDatabase r2 = r9.database
            java.lang.String[] r6 = new java.lang.String[r8]
            r7 = 5
            java.lang.String r3 = "trackedQueries"
            java.lang.String r5 = "active = 1"
            r2.updateWithOnConflict(r3, r4, r5, r6, r7)
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 - r0
            com.google.firebase.database.logging.LogWrapper r0 = r9.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L54
            com.google.firebase.database.logging.LogWrapper r0 = r9.logger
            java.util.Locale r1 = java.util.Locale.US
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r11 = "Reset active tracked queries in %dms"
            java.lang.String r10 = java.lang.String.format(r1, r11, r10)
            java.lang.Object[] r11 = new java.lang.Object[r8]
            r0.debug(r10, r11)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.resetPreviouslyActiveTrackedQueries(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void saveTrackedQueryKeys(long r10, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = java.lang.String.valueOf(r10)
            android.database.sqlite.SQLiteDatabase r3 = r9.database
            r4 = 1
            java.lang.String[] r4 = new java.lang.String[r4]
            r5 = 0
            r4[r5] = r2
            java.lang.String r2 = "trackedKeys"
            java.lang.String r6 = "id = ?"
            r3.delete(r2, r6, r4)
            java.util.Iterator r3 = r12.iterator()
        L23:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4e
            java.lang.Object r4 = r3.next()
            com.google.firebase.database.snapshot.ChildKey r4 = (com.google.firebase.database.snapshot.ChildKey) r4
            android.content.ContentValues r6 = new android.content.ContentValues
            r6.<init>()
            java.lang.String r7 = "id"
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
            r6.put(r7, r8)
            java.lang.String r7 = "key"
            java.lang.String r4 = r4.asString()
            r6.put(r7, r4)
            android.database.sqlite.SQLiteDatabase r4 = r9.database
            r7 = 0
            r8 = 5
            r4.insertWithOnConflict(r2, r7, r6, r8)
            goto L23
        L4e:
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            com.google.firebase.database.logging.LogWrapper r0 = r9.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L7e
            com.google.firebase.database.logging.LogWrapper r0 = r9.logger
            java.util.Locale r1 = java.util.Locale.US
            int r12 = r12.size()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Long r11 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r10 = new java.lang.Object[]{r12, r10, r11}
            java.lang.String r11 = "Set %d tracked query keys for tracked query %d in %dms"
            java.lang.String r10 = java.lang.String.format(r1, r11, r10)
            java.lang.Object[] r11 = new java.lang.Object[r5]
            r0.debug(r10, r11)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.saveTrackedQueryKeys(long, java.util.Set):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void updateTrackedQueryKeys(long r10, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r12, java.util.Set<com.google.firebase.database.snapshot.ChildKey> r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = java.lang.String.valueOf(r10)
            java.util.Iterator r3 = r13.iterator()
        L14:
            boolean r4 = r3.hasNext()
            r5 = 0
            java.lang.String r6 = "trackedKeys"
            if (r4 == 0) goto L37
            java.lang.Object r4 = r3.next()
            com.google.firebase.database.snapshot.ChildKey r4 = (com.google.firebase.database.snapshot.ChildKey) r4
            android.database.sqlite.SQLiteDatabase r7 = r9.database
            r8 = 2
            java.lang.String[] r8 = new java.lang.String[r8]
            r8[r5] = r2
            r5 = 1
            java.lang.String r4 = r4.asString()
            r8[r5] = r4
            java.lang.String r4 = "id = ? AND key = ?"
            r7.delete(r6, r4, r8)
            goto L14
        L37:
            java.util.Iterator r2 = r12.iterator()
        L3b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r2.next()
            com.google.firebase.database.snapshot.ChildKey r3 = (com.google.firebase.database.snapshot.ChildKey) r3
            android.content.ContentValues r4 = new android.content.ContentValues
            r4.<init>()
            java.lang.String r7 = "id"
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
            r4.put(r7, r8)
            java.lang.String r7 = "key"
            java.lang.String r3 = r3.asString()
            r4.put(r7, r3)
            android.database.sqlite.SQLiteDatabase r3 = r9.database
            r7 = 0
            r8 = 5
            r3.insertWithOnConflict(r6, r7, r4, r8)
            goto L3b
        L66:
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            com.google.firebase.database.logging.LogWrapper r0 = r9.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L9e
            com.google.firebase.database.logging.LogWrapper r0 = r9.logger
            java.util.Locale r1 = java.util.Locale.US
            int r12 = r12.size()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            int r13 = r13.size()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Long r11 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r10 = new java.lang.Object[]{r12, r13, r10, r11}
            java.lang.String r11 = "Updated tracked query keys (%d added, %d removed) for tracked query id %d in %dms"
            java.lang.String r10 = java.lang.String.format(r1, r11, r10)
            java.lang.Object[] r11 = new java.lang.Object[r5]
            r0.debug(r10, r11)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.updateTrackedQueryKeys(long, java.util.Set, java.util.Set):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public java.util.Set<com.google.firebase.database.snapshot.ChildKey> loadTrackedQueryKeys(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.util.Set r2 = java.util.Collections.singleton(r2)
            java.util.Set r2 = r1.loadTrackedQueryKeys(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.loadTrackedQueryKeys(long):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public java.util.Set<com.google.firebase.database.snapshot.ChildKey> loadTrackedQueryKeys(java.util.Set<java.lang.Long> r15) {
        /*
            r14 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.String[] r4 = new java.lang.String[r0]
            java.lang.String r0 = "key"
            r11 = 0
            r4[r11] = r0
            long r12 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "id IN ("
            r0.<init>(r1)
            java.lang.String r1 = r14.commaSeparatedList(r15)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r5 = r0.toString()
            android.database.sqlite.SQLiteDatabase r1 = r14.database
            r9 = 0
            r10 = 0
            r2 = 1
            java.lang.String r3 = "trackedKeys"
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
        L3d:
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L83
            if (r2 == 0) goto L4f
            java.lang.String r2 = r0.getString(r11)     // Catch: java.lang.Throwable -> L83
            com.google.firebase.database.snapshot.ChildKey r2 = com.google.firebase.database.snapshot.ChildKey.fromString(r2)     // Catch: java.lang.Throwable -> L83
            r1.add(r2)     // Catch: java.lang.Throwable -> L83
            goto L3d
        L4f:
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L83
            long r2 = r2 - r12
            com.google.firebase.database.logging.LogWrapper r4 = r14.logger     // Catch: java.lang.Throwable -> L83
            boolean r4 = r4.logsDebug()     // Catch: java.lang.Throwable -> L83
            if (r4 == 0) goto L7f
            com.google.firebase.database.logging.LogWrapper r4 = r14.logger     // Catch: java.lang.Throwable -> L83
            java.util.Locale r5 = java.util.Locale.US     // Catch: java.lang.Throwable -> L83
            java.lang.String r6 = "Loaded %d tracked queries keys for tracked queries %s in %dms"
            int r7 = r1.size()     // Catch: java.lang.Throwable -> L83
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L83
            java.lang.String r15 = r15.toString()     // Catch: java.lang.Throwable -> L83
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L83
            java.lang.Object[] r15 = new java.lang.Object[]{r7, r15, r2}     // Catch: java.lang.Throwable -> L83
            java.lang.String r15 = java.lang.String.format(r5, r6, r15)     // Catch: java.lang.Throwable -> L83
            java.lang.Object[] r2 = new java.lang.Object[r11]     // Catch: java.lang.Throwable -> L83
            r4.debug(r15, r2)     // Catch: java.lang.Throwable -> L83
        L7f:
            r0.close()
            return r1
        L83:
            r15 = move-exception
            r0.close()
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.loadTrackedQueryKeys(java.util.Set):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void pruneCache(com.google.firebase.database.core.Path r18, com.google.firebase.database.core.persistence.PruneForest r19) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.pruneCache(com.google.firebase.database.core.Path, com.google.firebase.database.core.persistence.PruneForest):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pruneTreeRecursive(com.google.firebase.database.core.Path r13, com.google.firebase.database.core.Path r14, com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Long> r15, com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Long> r16, com.google.firebase.database.core.persistence.PruneForest r17, java.util.List<com.google.firebase.database.core.utilities.Pair<com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node>> r18) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7 = r12
            r8 = r16
            r9 = r17
            java.lang.Object r0 = r15.getValue()
            if (r0 == 0) goto L5e
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.google.firebase.database.android.SqlPersistenceStorageEngine$1 r2 = new com.google.firebase.database.android.SqlPersistenceStorageEngine$1
            r2.<init>(r12, r8)
            java.lang.Object r1 = r9.foldKeptNodes(r1, r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r1 <= 0) goto L9a
            com.google.firebase.database.core.Path r2 = r13.child(r14)
            com.google.firebase.database.logging.LogWrapper r3 = r7.logger
            boolean r3 = r3.logsDebug()
            if (r3 == 0) goto L49
            com.google.firebase.database.logging.LogWrapper r3 = r7.logger
            java.util.Locale r4 = java.util.Locale.US
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r5 = "Need to rewrite %d nodes below path %s"
            java.lang.String r1 = java.lang.String.format(r4, r5, r1)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r3.debug(r1, r0)
        L49:
            com.google.firebase.database.snapshot.Node r5 = r12.loadNested(r2)
            com.google.firebase.database.android.SqlPersistenceStorageEngine$2 r6 = new com.google.firebase.database.android.SqlPersistenceStorageEngine$2
            r0 = r6
            r1 = r12
            r2 = r16
            r3 = r18
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = 0
            r9.foldKeptNodes(r0, r6)
            goto L9a
        L5e:
            com.google.firebase.database.collection.ImmutableSortedMap r0 = r15.getChildren()
            java.util.Iterator r10 = r0.iterator()
        L66:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r10.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.google.firebase.database.snapshot.ChildKey r1 = (com.google.firebase.database.snapshot.ChildKey) r1
            java.lang.Object r2 = r0.getKey()
            com.google.firebase.database.snapshot.ChildKey r2 = (com.google.firebase.database.snapshot.ChildKey) r2
            com.google.firebase.database.core.persistence.PruneForest r5 = r9.child(r2)
            r11 = r14
            com.google.firebase.database.core.Path r2 = r14.child(r1)
            java.lang.Object r0 = r0.getValue()
            r3 = r0
            com.google.firebase.database.core.utilities.ImmutableTree r3 = (com.google.firebase.database.core.utilities.ImmutableTree) r3
            com.google.firebase.database.core.utilities.ImmutableTree r4 = r8.getChild(r1)
            r0 = r12
            r1 = r13
            r6 = r18
            r0.pruneTreeRecursive(r1, r2, r3, r4, r5, r6)
            goto L66
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.pruneTreeRecursive(com.google.firebase.database.core.Path, com.google.firebase.database.core.Path, com.google.firebase.database.core.utilities.ImmutableTree, com.google.firebase.database.core.utilities.ImmutableTree, com.google.firebase.database.core.persistence.PruneForest, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void removeAllUserWrites() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.verifyInsideTransaction()
            long r0 = java.lang.System.currentTimeMillis()
            android.database.sqlite.SQLiteDatabase r2 = r5.database
            java.lang.String r3 = "writes"
            r4 = 0
            int r2 = r2.delete(r3, r4, r4)
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L3e
            com.google.firebase.database.logging.LogWrapper r0 = r5.logger
            java.util.Locale r1 = java.util.Locale.US
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "Deleted %d (all) write(s) in %dms"
            java.lang.String r1 = java.lang.String.format(r1, r3, r2)
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.debug(r1, r2)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.removeAllUserWrites():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void purgeCache() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.verifyInsideTransaction()
            android.database.sqlite.SQLiteDatabase r0 = r3.database
            java.lang.String r1 = "serverCache"
            r2 = 0
            r0.delete(r1, r2, r2)
            android.database.sqlite.SQLiteDatabase r0 = r3.database
            java.lang.String r1 = "writes"
            r0.delete(r1, r2, r2)
            android.database.sqlite.SQLiteDatabase r0 = r3.database
            java.lang.String r1 = "trackedQueries"
            r0.delete(r1, r2, r2)
            android.database.sqlite.SQLiteDatabase r0 = r3.database
            java.lang.String r1 = "trackedKeys"
            r0.delete(r1, r2, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.purgeCache():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void beginTransaction() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.insideTransaction
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "runInTransaction called when an existing transaction is already in progress."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r2)
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L20
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "Starting transaction."
            r0.debug(r3, r2)
        L20:
            android.database.sqlite.SQLiteDatabase r0 = r4.database
            r0.beginTransaction()
            r4.insideTransaction = r1
            long r0 = java.lang.System.currentTimeMillis()
            r4.transactionStart = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.beginTransaction():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void endTransaction() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.database.sqlite.SQLiteDatabase r0 = r5.database
            r0.endTransaction()
            r0 = 0
            r5.insideTransaction = r0
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r5.transactionStart
            long r1 = r1 - r3
            com.google.firebase.database.logging.LogWrapper r3 = r5.logger
            boolean r3 = r3.logsDebug()
            if (r3 == 0) goto L33
            com.google.firebase.database.logging.LogWrapper r3 = r5.logger
            java.util.Locale r4 = java.util.Locale.US
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Transaction completed. Elapsed: %dms"
            java.lang.String r1 = java.lang.String.format(r4, r2, r1)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r3.debug(r1, r0)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.endTransaction():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void setTransactionSuccessful() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.database.sqlite.SQLiteDatabase r0 = r1.database
            r0.setTransactionSuccessful()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.setTransactionSuccessful():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.persistence.PersistenceStorageEngine
    public void close() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.database.sqlite.SQLiteDatabase r0 = r1.database
            r0.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.database.sqlite.SQLiteDatabase openDatabase(android.content.Context r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.android.SqlPersistenceStorageEngine$PersistentCacheOpenHelper r0 = new com.google.firebase.database.android.SqlPersistenceStorageEngine$PersistentCacheOpenHelper
            r0.<init>(r2, r3)
            android.database.sqlite.SQLiteDatabase r2 = r0.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L1f
            java.lang.String r3 = "PRAGMA locking_mode = EXCLUSIVE"
            r0 = 0
            android.database.Cursor r3 = r2.rawQuery(r3, r0)     // Catch: android.database.sqlite.SQLiteException -> L1f
            r3.close()     // Catch: android.database.sqlite.SQLiteException -> L1f
            r2.beginTransaction()     // Catch: android.database.sqlite.SQLiteException -> L1f
            r2.endTransaction()     // Catch: android.database.sqlite.SQLiteException -> L1f
            return r2
        L1f:
            r2 = move-exception
            boolean r3 = r2 instanceof android.database.sqlite.SQLiteDatabaseLockedException
            if (r3 == 0) goto L2c
            com.google.firebase.database.DatabaseException r3 = new com.google.firebase.database.DatabaseException
            java.lang.String r0 = "Failed to gain exclusive lock to Firebase Database's offline persistence. This generally means you are using Firebase Database from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing FirebaseDatabase in your Application class. If you are intentionally using Firebase Database from multiple processes, you can only enable offline persistence (i.e. call setPersistenceEnabled(true)) in one of them."
            r3.<init>(r0, r2)
            throw r3
        L2c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.openDatabase(android.content.Context, java.lang.String):android.database.sqlite.SQLiteDatabase");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void verifyInsideTransaction() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.insideTransaction
            java.lang.String r1 = "Transaction expected to already be in progress."
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.verifyInsideTransaction():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int saveNested(com.google.firebase.database.core.Path r7, com.google.firebase.database.snapshot.Node r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = com.google.firebase.database.core.utilities.NodeSizeEstimator.estimateSerializedNodeSize(r8)
            boolean r2 = r8 instanceof com.google.firebase.database.snapshot.ChildrenNode
            r3 = 1
            if (r2 == 0) goto L80
            r4 = 16384(0x4000, double:8.095E-320)
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L80
            com.google.firebase.database.logging.LogWrapper r2 = r6.logger
            boolean r2 = r2.logsDebug()
            r4 = 0
            if (r2 == 0) goto L3a
            com.google.firebase.database.logging.LogWrapper r2 = r6.logger
            java.util.Locale r5 = java.util.Locale.US
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = 16384(0x4000, float:2.2959E-41)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r7, r0, r1}
            java.lang.String r1 = "Node estimated serialized size at path %s of %d bytes exceeds limit of %d bytes. Splitting up."
            java.lang.String r0 = java.lang.String.format(r5, r1, r0)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r2.debug(r0, r1)
        L3a:
            java.util.Iterator r0 = r8.iterator()
        L3e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.snapshot.NamedNode r1 = (com.google.firebase.database.snapshot.NamedNode) r1
            com.google.firebase.database.snapshot.ChildKey r2 = r1.getName()
            com.google.firebase.database.core.Path r2 = r7.child(r2)
            com.google.firebase.database.snapshot.Node r1 = r1.getNode()
            int r1 = r6.saveNested(r2, r1)
            int r4 = r4 + r1
            goto L3e
        L5c:
            com.google.firebase.database.snapshot.Node r0 = r8.getPriority()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L77
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getPriorityKey()
            com.google.firebase.database.core.Path r0 = r7.child(r0)
            com.google.firebase.database.snapshot.Node r8 = r8.getPriority()
            r6.saveNode(r0, r8)
            int r4 = r4 + 1
        L77:
            com.google.firebase.database.snapshot.EmptyNode r8 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            r6.saveNode(r7, r8)
            int r4 = r4 + r3
            return r4
        L80:
            r6.saveNode(r7, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.saveNested(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String partKey(com.google.firebase.database.core.Path r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = pathToKey(r3)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.util.Locale r0 = java.util.Locale.US
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r1 = ".part-%04d"
            java.lang.String r4 = java.lang.String.format(r0, r1, r4)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.partKey(com.google.firebase.database.core.Path, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void saveNode(com.google.firebase.database.core.Path r10, com.google.firebase.database.snapshot.Node r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.Object r11 = r11.getValue(r0)
            byte[] r11 = r9.serializeObject(r11)
            int r0 = r11.length
            r1 = 5
            r2 = 0
            java.lang.String r3 = "serverCache"
            java.lang.String r4 = "value"
            java.lang.String r5 = "path"
            r6 = 262144(0x40000, float:3.67342E-40)
            if (r0 < r6) goto L6b
            java.util.List r11 = splitBytes(r11, r6)
            com.google.firebase.database.logging.LogWrapper r0 = r9.logger
            boolean r0 = r0.logsDebug()
            r6 = 0
            if (r0 == 0) goto L48
            com.google.firebase.database.logging.LogWrapper r0 = r9.logger
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Saving huge leaf node with "
            r7.<init>(r8)
            int r8 = r11.size()
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = " parts."
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.Object[] r8 = new java.lang.Object[r6]
            r0.debug(r7, r8)
        L48:
            int r0 = r11.size()
            if (r6 >= r0) goto L7f
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r7 = r9.partKey(r10, r6)
            r0.put(r5, r7)
            java.lang.Object r7 = r11.get(r6)
            byte[] r7 = (byte[]) r7
            r0.put(r4, r7)
            android.database.sqlite.SQLiteDatabase r7 = r9.database
            r7.insertWithOnConflict(r3, r2, r0, r1)
            int r6 = r6 + 1
            goto L48
        L6b:
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r10 = pathToKey(r10)
            r0.put(r5, r10)
            r0.put(r4, r11)
            android.database.sqlite.SQLiteDatabase r10 = r9.database
            r10.insertWithOnConflict(r3, r2, r0, r1)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.saveNode(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.snapshot.Node loadNested(com.google.firebase.database.core.Path r23) {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.loadNested(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int splitNodeRunLength(com.google.firebase.database.core.Path r5, java.util.List<java.lang.String> r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7 + 1
            java.lang.String r1 = pathToKey(r5)
            java.lang.Object r2 = r6.get(r7)
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r2.startsWith(r1)
            if (r2 == 0) goto L62
        L17:
            int r2 = r6.size()
            if (r0 >= r2) goto L32
            java.lang.Object r2 = r6.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r0 - r7
            java.lang.String r3 = r4.partKey(r5, r3)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L32
            int r0 = r0 + 1
            goto L17
        L32:
            int r5 = r6.size()
            if (r0 >= r5) goto L60
            java.lang.Object r5 = r6.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.String r1 = ".part-"
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.String r6 = r6.toString()
            boolean r5 = r5.startsWith(r6)
            if (r5 != 0) goto L58
            goto L60
        L58:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Run did not finish with all parts"
            r5.<init>(r6)
            throw r5
        L60:
            int r0 = r0 - r7
            return r0
        L62:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Extracting split nodes needs to start with path prefix"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.splitNodeRunLength(com.google.firebase.database.core.Path, java.util.List, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.database.Cursor loadNestedQuery(com.google.firebase.database.core.Path r12, java.lang.String[] r13) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = pathToKey(r12)
            java.lang.String r1 = pathPrefixStartToPrefixEnd(r0)
            int r2 = r12.size()
            int r2 = r2 + 3
            java.lang.String[] r7 = new java.lang.String[r2]
            java.lang.String r2 = buildAncestorWhereClause(r12, r7)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = " OR (path > ? AND path < ?)"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r6 = r2.toString()
            int r2 = r12.size()
            int r2 = r2 + 1
            r7[r2] = r0
            int r12 = r12.size()
            int r12 = r12 + 2
            r7[r12] = r1
            android.database.sqlite.SQLiteDatabase r3 = r11.database
            r8 = 0
            r9 = 0
            java.lang.String r4 = "serverCache"
            java.lang.String r10 = "path"
            r5 = r13
            android.database.Cursor r12 = r3.query(r4, r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.loadNestedQuery(com.google.firebase.database.core.Path, java.lang.String[]):android.database.Cursor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String pathToKey(com.google.firebase.database.core.Path r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            java.lang.String r1 = "/"
            if (r0 == 0) goto Le
            return r1
        Le:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.pathToKey(com.google.firebase.database.core.Path):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String pathPrefixStartToPrefixEnd(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "/"
            boolean r0 = r3.endsWith(r0)
            java.lang.String r1 = "Path keys must end with a '/'"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r3.length()
            int r1 = r1 + (-1)
            r2 = 0
            java.lang.String r3 = r3.substring(r2, r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 48
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.pathPrefixStartToPrefixEnd(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String buildAncestorWhereClause(com.google.firebase.database.core.Path r4, java.lang.String[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            int r1 = r4.size()
            r2 = 1
            int r1 = r1 + r2
            r3 = 0
            if (r0 < r1) goto L10
            goto L11
        L10:
            r2 = r3
        L11:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
        L1b:
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L33
            java.lang.String r1 = "path = ? OR "
            r0.append(r1)
            java.lang.String r1 = pathToKey(r4)
            r5[r3] = r1
            com.google.firebase.database.core.Path r4 = r4.getParent()
            int r3 = r3 + 1
            goto L1b
        L33:
            java.lang.String r4 = "path = ?)"
            r0.append(r4)
            com.google.firebase.database.core.Path r4 = com.google.firebase.database.core.Path.getEmptyPath()
            java.lang.String r4 = pathToKey(r4)
            r5[r3] = r4
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.buildAncestorWhereClause(com.google.firebase.database.core.Path, java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int removeNested(java.lang.String r5, com.google.firebase.database.core.Path r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r6 = pathToKey(r6)
            java.lang.String r0 = pathPrefixStartToPrefixEnd(r6)
            android.database.sqlite.SQLiteDatabase r1 = r4.database
            r2 = 2
            java.lang.String[] r2 = new java.lang.String[r2]
            r3 = 0
            r2[r3] = r6
            r6 = 1
            r2[r6] = r0
            java.lang.String r6 = "path >= ? AND path < ?"
            int r5 = r1.delete(r5, r6, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.removeNested(java.lang.String, com.google.firebase.database.core.Path):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<byte[]> splitBytes(byte[] r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.length
            int r0 = r0 + (-1)
            int r0 = r0 / r8
            int r0 = r0 + 1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
            r3 = r2
        L12:
            if (r3 >= r0) goto L27
            int r4 = r7.length
            int r5 = r3 * r8
            int r4 = r4 - r5
            int r4 = java.lang.Math.min(r8, r4)
            byte[] r6 = new byte[r4]
            java.lang.System.arraycopy(r7, r5, r6, r2, r4)
            r1.add(r6)
            int r3 = r3 + 1
            goto L12
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.splitBytes(byte[], int):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private byte[] joinBytes(java.util.List<byte[]> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r0 = r6.iterator()
            r1 = 0
            r2 = r1
        Lb:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L1a
            java.lang.Object r3 = r0.next()
            byte[] r3 = (byte[]) r3
            int r3 = r3.length
            int r2 = r2 + r3
            goto Lb
        L1a:
            byte[] r0 = new byte[r2]
            java.util.Iterator r6 = r6.iterator()
            r2 = r1
        L21:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L34
            java.lang.Object r3 = r6.next()
            byte[] r3 = (byte[]) r3
            int r4 = r3.length
            java.lang.System.arraycopy(r3, r1, r0, r2, r4)
            int r3 = r3.length
            int r2 = r2 + r3
            goto L21
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.joinBytes(java.util.List):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private byte[] serializeObject(java.lang.Object r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r3 = com.google.firebase.database.util.JsonMapper.serializeJsonValue(r3)     // Catch: java.io.IOException -> L10
            java.nio.charset.Charset r0 = com.google.firebase.database.android.SqlPersistenceStorageEngine.UTF8_CHARSET     // Catch: java.io.IOException -> L10
            byte[] r3 = r3.getBytes(r0)     // Catch: java.io.IOException -> L10
            return r3
        L10:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Could not serialize leaf node"
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.serializeObject(java.lang.Object):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.snapshot.Node deserializeNode(byte[] r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = new java.lang.String     // Catch: java.io.IOException -> L15
            java.nio.charset.Charset r1 = com.google.firebase.database.android.SqlPersistenceStorageEngine.UTF8_CHARSET     // Catch: java.io.IOException -> L15
            r0.<init>(r4, r1)     // Catch: java.io.IOException -> L15
            java.lang.Object r0 = com.google.firebase.database.util.JsonMapper.parseJsonValue(r0)     // Catch: java.io.IOException -> L15
            com.google.firebase.database.snapshot.Node r4 = com.google.firebase.database.snapshot.NodeUtilities.NodeFromJSON(r0)     // Catch: java.io.IOException -> L15
            return r4
        L15:
            r0 = move-exception
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = com.google.firebase.database.android.SqlPersistenceStorageEngine.UTF8_CHARSET
            r1.<init>(r4, r2)
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r2 = "Could not deserialize node: "
            java.lang.String r1 = r2.concat(r1)
            r4.<init>(r1, r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.deserializeNode(byte[]):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String commaSeparatedList(java.util.Collection<java.lang.Long> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
            r1 = 1
        Lf:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r5.next()
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            if (r1 != 0) goto L26
            java.lang.String r1 = ","
            r0.append(r1)
        L26:
            r0.append(r2)
            r1 = 0
            goto Lf
        L2b:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.android.SqlPersistenceStorageEngine.commaSeparatedList(java.util.Collection):java.lang.String");
    }
}
