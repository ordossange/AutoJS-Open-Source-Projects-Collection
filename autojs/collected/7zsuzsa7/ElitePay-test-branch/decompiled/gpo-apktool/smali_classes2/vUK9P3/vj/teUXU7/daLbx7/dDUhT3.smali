.class public LvUK9P3/vj/teUXU7/daLbx7/dDUhT3;
.super Landroid/widget/LinearLayout;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/daLbx7/dDUhT3$bcK9s1;
    }
.end annotation


# instance fields
.field private removePhoneListener:LvUK9P3/vj/teUXU7/daLbx7/dDUhT3$bcK9s1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/dDUhT3;->dzBDh8(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/dDUhT3;->dzBDh8(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/dDUhT3;->dzBDh8(Landroid/content/Context;)V

    return-void
.end method

.method private dzBDh8(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    const v0, 0x7f0c018d

    invoke-virtual {p1, v0, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    const v0, 0x7f0900f0

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900f0

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/dDUhT3;->removePhoneListener:LvUK9P3/vj/teUXU7/daLbx7/dDUhT3$bcK9s1;

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/dDUhT3;->getTag()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-interface {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/dDUhT3$bcK9s1;->removePhone(I)V

    :cond_1
    return-void
.end method

.method public setRemovePhoneListener(LvUK9P3/vj/teUXU7/daLbx7/dDUhT3$bcK9s1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/dDUhT3;->removePhoneListener:LvUK9P3/vj/teUXU7/daLbx7/dDUhT3$bcK9s1;

    return-void
.end method
