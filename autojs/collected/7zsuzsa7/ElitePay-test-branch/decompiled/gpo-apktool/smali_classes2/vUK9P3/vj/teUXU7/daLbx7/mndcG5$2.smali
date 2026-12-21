.class synthetic LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/daLbx7/mndcG5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

.field static final synthetic $SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape:[I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;->values()[LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape:[I

    const/4 v1, 0x1

    :try_start_0
    sget-object v2, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;->CIRCULAR:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;->ordinal()I

    move-result v2

    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v0, 0x2

    :try_start_1
    sget-object v2, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape:[I

    sget-object v3, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;->ELLIPSE:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;->ordinal()I

    move-result v3

    aput v0, v2, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    const/4 v2, 0x3

    :try_start_2
    sget-object v3, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape:[I

    sget-object v4, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;->RECTANGULAR:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;->ordinal()I

    move-result v4

    aput v2, v3, v4
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    invoke-static {}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->values()[LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    move-result-object v3

    array-length v3, v3

    new-array v3, v3, [I

    sput-object v3, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    :try_start_3
    sget-object v4, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->TOP:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v4

    aput v1, v3, v4
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :try_start_4
    sget-object v1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    sget-object v3, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->LEFT:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v3

    aput v0, v1, v3
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    :catch_4
    :try_start_5
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    sget-object v1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->BOTTOM:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v1

    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    :try_start_6
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    sget-object v1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->RIGHT:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    :catch_6
    :try_start_7
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    sget-object v1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->LEFT_TOP:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    :catch_7
    :try_start_8
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    sget-object v1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->LEFT_BOTTOM:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    :catch_8
    :try_start_9
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    sget-object v1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->RIGHT_TOP:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v1

    const/4 v2, 0x7

    aput v2, v0, v1
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    :catch_9
    :try_start_a
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    sget-object v1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->RIGHT_BOTTOM:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v1

    const/16 v2, 0x8

    aput v2, v0, v1
    :try_end_a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_a .. :try_end_a} :catch_a

    :catch_a
    return-void
.end method
