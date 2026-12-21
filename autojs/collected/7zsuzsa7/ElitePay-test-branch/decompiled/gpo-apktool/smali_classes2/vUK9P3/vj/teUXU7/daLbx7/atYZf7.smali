.class public LvUK9P3/vj/teUXU7/daLbx7/atYZf7;
.super Landroid/widget/RelativeLayout;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;
    }
.end annotation


# static fields
.field public static final KEYBOARD_STATE_HIDE:B = -0x2t

.field public static final KEYBOARD_STATE_INIT:B = -0x1t

.field public static final KEYBOARD_STATE_SHOW:B = -0x3t

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private mHasInit:Z

.field private mHasKeyboard:Z

.field private mHeight:I

.field private onKeyboardStateChangedListener:LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDLT"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasInit:Z

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasKeyboard:Z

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
    invoke-direct {p0, p1, p2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasInit:Z

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasKeyboard:Z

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
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasInit:Z

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasKeyboard:Z

    return-void
.end method


# virtual methods
.method protected onLayout(ZIIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super/range {p0 .. p5}, Landroid/widget/RelativeLayout;->onLayout(ZIIII)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->TAG:Ljava/lang/String;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "DDLY"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-boolean p2, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasInit:Z

    const/4 p3, 0x1

    if-nez p2, :cond_1

    iput-boolean p3, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasInit:Z

    iput p5, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHeight:I

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p4, "DDLE"

    invoke-static/range {p4 .. p4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->onKeyboardStateChangedListener:LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;

    if-eqz p1, :cond_3

    const/4 p2, -0x1

    invoke-interface {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;->onKeyboardStateChanged(I)V

    goto :goto_1

    :cond_1
    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHeight:I

    if-ge p1, p5, :cond_2

    move p1, p5

    :cond_2
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHeight:I

    :cond_3
    :goto_1
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasInit:Z

    if-eqz p1, :cond_4

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHeight:I

    if-le p1, p5, :cond_4

    iput-boolean p3, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasKeyboard:Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->onKeyboardStateChangedListener:LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;

    if-eqz p1, :cond_4

    const/4 p2, -0x3

    invoke-interface {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;->onKeyboardStateChanged(I)V

    :cond_4
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasInit:Z

    if-eqz p1, :cond_5

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasKeyboard:Z

    if-eqz p1, :cond_5

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHeight:I

    if-ne p1, p5, :cond_5

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->mHasKeyboard:Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->onKeyboardStateChangedListener:LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;

    if-eqz p1, :cond_5

    const/4 p2, -0x2

    invoke-interface {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;->onKeyboardStateChanged(I)V

    :cond_5
    return-void
.end method

.method public setOnKeyboardStateChangedListener(LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->onKeyboardStateChangedListener:LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;

    return-void
.end method
