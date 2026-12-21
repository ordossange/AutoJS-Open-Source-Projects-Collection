.class public final synthetic Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lasg_com/android/apksig/util/RunnablesProvider;


# instance fields
.field public final synthetic f$0:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkSupplier;

.field public final synthetic f$1:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkSupplier;Ljava/util/List;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$$ExternalSyntheticLambda0;->f$0:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkSupplier;

    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$$ExternalSyntheticLambda0;->f$1:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final createRunnable()Ljava/lang/Runnable;
    .locals 2

    .line 0
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$$ExternalSyntheticLambda0;->f$0:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkSupplier;

    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$$ExternalSyntheticLambda0;->f$1:Ljava/util/List;

    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->lambda$computeOneMbChunkContentDigests$0(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkSupplier;Ljava/util/List;)Ljava/lang/Runnable;

    move-result-object v0

    return-object v0
.end method
