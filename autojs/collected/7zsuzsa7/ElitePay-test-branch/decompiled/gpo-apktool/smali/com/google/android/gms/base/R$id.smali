.class public final Lcom/google/android/gms/base/R$id;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/gms/base/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "id"
.end annotation


# static fields
.field public static final adjust_height:I = 0x7f090062

.field public static final adjust_width:I = 0x7f090063

.field public static final auto:I = 0x7f090078

.field public static final dark:I = 0x7f0900e7

.field public static final icon_only:I = 0x7f09019d

.field public static final light:I = 0x7f0902a1

.field public static final none:I = 0x7f090388

.field public static final standard:I = 0x7f0904dc

.field public static final wide:I = 0x7f090687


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
