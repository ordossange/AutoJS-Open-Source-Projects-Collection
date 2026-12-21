.class public LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private accessLevel:Ljava/lang/String;

.field private amlaValidityPeriodDays:I

.field private applicationTDReason:Ljava/lang/String;

.field private applicationTDStatus:Ljava/lang/String;

.field private authorization:Ljava/lang/String;

.field private completedRequirements:Z

.field private createTime:Ljava/lang/String;

.field private email:Ljava/lang/String;

.field private fingerprintFlg:Z

.field private firstDaySmsReminder:I

.field private firstName:Ljava/lang/String;

.field private id:I

.field private isActivated:Z

.field private isAppActive:Z

.field private isDelete:Ljava/lang/String;

.field private isMaintenanceAllowUser:Z

.field private isNeedForAMLARenewal:Z

.field private isNeedRequirementsRenewal:Z

.field private isNeedRequirementsResubmit:Z

.field private isRemindAMLA:Z

.field private lastAMLAPermitValidityDate:Ljava/lang/String;

.field private lastName:Ljava/lang/String;

.field private middleName:Ljava/lang/String;

.field private mobile:Ljava/lang/String;

.field private modifyTime:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private parentId:I

.field private password:Ljava/lang/String;

.field private photo:Ljava/lang/String;

.field private secondDaySmsReminder:I

.field private status:Ljava/lang/String;

.field private storeName:Ljava/lang/String;

.field private tnapNumber:Ljava/lang/String;

.field private trialPeriodConfigValue:I

.field private trialPeriodDays:I

.field private trialPeriodExpirationDate:Ljava/lang/String;

.field private type:Ljava/lang/String;

.field private userProfileId:I

.field private verificationEcpayDeclinedReason:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private verificationEcpayReason:Ljava/lang/String;

.field private verificationEcpayStatus:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getAccessLevel()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->accessLevel:Ljava/lang/String;

    return-object v0
.end method

.method public getAmlaValidityPeriodDays()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->amlaValidityPeriodDays:I

    return v0
.end method

.method public getApplicationTDReason()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->applicationTDReason:Ljava/lang/String;

    return-object v0
.end method

.method public getApplicationTDStatus()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->applicationTDStatus:Ljava/lang/String;

    return-object v0
.end method

.method public getAuthorization()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->authorization:Ljava/lang/String;

    return-object v0
.end method

.method public getCreateTime()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->createTime:Ljava/lang/String;

    return-object v0
.end method

.method public getEmail()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->email:Ljava/lang/String;

    return-object v0
.end method

.method public getFirstDaySmsReminder()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->firstDaySmsReminder:I

    return v0
.end method

.method public getFirstName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->firstName:Ljava/lang/String;

    return-object v0
.end method

.method public getId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->id:I

    return v0
.end method

.method public getIsDelete()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isDelete:Ljava/lang/String;

    return-object v0
.end method

.method public getLastAMLAPermitValidityDate()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->lastAMLAPermitValidityDate:Ljava/lang/String;

    return-object v0
.end method

.method public getLastName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->lastName:Ljava/lang/String;

    return-object v0
.end method

.method public getMiddleName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->middleName:Ljava/lang/String;

    return-object v0
.end method

.method public getMobile()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->mobile:Ljava/lang/String;

    return-object v0
.end method

.method public getModifyTime()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->modifyTime:Ljava/lang/String;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->name:Ljava/lang/String;

    return-object v0
.end method

.method public getParentId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->parentId:I

    return v0
.end method

.method public getPassword()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->password:Ljava/lang/String;

    return-object v0
.end method

.method public getPhoto()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->photo:Ljava/lang/String;

    return-object v0
.end method

.method public getSecondDaySmsReminder()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->secondDaySmsReminder:I

    return v0
.end method

.method public getStatus()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->status:Ljava/lang/String;

    return-object v0
.end method

.method public getStoreName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->storeName:Ljava/lang/String;

    return-object v0
.end method

.method public getTnapNumber()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->tnapNumber:Ljava/lang/String;

    return-object v0
.end method

.method public getToken()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->authorization:Ljava/lang/String;

    return-object v0
.end method

.method public getTrialPeriodConfigValue()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->trialPeriodConfigValue:I

    return v0
.end method

.method public getTrialPeriodDays()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->trialPeriodDays:I

    return v0
.end method

.method public getTrialPeriodExpirationDate()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->trialPeriodExpirationDate:Ljava/lang/String;

    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->type:Ljava/lang/String;

    return-object v0
.end method

.method public getUserProfileId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->userProfileId:I

    return v0
.end method

.method public getVerificationEcpayDeclinedReason()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->verificationEcpayDeclinedReason:Ljava/util/List;

    return-object v0
.end method

.method public getVerificationEcpayReason()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->verificationEcpayReason:Ljava/lang/String;

    return-object v0
.end method

