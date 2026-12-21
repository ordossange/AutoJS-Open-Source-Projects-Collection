.class Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signers;
.super Ljava/lang/Object;
.source "V1SchemeVerifier.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Signers"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 210
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$100(Lasg_com/android/apksig/util/DataSource;JLjava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/util/Set;IILasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 210
    invoke-static/range {p0 .. p9}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signers;->verify(Lasg_com/android/apksig/util/DataSource;JLjava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/util/Set;IILasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)V

    return-void
.end method

.method private static verify(Lasg_com/android/apksig/util/DataSource;JLjava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/util/Set;IILasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)V
    .locals 27
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apk",
            "cdStartOffset",
            "cdRecords",
            "cdEntryNames",
            "supportedApkSigSchemeNames",
            "foundApkSigSchemeIds",
            "minSdkVersion",
            "maxSdkVersion",
            "result"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/util/DataSource;",
            "J",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;II",
            "Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    move-object/from16 v0, p9

    .line 230
    new-instance v1, Ljava/util/HashMap;

    const/4 v10, 0x1

    invoke-direct {v1, v10}, Ljava/util/HashMap;-><init>(I)V

    .line 231
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 232
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v11, 0x0

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const-string v6, ".SF"

    const-string v12, "META-INF/"

    if-eqz v5, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 233
    invoke-virtual {v5}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v7

    .line 234
    invoke-virtual {v7, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_1

    goto :goto_0

    :cond_1
    if-nez v11, :cond_2

    .line 237
    const-string v8, "META-INF/MANIFEST.MF"

    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    move-object v11, v5

    goto :goto_0

    .line 242
    :cond_2
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_3

    .line 243
    invoke-interface {v1, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 246
    :cond_3
    const-string v6, ".RSA"

    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_4

    const-string v6, ".DSA"

    .line 247
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_4

    const-string v6, ".EC"

    .line 248
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_0

    .line 249
    :cond_4
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    const/4 v13, 0x0

    if-nez v11, :cond_6

    .line 254
    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->JAR_SIG_NO_MANIFEST:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v2, v13, [Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$200(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    :cond_6
    move-object/from16 v9, p0

    move-wide/from16 v14, p1

    .line 262
    :try_start_0
    invoke-static {v9, v11, v14, v15}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object v8
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_0

    move-object/from16 v3, p4

    .line 268
    invoke-static {v8, v3, v0}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->parseManifest([BLjava/util/Set;Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v3

    .line 270
    invoke-static/range {p9 .. p9}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$000(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)Z

    move-result v5

    if-eqz v5, :cond_7

    return-void

    .line 274
    :cond_7
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v24, v5

    check-cast v24, Lasg_com/android/apksig/internal/jar/ManifestParser$Section;

    .line 276
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v25, v3

    check-cast v25, Ljava/util/Map;

    .line 282
    new-instance v7, Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v7, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 283
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v5, 0x2

    if-eqz v3, :cond_a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v18, v3

    check-cast v18, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 284
    invoke-virtual/range {v18 .. v18}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x2e

    .line 285
    invoke-virtual {v3, v4}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v4

    const/4 v10, -0x1

    if-eq v4, v10, :cond_9

    .line 291
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 292
    invoke-virtual {v3, v13, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 293
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    move-object/from16 v19, v10

    check-cast v19, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    if-nez v19, :cond_8

    .line 295
    sget-object v10, Lasg_com/android/apksig/ApkVerifier$Issue;->JAR_SIG_MISSING_FILE:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v5, v5, [Ljava/lang/Object;

    aput-object v3, v5, v13

    const/4 v3, 0x1

    aput-object v4, v5, v3

    invoke-static {v0, v10, v5}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$300(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    const/4 v10, 0x1

    goto :goto_1

    :cond_8
    const/16 v4, 0x9

    .line 299
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    .line 300
    new-instance v5, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    .line 302
    invoke-virtual/range {v19 .. v19}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v10

    const/4 v13, 0x0

    invoke-direct {v5, v4, v3, v10, v13}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$1;)V

    .line 303
    new-instance v3, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;

    const/16 v21, 0x0

    move-object/from16 v16, v3

    move-object/from16 v17, v4

    move-object/from16 v20, v5

    invoke-direct/range {v16 .. v21}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;-><init>(Ljava/lang/String;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$1;)V

    .line 304
    invoke-interface {v7, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v10, 0x1

    const/4 v13, 0x0

    goto :goto_1

    .line 287
    :cond_9
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Signature block file name does not contain extension: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 306
    :cond_a
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_b

    .line 307
    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->JAR_SIG_NO_SIGNATURES:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$200(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    :cond_b
    const/4 v2, 0x0

    .line 310
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v1

    const/16 v3, 0xa

    if-le v1, v3, :cond_c

    .line 311
    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->JAR_SIG_MAX_SIGNATURES_EXCEEDED:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 312
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-array v5, v5, [Ljava/lang/Object;

    aput-object v3, v5, v2

    const/4 v2, 0x1

    aput-object v4, v5, v2

    .line 311
    invoke-static {v0, v1, v5}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$200(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 319
    :cond_c
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;

    move-object v3, v2

    move-object/from16 v4, p0

    const/4 v10, 0x2

    move-wide/from16 v5, p1

    move-object v13, v7

    move/from16 v7, p7

    move-object/from16 v26, v8

    move/from16 v8, p8

    .line 320
    invoke-virtual/range {v3 .. v8}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->verifySigBlockAgainstSigFile(Lasg_com/android/apksig/util/DataSource;JII)V

    .line 322
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getResult()Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    move-result-object v3

    invoke-static {v3}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;->access$600(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;)Z

    move-result v3

    if-eqz v3, :cond_d

    .line 323
    iget-object v3, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->signers:Ljava/util/List;

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getResult()Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_d
    move-object v7, v13

    move-object/from16 v8, v26

    const/4 v5, 0x2

    goto :goto_2

    :cond_e
    move-object v13, v7

    move-object/from16 v26, v8

    const/4 v10, 0x2

    .line 326
    invoke-static/range {p9 .. p9}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$000(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)Z

    move-result v1

    if-eqz v1, :cond_f

    return-void

    .line 334
    :cond_f
    new-instance v8, Ljava/util/ArrayList;

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v8, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 335
    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_12

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;

    move-object/from16 v16, v2

    move-object/from16 v17, v26

    move-object/from16 v18, v24

    move-object/from16 v19, v25

    move-object/from16 v20, p5

    move-object/from16 v21, p6

    move/from16 v22, p7

    move/from16 v23, p8

    .line 336
    invoke-virtual/range {v16 .. v23}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->verifySigFileAgainstManifest([BLasg_com/android/apksig/internal/jar/ManifestParser$Section;Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;II)V

    .line 344
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->isIgnored()Z

    move-result v3

    if-eqz v3, :cond_10

    .line 345
    iget-object v3, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->ignoredSigners:Ljava/util/List;

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getResult()Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 347
    :cond_10
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getResult()Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    move-result-object v3

    invoke-static {v3}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;->access$600(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;)Z

    move-result v3

    if-eqz v3, :cond_11

    .line 348
    iget-object v3, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->signers:Ljava/util/List;

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getResult()Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 350
    :cond_11
    invoke-interface {v8, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 354
    :cond_12
    invoke-static/range {p9 .. p9}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$000(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)Z

    move-result v1

    if-eqz v1, :cond_13

    return-void

    .line 358
    :cond_13
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_14

    .line 359
    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->JAR_SIG_NO_SIGNATURES:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$200(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    :cond_14
    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-object/from16 v4, p3

    move-object/from16 v5, v25

    move-object v6, v8

    move/from16 v7, p7

    move-object v13, v8

    move/from16 v8, p8

    move-object/from16 v9, p9

    .line 374
    invoke-static/range {v1 .. v9}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->access$700(Lasg_com/android/apksig/util/DataSource;JLjava/util/Collection;Ljava/util/Map;Ljava/util/List;IILasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)Ljava/util/Set;

    move-result-object v1

    .line 383
    invoke-static/range {p9 .. p9}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$000(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)Z

    move-result v2

    if-eqz v2, :cond_15

    return-void

    .line 395
    :cond_15
    new-instance v2, Ljava/util/HashSet;

    iget-object v3, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->signers:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    mul-int/lit8 v3, v3, 0x2

    const/4 v4, 0x1

    add-int/2addr v3, v4

    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(I)V

    .line 396
    invoke-virtual {v11}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 397
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_16

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;

    .line 398
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getSignatureBlockEntryName()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v2, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 399
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getSignatureFileEntryName()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 401
    :cond_16
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_18

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 402
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v4

    .line 403
    invoke-virtual {v4, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_17

    const-string v5, "/"

    .line 404
    invoke-virtual {v4, v5}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_17

    .line 405
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_17

    .line 406
    sget-object v5, Lasg_com/android/apksig/ApkVerifier$Issue;->JAR_SIG_UNPROTECTED_ZIP_ENTRY:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v6, 0x1

    new-array v7, v6, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v4, v7, v6

    invoke-static {v0, v5, v7}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->access$300(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_5

    :cond_17
    const/4 v6, 0x0

    goto :goto_5

    .line 411
    :cond_18
    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;

    .line 412
    invoke-interface {v1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_19

    .line 413
    iget-object v4, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->signers:Ljava/util/List;

    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getResult()Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    move-result-object v3

    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 415
    :cond_19
    iget-object v4, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->ignoredSigners:Ljava/util/List;

    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Signer;->getResult()Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    move-result-object v3

    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_1a
    const/4 v3, 0x1

    .line 419
    iput-boolean v3, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->verified:Z

    return-void

    :catch_0
    move-exception v0

    move-object v1, v0

    .line 264
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Malformed ZIP entry: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v1}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method
