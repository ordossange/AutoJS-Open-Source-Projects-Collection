.class public LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# static fields
.field public static final DEVICE:Ljava/lang/String;

.field private static final REQUEST_ENABLE_BT:I = 0x1

.field private static final REQUEST_FINE_LOCATION:I

.field public static dd:Landroid/bluetooth/BluetoothDevice;


# instance fields
.field private bondDevicesList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/bluetooth/BluetoothDevice;",
            ">;"
        }
    .end annotation
.end field

.field private boundAdapter:LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;

.field private boundName:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private deviceReceiver:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;

.field private iv_search:Landroid/widget/ImageView;

.field private lvBoundDevice:Landroid/widget/ListView;

.field private lvUnboundDevice:Landroid/widget/ListView;

.field private mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

.field private root:[B

.field private unbondDevicesList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/bluetooth/BluetoothDevice;",
            ">;"
        }
    .end annotation
.end field

.field private unboundAdapter:LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;

.field private unboundName:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "DDe5d"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->DEVICE:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unbondDevicesList:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->bondDevicesList:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->boundName:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unboundName:Ljava/util/ArrayList;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->yIjoC4()V

    return-void
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Ljava/util/ArrayList;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->bondDevicesList:Ljava/util/ArrayList;

    return-object p0
.end method

