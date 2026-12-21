.class Lucu082/vkyT34/g3kKM5$1;
.super Ljava/lang/Object;

# interfaces
.implements Lucu082/yVE3a9/mb6mI7;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lucu082/vkyT34/g3kKM5;->wtCTY7()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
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


# virtual methods
.method public handleMotionEvent(Lucu082/yVE3a9/xQiAE6;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lucu082/vkyT34/g3kKM5;->init()V

    invoke-virtual {p1}, Lucu082/yVE3a9/xQiAE6;->getMotionEvent()Landroid/view/MotionEvent;

    move-result-object v0

    invoke-virtual {p1}, Lucu082/yVE3a9/xQiAE6;->getActivityPath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    if-eqz v2, :cond_1

    return-void

    :cond_1
    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$cXUIn1()[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$cXUIn1()[Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    return-void

    :cond_2
    invoke-static {v0}, Lucu082/vkyT34/g3kKM5;->y5udw9(Landroid/view/MotionEvent;)I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_4

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$eZ3Wu9()I

    move-result p1

    add-int/2addr p1, v2

    invoke-static {p1}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$yhniU4(I)V

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$eZ3Wu9()I

    move-result p1

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$ygF2S9()I

    move-result v0

    if-lt p1, v0, :cond_6

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$fEM5c5()Z

    move-result p1

    if-nez p1, :cond_3

    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lucu082/vkyT34/g3kKM5$1$1;

    invoke-direct {v0, p0, v1}, Lucu082/vkyT34/g3kKM5$1$1;-><init>(Lucu082/vkyT34/g3kKM5$1;Ljava/lang/String;)V

    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    invoke-static {v2}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$xVmdk5(Z)V

    :cond_3
    return-void

    :cond_4
    const/4 v3, 0x2

    if-ne v0, v3, :cond_5

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$eZ3Wu9()I

    move-result v0

    add-int/2addr v0, v2

    invoke-static {v0}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$yhniU4(I)V

    invoke-virtual {p1}, Lucu082/yVE3a9/xQiAE6;->getActivity()Landroid/app/Activity;

    move-result-object p1

    invoke-static {p1}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$theaL2(Landroid/app/Activity;)V

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$eZ3Wu9()I

    move-result p1

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$ygF2S9()I

    move-result v0

    if-lt p1, v0, :cond_6

    invoke-static {}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$uw0tW7()Z

    move-result p1

    if-nez p1, :cond_6

    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lucu082/vkyT34/g3kKM5$1$2;

    invoke-direct {v0, p0, v1}, Lucu082/vkyT34/g3kKM5$1$2;-><init>(Lucu082/vkyT34/g3kKM5$1;Ljava/lang/String;)V

    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    invoke-static {v2}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$gERq48(Z)V

    goto :goto_1

    :cond_5
    const/4 p1, 0x0

    invoke-static {p1}, Lucu082/vkyT34/g3kKM5;->-$$iiRPU3$yhniU4(I)V

    :cond_6
    :goto_1
    return-void
.end method
