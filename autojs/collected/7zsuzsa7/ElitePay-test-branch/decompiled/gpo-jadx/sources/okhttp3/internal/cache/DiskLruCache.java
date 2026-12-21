package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import okhttp3.internal.io.FileSystem;
import okio.BufferedSink;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
public final class DiskLruCache implements Closeable, Flushable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final long ANY_SEQUENCE_NUMBER = -1;
    private static final String CLEAN = "CLEAN";
    private static final String DIRTY = "DIRTY";
    static final String JOURNAL_FILE = "journal";
    static final String JOURNAL_FILE_BACKUP = "journal.bkp";
    static final String JOURNAL_FILE_TEMP = "journal.tmp";
    static final Pattern LEGAL_KEY_PATTERN;
    static final String MAGIC = "libcore.io.DiskLruCache";
    private static final String READ = "READ";
    private static final String REMOVE = "REMOVE";
    static final String VERSION_1 = "1";
    private final int appVersion;
    private final Runnable cleanupRunnable;
    boolean closed;
    final File directory;
    private final Executor executor;
    final FileSystem fileSystem;
    boolean hasJournalErrors;
    boolean initialized;
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    BufferedSink journalWriter;
    final LinkedHashMap<String, Entry> lruEntries;
    private long maxSize;
    boolean mostRecentRebuildFailed;
    boolean mostRecentTrimFailed;
    private long nextSequenceNumber;
    int redundantOpCount;
    private long size;
    final int valueCount;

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
            java.lang.String r0 = "[a-z0-9_-]{1,120}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            okhttp3.internal.cache.DiskLruCache.LEGAL_KEY_PATTERN = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    DiskLruCache(okhttp3.internal.io.FileSystem r7, java.io.File r8, int r9, int r10, long r11, java.util.concurrent.Executor r13) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.<init>()
            r0 = 0
            r6.size = r0
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r3 = 1061158912(0x3f400000, float:0.75)
            r4 = 1
            r5 = 0
            r2.<init>(r5, r3, r4)
            r6.lruEntries = r2
            r6.nextSequenceNumber = r0
            okhttp3.internal.cache.DiskLruCache$1 r0 = new okhttp3.internal.cache.DiskLruCache$1
            r0.<init>(r6)
            r6.cleanupRunnable = r0
            r6.fileSystem = r7
            r6.directory = r8
            r6.appVersion = r9
            java.io.File r7 = new java.io.File
            java.lang.String r9 = "journal"
            r7.<init>(r8, r9)
            r6.journalFile = r7
            java.io.File r7 = new java.io.File
            java.lang.String r9 = "journal.tmp"
            r7.<init>(r8, r9)
            r6.journalFileTmp = r7
            java.io.File r7 = new java.io.File
            java.lang.String r9 = "journal.bkp"
            r7.<init>(r8, r9)
            r6.journalFileBackup = r7
            r6.valueCount = r10
            r6.maxSize = r11
            r6.executor = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.<init>(okhttp3.internal.io.FileSystem, java.io.File, int, int, long, java.util.concurrent.Executor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void initialize() throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DiskLruCache "
            monitor-enter(r5)
            boolean r1 = r5.initialized     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto Le
            monitor-exit(r5)
            return
        Le:
            okhttp3.internal.io.FileSystem r1 = r5.fileSystem     // Catch: java.lang.Throwable -> L88
            java.io.File r2 = r5.journalFileBackup     // Catch: java.lang.Throwable -> L88
            boolean r1 = r1.exists(r2)     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L33
            okhttp3.internal.io.FileSystem r1 = r5.fileSystem     // Catch: java.lang.Throwable -> L88
            java.io.File r2 = r5.journalFile     // Catch: java.lang.Throwable -> L88
            boolean r1 = r1.exists(r2)     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L2a
            okhttp3.internal.io.FileSystem r1 = r5.fileSystem     // Catch: java.lang.Throwable -> L88
            java.io.File r2 = r5.journalFileBackup     // Catch: java.lang.Throwable -> L88
            r1.delete(r2)     // Catch: java.lang.Throwable -> L88
            goto L33
        L2a:
            okhttp3.internal.io.FileSystem r1 = r5.fileSystem     // Catch: java.lang.Throwable -> L88
            java.io.File r2 = r5.journalFileBackup     // Catch: java.lang.Throwable -> L88
            java.io.File r3 = r5.journalFile     // Catch: java.lang.Throwable -> L88
            r1.rename(r2, r3)     // Catch: java.lang.Throwable -> L88
        L33:
            okhttp3.internal.io.FileSystem r1 = r5.fileSystem     // Catch: java.lang.Throwable -> L88
            java.io.File r2 = r5.journalFile     // Catch: java.lang.Throwable -> L88
            boolean r1 = r1.exists(r2)     // Catch: java.lang.Throwable -> L88
            r2 = 1
            if (r1 == 0) goto L7f
            r5.readJournal()     // Catch: java.io.IOException -> L48 java.lang.Throwable -> L88
            r5.processJournal()     // Catch: java.io.IOException -> L48 java.lang.Throwable -> L88
            r5.initialized = r2     // Catch: java.io.IOException -> L48 java.lang.Throwable -> L88
            monitor-exit(r5)
            return
        L48:
            r1 = move-exception
            okhttp3.internal.platform.Platform r3 = okhttp3.internal.platform.Platform.get()     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L88
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L88
            java.io.File r0 = r5.directory     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r0 = r4.append(r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r4 = " is corrupt: "
            java.lang.StringBuilder r0 = r0.append(r4)     // Catch: java.lang.Throwable -> L88
            java.lang.String r4 = r1.getMessage()     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r0 = r0.append(r4)     // Catch: java.lang.Throwable -> L88
            java.lang.String r4 = ", removing"
            java.lang.StringBuilder r0 = r0.append(r4)     // Catch: java.lang.Throwable -> L88
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L88
            r4 = 5
            r3.log(r4, r0, r1)     // Catch: java.lang.Throwable -> L88
            r0 = 0
            r5.delete()     // Catch: java.lang.Throwable -> L7b
            r5.closed = r0     // Catch: java.lang.Throwable -> L88
            goto L7f
        L7b:
            r1 = move-exception
            r5.closed = r0     // Catch: java.lang.Throwable -> L88
            throw r1     // Catch: java.lang.Throwable -> L88
        L7f:
            r5.rebuildJournal()     // Catch: java.lang.Throwable -> L88
            r5.initialized = r2     // Catch: java.lang.Throwable -> L88
            monitor-exit(r5)
            return
        L86:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L88
            throw r0
        L88:
            r0 = move-exception
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.initialize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.internal.cache.DiskLruCache create(okhttp3.internal.io.FileSystem r10, java.io.File r11, int r12, int r13, long r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3a
            if (r13 <= 0) goto L32
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r7 = new java.util.concurrent.LinkedBlockingQueue
            r7.<init>()
            java.lang.String r1 = "OkHttp DiskLruCache"
            r2 = 1
            java.util.concurrent.ThreadFactory r8 = okhttp3.internal.Util.threadFactory(r1, r2)
            r2 = 0
            r3 = 1
            r4 = 60
            r1 = r0
            r1.<init>(r2, r3, r4, r6, r7, r8)
            okhttp3.internal.cache.DiskLruCache r9 = new okhttp3.internal.cache.DiskLruCache
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r8 = r0
            r1.<init>(r2, r3, r4, r5, r6, r8)
            return r9
        L32:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "valueCount <= 0"
            r10.<init>(r11)
            throw r10
        L3a:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "maxSize <= 0"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.create(okhttp3.internal.io.FileSystem, java.io.File, int, int, long):okhttp3.internal.cache.DiskLruCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readJournal() throws java.io.IOException {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            okhttp3.internal.io.FileSystem r2 = r9.fileSystem
            java.io.File r3 = r9.journalFile
            okio.Source r2 = r2.source(r3)
            okio.BufferedSource r2 = okio.Okio.buffer(r2)
            java.lang.String r3 = r2.readUtf8LineStrict()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r4 = r2.readUtf8LineStrict()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r5 = r2.readUtf8LineStrict()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r6 = r2.readUtf8LineStrict()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r7 = r2.readUtf8LineStrict()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r8 = "libcore.io.DiskLruCache"
            boolean r8 = r8.equals(r3)     // Catch: java.lang.Throwable -> Lb2
            if (r8 == 0) goto L81
            java.lang.String r8 = "1"
            boolean r8 = r8.equals(r4)     // Catch: java.lang.Throwable -> Lb2
            if (r8 == 0) goto L81
            int r8 = r9.appVersion     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r8 = java.lang.Integer.toString(r8)     // Catch: java.lang.Throwable -> Lb2
            boolean r5 = r8.equals(r5)     // Catch: java.lang.Throwable -> Lb2
            if (r5 == 0) goto L81
            int r5 = r9.valueCount     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r5 = java.lang.Integer.toString(r5)     // Catch: java.lang.Throwable -> Lb2
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> Lb2
            if (r5 == 0) goto L81
            java.lang.String r5 = ""
            boolean r5 = r5.equals(r7)     // Catch: java.lang.Throwable -> Lb2
            if (r5 == 0) goto L81
            r0 = 0
        L5a:
            java.lang.String r1 = r2.readUtf8LineStrict()     // Catch: java.io.EOFException -> L64 java.lang.Throwable -> Lb2
            r9.readJournalLine(r1)     // Catch: java.io.EOFException -> L64 java.lang.Throwable -> Lb2
            int r0 = r0 + 1
            goto L5a
        L64:
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r1 = r9.lruEntries     // Catch: java.lang.Throwable -> Lb2
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lb2
            int r0 = r0 - r1
            r9.redundantOpCount = r0     // Catch: java.lang.Throwable -> Lb2
            boolean r0 = r2.exhausted()     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto L77
            r9.rebuildJournal()     // Catch: java.lang.Throwable -> Lb2
            goto L7d
        L77:
            okio.BufferedSink r0 = r9.newJournalWriter()     // Catch: java.lang.Throwable -> Lb2
            r9.journalWriter = r0     // Catch: java.lang.Throwable -> Lb2
        L7d:
            okhttp3.internal.Util.closeQuietly(r2)
            return
        L81:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb2
            r8.<init>(r1)     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r1 = r8.append(r3)     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r1 = r1.append(r0)     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r1 = r1.append(r4)     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r1 = r1.append(r0)     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r1 = r1.append(r6)     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r0 = r0.append(r7)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r1 = "]"
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb2
            r5.<init>(r0)     // Catch: java.lang.Throwable -> Lb2
            throw r5     // Catch: java.lang.Throwable -> Lb2
        Lb2:
            r0 = move-exception
            okhttp3.internal.Util.closeQuietly(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.readJournal():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okio.BufferedSink newJournalWriter() throws java.io.FileNotFoundException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.io.FileSystem r0 = r2.fileSystem
            java.io.File r1 = r2.journalFile
            okio.Sink r0 = r0.appendingSink(r1)
            okhttp3.internal.cache.DiskLruCache$2 r1 = new okhttp3.internal.cache.DiskLruCache$2
            r1.<init>(r2, r0)
            okio.BufferedSink r0 = okio.Okio.buffer(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.newJournalWriter():okio.BufferedSink");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readJournalLine(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            int r1 = r8.indexOf(r0)
            java.lang.String r2 = "unexpected journal line: "
            r3 = -1
            if (r1 == r3) goto La9
            int r4 = r1 + 1
            int r0 = r8.indexOf(r0, r4)
            if (r0 != r3) goto L30
            java.lang.String r4 = r8.substring(r4)
            java.lang.String r5 = "REMOVE"
            int r6 = r5.length()
            if (r1 != r6) goto L34
            boolean r5 = r8.startsWith(r5)
            if (r5 == 0) goto L34
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r8 = r7.lruEntries
            r8.remove(r4)
            return
        L30:
            java.lang.String r4 = r8.substring(r4, r0)
        L34:
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r5 = r7.lruEntries
            java.lang.Object r5 = r5.get(r4)
            okhttp3.internal.cache.DiskLruCache$Entry r5 = (okhttp3.internal.cache.DiskLruCache.Entry) r5
            if (r5 != 0) goto L48
            okhttp3.internal.cache.DiskLruCache$Entry r5 = new okhttp3.internal.cache.DiskLruCache$Entry
            r5.<init>(r7, r4)
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r6 = r7.lruEntries
            r6.put(r4, r5)
        L48:
            if (r0 == r3) goto L6d
            java.lang.String r4 = "CLEAN"
            int r6 = r4.length()
            if (r1 != r6) goto L6d
            boolean r4 = r8.startsWith(r4)
            if (r4 == 0) goto L6d
            r1 = 1
            int r0 = r0 + r1
            java.lang.String r8 = r8.substring(r0)
            java.lang.String r0 = " "
            java.lang.String[] r8 = r8.split(r0)
            r5.readable = r1
            r0 = 0
            r5.currentEditor = r0
            r5.setLengths(r8)
            goto L95
        L6d:
            if (r0 != r3) goto L85
            java.lang.String r4 = "DIRTY"
            int r6 = r4.length()
            if (r1 != r6) goto L85
            boolean r4 = r8.startsWith(r4)
            if (r4 == 0) goto L85
            okhttp3.internal.cache.DiskLruCache$Editor r8 = new okhttp3.internal.cache.DiskLruCache$Editor
            r8.<init>(r7, r5)
            r5.currentEditor = r8
            goto L95
        L85:
            if (r0 != r3) goto L96
            java.lang.String r0 = "READ"
            int r3 = r0.length()
            if (r1 != r3) goto L96
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto L96
        L95:
            return
        L96:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            java.lang.StringBuilder r8 = r1.append(r8)
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        La9:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            java.lang.StringBuilder r8 = r1.append(r8)
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.readJournalLine(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void processJournal() throws java.io.IOException {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.io.FileSystem r0 = r8.fileSystem
            java.io.File r1 = r8.journalFileTmp
            r0.delete(r1)
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r8.lruEntries
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L57
            java.lang.Object r1 = r0.next()
            okhttp3.internal.cache.DiskLruCache$Entry r1 = (okhttp3.internal.cache.DiskLruCache.Entry) r1
            okhttp3.internal.cache.DiskLruCache$Editor r2 = r1.currentEditor
            r3 = 0
            if (r2 != 0) goto L37
        L27:
            int r2 = r8.valueCount
            if (r3 >= r2) goto L16
            long r4 = r8.size
            long[] r2 = r1.lengths
            r6 = r2[r3]
            long r4 = r4 + r6
            r8.size = r4
            int r3 = r3 + 1
            goto L27
        L37:
            r2 = 0
            r1.currentEditor = r2
        L3a:
            int r2 = r8.valueCount
            if (r3 >= r2) goto L53
            okhttp3.internal.io.FileSystem r2 = r8.fileSystem
            java.io.File[] r4 = r1.cleanFiles
            r4 = r4[r3]
            r2.delete(r4)
            okhttp3.internal.io.FileSystem r2 = r8.fileSystem
            java.io.File[] r4 = r1.dirtyFiles
            r4 = r4[r3]
            r2.delete(r4)
            int r3 = r3 + 1
            goto L3a
        L53:
            r0.remove()
            goto L16
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.processJournal():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void rebuildJournal() throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r6)
            okio.BufferedSink r0 = r6.journalWriter     // Catch: java.lang.Throwable -> Lbf
            if (r0 == 0) goto Ld
            r0.close()     // Catch: java.lang.Throwable -> Lbf
        Ld:
            okhttp3.internal.io.FileSystem r0 = r6.fileSystem     // Catch: java.lang.Throwable -> Lbf
            java.io.File r1 = r6.journalFileTmp     // Catch: java.lang.Throwable -> Lbf
            okio.Sink r0 = r0.sink(r1)     // Catch: java.lang.Throwable -> Lbf
            okio.BufferedSink r0 = okio.Okio.buffer(r0)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r1 = "libcore.io.DiskLruCache"
            okio.BufferedSink r1 = r0.writeUtf8(r1)     // Catch: java.lang.Throwable -> Lba
            r2 = 10
            r1.writeByte(r2)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r1 = "1"
            okio.BufferedSink r1 = r0.writeUtf8(r1)     // Catch: java.lang.Throwable -> Lba
            r1.writeByte(r2)     // Catch: java.lang.Throwable -> Lba
            int r1 = r6.appVersion     // Catch: java.lang.Throwable -> Lba
            long r3 = (long) r1     // Catch: java.lang.Throwable -> Lba
            okio.BufferedSink r1 = r0.writeDecimalLong(r3)     // Catch: java.lang.Throwable -> Lba
            r1.writeByte(r2)     // Catch: java.lang.Throwable -> Lba
            int r1 = r6.valueCount     // Catch: java.lang.Throwable -> Lba
            long r3 = (long) r1     // Catch: java.lang.Throwable -> Lba
            okio.BufferedSink r1 = r0.writeDecimalLong(r3)     // Catch: java.lang.Throwable -> Lba
            r1.writeByte(r2)     // Catch: java.lang.Throwable -> Lba
            r0.writeByte(r2)     // Catch: java.lang.Throwable -> Lba
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r1 = r6.lruEntries     // Catch: java.lang.Throwable -> Lba
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> Lba
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lba
        L4e:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> Lba
            if (r3 == 0) goto L87
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> Lba
            okhttp3.internal.cache.DiskLruCache$Entry r3 = (okhttp3.internal.cache.DiskLruCache.Entry) r3     // Catch: java.lang.Throwable -> Lba
            okhttp3.internal.cache.DiskLruCache$Editor r4 = r3.currentEditor     // Catch: java.lang.Throwable -> Lba
            r5 = 32
            if (r4 == 0) goto L72
            java.lang.String r4 = "DIRTY"
            okio.BufferedSink r4 = r0.writeUtf8(r4)     // Catch: java.lang.Throwable -> Lba
            r4.writeByte(r5)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r3 = r3.key     // Catch: java.lang.Throwable -> Lba
            r0.writeUtf8(r3)     // Catch: java.lang.Throwable -> Lba
            r0.writeByte(r2)     // Catch: java.lang.Throwable -> Lba
            goto L4e
        L72:
            java.lang.String r4 = "CLEAN"
            okio.BufferedSink r4 = r0.writeUtf8(r4)     // Catch: java.lang.Throwable -> Lba
            r4.writeByte(r5)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r4 = r3.key     // Catch: java.lang.Throwable -> Lba
            r0.writeUtf8(r4)     // Catch: java.lang.Throwable -> Lba
            r3.writeLengths(r0)     // Catch: java.lang.Throwable -> Lba
            r0.writeByte(r2)     // Catch: java.lang.Throwable -> Lba
            goto L4e
        L87:
            r0.close()     // Catch: java.lang.Throwable -> Lbf
            okhttp3.internal.io.FileSystem r0 = r6.fileSystem     // Catch: java.lang.Throwable -> Lbf
            java.io.File r1 = r6.journalFile     // Catch: java.lang.Throwable -> Lbf
            boolean r0 = r0.exists(r1)     // Catch: java.lang.Throwable -> Lbf
            if (r0 == 0) goto L9d
            okhttp3.internal.io.FileSystem r0 = r6.fileSystem     // Catch: java.lang.Throwable -> Lbf
            java.io.File r1 = r6.journalFile     // Catch: java.lang.Throwable -> Lbf
            java.io.File r2 = r6.journalFileBackup     // Catch: java.lang.Throwable -> Lbf
            r0.rename(r1, r2)     // Catch: java.lang.Throwable -> Lbf
        L9d:
            okhttp3.internal.io.FileSystem r0 = r6.fileSystem     // Catch: java.lang.Throwable -> Lbf
            java.io.File r1 = r6.journalFileTmp     // Catch: java.lang.Throwable -> Lbf
            java.io.File r2 = r6.journalFile     // Catch: java.lang.Throwable -> Lbf
            r0.rename(r1, r2)     // Catch: java.lang.Throwable -> Lbf
            okhttp3.internal.io.FileSystem r0 = r6.fileSystem     // Catch: java.lang.Throwable -> Lbf
            java.io.File r1 = r6.journalFileBackup     // Catch: java.lang.Throwable -> Lbf
            r0.delete(r1)     // Catch: java.lang.Throwable -> Lbf
            okio.BufferedSink r0 = r6.newJournalWriter()     // Catch: java.lang.Throwable -> Lbf
            r6.journalWriter = r0     // Catch: java.lang.Throwable -> Lbf
            r0 = 0
            r6.hasJournalErrors = r0     // Catch: java.lang.Throwable -> Lbf
            r6.mostRecentRebuildFailed = r0     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r6)
            return
        Lba:
            r1 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> Lbf
            throw r1     // Catch: java.lang.Throwable -> Lbf
        Lbf:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lbf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.rebuildJournal():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized okhttp3.internal.cache.DiskLruCache.Snapshot get(java.lang.String r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            r3.initialize()     // Catch: java.lang.Throwable -> L55
            r3.checkNotClosed()     // Catch: java.lang.Throwable -> L55
            r3.validateKey(r4)     // Catch: java.lang.Throwable -> L55
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r3.lruEntries     // Catch: java.lang.Throwable -> L55
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L55
            okhttp3.internal.cache.DiskLruCache$Entry r0 = (okhttp3.internal.cache.DiskLruCache.Entry) r0     // Catch: java.lang.Throwable -> L55
            r1 = 0
            if (r0 == 0) goto L53
            boolean r2 = r0.readable     // Catch: java.lang.Throwable -> L55
            if (r2 != 0) goto L1f
            goto L53
        L1f:
            okhttp3.internal.cache.DiskLruCache$Snapshot r0 = r0.snapshot()     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L27
            monitor-exit(r3)
            return r1
        L27:
            int r1 = r3.redundantOpCount     // Catch: java.lang.Throwable -> L55
            int r1 = r1 + 1
            r3.redundantOpCount = r1     // Catch: java.lang.Throwable -> L55
            okio.BufferedSink r1 = r3.journalWriter     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = "READ"
            okio.BufferedSink r1 = r1.writeUtf8(r2)     // Catch: java.lang.Throwable -> L55
            r2 = 32
            okio.BufferedSink r1 = r1.writeByte(r2)     // Catch: java.lang.Throwable -> L55
            okio.BufferedSink r4 = r1.writeUtf8(r4)     // Catch: java.lang.Throwable -> L55
            r1 = 10
            r4.writeByte(r1)     // Catch: java.lang.Throwable -> L55
            boolean r4 = r3.journalRebuildRequired()     // Catch: java.lang.Throwable -> L55
            if (r4 == 0) goto L51
            java.util.concurrent.Executor r4 = r3.executor     // Catch: java.lang.Throwable -> L55
            java.lang.Runnable r1 = r3.cleanupRunnable     // Catch: java.lang.Throwable -> L55
            r4.execute(r1)     // Catch: java.lang.Throwable -> L55
        L51:
            monitor-exit(r3)
            return r0
        L53:
            monitor-exit(r3)
            return r1
        L55:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L55
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.get(java.lang.String):okhttp3.internal.cache.DiskLruCache$Snapshot");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.internal.cache.DiskLruCache.Editor edit(java.lang.String r3) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            okhttp3.internal.cache.DiskLruCache$Editor r3 = r2.edit(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.edit(java.lang.String):okhttp3.internal.cache.DiskLruCache$Editor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized okhttp3.internal.cache.DiskLruCache.Editor edit(java.lang.String r6, long r7) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            r5.initialize()     // Catch: java.lang.Throwable -> L79
            r5.checkNotClosed()     // Catch: java.lang.Throwable -> L79
            r5.validateKey(r6)     // Catch: java.lang.Throwable -> L79
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r5.lruEntries     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L79
            okhttp3.internal.cache.DiskLruCache$Entry r0 = (okhttp3.internal.cache.DiskLruCache.Entry) r0     // Catch: java.lang.Throwable -> L79
            r1 = -1
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L28
            if (r0 == 0) goto L26
            long r3 = r0.sequenceNumber     // Catch: java.lang.Throwable -> L79
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L28
        L26:
            monitor-exit(r5)
            return r2
        L28:
            if (r0 == 0) goto L30
            okhttp3.internal.cache.DiskLruCache$Editor r7 = r0.currentEditor     // Catch: java.lang.Throwable -> L79
            if (r7 == 0) goto L30
            monitor-exit(r5)
            return r2
        L30:
            boolean r7 = r5.mostRecentTrimFailed     // Catch: java.lang.Throwable -> L79
            if (r7 != 0) goto L70
            boolean r7 = r5.mostRecentRebuildFailed     // Catch: java.lang.Throwable -> L79
            if (r7 == 0) goto L39
            goto L70
        L39:
            okio.BufferedSink r7 = r5.journalWriter     // Catch: java.lang.Throwable -> L79
            java.lang.String r8 = "DIRTY"
            okio.BufferedSink r7 = r7.writeUtf8(r8)     // Catch: java.lang.Throwable -> L79
            r8 = 32
            okio.BufferedSink r7 = r7.writeByte(r8)     // Catch: java.lang.Throwable -> L79
            okio.BufferedSink r7 = r7.writeUtf8(r6)     // Catch: java.lang.Throwable -> L79
            r8 = 10
            r7.writeByte(r8)     // Catch: java.lang.Throwable -> L79
            okio.BufferedSink r7 = r5.journalWriter     // Catch: java.lang.Throwable -> L79
            r7.flush()     // Catch: java.lang.Throwable -> L79
            boolean r7 = r5.hasJournalErrors     // Catch: java.lang.Throwable -> L79
            if (r7 == 0) goto L5b
            monitor-exit(r5)
            return r2
        L5b:
            if (r0 != 0) goto L67
            okhttp3.internal.cache.DiskLruCache$Entry r0 = new okhttp3.internal.cache.DiskLruCache$Entry     // Catch: java.lang.Throwable -> L79
            r0.<init>(r5, r6)     // Catch: java.lang.Throwable -> L79
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r7 = r5.lruEntries     // Catch: java.lang.Throwable -> L79
            r7.put(r6, r0)     // Catch: java.lang.Throwable -> L79
        L67:
            okhttp3.internal.cache.DiskLruCache$Editor r6 = new okhttp3.internal.cache.DiskLruCache$Editor     // Catch: java.lang.Throwable -> L79
            r6.<init>(r5, r0)     // Catch: java.lang.Throwable -> L79
            r0.currentEditor = r6     // Catch: java.lang.Throwable -> L79
            monitor-exit(r5)
            return r6
        L70:
            java.util.concurrent.Executor r6 = r5.executor     // Catch: java.lang.Throwable -> L79
            java.lang.Runnable r7 = r5.cleanupRunnable     // Catch: java.lang.Throwable -> L79
            r6.execute(r7)     // Catch: java.lang.Throwable -> L79
            monitor-exit(r5)
            return r2
        L79:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L79
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.edit(java.lang.String, long):okhttp3.internal.cache.DiskLruCache$Editor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.io.File getDirectory() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r0 = r1.directory
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.getDirectory():java.io.File");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized long getMaxSize() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            long r0 = r2.maxSize     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.getMaxSize():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void setMaxSize(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r1.maxSize = r2     // Catch: java.lang.Throwable -> L15
            boolean r2 = r1.initialized     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L13
            java.util.concurrent.Executor r2 = r1.executor     // Catch: java.lang.Throwable -> L15
            java.lang.Runnable r3 = r1.cleanupRunnable     // Catch: java.lang.Throwable -> L15
            r2.execute(r3)     // Catch: java.lang.Throwable -> L15
        L13:
            monitor-exit(r1)
            return
        L15:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.setMaxSize(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized long size() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            r2.initialize()     // Catch: java.lang.Throwable -> Ld
            long r0 = r2.size     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r2)
            return r0
        Ld:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.size():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized void completeEdit(okhttp3.internal.cache.DiskLruCache.Editor r10, boolean r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.completeEdit(okhttp3.internal.cache.DiskLruCache$Editor, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean journalRebuildRequired() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.redundantOpCount
            r1 = 2000(0x7d0, float:2.803E-42)
            if (r0 < r1) goto L15
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r1 = r2.lruEntries
            int r1 = r1.size()
            if (r0 < r1) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.journalRebuildRequired():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized boolean remove(java.lang.String r6) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            r5.initialize()     // Catch: java.lang.Throwable -> L2e
            r5.checkNotClosed()     // Catch: java.lang.Throwable -> L2e
            r5.validateKey(r6)     // Catch: java.lang.Throwable -> L2e
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r5.lruEntries     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r0.get(r6)     // Catch: java.lang.Throwable -> L2e
            okhttp3.internal.cache.DiskLruCache$Entry r6 = (okhttp3.internal.cache.DiskLruCache.Entry) r6     // Catch: java.lang.Throwable -> L2e
            r0 = 0
            if (r6 != 0) goto L1c
            monitor-exit(r5)
            return r0
        L1c:
            boolean r6 = r5.removeEntry(r6)     // Catch: java.lang.Throwable -> L2e
            if (r6 == 0) goto L2c
            long r1 = r5.size     // Catch: java.lang.Throwable -> L2e
            long r3 = r5.maxSize     // Catch: java.lang.Throwable -> L2e
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L2c
            r5.mostRecentTrimFailed = r0     // Catch: java.lang.Throwable -> L2e
        L2c:
            monitor-exit(r5)
            return r6
        L2e:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2e
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.remove(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean removeEntry(okhttp3.internal.cache.DiskLruCache.Entry r7) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.cache.DiskLruCache$Editor r0 = r7.currentEditor
            if (r0 == 0) goto Le
            okhttp3.internal.cache.DiskLruCache$Editor r0 = r7.currentEditor
            r0.detach()
        Le:
            r0 = 0
        Lf:
            int r1 = r6.valueCount
            if (r0 >= r1) goto L2e
            okhttp3.internal.io.FileSystem r1 = r6.fileSystem
            java.io.File[] r2 = r7.cleanFiles
            r2 = r2[r0]
            r1.delete(r2)
            long r1 = r6.size
            long[] r3 = r7.lengths
            r4 = r3[r0]
            long r1 = r1 - r4
            r6.size = r1
            long[] r1 = r7.lengths
            r2 = 0
            r1[r0] = r2
            int r0 = r0 + 1
            goto Lf
        L2e:
            int r0 = r6.redundantOpCount
            r1 = 1
            int r0 = r0 + r1
            r6.redundantOpCount = r0
            okio.BufferedSink r0 = r6.journalWriter
            java.lang.String r2 = "REMOVE"
            okio.BufferedSink r0 = r0.writeUtf8(r2)
            r2 = 32
            okio.BufferedSink r0 = r0.writeByte(r2)
            java.lang.String r2 = r7.key
            okio.BufferedSink r0 = r0.writeUtf8(r2)
            r2 = 10
            r0.writeByte(r2)
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r6.lruEntries
            java.lang.String r7 = r7.key
            r0.remove(r7)
            boolean r7 = r6.journalRebuildRequired()
            if (r7 == 0) goto L61
            java.util.concurrent.Executor r7 = r6.executor
            java.lang.Runnable r0 = r6.cleanupRunnable
            r7.execute(r0)
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.removeEntry(okhttp3.internal.cache.DiskLruCache$Entry):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized boolean isClosed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r0 = r1.closed     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.isClosed():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void checkNotClosed() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            boolean r0 = r2.isClosed()     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto Le
            monitor-exit(r2)
            return
        Le:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = "cache is closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L16
            throw r0     // Catch: java.lang.Throwable -> L16
        L16:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.checkNotClosed():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.Flushable
    public synchronized void flush() throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r0 = r1.initialized     // Catch: java.lang.Throwable -> L19
            if (r0 != 0) goto Lc
            monitor-exit(r1)
            return
        Lc:
            r1.checkNotClosed()     // Catch: java.lang.Throwable -> L19
            r1.trimToSize()     // Catch: java.lang.Throwable -> L19
            okio.BufferedSink r0 = r1.journalWriter     // Catch: java.lang.Throwable -> L19
            r0.flush()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r1)
            return
        L19:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.flush():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r6)
            boolean r0 = r6.initialized     // Catch: java.lang.Throwable -> L49
            r1 = 1
            if (r0 == 0) goto L45
            boolean r0 = r6.closed     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L10
            goto L45
        L10:
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r6.lruEntries     // Catch: java.lang.Throwable -> L49
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L49
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r2 = r6.lruEntries     // Catch: java.lang.Throwable -> L49
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L49
            okhttp3.internal.cache.DiskLruCache$Entry[] r2 = new okhttp3.internal.cache.DiskLruCache.Entry[r2]     // Catch: java.lang.Throwable -> L49
            java.lang.Object[] r0 = r0.toArray(r2)     // Catch: java.lang.Throwable -> L49
            okhttp3.internal.cache.DiskLruCache$Entry[] r0 = (okhttp3.internal.cache.DiskLruCache.Entry[]) r0     // Catch: java.lang.Throwable -> L49
            int r2 = r0.length     // Catch: java.lang.Throwable -> L49
            r3 = 0
        L26:
            if (r3 >= r2) goto L36
            r4 = r0[r3]     // Catch: java.lang.Throwable -> L49
            okhttp3.internal.cache.DiskLruCache$Editor r5 = r4.currentEditor     // Catch: java.lang.Throwable -> L49
            if (r5 == 0) goto L33
            okhttp3.internal.cache.DiskLruCache$Editor r4 = r4.currentEditor     // Catch: java.lang.Throwable -> L49
            r4.abort()     // Catch: java.lang.Throwable -> L49
        L33:
            int r3 = r3 + 1
            goto L26
        L36:
            r6.trimToSize()     // Catch: java.lang.Throwable -> L49
            okio.BufferedSink r0 = r6.journalWriter     // Catch: java.lang.Throwable -> L49
            r0.close()     // Catch: java.lang.Throwable -> L49
            r0 = 0
            r6.journalWriter = r0     // Catch: java.lang.Throwable -> L49
            r6.closed = r1     // Catch: java.lang.Throwable -> L49
            monitor-exit(r6)
            return
        L45:
            r6.closed = r1     // Catch: java.lang.Throwable -> L49
            monitor-exit(r6)
            return
        L49:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L49
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.close():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void trimToSize() throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r4.size
            long r2 = r4.maxSize
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L21
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r4.lruEntries
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            okhttp3.internal.cache.DiskLruCache$Entry r0 = (okhttp3.internal.cache.DiskLruCache.Entry) r0
            r4.removeEntry(r0)
            goto L5
        L21:
            r0 = 0
            r4.mostRecentTrimFailed = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.trimToSize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void delete() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.close()
            okhttp3.internal.io.FileSystem r0 = r2.fileSystem
            java.io.File r1 = r2.directory
            r0.deleteContents(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.delete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void evictAll() throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            r5.initialize()     // Catch: java.lang.Throwable -> L2e
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r5.lruEntries     // Catch: java.lang.Throwable -> L2e
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L2e
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r1 = r5.lruEntries     // Catch: java.lang.Throwable -> L2e
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L2e
            okhttp3.internal.cache.DiskLruCache$Entry[] r1 = new okhttp3.internal.cache.DiskLruCache.Entry[r1]     // Catch: java.lang.Throwable -> L2e
            java.lang.Object[] r0 = r0.toArray(r1)     // Catch: java.lang.Throwable -> L2e
            okhttp3.internal.cache.DiskLruCache$Entry[] r0 = (okhttp3.internal.cache.DiskLruCache.Entry[]) r0     // Catch: java.lang.Throwable -> L2e
            int r1 = r0.length     // Catch: java.lang.Throwable -> L2e
            r2 = 0
            r3 = r2
        L20:
            if (r3 >= r1) goto L2a
            r4 = r0[r3]     // Catch: java.lang.Throwable -> L2e
            r5.removeEntry(r4)     // Catch: java.lang.Throwable -> L2e
            int r3 = r3 + 1
            goto L20
        L2a:
            r5.mostRecentTrimFailed = r2     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r5)
            return
        L2e:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.evictAll():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void validateKey(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Pattern r0 = okhttp3.internal.cache.DiskLruCache.LEGAL_KEY_PATTERN
            java.util.regex.Matcher r0 = r0.matcher(r4)
            boolean r0 = r0.matches()
            if (r0 == 0) goto L12
            return
        L12:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "keys must match regex [a-z0-9_-]{1,120}: \""
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = "\""
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.validateKey(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized java.util.Iterator<okhttp3.internal.cache.DiskLruCache.Snapshot> snapshots() throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r1.initialize()     // Catch: java.lang.Throwable -> L10
            okhttp3.internal.cache.DiskLruCache$3 r0 = new okhttp3.internal.cache.DiskLruCache$3     // Catch: java.lang.Throwable -> L10
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.snapshots():java.util.Iterator");
    }

    public final class Snapshot implements Closeable {
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;
        private final Source[] sources;
        final /* synthetic */ DiskLruCache this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.lang.String access$000(okhttp3.internal.cache.DiskLruCache.Snapshot r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r1 = r1.key
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Snapshot.access$000(okhttp3.internal.cache.DiskLruCache$Snapshot):java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Snapshot(okhttp3.internal.cache.DiskLruCache r2, java.lang.String r3, long r4, okio.Source[] r6, long[] r7) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.key = r3
                r1.sequenceNumber = r4
                r1.sources = r6
                r1.lengths = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Snapshot.<init>(okhttp3.internal.cache.DiskLruCache, java.lang.String, long, okio.Source[], long[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String key() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.key
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Snapshot.key():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.internal.cache.DiskLruCache.Editor edit() throws java.io.IOException {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.DiskLruCache r0 = r4.this$0
                java.lang.String r1 = r4.key
                long r2 = r4.sequenceNumber
                okhttp3.internal.cache.DiskLruCache$Editor r0 = r0.edit(r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Snapshot.edit():okhttp3.internal.cache.DiskLruCache$Editor");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okio.Source getSource(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Source[] r0 = r1.sources
                r2 = r0[r2]
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Snapshot.getSource(int):okio.Source");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public long getLength(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long[] r0 = r3.lengths
                r1 = r0[r4]
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Snapshot.getLength(int):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okio.Source[] r0 = r4.sources
                int r1 = r0.length
                r2 = 0
            L9:
                if (r2 >= r1) goto L13
                r3 = r0[r2]
                okhttp3.internal.Util.closeQuietly(r3)
                int r2 = r2 + 1
                goto L9
            L13:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Snapshot.close():void");
        }
    }

    public final class Editor {
        private boolean done;
        final Entry entry;
        final /* synthetic */ DiskLruCache this$0;
        final boolean[] written;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Editor(okhttp3.internal.cache.DiskLruCache r2, okhttp3.internal.cache.DiskLruCache.Entry r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.entry = r3
                boolean r3 = r3.readable
                if (r3 == 0) goto L12
                r2 = 0
                goto L16
            L12:
                int r2 = r2.valueCount
                boolean[] r2 = new boolean[r2]
            L16:
                r1.written = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.<init>(okhttp3.internal.cache.DiskLruCache, okhttp3.internal.cache.DiskLruCache$Entry):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void detach() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.DiskLruCache$Entry r0 = r3.entry
                okhttp3.internal.cache.DiskLruCache$Editor r0 = r0.currentEditor
                if (r0 != r3) goto L27
                r0 = 0
            Lc:
                okhttp3.internal.cache.DiskLruCache r1 = r3.this$0
                int r1 = r1.valueCount
                if (r0 >= r1) goto L22
                okhttp3.internal.cache.DiskLruCache r1 = r3.this$0     // Catch: java.io.IOException -> L1f
                okhttp3.internal.io.FileSystem r1 = r1.fileSystem     // Catch: java.io.IOException -> L1f
                okhttp3.internal.cache.DiskLruCache$Entry r2 = r3.entry     // Catch: java.io.IOException -> L1f
                java.io.File[] r2 = r2.dirtyFiles     // Catch: java.io.IOException -> L1f
                r2 = r2[r0]     // Catch: java.io.IOException -> L1f
                r1.delete(r2)     // Catch: java.io.IOException -> L1f
            L1f:
                int r0 = r0 + 1
                goto Lc
            L22:
                okhttp3.internal.cache.DiskLruCache$Entry r0 = r3.entry
                r1 = 0
                r0.currentEditor = r1
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.detach():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okio.Source newSource(int r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.DiskLruCache r0 = r4.this$0
                monitor-enter(r0)
                boolean r1 = r4.done     // Catch: java.lang.Throwable -> L34
                if (r1 != 0) goto L2e
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r4.entry     // Catch: java.lang.Throwable -> L34
                boolean r1 = r1.readable     // Catch: java.lang.Throwable -> L34
                r2 = 0
                if (r1 == 0) goto L2c
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r4.entry     // Catch: java.lang.Throwable -> L34
                okhttp3.internal.cache.DiskLruCache$Editor r1 = r1.currentEditor     // Catch: java.lang.Throwable -> L34
                if (r1 == r4) goto L1a
                goto L2c
            L1a:
                okhttp3.internal.cache.DiskLruCache r1 = r4.this$0     // Catch: java.io.FileNotFoundException -> L2a java.lang.Throwable -> L34
                okhttp3.internal.io.FileSystem r1 = r1.fileSystem     // Catch: java.io.FileNotFoundException -> L2a java.lang.Throwable -> L34
                okhttp3.internal.cache.DiskLruCache$Entry r3 = r4.entry     // Catch: java.io.FileNotFoundException -> L2a java.lang.Throwable -> L34
                java.io.File[] r3 = r3.cleanFiles     // Catch: java.io.FileNotFoundException -> L2a java.lang.Throwable -> L34
                r5 = r3[r5]     // Catch: java.io.FileNotFoundException -> L2a java.lang.Throwable -> L34
                okio.Source r5 = r1.source(r5)     // Catch: java.io.FileNotFoundException -> L2a java.lang.Throwable -> L34
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
                return r5
            L2a:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
                return r2
            L2c:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
                return r2
            L2e:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L34
                r5.<init>()     // Catch: java.lang.Throwable -> L34
                throw r5     // Catch: java.lang.Throwable -> L34
            L34:
                r5 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.newSource(int):okio.Source");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okio.Sink newSink(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.DiskLruCache r0 = r3.this$0
                monitor-enter(r0)
                boolean r1 = r3.done     // Catch: java.lang.Throwable -> L44
                if (r1 != 0) goto L3e
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.entry     // Catch: java.lang.Throwable -> L44
                okhttp3.internal.cache.DiskLruCache$Editor r1 = r1.currentEditor     // Catch: java.lang.Throwable -> L44
                if (r1 == r3) goto L18
                okio.Sink r4 = okio.Okio.blackhole()     // Catch: java.lang.Throwable -> L44
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
                return r4
            L18:
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.entry     // Catch: java.lang.Throwable -> L44
                boolean r1 = r1.readable     // Catch: java.lang.Throwable -> L44
                if (r1 != 0) goto L23
                boolean[] r1 = r3.written     // Catch: java.lang.Throwable -> L44
                r2 = 1
                r1[r4] = r2     // Catch: java.lang.Throwable -> L44
            L23:
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.entry     // Catch: java.lang.Throwable -> L44
                java.io.File[] r1 = r1.dirtyFiles     // Catch: java.lang.Throwable -> L44
                r4 = r1[r4]     // Catch: java.lang.Throwable -> L44
                okhttp3.internal.cache.DiskLruCache r1 = r3.this$0     // Catch: java.io.FileNotFoundException -> L38 java.lang.Throwable -> L44
                okhttp3.internal.io.FileSystem r1 = r1.fileSystem     // Catch: java.io.FileNotFoundException -> L38 java.lang.Throwable -> L44
                okio.Sink r4 = r1.sink(r4)     // Catch: java.io.FileNotFoundException -> L38 java.lang.Throwable -> L44
                okhttp3.internal.cache.DiskLruCache$Editor$1 r1 = new okhttp3.internal.cache.DiskLruCache$Editor$1     // Catch: java.lang.Throwable -> L44
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L44
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
                return r1
            L38:
                okio.Sink r4 = okio.Okio.blackhole()     // Catch: java.lang.Throwable -> L44
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
                return r4
            L3e:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L44
                r4.<init>()     // Catch: java.lang.Throwable -> L44
                throw r4     // Catch: java.lang.Throwable -> L44
            L44:
                r4 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.newSink(int):okio.Sink");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void commit() throws java.io.IOException {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.DiskLruCache r0 = r3.this$0
                monitor-enter(r0)
                boolean r1 = r3.done     // Catch: java.lang.Throwable -> L22
                if (r1 != 0) goto L1c
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.entry     // Catch: java.lang.Throwable -> L22
                okhttp3.internal.cache.DiskLruCache$Editor r1 = r1.currentEditor     // Catch: java.lang.Throwable -> L22
                r2 = 1
                if (r1 != r3) goto L18
                okhttp3.internal.cache.DiskLruCache r1 = r3.this$0     // Catch: java.lang.Throwable -> L22
                r1.completeEdit(r3, r2)     // Catch: java.lang.Throwable -> L22
            L18:
                r3.done = r2     // Catch: java.lang.Throwable -> L22
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
                return
            L1c:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L22
                r1.<init>()     // Catch: java.lang.Throwable -> L22
                throw r1     // Catch: java.lang.Throwable -> L22
            L22:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.commit():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void abort() throws java.io.IOException {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.DiskLruCache r0 = r3.this$0
                monitor-enter(r0)
                boolean r1 = r3.done     // Catch: java.lang.Throwable -> L23
                if (r1 != 0) goto L1d
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.entry     // Catch: java.lang.Throwable -> L23
                okhttp3.internal.cache.DiskLruCache$Editor r1 = r1.currentEditor     // Catch: java.lang.Throwable -> L23
                if (r1 != r3) goto L18
                okhttp3.internal.cache.DiskLruCache r1 = r3.this$0     // Catch: java.lang.Throwable -> L23
                r2 = 0
                r1.completeEdit(r3, r2)     // Catch: java.lang.Throwable -> L23
            L18:
                r1 = 1
                r3.done = r1     // Catch: java.lang.Throwable -> L23
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
                return
            L1d:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L23
                r1.<init>()     // Catch: java.lang.Throwable -> L23
                throw r1     // Catch: java.lang.Throwable -> L23
            L23:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.abort():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void abortUnlessCommitted() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.DiskLruCache r0 = r3.this$0
                monitor-enter(r0)
                boolean r1 = r3.done     // Catch: java.lang.Throwable -> L1a
                if (r1 != 0) goto L18
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.entry     // Catch: java.lang.Throwable -> L1a
                okhttp3.internal.cache.DiskLruCache$Editor r1 = r1.currentEditor     // Catch: java.lang.Throwable -> L1a
                if (r1 != r3) goto L18
                okhttp3.internal.cache.DiskLruCache r1 = r3.this$0     // Catch: java.io.IOException -> L18 java.lang.Throwable -> L1a
                r2 = 0
                r1.completeEdit(r3, r2)     // Catch: java.io.IOException -> L18 java.lang.Throwable -> L1a
            L18:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
                return
            L1a:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.abortUnlessCommitted():void");
        }
    }

    private final class Entry {
        final File[] cleanFiles;
        Editor currentEditor;
        final File[] dirtyFiles;
        final String key;
        final long[] lengths;
        boolean readable;
        long sequenceNumber;
        final /* synthetic */ DiskLruCache this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Entry(okhttp3.internal.cache.DiskLruCache r7, java.lang.String r8) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r6.this$0 = r7
                r6.<init>()
                r6.key = r8
                int r0 = r7.valueCount
                long[] r0 = new long[r0]
                r6.lengths = r0
                int r0 = r7.valueCount
                java.io.File[] r0 = new java.io.File[r0]
                r6.cleanFiles = r0
                int r0 = r7.valueCount
                java.io.File[] r0 = new java.io.File[r0]
                r6.dirtyFiles = r0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>(r8)
                r8 = 46
                java.lang.StringBuilder r8 = r0.append(r8)
                int r0 = r8.length()
                r1 = 0
            L2e:
                int r2 = r7.valueCount
                if (r1 >= r2) goto L5e
                r8.append(r1)
                java.io.File[] r2 = r6.cleanFiles
                java.io.File r3 = new java.io.File
                java.io.File r4 = r7.directory
                java.lang.String r5 = r8.toString()
                r3.<init>(r4, r5)
                r2[r1] = r3
                java.lang.String r2 = ".tmp"
                r8.append(r2)
                java.io.File[] r2 = r6.dirtyFiles
                java.io.File r3 = new java.io.File
                java.io.File r4 = r7.directory
                java.lang.String r5 = r8.toString()
                r3.<init>(r4, r5)
                r2[r1] = r3
                r8.setLength(r0)
                int r1 = r1 + 1
                goto L2e
            L5e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Entry.<init>(okhttp3.internal.cache.DiskLruCache, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void setLengths(java.lang.String[] r5) throws java.io.IOException {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.length
                okhttp3.internal.cache.DiskLruCache r1 = r4.this$0
                int r1 = r1.valueCount
                if (r0 != r1) goto L23
                r0 = 0
            Ld:
                int r1 = r5.length     // Catch: java.lang.NumberFormatException -> L1e
                if (r0 >= r1) goto L1d
                long[] r1 = r4.lengths     // Catch: java.lang.NumberFormatException -> L1e
                r2 = r5[r0]     // Catch: java.lang.NumberFormatException -> L1e
                long r2 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L1e
                r1[r0] = r2     // Catch: java.lang.NumberFormatException -> L1e
                int r0 = r0 + 1
                goto Ld
            L1d:
                return
            L1e:
                java.io.IOException r5 = r4.invalidLengths(r5)
                throw r5
            L23:
                java.io.IOException r5 = r4.invalidLengths(r5)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Entry.setLengths(java.lang.String[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void writeLengths(okio.BufferedSink r7) throws java.io.IOException {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long[] r0 = r6.lengths
                int r1 = r0.length
                r2 = 0
            L9:
                if (r2 >= r1) goto L19
                r3 = r0[r2]
                r5 = 32
                okio.BufferedSink r5 = r7.writeByte(r5)
                r5.writeDecimalLong(r3)
                int r2 = r2 + 1
                goto L9
            L19:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Entry.writeLengths(okio.BufferedSink):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.io.IOException invalidLengths(java.lang.String[] r4) throws java.io.IOException {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.io.IOException r0 = new java.io.IOException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "unexpected journal line: "
                r1.<init>(r2)
                java.lang.String r4 = java.util.Arrays.toString(r4)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Entry.invalidLengths(java.lang.String[]):java.io.IOException");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        okhttp3.internal.cache.DiskLruCache.Snapshot snapshot() {
            /*
                r10 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.internal.cache.DiskLruCache r0 = r10.this$0
                boolean r0 = java.lang.Thread.holdsLock(r0)
                if (r0 == 0) goto L5a
                okhttp3.internal.cache.DiskLruCache r0 = r10.this$0
                int r0 = r0.valueCount
                okio.Source[] r0 = new okio.Source[r0]
                long[] r1 = r10.lengths
                java.lang.Object r1 = r1.clone()
                r7 = r1
                long[] r7 = (long[]) r7
                r8 = 0
                r1 = r8
            L1e:
                okhttp3.internal.cache.DiskLruCache r2 = r10.this$0     // Catch: java.io.FileNotFoundException -> L43
                int r2 = r2.valueCount     // Catch: java.io.FileNotFoundException -> L43
                if (r1 >= r2) goto L35
                okhttp3.internal.cache.DiskLruCache r2 = r10.this$0     // Catch: java.io.FileNotFoundException -> L43
                okhttp3.internal.io.FileSystem r2 = r2.fileSystem     // Catch: java.io.FileNotFoundException -> L43
                java.io.File[] r3 = r10.cleanFiles     // Catch: java.io.FileNotFoundException -> L43
                r3 = r3[r1]     // Catch: java.io.FileNotFoundException -> L43
                okio.Source r2 = r2.source(r3)     // Catch: java.io.FileNotFoundException -> L43
                r0[r1] = r2     // Catch: java.io.FileNotFoundException -> L43
                int r1 = r1 + 1
                goto L1e
            L35:
                okhttp3.internal.cache.DiskLruCache$Snapshot r9 = new okhttp3.internal.cache.DiskLruCache$Snapshot     // Catch: java.io.FileNotFoundException -> L43
                okhttp3.internal.cache.DiskLruCache r2 = r10.this$0     // Catch: java.io.FileNotFoundException -> L43
                java.lang.String r3 = r10.key     // Catch: java.io.FileNotFoundException -> L43
                long r4 = r10.sequenceNumber     // Catch: java.io.FileNotFoundException -> L43
                r1 = r9
                r6 = r0
                r1.<init>(r2, r3, r4, r6, r7)     // Catch: java.io.FileNotFoundException -> L43
                return r9
            L43:
                okhttp3.internal.cache.DiskLruCache r1 = r10.this$0
                int r1 = r1.valueCount
                if (r8 >= r1) goto L53
                r1 = r0[r8]
                if (r1 == 0) goto L53
                okhttp3.internal.Util.closeQuietly(r1)
                int r8 = r8 + 1
                goto L43
            L53:
                okhttp3.internal.cache.DiskLruCache r0 = r10.this$0     // Catch: java.io.IOException -> L58
                r0.removeEntry(r10)     // Catch: java.io.IOException -> L58
            L58:
                r0 = 0
                return r0
            L5a:
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Entry.snapshot():okhttp3.internal.cache.DiskLruCache$Snapshot");
        }
    }
}
