.class public abstract LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;
.super Landroidx/recyclerview/widget/RecyclerView$Adapter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;,
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;,
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;,
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;,
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;,
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;,
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$aCIU14;,
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/BaseQuickAdapter$AnimationType;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "K:",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">",
        "Landroidx/recyclerview/widget/RecyclerView$Adapter<",
        "TK;>;"
    }
.end annotation


# static fields
.field public static final ALPHAIN:I = 0x1

.field public static final EMPTY_VIEW:I = 0x555

.field public static final FOOTER_VIEW:I = 0x333

.field public static final HEADER_VIEW:I = 0x111

.field public static final LOADING_VIEW:I = 0x222

.field public static final SCALEIN:I = 0x2

.field public static final SLIDEIN_BOTTOM:I = 0x3

.field public static final SLIDEIN_LEFT:I = 0x4

.field public static final SLIDEIN_RIGHT:I = 0x5

.field protected static final TAG:Ljava/lang/String;


# instance fields
.field private footerViewAsFlow:Z

.field private headerViewAsFlow:Z

.field protected mContext:Landroid/content/Context;

.field private mCustomAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

.field protected mData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end field

.field private mDuration:I

.field private mEmptyLayout:Landroid/widget/FrameLayout;

.field private mEnableLoadMoreEndClick:Z

.field private mFirstOnlyEnable:Z

.field private mFootAndEmptyEnable:Z

.field private mFooterLayout:Landroid/widget/LinearLayout;

.field private mHeadAndEmptyEnable:Z

.field private mHeaderLayout:Landroid/widget/LinearLayout;

.field private mInterpolator:Landroid/view/animation/Interpolator;

.field private mIsUseEmpty:Z

.field private mLastPosition:I

.field protected mLayoutInflater:Landroid/view/LayoutInflater;

.field protected mLayoutResId:I

.field private mLoadMoreEnable:Z

.field private mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

.field private mLoading:Z

.field private mMultiTypeDelegate:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7<",
            "TT;>;"
        }
    .end annotation
.end field

.field private mNextLoadEnable:Z

.field private mOnItemChildClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;

.field private mOnItemChildLongClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;

.field private mOnItemClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;

.field private mOnItemLongClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;

.field private mOpenAnimationEnable:Z

.field private mPreLoadNumber:I

.field private mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

.field private mRequestLoadMoreListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;

.field private mSelectAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

.field private mSpanSizeLookup:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;

.field private mStartUpFetchPosition:I

.field private mUpFetchEnable:Z

.field private mUpFetchListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$aCIU14;

.field private mUpFetching:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "n9D"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    return-void
.end method

