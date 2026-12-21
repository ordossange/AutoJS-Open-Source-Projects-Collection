.class LvUK9P3/pSurk4/fT7l43/x44aa6$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/pSurk4/fT7l43/x44aa6;->show(Ljava/lang/String;Landroid/graphics/drawable/Drawable;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/pSurk4/fT7l43/x44aa6;


# direct methods
.method constructor <init>(LvUK9P3/pSurk4/fT7l43/x44aa6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6$1;->this$0:LvUK9P3/pSurk4/fT7l43/x44aa6;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6$1;->this$0:LvUK9P3/pSurk4/fT7l43/x44aa6;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/x44aa6;->dismiss()V

    return-void
.end method
