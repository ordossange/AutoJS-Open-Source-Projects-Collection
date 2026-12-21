.class public Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;
.super Ljava/lang/Object;
.source "CentralDirectoryRecord.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord$ByLocalFileHeaderOffsetComparator;
    }
.end annotation


# static fields
.field public static final BY_LOCAL_FILE_HEADER_OFFSET_COMPARATOR:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;"
        }
    .end annotation
.end field

.field private static final GP_FLAGS_OFFSET:I = 0x8

.field private static final HEADER_SIZE_BYTES:I = 0x2e

.field private static final LOCAL_FILE_HEADER_OFFSET_OFFSET:I = 0x2a

.field private static final NAME_OFFSET:I = 0x2e

.field private static final RECORD_SIGNATURE:I = 0x2014b50


# instance fields
.field private final mCompressedSize:J

.field private final mCompressionMethod:S

.field private final mCrc32:J

.field private final mData:Ljava/nio/ByteBuffer;

.field private final mGpFlags:S

.field private final mLastModificationDate:I

.field private final mLastModificationTime:I

.field private final mLocalFileHeaderOffset:J

.field private final mName:Ljava/lang/String;

.field private final mNameSizeBytes:I

.field private final mUncompressedSize:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 35
    new-instance v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord$ByLocalFileHeaderOffsetComparator;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord$ByLocalFileHeaderOffsetComparator;-><init>(Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord$1;)V

    sput-object v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->BY_LOCAL_FILE_HEADER_OFFSET_COMPARATOR:Ljava/util/Comparator;

    return-void
.end method

.method private constructor <init>(Ljava/nio/ByteBuffer;SSIIJJJJLjava/lang/String;I)V
    .locals 0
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
            0x0,
            0x0,
            0x0
        }
        names = {
            "data",
            "gpFlags",
            "compressionMethod",
            "lastModificationTime",
            "lastModificationDate",
            "crc32",
            "compressedSize",
            "uncompressedSize",
            "localFileHeaderOffset",
            "name",
            "nameSizeBytes"
        }
    .end annotation

    .line 68
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 69
    iput-object p1, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mData:Ljava/nio/ByteBuffer;

    .line 70
    iput-short p2, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mGpFlags:S

    .line 71
    iput-short p3, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCompressionMethod:S

    .line 72
    iput p5, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mLastModificationDate:I

    .line 73
    iput p4, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mLastModificationTime:I

    .line 74
    iput-wide p6, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCrc32:J

    .line 75
    iput-wide p8, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCompressedSize:J

    .line 76
    iput-wide p10, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mUncompressedSize:J

    .line 77
    iput-wide p12, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mLocalFileHeaderOffset:J

    .line 78
    iput-object p14, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mName:Ljava/lang/String;

    .line 79
    iput p15, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mNameSizeBytes:I

    return-void
.end method