.method public constructor <init>(ILjava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mNextLoadEnable:Z

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreEnable:Z

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    new-instance v1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/jtQRx3;

    invoke-direct {v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/jtQRx3;-><init>()V

    iput-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEnableLoadMoreEndClick:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFirstOnlyEnable:Z

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOpenAnimationEnable:Z

    new-instance v0, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mInterpolator:Landroid/view/animation/Interpolator;

    const/16 v0, 0x12c

    iput v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mDuration:I

    const/4 v0, -0x1

    iput v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLastPosition:I

    new-instance v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/xfLjM4;

    invoke-direct {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/xfLjM4;-><init>()V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSelectAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    iput-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mIsUseEmpty:Z

    iput v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mStartUpFetchPosition:I

    iput v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mPreLoadNumber:I

    if-nez p2, :cond_1

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    :cond_1
    iput-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    if-eqz p1, :cond_2

    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLayoutResId:I

    :cond_2
    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;[I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->po1pF2([I)I

    move-result p0

    return p0
.end method

.method static synthetic access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEnableLoadMoreEndClick:Z

    return p0
.end method

.method static synthetic access$300(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSpanSizeLookup:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;

    return-object p0
.end method

.method static synthetic access$400(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mRequestLoadMoreListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;

    return-object p0
.end method

.method private addAnimation(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOpenAnimationEnable:Z

    if-eqz v0, :cond_4

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFirstOnlyEnable:Z

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->getLayoutPosition()I

    move-result v0

    iget v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLastPosition:I

    if-le v0, v1, :cond_4

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mCustomAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSelectAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    :goto_1
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    invoke-interface {v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;->getAnimators(Landroid/view/View;)[Landroid/animation/Animator;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_2
    if-ge v2, v1, :cond_3

    aget-object v3, v0, v2

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->getLayoutPosition()I

    move-result v4

    invoke-virtual {p0, v3, v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->startAnim(Landroid/animation/Animator;I)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->getLayoutPosition()I

    move-result p1

    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLastPosition:I

    :cond_4
    return-void
.end method

.method private bFSja0(Ljava/lang/Class;)Ljava/lang/Class;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Class;->getGenericSuperclass()Ljava/lang/reflect/Type;

    move-result-object p1

    instance-of v0, p1, Ljava/lang/reflect/ParameterizedType;

    if-eqz v0, :cond_2

    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {p1}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object p1

    array-length v0, p1

    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_2

    aget-object v2, p1, v1

    instance-of v3, v2, Ljava/lang/Class;

    if-eqz v3, :cond_1

    check-cast v2, Ljava/lang/Class;

    const-class v3, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {v3, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_1

    return-object v2

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method private bZ10K5(Ljava/lang/Class;Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class;",
            "Landroid/view/View;",
            ")TK;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Class;->isMemberClass()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/lang/Class;->getModifiers()I

    move-result v0

    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    aput-object v3, v0, v1

    const-class v1, Landroid/view/View;

    aput-object v1, v0, v2

    invoke-virtual {p1, v0}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p1

    invoke-virtual {p1, v2}, Ljava/lang/reflect/Constructor;->setAccessible(Z)V

    filled-new-array {p0, p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    return-object p1

    :cond_1
    new-array v0, v2, [Ljava/lang/Class;

    const-class v3, Landroid/view/View;

    aput-object v3, v0, v1

    invoke-virtual {p1, v0}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p1

    invoke-virtual {p1, v2}, Ljava/lang/reflect/Constructor;->setAccessible(Z)V

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/reflect/InvocationTargetException;->printStackTrace()V

    goto :goto_1

    :catch_1
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/InstantiationException;->printStackTrace()V

    goto :goto_1

    :catch_2
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/IllegalAccessException;->printStackTrace()V

    goto :goto_1

    :catch_3
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/NoSuchMethodException;->printStackTrace()V

    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private cQhFp5(ILjava/util/List;)I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    add-int/2addr p1, v0

    add-int/lit8 p1, p1, -0x1

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    :goto_1
    if-ltz v0, :cond_2

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    instance-of v2, v2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    if-eqz v2, :cond_1

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    invoke-interface {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->isExpanded()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-direct {p0, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->sxen25(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->getSubItems()Ljava/util/List;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    add-int/lit8 v4, p1, 0x1

    invoke-interface {v3, v4, v2}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    invoke-direct {p0, v4, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->cQhFp5(ILjava/util/List;)I

    move-result v2

    add-int/2addr v1, v2

    :cond_1
    add-int/lit8 v0, v0, -0x1

    add-int/lit8 p1, p1, -0x1

    goto :goto_1

    :cond_2
    return v1
.end method

.method private checkNotNull()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "n97"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private e5oJM4()I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getEmptyViewCount()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_2

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeadAndEmptyEnable:Z

    if-eqz v0, :cond_1

    return v2

    :cond_1
    const/4 v0, -0x1

    return v0

    :cond_2
    return v2
.end method

.method private getItemPosition(Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result p1

    goto :goto_1

    :cond_1
    const/4 p1, -0x1

    :goto_1
    return p1
.end method

.method private hBPmO2(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItem(I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isExpandable(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private hX6h53(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewCount()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItemCount()I

    move-result v0

    iget v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mPreLoadNumber:I

    sub-int/2addr v0, v1

    if-ge p1, v0, :cond_2

    return-void

    :cond_2
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->getLoadMoreStatus()I

    move-result p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_3

    return-void

    :cond_3
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    const/4 v1, 0x2

    invoke-virtual {p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->setLoadMoreStatus(I)V

    iget-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    if-nez p1, :cond_5

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    new-instance v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$7;

    invoke-direct {v0, p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$7;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->post(Ljava/lang/Runnable;)Z

    goto :goto_1

    :cond_4
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mRequestLoadMoreListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;

    invoke-interface {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;->onLoadMoreRequested()V

    :cond_5
    :goto_1
    return-void
.end method

.method private iIlci0(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    :goto_1
    if-ne v0, p1, :cond_2

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyDataSetChanged()V

    :cond_2
    return-void
.end method

.method private jmk9i8(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isUpFetchEnable()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isUpFetching()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    iget v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mStartUpFetchPosition:I

    if-gt p1, v0, :cond_2

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mUpFetchListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$aCIU14;

    if-eqz p1, :cond_2

    invoke-interface {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$aCIU14;->onUpFetch()V

    :cond_2
    :goto_1
    return-void
.end method

.method private lHz8G4(I)I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItem(I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isExpandable(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    invoke-interface {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->isExpanded()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->getSubItems()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_1
    if-ltz v0, :cond_4

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-direct {p0, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItemPosition(Ljava/lang/Object;)I

    move-result v3

    if-gez v3, :cond_2

    goto :goto_2

    :cond_2
    instance-of v2, v2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    if-eqz v2, :cond_3

    invoke-direct {p0, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->lHz8G4(I)I

    move-result v2

    add-int/2addr v1, v2

    :cond_3
    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v2, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    :goto_2
    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_4
    return v1
.end method

.method private ld2EY6(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mRequestLoadMoreListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mNextLoadEnable:Z

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreEnable:Z

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    return-void
.end method

.method private mwxZT7(Landroid/view/ViewGroup;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            ")TK;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->getLayoutId()I

    move-result v0

    invoke-virtual {p0, v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItemView(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->createBaseViewHolder(Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    iget-object v0, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->itemView:Landroid/view/View;

    new-instance v1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$3;

    invoke-direct {v1, p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$3;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p1
.end method

.method private ogqIp5(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p1, :cond_1

    return-void

    :cond_1
    iget-object v0, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->itemView:Landroid/view/View;

    if-nez v0, :cond_2

    return-void

    :cond_2
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getOnItemClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;

    move-result-object v1

    if-eqz v1, :cond_3

    new-instance v1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$5;

    invoke-direct {v1, p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$5;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_3
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getOnItemLongClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;

    move-result-object v1

    if-eqz v1, :cond_4

    new-instance v1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;

    invoke-direct {v1, p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    :cond_4
    return-void
.end method

.method private po1pF2([I)I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, -0x1

    if-eqz p1, :cond_3

    array-length v1, p1

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    array-length v1, p1

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_3

    aget v3, p1, v2

    if-le v3, v0, :cond_2

    move v0, v3

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    :goto_2
    return v0
.end method

.method private qBGP63()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getEmptyViewCount()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_3

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeadAndEmptyEnable:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x2

    :cond_1
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFootAndEmptyEnable:Z

    if-eqz v0, :cond_2

    return v1

    :cond_2
    const/4 v0, -0x1

    return v0

    :cond_3
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method private setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method

.method private sxen25(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_1

    return v0

    :cond_1
    invoke-interface {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->getSubItems()Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_2

    const/4 v0, 0x1

    :cond_2
    return v0
.end method


# virtual methods
.method public add(ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITT;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->addData(ILjava/lang/Object;)V

    return-void
.end method

.method public addData(ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITT;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result p2

    add-int/2addr p1, p2

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemInserted(I)V

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->iIlci0(I)V

    return-void
.end method

.method public addData(ILjava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Collection<",
            "+TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    add-int/2addr p1, v0

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result v0

    invoke-virtual {p0, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRangeInserted(II)V

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p1

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->iIlci0(I)V

    return-void
.end method

.method public addData(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    add-int/2addr p1, v0

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemInserted(I)V

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->iIlci0(I)V

    return-void
.end method

.method public addData(Ljava/util/Collection;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    sub-int/2addr v0, v1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v1

    add-int/2addr v0, v1

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    invoke-virtual {p0, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRangeInserted(II)V

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->iIlci0(I)V

    return-void
.end method

.method public addFooterView(Landroid/view/View;)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, -0x1

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->addFooterView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public addFooterView(Landroid/view/View;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->addFooterView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public addFooterView(Landroid/view/View;II)I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    const/4 v1, -0x1

    const/4 v2, 0x1

    if-nez v0, :cond_2

    new-instance v0, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v0, v3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    const/4 v3, -0x2

    if-ne p3, v2, :cond_1

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    invoke-direct {v0, v1, v3}, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v0}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_1

    :cond_1
    const/4 p3, 0x0

    invoke-virtual {v0, p3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    invoke-direct {v0, v3, v1}, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v0}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_2
    :goto_1
    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p3}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result p3

    if-ltz p2, :cond_3

    if-le p2, p3, :cond_4

    :cond_3
    move p2, p3

    :cond_4
    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p3, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;I)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result p1

    if-ne p1, v2, :cond_5

    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->qBGP63()I

    move-result p1

    if-eq p1, v1, :cond_5

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemInserted(I)V

    :cond_5
    return p2
.end method

.method public addHeaderView(Landroid/view/View;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, -0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->addHeaderView(Landroid/view/View;I)I

    move-result p1

    return p1
.end method

.method public addHeaderView(Landroid/view/View;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->addHeaderView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public addHeaderView(Landroid/view/View;II)I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    const/4 v1, -0x1

    const/4 v2, 0x1

    if-nez v0, :cond_2

    new-instance v0, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v0, v3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    const/4 v3, -0x2

    if-ne p3, v2, :cond_1

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    invoke-direct {v0, v1, v3}, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v0}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_1

    :cond_1
    const/4 p3, 0x0

    invoke-virtual {v0, p3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    invoke-direct {v0, v3, v1}, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v0}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_2
    :goto_1
    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p3}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result p3

    if-ltz p2, :cond_3

    if-le p2, p3, :cond_4

    :cond_3
    move p2, p3

    :cond_4
    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p3, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;I)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result p1

    if-ne p1, v2, :cond_5

    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->e5oJM4()I

    move-result p1

    if-eq p1, v1, :cond_5

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemInserted(I)V

    :cond_5
    return p2
.end method

.method public bindToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "n98"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public collapse(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->collapse(IZZ)I

    move-result p1

    return p1
.end method

.method public collapse(IZ)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->collapse(IZZ)I

    move-result p1

    return p1
.end method

.method public collapse(IZZ)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    sub-int/2addr p1, v0

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->hBPmO2(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->lHz8G4(I)I

    move-result v2

    invoke-interface {v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->setExpanded(Z)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    add-int/2addr p1, v0

    if-eqz p3, :cond_3

    if-eqz p2, :cond_2

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRangeRemoved(II)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyDataSetChanged()V

    :cond_3
    :goto_1
    return v2
.end method

.method protected abstract convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TT;)V"
        }
    .end annotation
.end method

.method protected createBaseViewHolder(Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            ")TK;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_1

    if-eqz v0, :cond_1

    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->bFSja0(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_1

    :cond_1
    if-nez v1, :cond_2

    new-instance v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-direct {v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;-><init>(Landroid/view/View;)V

    goto :goto_2

    :cond_2
    invoke-direct {p0, v1, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->bZ10K5(Ljava/lang/Class;Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object v0

    :goto_2
    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    new-instance v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-direct {v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;-><init>(Landroid/view/View;)V

    :goto_3
    return-object v0
.end method

.method protected createBaseViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "I)TK;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p2, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItemView(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->createBaseViewHolder(Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    return-object p1
.end method

.method public disableLoadMoreIfNotFullPage()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->checkNotNull()V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->disableLoadMoreIfNotFullPage(Landroidx/recyclerview/widget/RecyclerView;)V

    return-void
.end method

.method public disableLoadMoreIfNotFullPage(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setEnableLoadMore(Z)V

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    move-result-object v0

    if-nez v0, :cond_2

    return-void

    :cond_2
    instance-of v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    const-wide/16 v2, 0x32

    if-eqz v1, :cond_3

    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    new-instance v1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$1;

    invoke-direct {v1, p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$1;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroidx/recyclerview/widget/LinearLayoutManager;)V

    invoke-virtual {p1, v1, v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_1

    :cond_3
    instance-of v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    if-eqz v1, :cond_4

    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    new-instance v1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$2;

    invoke-direct {v1, p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$2;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroidx/recyclerview/widget/StaggeredGridLayoutManager;)V

    invoke-virtual {p1, v1, v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_4
    :goto_1
    return-void
.end method

.method public enableLoadMoreEndClick(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEnableLoadMoreEndClick:Z

    return-void
.end method

.method public expand(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->expand(IZZ)I

    move-result p1

    return p1
.end method

.method public expand(IZ)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->expand(IZZ)I

    move-result p1

    return p1
.end method

.method public expand(IZZ)I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    sub-int/2addr p1, v0

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->hBPmO2(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->sxen25(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->setExpanded(Z)V

    return v1

    :cond_2
    invoke-interface {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->isExpanded()Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_3

    invoke-interface {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->getSubItems()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    add-int/lit8 v4, p1, 0x1

    invoke-interface {v2, v4, v1}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    invoke-direct {p0, v4, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->cQhFp5(ILjava/util/List;)I

    move-result v2

    invoke-interface {v0, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->setExpanded(Z)V

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    add-int v1, v2, v0

    :cond_3
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    add-int/2addr p1, v0

    if-eqz p3, :cond_5

    if-eqz p2, :cond_4

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

    add-int/2addr p1, v3

    invoke-virtual {p0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRangeInserted(II)V

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyDataSetChanged()V

    :cond_5
    :goto_1
    return v1
.end method

.method public expandAll(IZ)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    xor-int/2addr p2, v0

    invoke-virtual {p0, p1, v0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->expandAll(IZZ)I

    move-result p1

    return p1
.end method

.method public expandAll(IZZ)I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    sub-int/2addr p1, v0

    add-int/lit8 v0, p1, 0x1

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItem(I)Ljava/lang/Object;

    move-result-object v1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->hBPmO2(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_8

    invoke-direct {p0, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->sxen25(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_5

    :cond_2
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v2

    add-int/2addr v2, p1

    invoke-virtual {p0, v2, v3, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->expand(IZZ)I

    move-result v2

    :goto_2
    iget-object v4, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v0, v4, :cond_5

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItem(I)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p0, v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isExpandable(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v4

    add-int/2addr v4, v0

    invoke-virtual {p0, v4, v3, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->expand(IZZ)I

    move-result v4

    add-int/2addr v2, v4

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_5
    :goto_3
    if-eqz p3, :cond_7

    if-eqz p2, :cond_6

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result p2

    add-int/2addr p1, p2

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRangeInserted(II)V

    goto :goto_4

    :cond_6
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyDataSetChanged()V

    :cond_7
    :goto_4
    return v2

    :cond_8
    :goto_5
    return v3
.end method

.method public expandAll()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v1

    add-int/2addr v0, v1

    :goto_1
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v1

    if-lt v0, v1, :cond_1

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->expandAll(IZZ)I

    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public getData()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    return-object v0
.end method

.method protected getDefItemViewType(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mMultiTypeDelegate:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-virtual {v0, v1, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->getDefItemViewType(Ljava/util/List;I)I

    move-result p1

    return p1

    :cond_1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->getItemViewType(I)I

    move-result p1

    return p1
.end method

.method public getEmptyView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEmptyLayout:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method public getEmptyViewCount()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEmptyLayout:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getChildCount()I

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mIsUseEmpty:Z

    if-nez v0, :cond_2

    return v1

    :cond_2
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-eqz v0, :cond_3

    return v1

    :cond_3
    const/4 v0, 0x1

    return v0

    :cond_4
    :goto_1
    return v1
.end method

.method public getFooterLayout()Landroid/widget/LinearLayout;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    return-object v0
.end method

.method public getFooterLayoutCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    :goto_1
    const/4 v0, 0x0

    return v0
.end method

.method public getFooterViewsCount()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getFooterLayoutCount()I

    move-result v0

    return v0
.end method

.method public getHeaderLayout()Landroid/widget/LinearLayout;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    return-object v0
.end method

.method public getHeaderLayoutCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    :goto_1
    const/4 v0, 0x0

    return v0
.end method

.method public getHeaderViewsCount()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_1

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getItemCount()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getEmptyViewCount()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeadAndEmptyEnable:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x2

    :cond_1
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFootAndEmptyEnable:Z

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getFooterLayoutCount()I

    move-result v0

    if-eqz v0, :cond_3

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/2addr v0, v1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getFooterLayoutCount()I

    move-result v1

    add-int/2addr v0, v1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewCount()I

    move-result v1

    add-int/2addr v1, v0

    :cond_3
    :goto_1
    return v1
.end method

.method public getItemId(I)J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    int-to-long v0, p1

    return-wide v0
.end method

.method protected getItemView(ILandroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLayoutInflater:Landroid/view/LayoutInflater;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public getItemViewType(I)I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getEmptyViewCount()I

    move-result v0

    const/16 v1, 0x111

    const/16 v2, 0x333

    const/4 v3, 0x1

    if-ne v0, v3, :cond_7

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeadAndEmptyEnable:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    if-eqz v0, :cond_1

    move v0, v3

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const/16 v4, 0x555

    if-eqz p1, :cond_5

    if-eq p1, v3, :cond_3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_2

    return v4

    :cond_2
    return v2

    :cond_3
    if-eqz v0, :cond_4

    return v4

    :cond_4
    return v2

    :cond_5
    if-eqz v0, :cond_6

    return v1

    :cond_6
    return v4

    :cond_7
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    if-ge p1, v0, :cond_8

    return v1

    :cond_8
    sub-int/2addr p1, v0

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_9

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getDefItemViewType(I)I

    move-result p1

    return p1

    :cond_9
    sub-int/2addr p1, v0

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getFooterLayoutCount()I

    move-result v0

    if-ge p1, v0, :cond_a

    return v2

    :cond_a
    const/16 p1, 0x222

    return p1
.end method

.method public getLoadMoreViewCount()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mRequestLoadMoreListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreEnable:Z

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mNextLoadEnable:Z

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->isLoadEndMoreGone()Z

    move-result v0

    if-eqz v0, :cond_2

    return v1

    :cond_2
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_3

    return v1

    :cond_3
    const/4 v0, 0x1

    return v0

    :cond_4
    :goto_1
    return v1
.end method

.method public getLoadMoreViewPosition()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/2addr v0, v1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getFooterLayoutCount()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public getMultiTypeDelegate()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7<",
            "TT;>;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mMultiTypeDelegate:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;

    return-object v0
.end method

.method public final getOnItemChildClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOnItemChildClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;

    return-object v0
.end method

.method public final getOnItemChildLongClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOnItemChildLongClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;

    return-object v0
.end method

.method public final getOnItemClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOnItemClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;

    return-object v0
.end method

.method public final getOnItemLongClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOnItemLongClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;

    return-object v0
.end method

.method public getParentPosition(Ljava/lang/Object;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItemPosition(Ljava/lang/Object;)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    return v1

    :cond_1
    instance-of v2, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    if-eqz v2, :cond_2

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    invoke-interface {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->getLevel()I

    move-result p1

    goto :goto_1

    :cond_2
    const p1, 0x7fffffff

    :goto_1
    if-nez p1, :cond_3

    return v0

    :cond_3
    if-ne p1, v1, :cond_4

    return v1

    :cond_4
    :goto_2
    if-ltz v0, :cond_6

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    if-eqz v3, :cond_5

    check-cast v2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    invoke-interface {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->getLevel()I

    move-result v3

    if-ltz v3, :cond_5

    invoke-interface {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;->getLevel()I

    move-result v2

    if-ge v2, p1, :cond_5

    return v0

    :cond_5
    add-int/lit8 v0, v0, -0x1

    goto :goto_2

    :cond_6
    return v1
.end method

.method protected getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mRecyclerView:Landroidx/recyclerview/widget/RecyclerView;

    return-object v0
.end method

.method public getViewByPosition(II)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->checkNotNull()V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object v0

    invoke-virtual {p0, v0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getViewByPosition(Landroidx/recyclerview/widget/RecyclerView;II)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public getViewByPosition(Landroidx/recyclerview/widget/RecyclerView;II)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_1

    return-object v0

    :cond_1
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->findViewHolderForLayoutPosition(I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;

    move-result-object p1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    if-nez p1, :cond_2

    return-object v0

    :cond_2
    invoke-virtual {p1, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public isExpandable(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    instance-of p1, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/ve1Pn4;

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method public isFirstOnly(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFirstOnlyEnable:Z

    return-void
.end method

.method protected isFixedViewType(I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x555

    if-eq p1, v0, :cond_2

    const/16 v0, 0x111

    if-eq p1, v0, :cond_2

    const/16 v0, 0x333

    if-eq p1, v0, :cond_2

    const/16 v0, 0x222

    if-ne p1, v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p1, 0x1

    :goto_2
    return p1
.end method

.method public isFooterViewAsFlow()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->footerViewAsFlow:Z

    return v0
.end method

.method public isHeaderViewAsFlow()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->headerViewAsFlow:Z

    return v0
.end method

.method public isLoadMoreEnable()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreEnable:Z

    return v0
.end method

.method public isLoading()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    return v0
.end method

.method public isUpFetchEnable()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mUpFetchEnable:Z

    return v0
.end method

.method public isUpFetching()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mUpFetching:Z

    return v0
.end method

.method public isUseEmpty(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mIsUseEmpty:Z

    return-void
.end method

.method public loadMoreComplete()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewCount()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mNextLoadEnable:Z

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {v1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->setLoadMoreStatus(I)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewPosition()I

    move-result v0

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

    return-void
.end method

.method public loadMoreEnd()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->loadMoreEnd(Z)V

    return-void
.end method

.method public loadMoreEnd(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewCount()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mNextLoadEnable:Z

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->setLoadMoreEndGone(Z)V

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewPosition()I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRemoved(I)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->setLoadMoreStatus(I)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewPosition()I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

    :goto_1
    return-void
.end method

.method public loadMoreFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewCount()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->setLoadMoreStatus(I)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewPosition()I

    move-result v0

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

    return-void
.end method

.method public notifyLoadMoreToLoading()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->getLoadMoreStatus()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->setLoadMoreStatus(I)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewPosition()I

    move-result v0

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

    return-void
.end method

.method public onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    move-result-object p1

    instance-of v0, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/recyclerview/widget/GridLayoutManager;

    new-instance v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;

    invoke-direct {v0, p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroidx/recyclerview/widget/GridLayoutManager;)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/GridLayoutManager;->setSpanSizeLookup(Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->onBindViewHolder(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;I)V

    return-void
.end method

.method public onBindViewHolder(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->jmk9i8(I)V

    invoke-direct {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->hX6h53(I)V

    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getItemViewType()I

    move-result v0

    if-eqz v0, :cond_2

    const/16 v1, 0x111

    if-eq v0, v1, :cond_3

    const/16 v1, 0x222

    if-eq v0, v1, :cond_1

    const/16 v1, 0x333

    if-eq v0, v1, :cond_3

    const/16 v1, 0x555

    if-eq v0, v1, :cond_3

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    sub-int/2addr p2, v0

    invoke-virtual {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItem(I)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {p2, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    sub-int/2addr p2, v0

    invoke-virtual {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItem(I)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Ljava/lang/Object;)V

    :cond_3
    :goto_1
    return-void
.end method

.method protected onCreateDefViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "I)TK;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLayoutResId:I

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mMultiTypeDelegate:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;

    if-eqz v1, :cond_1

    invoke-virtual {v1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->getLayoutId(I)I

    move-result v0

    :cond_1
    invoke-virtual {p0, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->createBaseViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->onCreateViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    return-object p1
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "I)TK;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mContext:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLayoutInflater:Landroid/view/LayoutInflater;

    const/16 v0, 0x111

    if-eq p2, v0, :cond_4

    const/16 v0, 0x222

    if-eq p2, v0, :cond_3

    const/16 v0, 0x333

    if-eq p2, v0, :cond_2

    const/16 v0, 0x555

    if-eq p2, v0, :cond_1

    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->onCreateDefViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->ogqIp5(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEmptyLayout:Landroid/widget/FrameLayout;

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->createBaseViewHolder(Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->createBaseViewHolder(Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    goto :goto_1

    :cond_3
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mwxZT7(Landroid/view/ViewGroup;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    goto :goto_1

    :cond_4
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->createBaseViewHolder(Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    :goto_1
    invoke-virtual {p1, p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setAdapter(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    return-object p1
.end method

.method public bridge synthetic onViewAttachedToWindow(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->onViewAttachedToWindow(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V

    return-void
.end method

.method public onViewAttachedToWindow(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->onViewAttachedToWindow(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V

    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getItemViewType()I

    move-result v0

    const/16 v1, 0x555

    if-eq v0, v1, :cond_2

    const/16 v1, 0x111

    if-eq v0, v1, :cond_2

    const/16 v1, 0x333

    if-eq v0, v1, :cond_2

    const/16 v1, 0x222

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->addAnimation(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V

    goto :goto_2

    :cond_2
    :goto_1
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setFullSpan(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V

    :goto_2
    return-void
.end method

.method public openLoadAnimation()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOpenAnimationEnable:Z

    return-void
.end method

.method public openLoadAnimation(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOpenAnimationEnable:Z

    const/4 v1, 0x0

    iput-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mCustomAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    if-eq p1, v0, :cond_5

    const/4 v0, 0x2

    if-eq p1, v0, :cond_4

    const/4 v0, 0x3

    if-eq p1, v0, :cond_3

    const/4 v0, 0x4

    if-eq p1, v0, :cond_2

    const/4 v0, 0x5

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/k6MAp1;

    invoke-direct {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/k6MAp1;-><init>()V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSelectAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    goto :goto_1

    :cond_2
    new-instance p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/a3dXE2;

    invoke-direct {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/a3dXE2;-><init>()V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSelectAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    goto :goto_1

    :cond_3
    new-instance p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/jj7Hu3;

    invoke-direct {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/jj7Hu3;-><init>()V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSelectAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    goto :goto_1

    :cond_4
    new-instance p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/cymLJ7;

    invoke-direct {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/cymLJ7;-><init>()V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSelectAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    goto :goto_1

    :cond_5
    new-instance p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/xfLjM4;

    invoke-direct {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/xfLjM4;-><init>()V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSelectAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    :goto_1
    return-void
.end method

.method public openLoadAnimation(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOpenAnimationEnable:Z

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mCustomAnimation:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;

    return-void
.end method

.method public remove(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    add-int/2addr p1, v0

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRemoved(I)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->iIlci0(I)V

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    sub-int/2addr v0, p1

    invoke-virtual {p0, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRangeChanged(II)V

    return-void
.end method

.method public removeAllFooterView()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getFooterLayoutCount()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->qBGP63()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_2

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRemoved(I)V

    :cond_2
    return-void
.end method

.method public removeAllHeaderView()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->e5oJM4()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_2

    invoke-virtual {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRemoved(I)V

    :cond_2
    return-void
.end method

.method public removeFooterView(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getFooterLayoutCount()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->removeView(Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result p1

    if-nez p1, :cond_2

    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->qBGP63()I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_2

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRemoved(I)V

    :cond_2
    return-void
.end method

.method public removeHeaderView(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->removeView(Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result p1

    if-nez p1, :cond_2

    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->e5oJM4()I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_2

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRemoved(I)V

    :cond_2
    return-void
.end method

.method public replaceData(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    if-eq p1, v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyDataSetChanged()V

    return-void
.end method

.method public setAutoLoadMoreSize(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setPreLoadNumber(I)V

    return-void
.end method

.method public setData(ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITT;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result p2

    add-int/2addr p1, p2

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

    return-void
.end method

.method public setDuration(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mDuration:I

    return-void
.end method

.method public setEmptyView(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->checkNotNull()V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setEmptyView(ILandroid/view/ViewGroup;)V

    return-void
.end method

.method public setEmptyView(ILandroid/view/ViewGroup;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setEmptyView(Landroid/view/View;)V

    return-void
.end method

.method public setEmptyView(Landroid/view/View;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEmptyLayout:Landroid/widget/FrameLayout;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_2

    new-instance v0, Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v0, v3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEmptyLayout:Landroid/widget/FrameLayout;

    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    const/4 v3, -0x1

    invoke-direct {v0, v3, v3}, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;-><init>(II)V

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    if-eqz v3, :cond_1

    iget v4, v3, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput v4, v0, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;->width:I

    iget v3, v3, Landroid/view/ViewGroup$LayoutParams;->height:I

    iput v3, v0, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;->height:I

    :cond_1
    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEmptyLayout:Landroid/widget/FrameLayout;

    invoke-virtual {v3, v0}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    move v0, v1

    goto :goto_1

    :cond_2
    move v0, v2

    :goto_1
    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEmptyLayout:Landroid/widget/FrameLayout;

    invoke-virtual {v3}, Landroid/widget/FrameLayout;->removeAllViews()V

    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mEmptyLayout:Landroid/widget/FrameLayout;

    invoke-virtual {v3, p1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    iput-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mIsUseEmpty:Z

    if-eqz v0, :cond_4

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getEmptyViewCount()I

    move-result p1

    if-ne p1, v1, :cond_4

    iget-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeadAndEmptyEnable:Z

    if-eqz p1, :cond_3

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    move v1, v2

    :goto_2
    invoke-virtual {p0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemInserted(I)V

    :cond_4
    return-void
.end method

.method public setEnableLoadMore(Z)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewCount()I

    move-result v0

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreEnable:Z

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewCount()I

    move-result p1

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    if-nez p1, :cond_2

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewPosition()I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRemoved(I)V

    goto :goto_1

    :cond_1
    if-ne p1, v1, :cond_2

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->setLoadMoreStatus(I)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getLoadMoreViewPosition()I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemInserted(I)V

    :cond_2
    :goto_1
    return-void
.end method

.method public setFooterView(Landroid/view/View;)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setFooterView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public setFooterView(Landroid/view/View;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setFooterView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public setFooterView(Landroid/view/View;II)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    if-gt v0, p2, :cond_1

    goto :goto_1

    :cond_1
    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p3, p2}, Landroid/widget/LinearLayout;->removeViewAt(I)V

    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFooterLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p3, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;I)V

    return p2

    :cond_2
    :goto_1
    invoke-virtual {p0, p1, p2, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->addFooterView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public setFooterViewAsFlow(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->footerViewAsFlow:Z

    return-void
.end method

.method protected setFullSpan(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LayoutParams;

    if-eqz v0, :cond_1

    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LayoutParams;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LayoutParams;->setFullSpan(Z)V

    :cond_1
    return-void
.end method

.method public setHeaderAndEmpty(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setHeaderFooterEmpty(ZZ)V

    return-void
.end method

.method public setHeaderFooterEmpty(ZZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeadAndEmptyEnable:Z

    iput-boolean p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mFootAndEmptyEnable:Z

    return-void
.end method

.method public setHeaderView(Landroid/view/View;)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setHeaderView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public setHeaderView(Landroid/view/View;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setHeaderView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public setHeaderView(Landroid/view/View;II)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    if-gt v0, p2, :cond_1

    goto :goto_1

    :cond_1
    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p3, p2}, Landroid/widget/LinearLayout;->removeViewAt(I)V

    iget-object p3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mHeaderLayout:Landroid/widget/LinearLayout;

    invoke-virtual {p3, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;I)V

    return p2

    :cond_2
    :goto_1
    invoke-virtual {p0, p1, p2, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->addHeaderView(Landroid/view/View;II)I

    move-result p1

    return p1
.end method

.method public setHeaderViewAsFlow(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->headerViewAsFlow:Z

    return-void
.end method

.method public setLoadMoreView(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    return-void
.end method

.method public setMultiTypeDelegate(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mMultiTypeDelegate:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;

    return-void
.end method

.method public setNewData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p1, :cond_1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    :cond_1
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mData:Ljava/util/List;

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mRequestLoadMoreListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mNextLoadEnable:Z

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreEnable:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoading:Z

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLoadMoreView:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;

    invoke-virtual {v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->setLoadMoreStatus(I)V

    :cond_2
    const/4 p1, -0x1

    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLastPosition:I

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyDataSetChanged()V

    return-void
.end method

.method public setNotDoAnimationCount(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mLastPosition:I

    return-void
.end method

.method public setOnItemChildClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOnItemChildClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;

    return-void
.end method

.method public setOnItemChildLongClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOnItemChildLongClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;

    return-void
.end method

.method public setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOnItemClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;

    return-void
.end method

.method public setOnItemLongClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mOnItemLongClickListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;

    return-void
.end method

.method public setOnLoadMoreListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->ld2EY6(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;)V

    return-void
.end method

.method public setOnLoadMoreListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->ld2EY6(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    if-nez p1, :cond_1

    invoke-direct {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    :cond_1
    return-void
.end method

.method public setPreLoadNumber(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    if-le p1, v0, :cond_1

    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mPreLoadNumber:I

    :cond_1
    return-void
.end method

.method public setSpanSizeLookup(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mSpanSizeLookup:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;

    return-void
.end method

.method public setStartUpFetchPosition(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mStartUpFetchPosition:I

    return-void
.end method

.method public setUpFetchEnable(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mUpFetchEnable:Z

    return-void
.end method

.method public setUpFetchListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$aCIU14;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mUpFetchListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$aCIU14;

    return-void
.end method

.method public setUpFetching(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mUpFetching:Z

    return-void
.end method

.method protected startAnim(Landroid/animation/Animator;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mDuration:I

    int-to-long v0, p2

    invoke-virtual {p1, v0, v1}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    move-result-object p2

    invoke-virtual {p2}, Landroid/animation/Animator;->start()V

    iget-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->mInterpolator:Landroid/view/animation/Interpolator;

    invoke-virtual {p1, p2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    return-void
.end method