.method static synthetic access$1000(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/widget/ListView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lvBoundDevice:Landroid/widget/ListView;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->root:[B

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Ljava/util/ArrayList;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unbondDevicesList:Ljava/util/ArrayList;

    return-object p0
.end method

.method static synthetic access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->pjJNo8()V

    return-void
.end method

.method static synthetic access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->eSLTv5()V

    return-void
.end method

.method static synthetic access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;Landroid/bluetooth/BluetoothDevice;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->wAu082(Landroid/bluetooth/BluetoothDevice;)V

    return-void
.end method

.method static synthetic access$700(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;Landroid/bluetooth/BluetoothDevice;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->iLoZg0(Landroid/bluetooth/BluetoothDevice;)V

    return-void
.end method

.method static synthetic access$800(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/bluetooth/BluetoothAdapter;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    return-object p0
.end method

.method static synthetic access$900(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/widget/ListView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lvUnboundDevice:Landroid/widget/ListView;

    return-object p0
.end method

.method private dzBDh8()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f090328

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ListView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lvUnboundDevice:Landroid/widget/ListView;

    const v0, 0x7f090327

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ListView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lvBoundDevice:Landroid/widget/ListView;

    const v0, 0x7f090247

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->iv_search:Landroid/widget/ImageView;

    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->pBSqL0()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->uvleZ5()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->initEvent()V

    return-void
.end method

.method private eSLTv5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unboundName:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unboundName:Ljava/util/ArrayList;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unbondDevicesList:Ljava/util/ArrayList;

    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getData(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unboundAdapter:LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;->notifyDataSetChanged()V

    return-void
.end method

.method private getData(Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroid/bluetooth/BluetoothDevice;",
            ">;)",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_2

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/bluetooth/BluetoothDevice;

    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/bluetooth/BluetoothDevice;

    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    move-result-object v3

    :goto_2
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    return-object v0
.end method

.method private iLoZg0(Landroid/bluetooth/BluetoothDevice;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unbondDevicesList:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unbondDevicesList:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method private initEvent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOnStateChangedListener(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->ivSearch:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private lKy9M8()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->bondDevicesList:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unbondDevicesList:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->startDiscovery()Z

    return-void
.end method

.method private pBSqL0()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->tvBluetoothStatus:Landroid/widget/TextView;

    const-string v1, "DDe5i"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->ivSearch:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setClickable(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->tvSearch:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050025

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->tvBluetoothStatus:Landroid/widget/TextView;

    const-string v1, "DDe5C"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->ivSearch:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setClickable(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->tvSearch:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0500d7

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    :goto_1
    return-void
.end method

.method private pjJNo8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->boundName:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->boundName:Ljava/util/ArrayList;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->bondDevicesList:Ljava/util/ArrayList;

    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getData(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->boundAdapter:LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;->notifyDataSetChanged()V

    return-void
.end method

.method private t0h0z7()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    if-nez v0, :cond_1

    const-string v0, "DDe5O"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    new-instance v0, Landroid/content/Intent;

    const-string v1, "DDe5o"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->startActivityForResult(Landroid/content/Intent;I)V

    :goto_1
    return-void
.end method

.method private uvleZ5()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->getBondedDevices()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/bluetooth/BluetoothDevice;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->bondDevicesList:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->boundName:Ljava/util/ArrayList;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->bondDevicesList:Ljava/util/ArrayList;

    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getData(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    new-instance v0, LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->boundName:Ljava/util/ArrayList;

    invoke-direct {v0, p0, v1}, LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;-><init>(Landroid/content/Context;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->boundAdapter:LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lvBoundDevice:Landroid/widget/ListView;

    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lvBoundDevice:Landroid/widget/ListView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unboundName:Ljava/util/ArrayList;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unbondDevicesList:Ljava/util/ArrayList;

    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getData(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    new-instance v0, LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unboundName:Ljava/util/ArrayList;

    invoke-direct {v0, p0, v1}, LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;-><init>(Landroid/content/Context;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->unboundAdapter:LvUK9P3/vj/teUXU7/kGX9x2/aDdhI9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lvUnboundDevice:Landroid/widget/ListView;

    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lvUnboundDevice:Landroid/widget/ListView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method private wAu082(Landroid/bluetooth/BluetoothDevice;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->bondDevicesList:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->bondDevicesList:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method private yIjoC4()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->disable()Z

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->t0h0z7()V

    :goto_1
    return-void
.end method

.method private yREeR3()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;

    invoke-direct {v0, p0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->deviceReceiver:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;

    new-instance v0, Landroid/content/IntentFilter;

    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    const-string v1, "DDe5a"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v1, "DDe5S"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v1, "DDe5u"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v1, "DDe5c"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->deviceReceiver:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;

    invoke-static {p0, v1, v0}, Lucu082/mj6HR6/nrIo57;->registerReceiver(Ljava/lang/Object;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0048

    return v0
.end method

.method public isOpen()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    move-result v0

    return v0
.end method

.method synthetic lambda$initEvent$0$com-vj-gcashperaoutlet-ui-activity-BleActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->finish()V

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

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

    const v0, 0x7f090247

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->searchDevices()V

    :goto_1
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe53"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, [B

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->root:[B

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->yREeR3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->dzBDh8()V

    return-void
.end method

.method protected onDestroy()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->deviceReceiver:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;

    invoke-static {p0, v0}, Lucu082/mj6HR6/nrIo57;->unregisterReceiver(Ljava/lang/Object;Landroid/content/BroadcastReceiver;)V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    array-length p1, p3

    if-lez p1, :cond_2

    const/4 p1, 0x0

    aget p1, p3, p1

    if-nez p1, :cond_2

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lKy9M8()V

    goto :goto_1

    :cond_2
    const-string p1, "DDe5Q"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->sF5qg6(Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public searchDevices()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe5F"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Landroidx/core/content/ContextCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "DDe5P"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/4 v2, 0x1

    aput-object v0, v1, v2

    invoke-static {p0, v1, v3}, Landroidx/core/app/ActivityCompat;->requestPermissions(Landroid/app/Activity;[Ljava/lang/String;I)V

    const-string v0, "DDe5B"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Landroidx/core/app/ActivityCompat;->shouldShowRequestPermissionRationale(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v0, "DDe5j"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->sF5qg6(Ljava/lang/String;Z)V

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->lKy9M8()V

    :cond_2
    :goto_1
    return-void
.end method