.method public static createWithDeflateCompressedData(Ljava/lang/String;IIJJJJ)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;
    .locals 18
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "name",
            "lastModifiedTime",
            "lastModifiedDate",
            "crc32",
            "compressedSize",
            "uncompressedSize",
            "localFileHeaderOffset"
        }
    .end annotation

    .line 226
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    move-object/from16 v15, p0

    invoke-virtual {v15, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    .line 229
    array-length v1, v0

    add-int/lit8 v1, v1, 0x2e

    .line 230
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    .line 231
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const v1, 0x2014b50

    .line 232
    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    const/16 v1, 0x14

    .line 233
    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    .line 234
    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    const/16 v3, 0x800

    .line 235
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const/16 v4, 0x8

    .line 236
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move/from16 v5, p1

    .line 237
    invoke-static {v2, v5}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    move/from16 v6, p2

    .line 238
    invoke-static {v2, v6}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    move-wide/from16 v7, p3

    .line 239
    invoke-static {v2, v7, v8}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt32(Ljava/nio/ByteBuffer;J)V

    move-wide/from16 v9, p5

    .line 240
    invoke-static {v2, v9, v10}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt32(Ljava/nio/ByteBuffer;J)V

    move-wide/from16 v11, p7

    .line 241
    invoke-static {v2, v11, v12}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt32(Ljava/nio/ByteBuffer;J)V

    .line 242
    array-length v1, v0

    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    const/4 v1, 0x0

    .line 243
    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    .line 244
    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    .line 245
    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    .line 246
    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    const-wide/16 v13, 0x0

    .line 247
    invoke-static {v2, v13, v14}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt32(Ljava/nio/ByteBuffer;J)V

    move-wide/from16 v13, p9

    .line 248
    invoke-static {v2, v13, v14}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt32(Ljava/nio/ByteBuffer;J)V

    .line 249
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 251
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v1

    if-nez v1, :cond_0

    .line 254
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 255
    new-instance v17, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    array-length v0, v0

    move-object/from16 v1, v17

    move/from16 v5, p1

    move/from16 v6, p2

    move-wide/from16 v7, p3

    move-wide/from16 v9, p5

    move-wide/from16 v11, p7

    move-wide/from16 v13, p9

    move-object/from16 v15, p0

    move/from16 v16, v0

    invoke-direct/range {v1 .. v16}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;-><init>(Ljava/nio/ByteBuffer;SSIIJJJJLjava/lang/String;I)V

    return-object v17

    .line 252
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "pos: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->position()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", limit: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->limit()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method static getName(Ljava/nio/ByteBuffer;II)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "record",
            "position",
            "nameLengthBytes"
        }
    .end annotation

    .line 272
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->hasArray()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 273
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    .line 274
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result p0

    add-int/2addr p0, p1

    goto :goto_0

    .line 276
    :cond_0
    new-array v0, p2, [B

    .line 278
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->position()I

    move-result v1

    .line 280
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 281
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 283
    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    const/4 p0, 0x0

    .line 286
    :goto_0
    new-instance p1, Ljava/lang/String;

    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {p1, v0, p0, p2, v1}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    return-object p1

    :catchall_0
    move-exception p1

    .line 283
    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 284
    throw p1
.end method

.method public static getRecord(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;
    .locals 20
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "buf"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/zip/ZipFormatException;
        }
    .end annotation

    move-object/from16 v1, p0

    .line 131
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->assertByteOrderLittleEndian(Ljava/nio/ByteBuffer;)V

    .line 132
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v0

    const/16 v2, 0x2e

    const-string v3, " bytes"

    if-lt v0, v2, :cond_2

    .line 138
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->position()I

    move-result v0

    .line 139
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v2

    const v4, 0x2014b50

    if-ne v2, v4, :cond_1

    add-int/lit8 v2, v0, 0x8

    .line 145
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 146
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v6

    .line 147
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v7

    .line 148
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt16(Ljava/nio/ByteBuffer;)I

    move-result v8

    .line 149
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt16(Ljava/nio/ByteBuffer;)I

    move-result v9

    .line 150
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt32(Ljava/nio/ByteBuffer;)J

    move-result-wide v10

    .line 151
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt32(Ljava/nio/ByteBuffer;)J

    move-result-wide v12

    .line 152
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt32(Ljava/nio/ByteBuffer;)J

    move-result-wide v14

    .line 153
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt16(Ljava/nio/ByteBuffer;)I

    move-result v2

    .line 154
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt16(Ljava/nio/ByteBuffer;)I

    move-result v4

    .line 155
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt16(Ljava/nio/ByteBuffer;)I

    move-result v5

    move-object/from16 v16, v3

    add-int/lit8 v3, v0, 0x2a

    .line 156
    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 157
    invoke-static/range {p0 .. p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt32(Ljava/nio/ByteBuffer;)J

    move-result-wide v17

    .line 158
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    add-int/lit8 v3, v2, 0x2e

    add-int/2addr v3, v4

    add-int/2addr v3, v5

    .line 160
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v4

    if-gt v3, v4, :cond_0

    add-int/lit8 v4, v0, 0x2e

    .line 166
    invoke-static {v1, v4, v2}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName(Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    move-result-object v19

    .line 167
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 168
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->limit()I

    move-result v4

    add-int/2addr v0, v3

    .line 172
    :try_start_0
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 173
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 175
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 178
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 179
    new-instance v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    move-object v4, v0

    move-wide/from16 v16, v17

    move-object/from16 v18, v19

    move/from16 v19, v2

    invoke-direct/range {v4 .. v19}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;-><init>(Ljava/nio/ByteBuffer;SSIIJJJJLjava/lang/String;I)V

    return-object v0

    :catchall_0
    move-exception v0

    .line 175
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 176
    throw v0

    .line 161
    :cond_0
    new-instance v0, Lasg_com/android/apksig/zip/ZipFormatException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Input too short. Need: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " bytes, available: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v3, v16

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/nio/BufferUnderflowException;

    invoke-direct {v2}, Ljava/nio/BufferUnderflowException;-><init>()V

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/zip/ZipFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    .line 141
    :cond_1
    new-instance v0, Lasg_com/android/apksig/zip/ZipFormatException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Not a Central Directory record. Signature: 0x"

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    int-to-long v2, v2

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    .line 143
    invoke-static {v2, v3}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lasg_com/android/apksig/zip/ZipFormatException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 133
    :cond_2
    new-instance v0, Lasg_com/android/apksig/zip/ZipFormatException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Input too short. Need at least: 46 bytes, available: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    invoke-virtual/range {p0 .. p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/nio/BufferUnderflowException;

    invoke-direct {v2}, Ljava/nio/BufferUnderflowException;-><init>()V

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/zip/ZipFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method


# virtual methods
.method public copyTo(Ljava/nio/ByteBuffer;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "output"
        }
    .end annotation

    .line 194
    iget-object v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mData:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    return-void
.end method

.method public createWithModifiedLocalFileHeaderOffset(J)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;
    .locals 18
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "localFileHeaderOffset"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 199
    iget-object v1, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mData:Ljava/nio/ByteBuffer;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v1

    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    .line 200
    iget-object v1, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mData:Ljava/nio/ByteBuffer;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 201
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 202
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const/16 v1, 0x2a

    move-wide/from16 v14, p1

    .line 203
    invoke-static {v3, v1, v14, v15}, Lasg_com/android/apksig/internal/zip/ZipUtils;->setUnsignedInt32(Ljava/nio/ByteBuffer;IJ)V

    .line 204
    new-instance v1, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    iget-short v4, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mGpFlags:S

    iget-short v5, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCompressionMethod:S

    iget v6, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mLastModificationTime:I

    iget v7, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mLastModificationDate:I

    iget-wide v8, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCrc32:J

    iget-wide v10, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCompressedSize:J

    iget-wide v12, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mUncompressedSize:J

    iget-object v2, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mName:Ljava/lang/String;

    iget v14, v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mNameSizeBytes:I

    move-object/from16 v16, v2

    move-object v2, v1

    move/from16 v17, v14

    move-wide/from16 v14, p1

    invoke-direct/range {v2 .. v17}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;-><init>(Ljava/nio/ByteBuffer;SSIIJJJJLjava/lang/String;I)V

    return-object v1
.end method

.method public getCompressedSize()J
    .locals 2

    .line 115
    iget-wide v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCompressedSize:J

    return-wide v0
.end method

.method public getCompressionMethod()S
    .locals 1

    .line 99
    iget-short v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCompressionMethod:S

    return v0
.end method

.method public getCrc32()J
    .locals 2

    .line 111
    iget-wide v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mCrc32:J

    return-wide v0
.end method

.method public getGpFlags()S
    .locals 1

    .line 95
    iget-short v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mGpFlags:S

    return v0
.end method

.method public getLastModificationDate()I
    .locals 1

    .line 107
    iget v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mLastModificationDate:I

    return v0
.end method

.method public getLastModificationTime()I
    .locals 1

    .line 103
    iget v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mLastModificationTime:I

    return v0
.end method

.method public getLocalFileHeaderOffset()J
    .locals 2

    .line 123
    iget-wide v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mLocalFileHeaderOffset:J

    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 87
    iget-object v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mName:Ljava/lang/String;

    return-object v0
.end method

.method public getNameSizeBytes()I
    .locals 1

    .line 91
    iget v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mNameSizeBytes:I

    return v0
.end method

.method public getSize()I
    .locals 1

    .line 83
    iget-object v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mData:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v0

    return v0
.end method

.method public getUncompressedSize()J
    .locals 2

    .line 119
    iget-wide v0, p0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->mUncompressedSize:J

    return-wide v0
.end method
