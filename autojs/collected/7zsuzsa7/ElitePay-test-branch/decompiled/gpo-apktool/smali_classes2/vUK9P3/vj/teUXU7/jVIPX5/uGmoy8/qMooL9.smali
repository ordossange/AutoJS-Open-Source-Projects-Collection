.class public LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;
.super Ljava/lang/Object;


# instance fields
.field AdsBuyer:Ljava/lang/String;

.field AdsDisplayApp:Ljava/lang/String;

.field AdsDisplayScreen:Ljava/lang/String;

.field AdsEventName:Ljava/lang/String;

.field AdsIdentifier:Ljava/lang/String;

.field AdsPostName:Ljava/lang/String;

.field AdsTimespent:J

.field AdsTypeName:Ljava/lang/String;

.field RetailerId:J

.field TimestampInUnix:J

.field UID:Ljava/lang/String;

.field UserProfileId:J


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

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JJLjava/lang/String;J)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsBuyer:Ljava/lang/String;

    move-object v1, p2

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsDisplayApp:Ljava/lang/String;

    move-object v1, p3

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsDisplayScreen:Ljava/lang/String;

    move-object v1, p4

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsEventName:Ljava/lang/String;

    move-object v1, p5

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsIdentifier:Ljava/lang/String;

    move-object v1, p6

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsPostName:Ljava/lang/String;

    move-wide v1, p7

    iput-wide v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsTimespent:J

    move-object v1, p9

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsTypeName:Ljava/lang/String;

    move-wide v1, p10

    iput-wide v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->RetailerId:J

    move-wide v1, p12

    iput-wide v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->TimestampInUnix:J

    move-object/from16 v1, p14

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->UID:Ljava/lang/String;

    move-wide/from16 v1, p15

    iput-wide v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->UserProfileId:J

    return-void
.end method


# virtual methods
.method public getAdsBuyer()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsBuyer:Ljava/lang/String;

    return-object v0
.end method

.method public getAdsDisplayApp()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsDisplayApp:Ljava/lang/String;

    return-object v0
.end method

.method public getAdsDisplayScreen()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsDisplayScreen:Ljava/lang/String;

    return-object v0
.end method

.method public getAdsEventName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsEventName:Ljava/lang/String;

    return-object v0
.end method

.method public getAdsIdentifier()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsIdentifier:Ljava/lang/String;

    return-object v0
.end method

.method public getAdsPostName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsPostName:Ljava/lang/String;

    return-object v0
.end method

.method public getAdsTimespent()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsTimespent:J

    return-wide v0
.end method

.method public getAdsTypeName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsTypeName:Ljava/lang/String;

    return-object v0
.end method

.method public getRetailerId()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->RetailerId:J

    return-wide v0
.end method

.method public getTimestampInUnix()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->TimestampInUnix:J

    return-wide v0
.end method

.method public getUID()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->UID:Ljava/lang/String;

    return-object v0
.end method

.method public getUserProfileId()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->UserProfileId:J

    return-wide v0
.end method

.method public setAdsBuyer(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsBuyer:Ljava/lang/String;

    return-void
.end method

.method public setAdsDisplayApp(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsDisplayApp:Ljava/lang/String;

    return-void
.end method

.method public setAdsDisplayScreen(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsDisplayScreen:Ljava/lang/String;

    return-void
.end method

.method public setAdsEventName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsEventName:Ljava/lang/String;

    return-void
.end method

.method public setAdsIdentifier(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsIdentifier:Ljava/lang/String;

    return-void
.end method

.method public setAdsPostName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsPostName:Ljava/lang/String;

    return-void
.end method

.method public setAdsTimespent(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsTimespent:J

    return-void
.end method

.method public setAdsTypeName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->AdsTypeName:Ljava/lang/String;

    return-void
.end method

.method public setRetailerId(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->RetailerId:J

    return-void
.end method

.method public setTimestampInUnix(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->TimestampInUnix:J

    return-void
.end method

.method public setUID(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->UID:Ljava/lang/String;

    return-void
.end method

.method public setUserProfileId(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/qMooL9;->UserProfileId:J

    return-void
.end method
