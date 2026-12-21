.class public final synthetic Lucu082/yVE3a9/jcUT21$0;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation runtime Lcom/android/tools/r8/annotations/LambdaMethod;
    holder = "Lucu082/yVE3a9/jcUT21;"
    method = "lambda$startMotionEventsListenerThread$0"
    proto = "()V"
.end annotation


# instance fields
.field public final synthetic f$0:Lucu082/yVE3a9/jcUT21;


# direct methods
.method public synthetic constructor <init>(Lucu082/yVE3a9/jcUT21;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lucu082/yVE3a9/jcUT21$0;->f$0:Lucu082/yVE3a9/jcUT21;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lucu082/yVE3a9/jcUT21$0;->f$0:Lucu082/yVE3a9/jcUT21;

    invoke-static {v0}, Lucu082/yVE3a9/jcUT21;->$r8$iSjlZ1$laUV51(Lucu082/yVE3a9/jcUT21;)V

    return-void
.end method
