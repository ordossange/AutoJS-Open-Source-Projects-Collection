.class public LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;
.super Ljava/lang/Object;


# instance fields
.field private hexString:Z

.field private iv:Ljava/lang/String;

.field private secretKey:Ljava/lang/String;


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

    const-string v0, "DnaS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->iv:Ljava/lang/String;

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->hexString:Z

    return-void
.end method


# virtual methods
.method public decryptData_CBC(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    const/4 v1, 0x0

    iput v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    iget-boolean v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->hexString:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    invoke-static {v1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->kDMWh5(Ljava/lang/String;)[B

    move-result-object v1

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->iv:Ljava/lang/String;

    invoke-static {v2}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->kDMWh5(Ljava/lang/String;)[B

    move-result-object v2

    goto :goto_1

    :cond_1
    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    move-result-object v1

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->iv:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    move-result-object v2

    :goto_1
    new-instance v3, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;

    invoke-direct {v3}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;-><init>()V

    invoke-virtual {v3, v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sm4_setkey_dec(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)V

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->decode(Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {v3, v0, v2, p1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sm4_crypt_cbc(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B[B)[B

    move-result-object p1

    new-instance v0, Ljava/lang/String;

    const-string v1, "GBK"

    invoke-direct {v0, p1, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    const/4 p1, 0x0

    return-object p1
.end method

.method public decryptData_ECB(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    const/4 v1, 0x0

    iput v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    iget-boolean v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->hexString:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    invoke-static {v1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->kDMWh5(Ljava/lang/String;)[B

    move-result-object v1

    goto :goto_1

    :cond_1
    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    move-result-object v1

    :goto_1
    new-instance v2, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;

    invoke-direct {v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;-><init>()V

    invoke-virtual {v2, v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sm4_setkey_dec(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)V

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->decode(Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {v2, v0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sm4_crypt_ecb(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)[B

    move-result-object p1

    new-instance v0, Ljava/lang/String;

    const-string v1, "GBK"

    invoke-direct {v0, p1, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    const/4 p1, 0x0

    return-object p1
.end method

.method public encryptData_CBC(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    iput v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    iget-boolean v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->hexString:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    invoke-static {v1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->kDMWh5(Ljava/lang/String;)[B

    move-result-object v1

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->iv:Ljava/lang/String;

    invoke-static {v2}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->kDMWh5(Ljava/lang/String;)[B

    move-result-object v2

    goto :goto_1

    :cond_1
    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    move-result-object v1

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->iv:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    move-result-object v2

    :goto_1
    new-instance v3, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;

    invoke-direct {v3}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;-><init>()V

    invoke-virtual {v3, v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sm4_setkey_enc(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)V

    const-string v1, "GBK"

    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {v3, v0, v2, p1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sm4_crypt_cbc(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B[B)[B

    move-result-object p1

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->encode([B)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_2

    const-string v0, "\\s*|\t|\r|\n"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    const-string v0, ""

    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    const/4 p1, 0x0

    return-object p1
.end method

.method public encryptData_ECB(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    iput v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    iget-boolean v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->hexString:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    invoke-static {v1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->kDMWh5(Ljava/lang/String;)[B

    move-result-object v1

    goto :goto_1

    :cond_1
    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/oGwIe3;->secretKey:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    move-result-object v1

    :goto_1
    new-instance v2, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;

    invoke-direct {v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;-><init>()V

    invoke-virtual {v2, v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sm4_setkey_enc(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)V

    const-string v1, "GBK"

    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {v2, v0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sm4_crypt_ecb(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)[B

    move-result-object p1

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->encode([B)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_2

    const-string v0, "\\s*|\t|\r|\n"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    const-string v0, ""

    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    const/4 p1, 0x0

    return-object p1
.end method
