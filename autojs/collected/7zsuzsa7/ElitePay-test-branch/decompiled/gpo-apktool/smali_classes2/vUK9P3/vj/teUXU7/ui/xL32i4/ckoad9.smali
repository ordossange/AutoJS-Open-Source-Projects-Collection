.class public LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$oZE0o0;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9$qYuXQ6;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1$jOKmj8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1$xoWr83;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$joacf0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;
    }
.end annotation


# instance fields
.field private barangayZipcodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;

.field private beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

.field private beneficiaryDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;

.field private cityMunicipalityModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1;

.field private cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field etFirstName:Landroid/widget/EditText;

.field etLastName:Landroid/widget/EditText;

.field etMiddleName:Landroid/widget/EditText;

.field etMobileNumber:Landroid/widget/EditText;

.field etPeHouseNumber:Landroid/widget/EditText;

.field etPeStreet:Landroid/widget/EditText;

.field peBarangayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;

.field peBarangayZipcodeList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;",
            ">;"
        }
    .end annotation
.end field

.field peCityAdapter:LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;

.field peCityList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;",
            ">;"
        }
    .end annotation
.end field

.field peProvinceAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;

.field peProvinceList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;",
            ">;"
        }
    .end annotation
.end field

.field peRegionAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hDrdT4;

.field peRegionList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;",
            ">;"
        }
    .end annotation
.end field

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field private provinceModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9;

.field private regionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;

.field private senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

.field spnrPEProvince:Landroid/widget/Spinner;

.field spnrPERegion:Landroid/widget/Spinner;

.field spnrPeBarangay:Landroid/widget/Spinner;

.field spnrPeCity:Landroid/widget/Spinner;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->niiCK1(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;)V

    return-void
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->provinceModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->cityMunicipalityModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->barangayZipcodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;

    return-object p0
.end method

.method private blYAh5()Z
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etFirstName:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const-string v0, "DDeEf"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMiddleName:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v0, "DDeEG"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etLastName:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "DDeEZ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMobileNumber:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string v0, "DDeEz"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMobileNumber:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v2, 0xb

    if-ge v0, v2, :cond_5

    const-string v0, "DDeEh"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_5
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeHouseNumber:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_6

    const-string v0, "DDeEp"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_6
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeHouseNumber:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_7

    const-string v0, "DDeEy"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_7
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeStreet:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_8

    const-string v0, "DDeEl"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_8
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPERegion:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/Spinner;->getSelectedItemId()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-nez v0, :cond_9

    const-string v0, "DDeEq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_9
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPEProvince:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/Spinner;->getSelectedItemId()J

    move-result-wide v2

    cmp-long v0, v2, v4

    if-nez v0, :cond_a

    const-string v0, "DDeEV"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_a
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeCity:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/Spinner;->getSelectedItemId()J

    move-result-wide v2

    cmp-long v0, v2, v4

    if-nez v0, :cond_b

    const-string v0, "DDeEv"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_b
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeBarangay:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/Spinner;->getSelectedItemId()J

    move-result-wide v2

    cmp-long v0, v2, v4

    if-nez v0, :cond_c

    const-string v0, "DDeEM"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_c
    const/4 v0, 0x1

    return v0
.end method

