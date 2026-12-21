.class public Landroidx/emoji2/text/EmojiDefaults;
.super Ljava/lang/Object;
.source "EmojiDefaults.java"


# static fields
.field public static final MAX_EMOJI_COUNT:I = 0x7fffffff


# direct methods
.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 29
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
