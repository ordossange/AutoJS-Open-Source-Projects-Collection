.class public final enum LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum LoadFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum LoadReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum Loading:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum None:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum PullDownCanceled:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum PullDownToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum PullUpCanceled:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum PullUpToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum RefreshFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum RefreshReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum ReleaseToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum ReleaseToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum ReleaseToTwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum TwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum TwoLevelFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

.field public static final enum TwoLevelReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;


# instance fields
.field public final dragging:Z

.field public final finishing:Z

.field public final opening:Z

.field private final role:I


# direct methods
.method static constructor <clinit>()V
    .locals 35

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v0, v1

    const-string v2, "Dnpm"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v11, 0x0

    invoke-direct {v1, v2, v11, v11, v11}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->None:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v2, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v1, v2

    const-string v3, "DnpI"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v10, 0x1

    invoke-direct {v2, v3, v10, v10, v10}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v2, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullDownToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v3, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v2, v3

    const-string v4, "Dnp0"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v12, 0x2

    invoke-direct {v3, v4, v12, v12, v10}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v3, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullUpToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v4, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v3, v4

    const-string v5, "DnpL"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x3

    invoke-direct {v4, v5, v6, v10, v11}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v4, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullDownCanceled:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v5, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v4, v5

    const-string v6, "Dnpt"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x4

    invoke-direct {v5, v6, v7, v12, v11}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v5, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullUpCanceled:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v6, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v5, v6

    const-string v7, "Dnpx"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x5

    invoke-direct {v6, v7, v8, v10, v10}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v6, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v7, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v6, v7

    const-string v8, "Dnp2"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x6

    invoke-direct {v7, v8, v9, v12, v10}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v7, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v8, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v7, v8

    const-string v9, "DnpT"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v13, 0x7

    invoke-direct {v8, v9, v13, v10, v10}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v8, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToTwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v9, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v8, v9

    const-string v13, "DnpY"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/16 v14, 0x8

    invoke-direct {v9, v13, v14, v10, v11}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v9, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevelReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v13, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v9, v13

    const-string v14, "DnpE"

    invoke-static/range {v14 .. v14}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const/16 v15, 0x9

    invoke-direct {v13, v14, v15, v10, v11}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v13, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->RefreshReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v13, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v10, v13

    const-string v14, "DnpA"

    invoke-static/range {v14 .. v14}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const/16 v15, 0xa

    invoke-direct {v13, v14, v15, v12, v11}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZ)V

    sput-object v13, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->LoadReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v12, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v11, v12

    const/16 v20, 0x0

    const/16 v21, 0x1

    const-string v17, "Dnp6"

    invoke-static/range {v17 .. v17}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    const/16 v18, 0xb

    const/16 v19, 0x1

    move-object/from16 v16, v12

    invoke-direct/range {v16 .. v21}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZZ)V

    sput-object v12, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v13, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v12, v13

    const/16 v26, 0x0

    const/16 v27, 0x1

    const-string v23, "Dnp5"

    invoke-static/range {v23 .. v23}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v23

    const/16 v24, 0xc

    const/16 v25, 0x2

    move-object/from16 v22, v13

    invoke-direct/range {v22 .. v27}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZZ)V

    sput-object v13, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Loading:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v20, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object/from16 v13, v20

    const/16 v18, 0x0

    const-string v15, "Dnp9"

    invoke-static/range {v15 .. v15}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    const/16 v16, 0xd

    const/16 v17, 0x1

    move-object/from16 v14, v20

    invoke-direct/range {v14 .. v19}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZZ)V

    sput-object v20, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v15, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object v14, v15

    const-string v22, "Dnpr"

    invoke-static/range {v22 .. v22}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v22

    const/16 v23, 0xe

    const/16 v24, 0x1

    const/16 v25, 0x0

    move-object/from16 v21, v15

    invoke-direct/range {v21 .. v27}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZZZ)V

    sput-object v15, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->RefreshFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v16, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object/from16 v15, v16

    const/16 v33, 0x0

    const/16 v34, 0x1

    const-string v29, "DnpX"

    invoke-static/range {v29 .. v29}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v29

    const/16 v30, 0xf

    const/16 v31, 0x2

    const/16 v32, 0x0

    move-object/from16 v28, v16

    invoke-direct/range {v28 .. v34}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZZZ)V

    sput-object v16, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->LoadFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    new-instance v24, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-object/from16 v16, v24

    const/16 v22, 0x0

    const/16 v23, 0x1

    const-string v18, "DnpH"

    invoke-static/range {v18 .. v18}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    const/16 v19, 0x10

    const/16 v20, 0x1

    const/16 v21, 0x0

    move-object/from16 v17, v24

    invoke-direct/range {v17 .. v23}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;-><init>(Ljava/lang/String;IIZZZ)V

    sput-object v24, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevelFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    filled-new-array/range {v0 .. v16}, [LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->$VALUES:[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->role:I

    iput-boolean p4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->dragging:Z

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->finishing:Z

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZZ)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->role:I

    iput-boolean p4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->dragging:Z

    iput-boolean p5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->finishing:Z

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIZZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZZZ)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->role:I

    iput-boolean p4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->dragging:Z

    iput-boolean p5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    iput-boolean p6, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->finishing:Z

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    return-object p0
.end method

.method public static values()[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->$VALUES:[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v0}, [LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    return-object v0
.end method


# virtual methods
.method public isFooter()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->role:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public isHeader()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->role:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    return v1
.end method
