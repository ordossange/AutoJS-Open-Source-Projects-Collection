.class final Landroidx/emoji2/text/EmojiProcessor$CodepointIndexFinder;
.super Ljava/lang/Object;
.source "EmojiProcessor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/EmojiProcessor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "CodepointIndexFinder"
.end annotation


# static fields
.field private static final INVALID_INDEX:I = -0x1


# direct methods
.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 708
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static findIndexBackward(Ljava/lang/CharSequence;II)I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 725
    :goto_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, -0x1

    if-ltz p1, :cond_a

    if-ge v0, p1, :cond_1

    goto :goto_3

    :cond_1
    if-gez p2, :cond_2

    return v1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    move v2, v0

    :goto_2
    if-nez p2, :cond_3

    return p1

    :cond_3
    add-int/lit8 p1, p1, -0x1

    if-gez p1, :cond_5

    if-eqz v2, :cond_4

    return v1

    :cond_4
    return v0

    .line 746
    :cond_5
    invoke-interface {p0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    if-eqz v2, :cond_7

    .line 748
    invoke-static {v3}, Ljava/lang/Character;->isHighSurrogate(C)Z

    move-result v2

    if-nez v2, :cond_6

    return v1

    :cond_6
    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    .line 755
    :cond_7
    invoke-static {v3}, Ljava/lang/Character;->isSurrogate(C)Z

    move-result v4

    if-nez v4, :cond_8

    add-int/lit8 p2, p2, -0x1

    goto :goto_2

    .line 759
    :cond_8
    invoke-static {v3}, Ljava/lang/Character;->isHighSurrogate(C)Z

    move-result v2

    if-eqz v2, :cond_9

    return v1

    :cond_9
    const/4 v2, 0x1

    goto :goto_2

    :cond_a
    :goto_3
    return v1
.end method

.method static findIndexForward(Ljava/lang/CharSequence;II)I
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 781
    :goto_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, -0x1

    if-ltz p1, :cond_a

    if-ge v0, p1, :cond_1

    goto :goto_3

    :cond_1
    if-gez p2, :cond_2

    return v1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    move v3, v2

    :goto_2
    if-nez p2, :cond_3

    return p1

    :cond_3
    if-lt p1, v0, :cond_5

    if-eqz v3, :cond_4

    return v1

    :cond_4
    return v0

    .line 802
    :cond_5
    invoke-interface {p0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    if-eqz v3, :cond_7

    .line 804
    invoke-static {v4}, Ljava/lang/Character;->isLowSurrogate(C)Z

    move-result v3

    if-nez v3, :cond_6

    return v1

    :cond_6
    add-int/lit8 p2, p2, -0x1

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    .line 812
    :cond_7
    invoke-static {v4}, Ljava/lang/Character;->isSurrogate(C)Z

    move-result v5

    if-nez v5, :cond_8

    add-int/lit8 p2, p2, -0x1

    add-int/lit8 p1, p1, 0x1

    goto :goto_2

    .line 817
    :cond_8
    invoke-static {v4}, Ljava/lang/Character;->isLowSurrogate(C)Z

    move-result v3

    if-eqz v3, :cond_9

    return v1

    :cond_9
    add-int/lit8 p1, p1, 0x1

    const/4 v3, 0x1

    goto :goto_2

    :cond_a
    :goto_3
    return v1
.end method