.method private c0h5b6()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;->setData(Ljava/util/List;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPEProvince:Landroid/widget/Spinner;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;

    invoke-virtual {v0, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPEProvince:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/Spinner;->animate()Landroid/view/ViewPropertyAnimator;

    return-void
.end method

.method private ficio4()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etFirstName:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryFirstName(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMiddleName:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryMiddleName(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etLastName:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryLastName(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMobileNumber:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryMobileNumber(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeHouseNumber:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentAddress1(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeStreet:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentAddress2(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPERegion:Landroid/widget/Spinner;

    invoke-virtual {v2}, Landroid/widget/Spinner;->getSelectedItem()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentRegion(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPEProvince:Landroid/widget/Spinner;

    invoke-virtual {v2}, Landroid/widget/Spinner;->getSelectedItem()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentProvince(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeCity:Landroid/widget/Spinner;

    invoke-virtual {v2}, Landroid/widget/Spinner;->getSelectedItem()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentCityMunicipality(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeBarangay:Landroid/widget/Spinner;

    invoke-virtual {v2}, Landroid/widget/Spinner;->getSelectedItem()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentBarangayZipcode(Ljava/lang/String;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeEU"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeEJ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeE4"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDeEw"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->regionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->setRegionListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$oZE0o0;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/hDrdT4;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    invoke-direct {v0, p0, p0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/hDrdT4;-><init>(Landroid/app/Activity;Landroid/content/Context;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hDrdT4;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->provinceModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9;->setProvinceListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/gUFLu9$qYuXQ6;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-direct {v0, p0, p0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;-><init>(Landroid/app/Activity;Landroid/content/Context;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->cityMunicipalityModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1;->setProvinceListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bQ9gf1$jOKmj8;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-direct {v0, p0, p0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;-><init>(Landroid/app/Activity;Landroid/content/Context;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityAdapter:LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->barangayZipcodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;->setBarangayZipcodeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1$xoWr83;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-direct {v0, p0, p0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;-><init>(Landroid/app/Activity;Landroid/content/Context;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;->setSmartPadalaBeneficiaryDetailsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0$joacf0;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDeE1"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    :cond_2
    return-void
.end method

.method private loadData()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->regionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->getRegion(Z)V

    return-void
.end method

.method private niiCK1(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$4;->$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field:[I

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$qCNPp4;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_2

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->y17d13()V

    goto :goto_1

    :cond_2
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->vZVSQ5()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->y17d13()V

    goto :goto_1

    :cond_3
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->c0h5b6()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->vZVSQ5()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->y17d13()V

    :goto_1
    return-void
.end method

.method private vU1t54()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeER"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->setTitle(Ljava/lang/String;)V

    const-string v0, "DDeEW"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->setBtnNextTitle(Ljava/lang/String;)V

    const v0, 0x7f0904ce

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Spinner;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPERegion:Landroid/widget/Spinner;

    const v0, 0x7f0904cd

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Spinner;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPEProvince:Landroid/widget/Spinner;

    const v0, 0x7f0904cc

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Spinner;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeCity:Landroid/widget/Spinner;

    const v0, 0x7f0904cb

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Spinner;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeBarangay:Landroid/widget/Spinner;

    const v0, 0x7f090141

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etFirstName:Landroid/widget/EditText;

    const v0, 0x7f090149

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMiddleName:Landroid/widget/EditText;

    const v0, 0x7f090146

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etLastName:Landroid/widget/EditText;

    const v0, 0x7f09014a

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMobileNumber:Landroid/widget/EditText;

    const v0, 0x7f09014f

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeHouseNumber:Landroid/widget/EditText;

    const v0, 0x7f090150

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeStreet:Landroid/widget/EditText;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->z9VFi4()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPERegion:Landroid/widget/Spinner;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;)V

    invoke-virtual {v0, v1}, Landroid/widget/Spinner;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPEProvince:Landroid/widget/Spinner;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;)V

    invoke-virtual {v0, v1}, Landroid/widget/Spinner;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeCity:Landroid/widget/Spinner;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$3;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;)V

    invoke-virtual {v0, v1}, Landroid/widget/Spinner;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    return-void
.end method

.method private vZVSQ5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityAdapter:LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;->setData(Ljava/util/List;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeCity:Landroid/widget/Spinner;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityAdapter:LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;

    invoke-virtual {v0, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeCity:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/Spinner;->animate()Landroid/view/ViewPropertyAnimator;

    return-void
.end method

.method private y17d13()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;->setData(Ljava/util/List;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeBarangay:Landroid/widget/Spinner;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;

    invoke-virtual {v0, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeBarangay:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/Spinner;->animate()Landroid/view/ViewPropertyAnimator;

    return-void
.end method

.method private z9VFi4()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etFirstName:Landroid/widget/EditText;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryFirstName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMiddleName:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryMiddleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etLastName:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryLastName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etMobileNumber:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryMobileNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeHouseNumber:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentAddress1()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->etPeStreet:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentAddress2()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public btnBottomOnclick()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnBottomOnclick()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->blYAh5()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->ficio4()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getID()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mHN4j0;->insertUpdateBeneficiaryDetails(ILvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;)V

    :cond_1
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public fetchPermanentBarangayZipcode(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;-><init>()V

    const-string v1, "DDeEk"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->setBarangay(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;->setData(Ljava/util/List;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeBarangay:Landroid/widget/Spinner;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/xFUQZ7;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentBarangayZipcode()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentBarangayZipcode()Ljava/lang/String;

    move-result-object p1

    const-class v0, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    const/4 v0, 0x0

    :goto_1
    :try_start_0
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ltz v1, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peBarangayZipcodeList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getID()J

    move-result-wide v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getID()J

    move-result-wide v3

    cmp-long v1, v1, v3

    if-nez v1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeBarangay:Landroid/widget/Spinner;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setSelection(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :catch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentBarangayZipcode(Ljava/lang/String;)V

    :cond_2
    :goto_2
    return-void
.end method

.method public fetchPermanentCityMunicipality(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;-><init>()V

    const-string v1, "DDeEg"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;->setCityMunicipality(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityAdapter:LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;->setData(Ljava/util/List;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeCity:Landroid/widget/Spinner;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityAdapter:LvUK9P3/vj/teUXU7/nrbxh9/nv77n7;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentCityMunicipality()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentCityMunicipality()Ljava/lang/String;

    move-result-object p1

    const-class v0, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    const/4 v0, 0x0

    :goto_1
    :try_start_0
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ltz v1, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peCityList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;->getCityMunicipality()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;->getCityMunicipality()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPeCity:Landroid/widget/Spinner;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setSelection(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :catch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentCityMunicipality(Ljava/lang/String;)V

    :cond_2
    :goto_2
    return-void
.end method

.method public fetchPermanentProvince(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;-><init>()V

    const-string v1, "DDeEd"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;->setProvince(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;->setData(Ljava/util/List;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPEProvince:Landroid/widget/Spinner;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hkRa65;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentProvince()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentProvince()Ljava/lang/String;

    move-result-object p1

    const-class v0, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    const/4 v0, 0x0

    :goto_1
    :try_start_0
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ltz v1, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peProvinceList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;->getProvince()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;->getProvince()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPEProvince:Landroid/widget/Spinner;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setSelection(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :catch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentProvince(Ljava/lang/String;)V

    :cond_2
    :goto_2
    return-void
.end method

.method public fetchPermanentRegion(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;-><init>()V

    const-string v1, "DDeEa"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;->setRegion(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hDrdT4;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/hDrdT4;->setData(Ljava/util/List;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPERegion:Landroid/widget/Spinner;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionAdapter:LvUK9P3/vj/teUXU7/nrbxh9/hDrdT4;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentRegion()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentRegion()Ljava/lang/String;

    move-result-object p1

    const-class v0, LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;

    const/4 v0, 0x0

    :goto_1
    :try_start_0
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ltz v1, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->peRegionList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;->getRegion()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;->getRegion()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->spnrPERegion:Landroid/widget/Spinner;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setSelection(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :catch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setBeneficiaryPermanentRegion(Ljava/lang/String;)V

    :cond_2
    :goto_2
    return-void
.end method

.method public fetchPresentBarangayZipcode(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public fetchPresentCityMunicipality(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public fetchPresentProvince(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public fetchPresentRegion(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/lIQEp4;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public fetchResubmitRegion(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/nAGgQ8;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public insertUpdateBeneficiaryDetailsResponse(LvUK9P3/vj/teUXU7/uGmoy8/mBpRa4;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/mBpRa4;->getStatus()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/mBpRa4;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->setId(Ljava/lang/Object;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->ficio4()V

    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDeES"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v0, "DDeEu"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/mBpRa4;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->sF5qg6(Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->vU1t54()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckoad9;->loadData()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected setContentId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00a6

    return v0
.end method
