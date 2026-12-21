.class synthetic LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$4;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;->values()[LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$4;->$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field:[I

    :try_start_0
    sget-object v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;->PeProvince:LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$4;->$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field:[I

    sget-object v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;->PeCityMunicipality:LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$4;->$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field:[I

    sget-object v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;->PeBarangayZipcode:LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    return-void
.end method
