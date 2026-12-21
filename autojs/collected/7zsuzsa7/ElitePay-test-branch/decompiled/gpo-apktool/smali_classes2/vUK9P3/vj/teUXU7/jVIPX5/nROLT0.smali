.class public LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;
.super Lorg/greenrobot/greendao/AbstractDaoMaster;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;,
        LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$lbdKv8;
    }
.end annotation


# static fields
.field public static final SCHEMA_VERSION:I = 0x4


# direct methods
.method public constructor <init>(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Lorg/greenrobot/greendao/database/StandardDatabase;

    invoke-direct {v0, p1}, Lorg/greenrobot/greendao/database/StandardDatabase;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;-><init>(Lorg/greenrobot/greendao/database/Database;)V

    return-void
.end method

.method public constructor <init>(Lorg/greenrobot/greendao/database/Database;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x4

    invoke-direct {p0, p1, v0}, Lorg/greenrobot/greendao/AbstractDaoMaster;-><init>(Lorg/greenrobot/greendao/database/Database;I)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->registerDaoClass(Ljava/lang/Class;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->registerDaoClass(Ljava/lang/Class;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->registerDaoClass(Ljava/lang/Class;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->registerDaoClass(Ljava/lang/Class;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->registerDaoClass(Ljava/lang/Class;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->registerDaoClass(Ljava/lang/Class;)V

    return-void
.end method

.method public static eGIH32(Landroid/content/Context;Ljava/lang/String;)LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;

    invoke-direct {v0, p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0$mjbNF5;->getWritableDb()Lorg/greenrobot/greendao/database/Database;

    move-result-object p0

    new-instance p1, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;-><init>(Lorg/greenrobot/greendao/database/Database;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->newSession()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object p0

    return-object p0
.end method

.method public static gqSIR9(Lorg/greenrobot/greendao/database/Database;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;->dropTable(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;->dropTable(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;->dropTable(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;->dropTable(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->dropTable(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;->dropTable(Lorg/greenrobot/greendao/database/Database;Z)V

    return-void
.end method

.method public static wCwWt0(Lorg/greenrobot/greendao/database/Database;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;->cxBJa3(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;->cxBJa3(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;->cxBJa3(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;->cxBJa3(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->cxBJa3(Lorg/greenrobot/greendao/database/Database;Z)V

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;->cxBJa3(Lorg/greenrobot/greendao/database/Database;Z)V

    return-void
.end method


# virtual methods
.method public bridge synthetic newSession()Lorg/greenrobot/greendao/AbstractDaoSession;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->newSession()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic newSession(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)Lorg/greenrobot/greendao/AbstractDaoSession;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->newSession(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object p1

    return-object p1
.end method

.method public newSession()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->db:Lorg/greenrobot/greendao/database/Database;

    sget-object v2, Lorg/greenrobot/greendao/identityscope/IdentityScopeType;->Session:Lorg/greenrobot/greendao/identityscope/IdentityScopeType;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->daoConfigMap:Ljava/util/Map;

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;-><init>(Lorg/greenrobot/greendao/database/Database;Lorg/greenrobot/greendao/identityscope/IdentityScopeType;Ljava/util/Map;)V

    return-object v0
.end method

.method public newSession(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->db:Lorg/greenrobot/greendao/database/Database;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/jVIPX5/nROLT0;->daoConfigMap:Ljava/util/Map;

    invoke-direct {v0, v1, p1, v2}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;-><init>(Lorg/greenrobot/greendao/database/Database;Lorg/greenrobot/greendao/identityscope/IdentityScopeType;Ljava/util/Map;)V

    return-object v0
.end method
