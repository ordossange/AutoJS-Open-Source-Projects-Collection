.class public final Lme/acTbh1/pJPvL9/yGavH8;
.super Ljava/lang/Object;


# static fields
.field public static final DEPENDENCY_ANDROIDX:Z

.field public static final DEPENDENCY_SUPPORT:Z

.field private static final KEY_DESIGN_HEIGHT_IN_DP:Ljava/lang/String;

.field private static final KEY_DESIGN_WIDTH_IN_DP:Ljava/lang/String;

.field private static volatile sInstance:Lme/acTbh1/pJPvL9/yGavH8;


# instance fields
.field private isBaseOnWidth:Z

.field private isCustomFragment:Z

.field private isExcludeFontScale:Z

.field private isMiui:Z

.field private isStop:Z

.field private isUseDeviceSize:Z

.field private isVertical:Z

.field private mActivityLifecycleCallbacks:Lme/acTbh1/pJPvL9/f2yFC1;

.field private mApplication:Landroid/app/Application;

.field private mDesignHeightInDp:I

.field private mDesignWidthInDp:I

.field private mExternalAdaptManager:Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;

.field private mInitDensity:F

.field private mInitDensityDpi:I

.field private mInitScaledDensity:F

.field private mInitScreenHeightDp:I

.field private mInitScreenWidthDp:I

.field private mInitXdpi:F

.field private mOnAdaptListener:Lme/acTbh1/pJPvL9/ehxvL8;

.field private mScreenHeight:I

.field private mScreenWidth:I

.field private mStatusBarHeight:I

.field private mTmpMetricsField:Ljava/lang/reflect/Field;

.field private mUnitsManager:Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

.field private privateFontScale:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "Dn84"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lme/acTbh1/pJPvL9/yGavH8;->KEY_DESIGN_HEIGHT_IN_DP:Ljava/lang/String;

    const-string v0, "Dn8w"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lme/acTbh1/pJPvL9/yGavH8;->KEY_DESIGN_WIDTH_IN_DP:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "Dn81"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lme/acTbh1/pJPvL9/yGavH8;->i45lV0(Ljava/lang/String;)Z

    move-result v1

    sput-boolean v1, Lme/acTbh1/pJPvL9/yGavH8;->DEPENDENCY_ANDROIDX:Z

    invoke-static {v0}, Lme/acTbh1/pJPvL9/yGavH8;->i45lV0(Ljava/lang/String;)Z

    move-result v0

    sput-boolean v0, Lme/acTbh1/pJPvL9/yGavH8;->DEPENDENCY_SUPPORT:Z

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;

    invoke-direct {v0}, Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;-><init>()V

    iput-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mExternalAdaptManager:Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;

    new-instance v0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    invoke-direct {v0}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;-><init>()V

    iput-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mUnitsManager:Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    const/high16 v0, -0x40800000    # -1.0f

    iput v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitDensity:F

    const/4 v0, 0x1

    iput-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isBaseOnWidth:Z

    iput-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isUseDeviceSize:Z

    return-void
.end method

.method static synthetic access$000(Lme/acTbh1/pJPvL9/yGavH8;)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScaledDensity:F

    return p0
.end method

.method static synthetic access$002(Lme/acTbh1/pJPvL9/yGavH8;F)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScaledDensity:F

    return p1
.end method

