.class public interface abstract Lasg_com/android/apksig/ApkSignerEngine;
.super Ljava/lang/Object;
.source "ApkSignerEngine.java"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;,
        Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest;,
        Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest;,
        Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;,
        Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;
    }
.end annotation


# virtual methods
.method public abstract close()V
.end method

.method public abstract generateSourceStampCertificateDigest()[B
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation
.end method

.method public abstract initWith([BLjava/util/Set;)Ljava/util/Set;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "manifestBytes",
            "entryNames"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract inputApkSigningBlock(Lasg_com/android/apksig/util/DataSource;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apkSigningBlock"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract inputJarEntry(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract inputJarEntryRemoved(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract isEligibleForSourceStamp()Z
.end method

.method public abstract outputDone()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract outputJarEntries()Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract outputJarEntry(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract outputJarEntryRemoved(Ljava/lang/String;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract outputZipSections(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "zipEntries",
            "zipCentralDirectory",
            "zipEocd"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract outputZipSections2(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "zipEntries",
            "zipCentralDirectory",
            "zipEocd"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract setExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "executor"
        }
    .end annotation
.end method

.method public abstract signV4(Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Z)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "data",
            "outputFile",
            "ignoreFailures"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/SignatureException;,
            Ljava/io/IOException;
        }
    .end annotation
.end method
