.class public final enum Lasg_com/android/apksig/internal/asn1/Asn1TagClass;
.super Ljava/lang/Enum;
.source "Asn1TagClass.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lasg_com/android/apksig/internal/asn1/Asn1TagClass;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

.field public static final enum APPLICATION:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

.field public static final enum AUTOMATIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

.field public static final enum CONTEXT_SPECIFIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

.field public static final enum PRIVATE:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

.field public static final enum UNIVERSAL:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;


# direct methods
.method private static synthetic $values()[Lasg_com/android/apksig/internal/asn1/Asn1TagClass;
    .locals 3

    const/4 v0, 0x5

    .line 19
    new-array v0, v0, [Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->UNIVERSAL:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->APPLICATION:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->CONTEXT_SPECIFIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->PRIVATE:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->AUTOMATIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 20
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const-string v1, "UNIVERSAL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->UNIVERSAL:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 21
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const-string v1, "APPLICATION"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->APPLICATION:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 22
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const-string v1, "CONTEXT_SPECIFIC"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->CONTEXT_SPECIFIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 23
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const-string v1, "PRIVATE"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->PRIVATE:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 29
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const-string v1, "AUTOMATIC"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->AUTOMATIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 19
    invoke-static {}, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->$values()[Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    move-result-object v0

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->$VALUES:[Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "$enum$name",
            "$enum$ordinal"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 19
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lasg_com/android/apksig/internal/asn1/Asn1TagClass;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .line 19
    const-class v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    return-object p0
.end method

.method public static values()[Lasg_com/android/apksig/internal/asn1/Asn1TagClass;
    .locals 1

    .line 19
    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->$VALUES:[Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    invoke-virtual {v0}, [Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    return-object v0
.end method
