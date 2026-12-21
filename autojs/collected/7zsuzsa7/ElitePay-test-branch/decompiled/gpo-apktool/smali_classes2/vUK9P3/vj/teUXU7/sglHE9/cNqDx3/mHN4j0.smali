.class public LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$joacf0;
    }
.end annotation


# instance fields
.field private mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

.field private smartPadalaBeneficiaryDetailsListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$joacf0;


# direct methods
.method public constructor <init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$joacf0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;->smartPadalaBeneficiaryDetailsListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$joacf0;

    return-object p0
.end method


# virtual methods
.method public insertUpdateBeneficiaryDetails(ILvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getId()Ljava/lang/Object;

    move-result-object v1

    const-string v2, "DnNen"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v1, :cond_1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getId()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "DnNeD"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DnNe7"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "DnNe8"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryMobileNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "DnNee"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryFirstName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "DnNem"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryMiddleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "DnNeI"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryLastName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "DnNe0"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentAddress1()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "DnNeL"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentAddress2()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentBarangayZipcode()Ljava/lang/String;

    move-result-object p1

    const-class p2, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    invoke-static {p1, p2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getID()J

    move-result-wide v3

    invoke-virtual {p2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "DnNet"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->krqCB4()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    move-result-object p1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p2

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getToken()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;->insertUpdateSmartPadalaBeneficiaryDetails(Ljava/util/Map;Ljava/lang/String;)Lio/reactivex/Observable;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-virtual {p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->bindToLifecycle()Lcom/trello/rxlifecycle2/LifecycleTransformer;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-static {p2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7;->ljInl4(Landroid/app/Activity;)Lio/reactivex/ObservableTransformer;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->subscribeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-static {}, Lio/reactivex/android/schedulers/AndroidSchedulers;->mainThread()Lio/reactivex/Scheduler;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->observeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p1

    new-instance p2, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$1;

    invoke-direct {p2, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$1;-><init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;)V

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/Observer;)V

    return-void
.end method

.method public setSmartPadalaBeneficiaryDetailsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$joacf0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;->smartPadalaBeneficiaryDetailsListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$joacf0;

    return-void
.end method