.method public getVerificationEcpayStatus()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->verificationEcpayStatus:Ljava/lang/String;

    return-object v0
.end method

.method public isActivated()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isActivated:Z

    return v0
.end method

.method public isAppActive()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isAppActive:Z

    return v0
.end method

.method public isCompletedRequirements()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->completedRequirements:Z

    return v0
.end method

.method public isFingerprintFlg()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->fingerprintFlg:Z

    return v0
.end method

.method public isMaintenanceAllowUser()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isMaintenanceAllowUser:Z

    return v0
.end method

.method public isNeedForAMLARenewal()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isNeedForAMLARenewal:Z

    return v0
.end method

.method public isNeedRequirementsRenewal()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isNeedRequirementsRenewal:Z

    return v0
.end method

.method public isNeedRequirementsResubmit()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isNeedRequirementsResubmit:Z

    return v0
.end method

.method public isRemindAMLA()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isRemindAMLA:Z

    return v0
.end method

.method public setAccessLevel(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->accessLevel:Ljava/lang/String;

    return-void
.end method

.method public setActivated(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isActivated:Z

    return-void
.end method

.method public setAmlaValidityPeriodDays(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->amlaValidityPeriodDays:I

    return-void
.end method

.method public setAppActive(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isAppActive:Z

    return-void
.end method

.method public setApplicationTDReason(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->applicationTDReason:Ljava/lang/String;

    return-void
.end method

.method public setApplicationTDStatus(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->applicationTDStatus:Ljava/lang/String;

    return-void
.end method

.method public setAuthorization(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->authorization:Ljava/lang/String;

    return-void
.end method

.method public setCompletedRequirements(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->completedRequirements:Z

    return-void
.end method

.method public setCreateTime(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->createTime:Ljava/lang/String;

    return-void
.end method

.method public setEmail(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->email:Ljava/lang/String;

    return-void
.end method

.method public setFingerprintFlg(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->fingerprintFlg:Z

    return-void
.end method

.method public setFirstDaySmsReminder(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->firstDaySmsReminder:I

    return-void
.end method

.method public setFirstName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->firstName:Ljava/lang/String;

    return-void
.end method

.method public setId(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->id:I

    return-void
.end method

.method public setIsDelete(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isDelete:Ljava/lang/String;

    return-void
.end method

.method public setLastAMLAPermitValidityDate(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->lastAMLAPermitValidityDate:Ljava/lang/String;

    return-void
.end method

.method public setLastName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->lastName:Ljava/lang/String;

    return-void
.end method

.method public setMaintenanceAllowUser(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isMaintenanceAllowUser:Z

    return-void
.end method

.method public setMiddleName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->middleName:Ljava/lang/String;

    return-void
.end method

.method public setMobile(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->mobile:Ljava/lang/String;

    return-void
.end method

.method public setModifyTime(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->modifyTime:Ljava/lang/String;

    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->name:Ljava/lang/String;

    return-void
.end method

.method public setNeedForAMLARenewal(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isNeedForAMLARenewal:Z

    return-void
.end method

.method public setNeedRequirementsRenewal(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isNeedRequirementsRenewal:Z

    return-void
.end method

.method public setNeedRequirementsResubmit(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isNeedRequirementsResubmit:Z

    return-void
.end method

.method public setParentId(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->parentId:I

    return-void
.end method

.method public setPassword(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->password:Ljava/lang/String;

    return-void
.end method

.method public setPhoto(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->photo:Ljava/lang/String;

    return-void
.end method

.method public setRemindAMLA(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isRemindAMLA:Z

    return-void
.end method

.method public setSecondDaySmsReminder(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->secondDaySmsReminder:I

    return-void
.end method

.method public setStatus(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->status:Ljava/lang/String;

    return-void
.end method

.method public setStoreName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->storeName:Ljava/lang/String;

    return-void
.end method

.method public setTnapNumber(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->tnapNumber:Ljava/lang/String;

    return-void
.end method

.method public setToken(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->authorization:Ljava/lang/String;

    return-void
.end method

.method public setTrialPeriodConfigValue(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->trialPeriodConfigValue:I

    return-void
.end method

.method public setTrialPeriodDays(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->trialPeriodDays:I

    return-void
.end method

.method public setTrialPeriodExpirationDate(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->trialPeriodExpirationDate:Ljava/lang/String;

    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->type:Ljava/lang/String;

    return-void
.end method

.method public setUserProfileId(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->userProfileId:I

    return-void
.end method

.method public setVerificationEcpayDeclinedReason(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->verificationEcpayDeclinedReason:Ljava/util/List;

    return-void
.end method

.method public setVerificationEcpayReason(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->verificationEcpayReason:Ljava/lang/String;

    return-void
.end method

.method public setVerificationEcpayStatus(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->verificationEcpayStatus:Ljava/lang/String;

    return-void
.end method
