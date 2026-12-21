package androidx.core.database.sqlite;

import kotlin.Metadata;

/* JADX INFO: compiled from: SQLiteDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Landroid/database/sqlite/SQLiteDatabase;", "", "exclusive", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "body", "transaction", "(Landroid/database/sqlite/SQLiteDatabase;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SQLiteDatabaseKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final <T> T transaction(android.database.sqlite.SQLiteDatabase r1, boolean r2, kotlin.jvm.functions.Function1<? super android.database.sqlite.SQLiteDatabase, ? extends T> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Lb
            r1.beginTransaction()
            goto Le
        Lb:
            r1.beginTransactionNonExclusive()
        Le:
            r2 = 1
            java.lang.Object r3 = r3.invoke(r1)     // Catch: java.lang.Throwable -> L20
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.endTransaction()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return r3
        L20:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.endTransaction()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.database.sqlite.SQLiteDatabaseKt.transaction(android.database.sqlite.SQLiteDatabase, boolean, kotlin.jvm.functions.Function1):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ java.lang.Object transaction$default(android.database.sqlite.SQLiteDatabase r1, boolean r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto La
            r2 = r5
        La:
            if (r2 == 0) goto L10
            r1.beginTransaction()
            goto L13
        L10:
            r1.beginTransactionNonExclusive()
        L13:
            java.lang.Object r2 = r3.invoke(r1)     // Catch: java.lang.Throwable -> L24
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L24
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            r1.endTransaction()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            return r2
        L24:
            r2 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            r1.endTransaction()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.database.sqlite.SQLiteDatabaseKt.transaction$default(android.database.sqlite.SQLiteDatabase, boolean, kotlin.jvm.functions.Function1, int, java.lang.Object):java.lang.Object");
    }
}
