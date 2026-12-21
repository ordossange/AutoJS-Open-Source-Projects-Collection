.class Lme/acTbh1/pJPvL9/yGavH8$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/ComponentCallbacks;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lme/acTbh1/pJPvL9/yGavH8;->init(Landroid/app/Application;ZLme/acTbh1/pJPvL9/p4I1X0;)Lme/acTbh1/pJPvL9/yGavH8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lme/acTbh1/pJPvL9/yGavH8;

.field final synthetic val$application:Landroid/app/Application;


# direct methods
.method constructor <init>(Lme/acTbh1/pJPvL9/yGavH8;Landroid/app/Application;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, Lme/acTbh1/pJPvL9/yGavH8$1;->this$0:Lme/acTbh1/pJPvL9/yGavH8;

    iput-object p2, p0, Lme/acTbh1/pJPvL9/yGavH8$1;->val$application:Landroid/app/Application;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_3

    iget v0, p1, Landroid/content/res/Configuration;->fontScale:F

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-lez v0, :cond_1

    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8$1;->this$0:Lme/acTbh1/pJPvL9/yGavH8;

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->scaledDensity:F

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/yGavH8;->access$002(Lme/acTbh1/pJPvL9/yGavH8;F)F

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Dn8o"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lme/acTbh1/pJPvL9/yGavH8$1;->this$0:Lme/acTbh1/pJPvL9/yGavH8;

    invoke-static {v1}, Lme/acTbh1/pJPvL9/yGavH8;->access$000(Lme/acTbh1/pJPvL9/yGavH8;)F

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "Dn8i"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->d(Ljava/lang/String;)V

    :cond_1
    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8$1;->this$0:Lme/acTbh1/pJPvL9/yGavH8;

    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne p1, v2, :cond_2

    move p1, v2

    goto :goto_1

    :cond_2
    move p1, v1

    :goto_1
    invoke-static {v0, p1}, Lme/acTbh1/pJPvL9/yGavH8;->access$102(Lme/acTbh1/pJPvL9/yGavH8;Z)Z

    iget-object p1, p0, Lme/acTbh1/pJPvL9/yGavH8$1;->val$application:Landroid/app/Application;

    invoke-static {p1}, Lme/acTbh1/pJPvL9/zQOAa7/lEq6z6;->qgBP40(Landroid/content/Context;)[I

    move-result-object p1

    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8$1;->this$0:Lme/acTbh1/pJPvL9/yGavH8;

    aget v1, p1, v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/yGavH8;->access$202(Lme/acTbh1/pJPvL9/yGavH8;I)I

    iget-object v0, p0, Lme/acTbh1/pJPvL9/yGavH8$1;->this$0:Lme/acTbh1/pJPvL9/yGavH8;

    aget p1, p1, v2

    invoke-static {v0, p1}, Lme/acTbh1/pJPvL9/yGavH8;->access$302(Lme/acTbh1/pJPvL9/yGavH8;I)I

    :cond_3
    return-void
.end method

.method public onLowMemory()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
