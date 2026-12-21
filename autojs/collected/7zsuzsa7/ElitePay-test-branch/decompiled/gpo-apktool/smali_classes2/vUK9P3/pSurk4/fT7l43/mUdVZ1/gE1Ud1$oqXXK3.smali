.class LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;
.super Landroid/view/View$BaseSavedState;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "oqXXK3"
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field barColor:I

.field barWidth:I

.field circleRadius:I

.field fillRadius:Z

.field isSpinning:Z

.field linearProgress:Z

.field mProgress:F

.field mTargetProgress:F

.field rimColor:I

.field rimWidth:I

.field spinSpeed:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3$1;

    invoke-direct {v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3$1;-><init>()V

    sput-object v0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V

    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->mProgress:F

    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->mTargetProgress:F

    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    move v0, v2

    :goto_1
    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->isSpinning:Z

    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->spinSpeed:F

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->barWidth:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->barColor:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->rimWidth:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->rimColor:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->circleRadius:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-eqz v0, :cond_2

    move v0, v1

    goto :goto_2

    :cond_2
    move v0, v2

    :goto_2
    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->linearProgress:Z

    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_3

    :cond_3
    move v1, v2

    :goto_3
    iput-boolean v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->fillRadius:Z

    return-void
.end method

.method synthetic constructor <init>(Landroid/os/Parcel;LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method constructor <init>(Landroid/os/Parcelable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V

    return-void
.end method


# virtual methods
.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View$BaseSavedState;->writeToParcel(Landroid/os/Parcel;I)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->mProgress:F

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->mTargetProgress:F

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    iget-boolean p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->isSpinning:Z

    int-to-byte p2, p2

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->spinSpeed:F

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->barWidth:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->barColor:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->rimWidth:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->rimColor:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->circleRadius:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-boolean p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->linearProgress:Z

    int-to-byte p2, p2

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    iget-boolean p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->fillRadius:Z

    int-to-byte p2, p2

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    return-void
.end method
