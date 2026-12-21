.class public LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1$vFA8C5;
    }
.end annotation


# static fields
.field private static final DEFALLT_DA_PASSWORD:Ljava/lang/String;

.field private static final DEFAULT_DB_NAME:Ljava/lang/String;

.field private static helper:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;

.field private static mContext:Landroid/content/Context;

.field private static mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

.field private static mDbName:Ljava/lang/String;

.field private static sDaoSession:LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "DnQY"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->DEFALLT_DA_PASSWORD:Ljava/lang/String;

    const-string v0, "DnQE"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->DEFAULT_DB_NAME:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static cmh3g6()LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->helper:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1$vFA8C5;

    sget-object v1, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mContext:Landroid/content/Context;

    sget-object v2, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDbName:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1$vFA8C5;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->helper:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;

    :cond_1
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    if-nez v0, :cond_2

    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    sget-object v1, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->helper:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v1

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    :cond_2
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    return-object v0
.end method

.method public static g3QUq2()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    sput-boolean v0, Lorg/greenrobot/greendao/query/QueryBuilder;->LOG_SQL:Z

    sput-boolean v0, Lorg/greenrobot/greendao/query/QueryBuilder;->LOG_VALUES:Z

    return-void
.end method

.method public static ihKKv2()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->sDaoSession:LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    if-nez v0, :cond_2

    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    if-nez v0, :cond_1

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mID5R7()LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    :cond_1
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->newSession()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->sDaoSession:LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    :cond_2
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->sDaoSession:LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    return-object v0
.end method

.method public static init(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DnQ6"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->init(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method private static init(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sput-object p0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mContext:Landroid/content/Context;

    sput-object p1, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDbName:Ljava/lang/String;

    return-void

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "DnQ5"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static mID5R7()LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->helper:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1$vFA8C5;

    sget-object v1, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mContext:Landroid/content/Context;

    sget-object v2, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDbName:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1$vFA8C5;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->helper:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;

    :cond_1
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    if-nez v0, :cond_2

    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    sget-object v1, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->helper:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;

    const-string v2, "DnQA"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;->getEncryptedReadableDb(Ljava/lang/String;)Lorg/greenrobot/greendao/database/Database;

    move-result-object v1

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;-><init>(Lorg/greenrobot/greendao/database/Database;)V

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    :cond_2
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    return-object v0
.end method

.method public static tai9k2()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->sDaoSession:LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    if-nez v0, :cond_2

    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    if-nez v0, :cond_1

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->cmh3g6()LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    :cond_1
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->mDaoMaster:LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->newSession()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->sDaoSession:LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    :cond_2
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/hK2kh1;->sDaoSession:LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    return-object v0
.end method
