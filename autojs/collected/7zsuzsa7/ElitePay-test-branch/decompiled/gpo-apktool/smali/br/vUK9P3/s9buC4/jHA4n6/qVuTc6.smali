.class public Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;
.super Ljava/lang/Object;
.source "Range.java"


# instance fields
.field private end:I

.field private start:I


# direct methods
.method constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 7
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->start:I

    .line 9
    iput v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->end:I

    return-void
.end method


# virtual methods
.method public getEnd()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 21
    :goto_0
    iget v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->end:I

    return v0
.end method

.method public getStart()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 13
    :goto_0
    iget v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->start:I

    return v0
.end method

.method public setEnd(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 25
    :goto_0
    iput p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->end:I

    return-void
.end method

.method public setStart(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 17
    :goto_0
    iput p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->start:I

    return-void
.end method