.method static synthetic access$102(Lme/acTbh1/pJPvL9/yGavH8;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isVertical:Z

    return p1
.end method

.method static synthetic access$202(Lme/acTbh1/pJPvL9/yGavH8;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenWidth:I

    return p1
.end method

.method static synthetic access$302(Lme/acTbh1/pJPvL9/yGavH8;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenHeight:I

    return p1
.end method

.method static synthetic access$402(Lme/acTbh1/pJPvL9/yGavH8;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignWidthInDp:I

    return p1
.end method

.method static synthetic access$502(Lme/acTbh1/pJPvL9/yGavH8;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignHeightInDp:I

    return p1
.end method

.method private f5KrC4(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lme/acTbh1/pJPvL9/yGavH8$2;

    invoke-direct {v1, p0, p1}, Lme/acTbh1/pJPvL9/yGavH8$2;-><init>(Lme/acTbh1/pJPvL9/yGavH8;Landroid/content/Context;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static getInstance()Lme/acTbh1/pJPvL9/yGavH8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lme/acTbh1/pJPvL9/yGavH8;->sInstance:Lme/acTbh1/pJPvL9/yGavH8;

    if-nez v0, :cond_2

    const-class v0, Lme/acTbh1/pJPvL9/yGavH8;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lme/acTbh1/pJPvL9/yGavH8;->sInstance:Lme/acTbh1/pJPvL9/yGavH8;

    if-nez v1, :cond_1

    new-instance v1, Lme/acTbh1/pJPvL9/yGavH8;

    invoke-direct {v1}, Lme/acTbh1/pJPvL9/yGavH8;-><init>()V

    sput-object v1, Lme/acTbh1/pJPvL9/yGavH8;->sInstance:Lme/acTbh1/pJPvL9/yGavH8;

    :cond_1
    monitor-exit v0

    goto :goto_1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_2
    :goto_1
    sget-object v0, Lme/acTbh1/pJPvL9/yGavH8;->sInstance:Lme/acTbh1/pJPvL9/yGavH8;

    return-object v0
.end method

.method private static i45lV0(Ljava/lang/String;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    invoke-static {p0}, Lucu082/hLCCf3/fsTFw1;->uHXDQ6(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p0, 0x1

    goto :goto_1

    :catch_0
    const/4 p0, 0x0

    :goto_1
    return p0
.end method


# virtual methods
.method public getApplication()Landroid/app/Application;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mApplication:Landroid/app/Application;

    const-string v1, "Dn8R"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mApplication:Landroid/app/Application;

    return-object v0
.end method

.method public getDesignHeightInDp()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignHeightInDp:I

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Dn8W"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignHeightInDp:I

    return v0
.end method

.method public getDesignWidthInDp()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignWidthInDp:I

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Dn8U"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignWidthInDp:I

    return v0
.end method

.method public getExternalAdaptManager()Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mExternalAdaptManager:Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;

    return-object v0
.end method

.method public getInitDensity()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitDensity:F

    return v0
.end method

.method public getInitDensityDpi()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitDensityDpi:I

    return v0
.end method

.method public getInitScaledDensity()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScaledDensity:F

    return v0
.end method

.method public getInitScreenHeightDp()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScreenHeightDp:I

    return v0
.end method

.method public getInitScreenWidthDp()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScreenWidthDp:I

    return v0
.end method

.method public getInitXdpi()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitXdpi:F

    return v0
.end method

.method public getOnAdaptListener()Lme/acTbh1/pJPvL9/ehxvL8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mOnAdaptListener:Lme/acTbh1/pJPvL9/ehxvL8;

    return-object v0
.end method

.method public getPrivateFontScale()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->privateFontScale:F

    return v0
.end method

.method public getScreenHeight()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Lme/acTbh1/pJPvL9/yGavH8;->isUseDeviceSize()Z

    move-result v0

    if-eqz v0, :cond_1

    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenHeight:I

    goto :goto_1

    :cond_1
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenHeight:I

    iget v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mStatusBarHeight:I

    sub-int/2addr v0, v1

    :goto_1
    return v0
.end method

.method public getTmpMetricsField()Ljava/lang/reflect/Field;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mTmpMetricsField:Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mUnitsManager:Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    return-object v0
.end method

.method public iahCJ9()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenWidth:I

    return v0
.end method

.method init(Landroid/app/Application;)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v0, v1}, Lme/acTbh1/pJPvL9/yGavH8;->init(Landroid/app/Application;ZLme/acTbh1/pJPvL9/p4I1X0;)Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p1

    return-object p1
.end method

.method init(Landroid/app/Application;Z)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, Lme/acTbh1/pJPvL9/yGavH8;->init(Landroid/app/Application;ZLme/acTbh1/pJPvL9/p4I1X0;)Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p1

    return-object p1
.end method

.method init(Landroid/app/Application;ZLme/acTbh1/pJPvL9/p4I1X0;)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitDensity:F

    const/high16 v1, -0x40800000    # -1.0f

    cmpl-float v0, v0, v1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    const-string v3, "Dn8f"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    const-string v0, "Dn8G"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mApplication:Landroid/app/Application;

    iput-boolean p2, p0, Lme/acTbh1/pJPvL9/yGavH8;->isBaseOnWidth:Z

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v3

    invoke-virtual {v3}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object v3

    invoke-virtual {v3}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->getSupportSubunits()Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    move-result-object v3

    sget-object v4, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->NONE:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    if-ne v3, v4, :cond_2

    const/16 v3, 0x168

    iput v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignWidthInDp:I

    const/16 v3, 0x280

    iput v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignHeightInDp:I

    goto :goto_2

    :cond_2
    const/16 v3, 0x438

    iput v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignWidthInDp:I

    const/16 v3, 0x780

    iput v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignHeightInDp:I

    :goto_2
    invoke-direct {p0, p1}, Lme/acTbh1/pJPvL9/yGavH8;->f5KrC4(Landroid/content/Context;)V

    invoke-virtual {p1}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v3

    iget v3, v3, Landroid/content/res/Configuration;->orientation:I

    if-ne v3, v2, :cond_3

    move v3, v2

    goto :goto_3

    :cond_3
    move v3, v1

    :goto_3
    iput-boolean v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->isVertical:Z

    invoke-static {p1}, Lme/acTbh1/pJPvL9/zQOAa7/lEq6z6;->qgBP40(Landroid/content/Context;)[I

    move-result-object v3

    aget v1, v3, v1

    iput v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenWidth:I

    aget v1, v3, v2

    iput v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenHeight:I

    invoke-static {}, Lme/acTbh1/pJPvL9/zQOAa7/lEq6z6;->kUbQv2()I

    move-result v1

    iput v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mStatusBarHeight:I

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Dn8Z"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignWidthInDp:I

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "Dn8z"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignHeightInDp:I

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "Dn8h"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenWidth:I

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "Dn8p"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v3, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenHeight:I

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->d(Ljava/lang/String;)V

    iget v1, p2, Landroid/util/DisplayMetrics;->density:F

    iput v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitDensity:F

    iget v1, p2, Landroid/util/DisplayMetrics;->densityDpi:I

    iput v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitDensityDpi:I

    iget v1, p2, Landroid/util/DisplayMetrics;->scaledDensity:F

    iput v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScaledDensity:F

    iget p2, p2, Landroid/util/DisplayMetrics;->xdpi:F

    iput p2, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitXdpi:F

    iget p2, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    iput p2, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScreenWidthDp:I

    iget p2, v0, Landroid/content/res/Configuration;->screenHeightDp:I

    iput p2, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScreenHeightDp:I

    new-instance p2, Lme/acTbh1/pJPvL9/yGavH8$1;

    invoke-direct {p2, p0, p1}, Lme/acTbh1/pJPvL9/yGavH8$1;-><init>(Lme/acTbh1/pJPvL9/yGavH8;Landroid/app/Application;)V

    invoke-virtual {p1, p2}, Landroid/app/Application;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Dn8y"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitDensity:F

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v0, "Dn8l"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    iget v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mInitScaledDensity:F

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->d(Ljava/lang/String;)V

    new-instance p2, Lme/acTbh1/pJPvL9/f2yFC1;

    new-instance v0, Lme/acTbh1/pJPvL9/scX568;

    if-nez p3, :cond_4

    new-instance p3, Lme/acTbh1/pJPvL9/oXXyr8;

    invoke-direct {p3}, Lme/acTbh1/pJPvL9/oXXyr8;-><init>()V

    :cond_4
    invoke-direct {v0, p3}, Lme/acTbh1/pJPvL9/scX568;-><init>(Lme/acTbh1/pJPvL9/p4I1X0;)V

    invoke-direct {p2, v0}, Lme/acTbh1/pJPvL9/f2yFC1;-><init>(Lme/acTbh1/pJPvL9/p4I1X0;)V

    iput-object p2, p0, Lme/acTbh1/pJPvL9/yGavH8;->mActivityLifecycleCallbacks:Lme/acTbh1/pJPvL9/f2yFC1;

    invoke-virtual {p1, p2}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    invoke-virtual {p1}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p2

    const-string p3, "Dn8q"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_5

    invoke-virtual {p1}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Dn8V"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    :cond_5
    iput-boolean v2, p0, Lme/acTbh1/pJPvL9/yGavH8;->isMiui:Z

    :try_start_0
    const-class p1, Landroid/content/res/Resources;

    const-string p2, "mTmpMetrics"

    invoke-virtual {p1, p2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    iput-object p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mTmpMetricsField:Ljava/lang/reflect/Field;

    invoke-virtual {p1, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    const/4 p1, 0x0

    iput-object p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mTmpMetricsField:Ljava/lang/reflect/Field;

    :cond_6
    :goto_4
    return-object p0
.end method

.method public isBaseOnWidth()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isBaseOnWidth:Z

    return v0
.end method

.method public isCustomFragment()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isCustomFragment:Z

    return v0
.end method

.method public isExcludeFontScale()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isExcludeFontScale:Z

    return v0
.end method

.method public isMiui()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isMiui:Z

    return v0
.end method

.method public isStop()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isStop:Z

    return v0
.end method

.method public isUseDeviceSize()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isUseDeviceSize:Z

    return v0
.end method

.method public isVertical()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->isVertical:Z

    return v0
.end method

.method public restart()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mActivityLifecycleCallbacks:Lme/acTbh1/pJPvL9/f2yFC1;

    const-string v1, "Dn8v"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lme/acTbh1/pJPvL9/yGavH8;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isStop:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mApplication:Landroid/app/Application;

    iget-object v2, p0, Lme/acTbh1/pJPvL9/yGavH8;->mActivityLifecycleCallbacks:Lme/acTbh1/pJPvL9/f2yFC1;

    invoke-virtual {v1, v2}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    const/4 v1, 0x0

    iput-boolean v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isStop:Z

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public setAutoAdaptStrategy(Lme/acTbh1/pJPvL9/p4I1X0;)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "Dn8M"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mActivityLifecycleCallbacks:Lme/acTbh1/pJPvL9/f2yFC1;

    const-string v1, "Dn8k"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mActivityLifecycleCallbacks:Lme/acTbh1/pJPvL9/f2yFC1;

    new-instance v1, Lme/acTbh1/pJPvL9/scX568;

    invoke-direct {v1, p1}, Lme/acTbh1/pJPvL9/scX568;-><init>(Lme/acTbh1/pJPvL9/p4I1X0;)V

    invoke-virtual {v0, v1}, Lme/acTbh1/pJPvL9/f2yFC1;->setAutoAdaptStrategy(Lme/acTbh1/pJPvL9/p4I1X0;)V

    return-object p0
.end method

.method public setBaseOnWidth(Z)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isBaseOnWidth:Z

    return-object p0
.end method

.method public setCustomFragment(Z)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isCustomFragment:Z

    return-object p0
.end method

.method public setDesignHeightInDp(I)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lez p1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Dn8g"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignHeightInDp:I

    return-object p0
.end method

.method public setDesignWidthInDp(I)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lez p1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Dn8d"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mDesignWidthInDp:I

    return-object p0
.end method

.method public setExcludeFontScale(Z)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isExcludeFontScale:Z

    return-object p0
.end method

.method public setLog(Z)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->tm4xQ5(Z)V

    return-object p0
.end method

.method public setOnAdaptListener(Lme/acTbh1/pJPvL9/ehxvL8;)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "Dn8a"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mOnAdaptListener:Lme/acTbh1/pJPvL9/ehxvL8;

    return-object p0
.end method

.method public setPrivateFontScale(F)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->privateFontScale:F

    return-object p0
.end method

.method public setScreenHeight(I)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lez p1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Dn8S"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenHeight:I

    return-object p0
.end method

.method public setScreenWidth(I)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lez p1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Dn8u"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mScreenWidth:I

    return-object p0
.end method

.method public setStatusBarHeight(I)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lez p1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Dn8c"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mStatusBarHeight:I

    return-object p0
.end method

.method public setUseDeviceSize(Z)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isUseDeviceSize:Z

    return-object p0
.end method

.method public setVertical(Z)Lme/acTbh1/pJPvL9/yGavH8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isVertical:Z

    return-object p0
.end method

.method public stop(Landroid/app/Activity;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8;->mActivityLifecycleCallbacks:Lme/acTbh1/pJPvL9/f2yFC1;

    const-string v1, "Dn8O"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lme/acTbh1/pJPvL9/yGavH8;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isStop:Z

    if-nez v1, :cond_1

    iget-object v1, p0, Lme/acTbh1/pJPvL9/yGavH8;->mApplication:Landroid/app/Application;

    iget-object v2, p0, Lme/acTbh1/pJPvL9/yGavH8;->mActivityLifecycleCallbacks:Lme/acTbh1/pJPvL9/f2yFC1;

    invoke-virtual {v1, v2}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    invoke-static {p1}, Lme/acTbh1/pJPvL9/vM1C25;->c2pa58(Landroid/app/Activity;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/yGavH8;->isStop:Z

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
