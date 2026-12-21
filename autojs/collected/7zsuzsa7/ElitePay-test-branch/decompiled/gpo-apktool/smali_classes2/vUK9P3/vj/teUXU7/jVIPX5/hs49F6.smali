.class public LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;
.super Lorg/greenrobot/greendao/AbstractDaoSession;


# instance fields
.field private final kitaBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;

.field private final kitaBeanDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

.field private final loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

.field private final loginPhoneNumDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

.field private final promotionBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

.field private final promotionBeanDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

.field private final searchHistoryDao:LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

.field private final searchHistoryDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

.field private final userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

.field private final userBbDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

.field private final userDBDao:LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;

.field private final userDBDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;


# direct methods
.method public constructor <init>(Lorg/greenrobot/greendao/database/Database;Lorg/greenrobot/greendao/identityscope/IdentityScopeType;Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/greenrobot/greendao/database/Database;",
            "Lorg/greenrobot/greendao/identityscope/IdentityScopeType;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Lorg/greenrobot/greendao/AbstractDao<",
            "**>;>;",
            "Lorg/greenrobot/greendao/internal/DaoConfig;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Lorg/greenrobot/greendao/AbstractDaoSession;-><init>(Lorg/greenrobot/greendao/database/Database;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;

    invoke-interface {p3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {p1}, Lorg/greenrobot/greendao/internal/DaoConfig;->clone()Lorg/greenrobot/greendao/internal/DaoConfig;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->kitaBeanDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {p1, p2}, Lorg/greenrobot/greendao/internal/DaoConfig;->initIdentityScope(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)V

    const-class v0, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v0}, Lorg/greenrobot/greendao/internal/DaoConfig;->clone()Lorg/greenrobot/greendao/internal/DaoConfig;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->loginPhoneNumDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v0, p2}, Lorg/greenrobot/greendao/internal/DaoConfig;->initIdentityScope(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)V

    const-class v1, LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

    invoke-interface {p3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v1}, Lorg/greenrobot/greendao/internal/DaoConfig;->clone()Lorg/greenrobot/greendao/internal/DaoConfig;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->promotionBeanDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v1, p2}, Lorg/greenrobot/greendao/internal/DaoConfig;->initIdentityScope(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)V

    const-class v2, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    invoke-interface {p3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v2}, Lorg/greenrobot/greendao/internal/DaoConfig;->clone()Lorg/greenrobot/greendao/internal/DaoConfig;

    move-result-object v2

    iput-object v2, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->searchHistoryDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v2, p2}, Lorg/greenrobot/greendao/internal/DaoConfig;->initIdentityScope(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)V

    const-class v3, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-interface {p3, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v3}, Lorg/greenrobot/greendao/internal/DaoConfig;->clone()Lorg/greenrobot/greendao/internal/DaoConfig;

    move-result-object v3

    iput-object v3, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->userBbDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v3, p2}, Lorg/greenrobot/greendao/internal/DaoConfig;->initIdentityScope(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)V

    const-class v4, LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;

    invoke-interface {p3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {p3}, Lorg/greenrobot/greendao/internal/DaoConfig;->clone()Lorg/greenrobot/greendao/internal/DaoConfig;

    move-result-object p3

    iput-object p3, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->userDBDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {p3, p2}, Lorg/greenrobot/greendao/internal/DaoConfig;->initIdentityScope(Lorg/greenrobot/greendao/identityscope/IdentityScopeType;)V

    new-instance p2, LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;

    invoke-direct {p2, p1, p0}, LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;-><init>(Lorg/greenrobot/greendao/internal/DaoConfig;LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;)V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->kitaBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;

    new-instance p1, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    invoke-direct {p1, v0, p0}, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;-><init>(Lorg/greenrobot/greendao/internal/DaoConfig;LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

    invoke-direct {v0, v1, p0}, LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;-><init>(Lorg/greenrobot/greendao/internal/DaoConfig;LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->promotionBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

    new-instance v1, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    invoke-direct {v1, v2, p0}, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;-><init>(Lorg/greenrobot/greendao/internal/DaoConfig;LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;)V

    iput-object v1, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->searchHistoryDao:LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    new-instance v2, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-direct {v2, v3, p0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;-><init>(Lorg/greenrobot/greendao/internal/DaoConfig;LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;)V

    iput-object v2, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    new-instance v3, LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;

    invoke-direct {v3, p3, p0}, LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;-><init>(Lorg/greenrobot/greendao/internal/DaoConfig;LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;)V

    iput-object v3, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->userDBDao:LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;

    const-class p3, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;

    invoke-virtual {p0, p3, p2}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->registerDao(Ljava/lang/Class;Lorg/greenrobot/greendao/AbstractDao;)V

    const-class p2, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;

    invoke-virtual {p0, p2, p1}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->registerDao(Ljava/lang/Class;Lorg/greenrobot/greendao/AbstractDao;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->registerDao(Ljava/lang/Class;Lorg/greenrobot/greendao/AbstractDao;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;

    invoke-virtual {p0, p1, v1}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->registerDao(Ljava/lang/Class;Lorg/greenrobot/greendao/AbstractDao;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-virtual {p0, p1, v2}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->registerDao(Ljava/lang/Class;Lorg/greenrobot/greendao/AbstractDao;)V

    const-class p1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;

    invoke-virtual {p0, p1, v3}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->registerDao(Ljava/lang/Class;Lorg/greenrobot/greendao/AbstractDao;)V

    return-void
.end method


# virtual methods
.method public clear()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->kitaBeanDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v0}, Lorg/greenrobot/greendao/internal/DaoConfig;->clearIdentityScope()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->loginPhoneNumDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v0}, Lorg/greenrobot/greendao/internal/DaoConfig;->clearIdentityScope()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->promotionBeanDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v0}, Lorg/greenrobot/greendao/internal/DaoConfig;->clearIdentityScope()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->searchHistoryDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v0}, Lorg/greenrobot/greendao/internal/DaoConfig;->clearIdentityScope()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->userBbDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v0}, Lorg/greenrobot/greendao/internal/DaoConfig;->clearIdentityScope()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->userDBDaoConfig:Lorg/greenrobot/greendao/internal/DaoConfig;

    invoke-virtual {v0}, Lorg/greenrobot/greendao/internal/DaoConfig;->clearIdentityScope()V

    return-void
.end method

.method public getKitaBeanDao()LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->kitaBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;

    return-object v0
.end method

.method public getLoginPhoneNumDao()LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    return-object v0
.end method

.method public getPromotionBeanDao()LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->promotionBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

    return-object v0
.end method

.method public getSearchHistoryDao()LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->searchHistoryDao:LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    return-object v0
.end method

.method public getUserBbDao()LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    return-object v0
.end method

.method public getUserDBDao()LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->userDBDao:LvUK9P3/vj/teUXU7/jVIPX5/e3KYO3;

    return-object v0
.end method
