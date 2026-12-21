.class public final Ljp/wasabeef/recyclerview/R$dimen;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljp/wasabeef/recyclerview/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "dimen"
.end annotation


# static fields
.field public static final item_touch_helper_max_drag_scroll_per_frame:I = 0x7f0600ab

.field public static final item_touch_helper_swipe_escape_max_velocity:I = 0x7f0600ac

.field public static final item_touch_helper_swipe_escape_velocity:I = 0x7f0600ad


# direct methods
.method private constructor <init>()V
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
