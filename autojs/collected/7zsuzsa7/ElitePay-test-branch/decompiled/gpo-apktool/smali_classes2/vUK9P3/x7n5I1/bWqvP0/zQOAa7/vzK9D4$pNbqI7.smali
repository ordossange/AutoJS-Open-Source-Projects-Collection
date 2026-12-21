.class public LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vzK9D4$pNbqI7;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vzK9D4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "pNbqI7"
.end annotation


# instance fields
.field public errorMsg:Ljava/lang/String;

.field public result:I

.field public successMsg:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vzK9D4$pNbqI7;->result:I

    iput-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vzK9D4$pNbqI7;->successMsg:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vzK9D4$pNbqI7;->errorMsg:Ljava/lang/String;

    return-void
.end method
