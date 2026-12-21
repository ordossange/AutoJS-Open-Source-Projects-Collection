.class public LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;
.super Landroid/widget/TextView;

# interfaces
.implements LvUK9P3/vj/teUXU7/daLbx7/o5QsX4;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;
    }
.end annotation


# static fields
.field private static final RUNNING:I = 0x1

.field private static final STOPPED:I

.field static final sizeTable:[I


# instance fields
.field private duration:J

.field private flags:Z

.field private fromNumber:F

.field private mEndListener:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

.field private mPlayingState:I

.field private number:F

.field private numberType:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0xa

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->sizeTable:[I

    return-void

    nop

    :array_0
    .array-data 4
        0x9
        0x63
        0x3e7
        0x270f
        0x1869f
        0xf423f
        0x98967f
        0x5f5e0ff
        0x3b9ac9ff
        0x7fffffff
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mPlayingState:I

    const-wide/16 v0, 0x3e8

    iput-wide v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->duration:J

    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->numberType:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->flags:Z

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mEndListener:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mPlayingState:I

    const-wide/16 p1, 0x3e8

    iput-wide p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->duration:J

    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->numberType:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->flags:Z

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mEndListener:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mPlayingState:I

    const-wide/16 p1, 0x3e8

    iput-wide p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->duration:J

    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->numberType:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->flags:Z

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mEndListener:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->flags:Z

    return p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->number:F

    return p0
.end method

.method static synthetic access$202(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mPlayingState:I

    return p1
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mEndListener:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    return-object p0
.end method

.method private gcbwp9()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->fromNumber:F

    float-to-int v0, v0

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->number:F

    float-to-int v1, v1

    filled-new-array {v0, v1}, [I

    move-result-object v0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object v0

    iget-wide v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->duration:J

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance v1, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$2;-><init>(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method

.method private k6daI5()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->fromNumber:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->number:F

    const/4 v2, 0x2

    new-array v2, v2, [F

    const/4 v3, 0x0

    aput v0, v2, v3

    const/4 v0, 0x1

    aput v1, v2, v0

    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    iget-wide v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->duration:J

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance v1, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;-><init>(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method

.method static nwVv57(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    :goto_1
    sget-object v1, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->sizeTable:[I

    aget v1, v1, v0

    if-gt p0, v1, :cond_1

    add-int/lit8 v0, v0, 0x1

    return v0

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1
.end method


# virtual methods
.method public isRunning()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mPlayingState:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    return v1
.end method

.method protected onFinishInflate()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/widget/TextView;->onFinishInflate()V

    return-void
.end method

.method public setDuration(J)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->duration:J

    return-object p0
.end method

.method public setOnEnd(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mEndListener:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    return-void
.end method

.method public start()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->isRunning()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->mPlayingState:I

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->numberType:I

    if-ne v1, v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->gcbwp9()V

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->k6daI5()V

    :cond_2
    :goto_1
    return-void
.end method

.method public withNumber(F)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(F)V

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->number:F

    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->numberType:I

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->fromNumber:F

    return-object p0
.end method

.method public withNumber(FZ)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->number:F

    iput-boolean p2, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->flags:Z

    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->numberType:I

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->fromNumber:F

    return-object p0
.end method

.method public withNumber(I)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    int-to-float p1, p1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->number:F

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->numberType:I

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->fromNumber:F

    return-object p0
.end method
