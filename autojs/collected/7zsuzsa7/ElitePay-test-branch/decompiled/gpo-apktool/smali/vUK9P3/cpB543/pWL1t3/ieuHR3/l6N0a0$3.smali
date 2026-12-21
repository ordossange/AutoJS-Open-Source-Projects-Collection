.class LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->showLocationPermissionDialog(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;

.field final synthetic val$activity:Landroid/app/Activity;


# direct methods
.method constructor <init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;Landroid/app/Activity;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$3;->this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;

    iput-object p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$3;->val$activity:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$3;->val$activity:Landroid/app/Activity;

    invoke-virtual {p2}, Landroid/app/Activity;->finishAffinity()V

    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method
