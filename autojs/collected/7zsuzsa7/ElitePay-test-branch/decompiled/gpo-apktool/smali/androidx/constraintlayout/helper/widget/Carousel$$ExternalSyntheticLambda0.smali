.class public final synthetic Landroidx/constraintlayout/helper/widget/Carousel$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:Landroidx/constraintlayout/helper/widget/Carousel;


# direct methods
.method public synthetic constructor <init>(Landroidx/constraintlayout/helper/widget/Carousel;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 0
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Carousel$$ExternalSyntheticLambda0;->f$0:Landroidx/constraintlayout/helper/widget/Carousel;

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

    .line 0
    :goto_0
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Carousel$$ExternalSyntheticLambda0;->f$0:Landroidx/constraintlayout/helper/widget/Carousel;

    invoke-virtual {v0}, Landroidx/constraintlayout/helper/widget/Carousel;->lambda$updateItems$0$androidx-constraintlayout-helper-widget-Carousel()V

    return-void
.end method
