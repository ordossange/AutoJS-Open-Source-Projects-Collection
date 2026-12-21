.class final Lme/acTbh1/pJPvL9/djOZT1/t8D9i8$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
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
.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, Lme/acTbh1/pJPvL9/djOZT1/t8D9i8$1;->createFromParcel(Landroid/os/Parcel;)Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;

    move-result-object p1

    return-object p1
.end method

.method public createFromParcel(Landroid/os/Parcel;)Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;

    invoke-direct {v0, p1}, Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, Lme/acTbh1/pJPvL9/djOZT1/t8D9i8$1;->newArray(I)[Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;

    move-result-object p1

    return-object p1
.end method

.method public newArray(I)[Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-array p1, p1, [Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;

    return-object p1
.end method
