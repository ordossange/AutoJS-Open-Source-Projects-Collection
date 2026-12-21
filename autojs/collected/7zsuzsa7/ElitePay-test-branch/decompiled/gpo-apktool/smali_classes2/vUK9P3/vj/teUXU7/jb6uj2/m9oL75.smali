.class public LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;
.super Ljava/lang/Object;


# instance fields
.field private displayApp:Ljava/lang/String;

.field private fid:Ljava/lang/String;

.field private mContext:Landroid/content/Context;

.field private mDatabase:Lcom/google/firebase/database/DatabaseReference;

.field private mFirebaseAnalytics:Lcom/google/firebase/analytics/FirebaseAnalytics;

.field myRef:Lcom/google/firebase/database/DatabaseReference;

.field private promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

.field private promotionBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

.field promotionsRef:Lcom/google/firebase/database/DatabaseReference;

.field promotionsUniqueRef:Lcom/google/firebase/database/DatabaseReference;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "DDnn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->displayApp:Ljava/lang/String;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->mContext:Landroid/content/Context;

    invoke-static {p1}, Lcom/google/firebase/analytics/FirebaseAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/firebase/analytics/FirebaseAnalytics;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->mFirebaseAnalytics:Lcom/google/firebase/analytics/FirebaseAnalytics;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->initDao()V

    invoke-static {}, Lcom/google/firebase/database/FirebaseDatabase;->getInstance()Lcom/google/firebase/database/FirebaseDatabase;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/firebase/database/FirebaseDatabase;->getReference()Lcom/google/firebase/database/DatabaseReference;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->mDatabase:Lcom/google/firebase/database/DatabaseReference;

    const-string p1, "DDnD"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/google/firebase/database/FirebaseDatabase;->getInstance(Ljava/lang/String;)Lcom/google/firebase/database/FirebaseDatabase;

    move-result-object p1

    const-string v0, "DDn7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/google/firebase/database/FirebaseDatabase;->getReference(Ljava/lang/String;)Lcom/google/firebase/database/DatabaseReference;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->myRef:Lcom/google/firebase/database/DatabaseReference;

    const-string v0, "DDn8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/google/firebase/database/FirebaseDatabase;->getReference(Ljava/lang/String;)Lcom/google/firebase/database/DatabaseReference;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionsRef:Lcom/google/firebase/database/DatabaseReference;

    return-void
.end method

.method private initDao()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getPromotionBeanDao()LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    return-void
.end method


# virtual methods
.method public logAdEvent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 14

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    move-wide/from16 v4, p5

    move-object/from16 v6, p7

    move-object/from16 v7, p10

    move-object/from16 v8, p13

    invoke-static {}, LvUK9P3/vj/teUXU7/zQOAa7/nZYww3;->gjPSk4()Ljava/lang/String;

    move-result-object v9

    iput-object v9, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->fid:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    const-wide/16 v11, 0x3e8

    div-long/2addr v9, v11

    new-instance v11, Landroid/os/Bundle;

    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    const-string v12, "DDne"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    iget-object v13, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->displayApp:Ljava/lang/String;

    invoke-virtual {v11, v12, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnm"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnI"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v13, p3

    invoke-virtual {v11, v12, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDn0"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnL"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnt"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v13, p8

    invoke-virtual {v11, v12, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnx"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    move/from16 v13, p9

    invoke-virtual {v11, v12, v13}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    const-string v12, "DDn2"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12, v7}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnT"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v13, p11

    invoke-virtual {v11, v12, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnY"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnE"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v13, p12

    invoke-virtual {v11, v12, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDnA"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12, v8}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v12

    invoke-virtual {v12}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDn6"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v13, v12}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "DDn5"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12, v9, v10}, Landroid/os/Bundle;->putLong(Ljava/lang/String;J)V

    const-string v12, "DDn9"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    iget-object v13, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->fid:Ljava/lang/String;

    invoke-virtual {v11, v12, v13}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    const-string v12, "DDnr"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {p1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_2

    const-string v12, "DDnX"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {p1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_1

    goto :goto_1

    :cond_1
    iget-object v13, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->mFirebaseAnalytics:Lcom/google/firebase/analytics/FirebaseAnalytics;

    invoke-virtual {v13, v12, v11}, Lcom/google/firebase/analytics/FirebaseAnalytics;->logEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_1

    :cond_2
    const-string v13, "DDnH"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v13, v4, v5}, Landroid/os/Bundle;->putLong(Ljava/lang/String;J)V

    iget-object v13, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->mFirebaseAnalytics:Lcom/google/firebase/analytics/FirebaseAnalytics;

    invoke-virtual {v13, v12, v11}, Lcom/google/firebase/analytics/FirebaseAnalytics;->logEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    :goto_1
    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/l0fms1;->hOYKd3()Z

    move-result v11

    if-eqz v11, :cond_3

    new-instance v11, Ljava/util/HashMap;

    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    const-string v12, "DDnK"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-interface {v11, v12, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "DDnJ"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v12, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->displayApp:Ljava/lang/String;

    invoke-interface {v11, v2, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "DDn4"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v11, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "DDnw"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v11, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "DDn1"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v11, v1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "DDnR"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v11, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "DDnW"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static/range {p5 .. p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-interface {v11, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "DDnU"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v11, v1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDnf"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v11, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "DDnG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-interface {v11, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "DDnZ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->fid:Ljava/lang/String;

    invoke-interface {v11, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDnz"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v11, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionsRef:Lcom/google/firebase/database/DatabaseReference;

    invoke-virtual {v1}, Lcom/google/firebase/database/DatabaseReference;->push()Lcom/google/firebase/database/DatabaseReference;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/firebase/database/DatabaseReference;->getKey()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionsRef:Lcom/google/firebase/database/DatabaseReference;

    invoke-virtual {v2, v1}, Lcom/google/firebase/database/DatabaseReference;->child(Ljava/lang/String;)Lcom/google/firebase/database/DatabaseReference;

    move-result-object v1

    invoke-virtual {v1, v11}, Lcom/google/firebase/database/DatabaseReference;->setValue(Ljava/lang/Object;)Lcom/google/android/gms/tasks/Task;

    goto :goto_2

    :cond_3
    iget-object v11, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v11, v2}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setAdsBuyer(Ljava/lang/String;)V

    iget-object v2, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    iget-object v11, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->displayApp:Ljava/lang/String;

    invoke-virtual {v2, v11}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setAdsDisplayApp(Ljava/lang/String;)V

    iget-object v2, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v2, v3}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setAdsDisplayScreen(Ljava/lang/String;)V

    iget-object v2, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v2, p1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setAdsEventName(Ljava/lang/String;)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v1, v6}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setAdsIdentifier(Ljava/lang/String;)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v1, v7}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setAdsPostName(Ljava/lang/String;)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v1, v4, v5}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setAdsTimespent(J)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v1, v8}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setAdsTypeName(Ljava/lang/String;)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    const-wide/16 v2, 0x2

    invoke-virtual {v1, v2, v3}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setRetailerId(J)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v1, v9, v10}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setTimestampInUnix(J)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    iget-object v2, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->fid:Ljava/lang/String;

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setUID(Ljava/lang/String;)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    const-wide/16 v2, 0x3

    invoke-virtual {v1, v2, v3}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->setUserProfileId(J)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;

    iget-object v2, v0, LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;->promotionBean:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/jVIPX5/juYpz1;->insert(Ljava/lang/Object;)J

    :goto_2
    return-void
.end method
