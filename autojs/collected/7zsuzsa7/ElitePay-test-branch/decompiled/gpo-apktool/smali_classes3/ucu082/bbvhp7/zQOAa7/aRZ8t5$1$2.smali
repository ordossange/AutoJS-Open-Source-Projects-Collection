.class Lucu082/bbvhp7/zQOAa7/aRZ8t5$1$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lucu082/bbvhp7/zQOAa7/aRZ8t5$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lucu082/bbvhp7/zQOAa7/aRZ8t5$1;

.field final synthetic val$weakUsedActivity:Ljava/lang/ref/WeakReference;


# direct methods
.method constructor <init>(Lucu082/bbvhp7/zQOAa7/aRZ8t5$1;Ljava/lang/ref/WeakReference;)V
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
    iput-object p1, p0, Lucu082/bbvhp7/zQOAa7/aRZ8t5$1$2;->this$0:Lucu082/bbvhp7/zQOAa7/aRZ8t5$1;

    iput-object p2, p0, Lucu082/bbvhp7/zQOAa7/aRZ8t5$1$2;->val$weakUsedActivity:Ljava/lang/ref/WeakReference;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lucu082/bbvhp7/zQOAa7/aRZ8t5;->-$$iiRPU3$hyYMy3()Ljava/util/Set;

    move-result-object p2

    iget-object v0, p0, Lucu082/bbvhp7/zQOAa7/aRZ8t5$1$2;->val$weakUsedActivity:Ljava/lang/ref/WeakReference;

    invoke-interface {p2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Lucu082/bbvhp7/zQOAa7/aRZ8t5$1$2;->this$0:Lucu082/bbvhp7/zQOAa7/aRZ8t5$1;

    iget-wide v0, p2, Lucu082/bbvhp7/zQOAa7/aRZ8t5$1;->val$finalUserData:J

    const/4 p2, 0x0

    const-string v2, "DnEX"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p2, v2, v0, v1}, Lucu082/bbvhp7/ptVfJ6/xl0hF7;->qo8qK6(ZLjava/lang/String;J)V

    invoke-static {}, Lucu082/bbvhp7/zQOAa7/aRZ8t5;->-$$iiRPU3$hyYMy3()Ljava/util/Set;

    move-result-object p2

    iget-object v0, p0, Lucu082/bbvhp7/zQOAa7/aRZ8t5$1$2;->val$weakUsedActivity:Ljava/lang/ref/WeakReference;

    invoke-interface {p2, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    :cond_1
    invoke-interface {p1}, Landroid/content/DialogInterface;->cancel()V

    return-void
.end method
