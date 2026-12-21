.class public final enum Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
.super Ljava/lang/Enum;
.source "ApkSignerEngine.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "OutputPolicy"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

.field public static final enum OUTPUT:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

.field public static final enum OUTPUT_BY_ENGINE:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

.field public static final enum SKIP:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;


# direct methods
.method private static synthetic $values()[Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
    .locals 3

    const/4 v0, 0x3

    .line 402
    new-array v0, v0, [Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    sget-object v1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->SKIP:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT_BY_ENGINE:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 404
    new-instance v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    const-string v1, "SKIP"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->SKIP:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    .line 407
    new-instance v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    const-string v1, "OUTPUT"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    .line 410
    new-instance v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    const-string v1, "OUTPUT_BY_ENGINE"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT_BY_ENGINE:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    .line 402
    invoke-static {}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->$values()[Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    move-result-object v0

    sput-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->$VALUES:[Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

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

    .line 402
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .line 402
    const-class v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    return-object p0
.end method

.method public static values()[Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
    .locals 1

    .line 402
    sget-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->$VALUES:[Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    invoke-virtual {v0}, [Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    return-object v0
.end method
