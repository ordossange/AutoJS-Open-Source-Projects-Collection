.class public LvUK9P3/igXxg0/pqvuU0/sm/kMpKg9;
.super Ljava/lang/Object;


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

.method public static ehRLm0([B[B)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-eqz p0, :cond_3

    array-length v1, p0

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    if-eqz p1, :cond_3

    array-length v1, p1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    array-length v0, p1

    new-array v0, v0, [B

    array-length v1, p1

    const/4 v2, 0x0

    invoke-static {p1, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    new-instance p1, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;

    invoke-direct {p1}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;-><init>()V

    invoke-static {}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->yBbra7()LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;

    move-result-object v1

    iget-object v2, v1, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_curve:Lorg/bouncycastle/math/ec/ECCurve;

    invoke-virtual {v2, p0}, Lorg/bouncycastle/math/ec/ECCurve;->decodePoint([B)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p0

    invoke-virtual {p1, v1, p0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->Init_enc(LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;Lorg/bouncycastle/math/ec/ECPoint;)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p0

    invoke-virtual {p1, v0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->Encrypt([B)V

    const/16 v1, 0x20

    new-array v1, v1, [B

    invoke-virtual {p1, v1}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->Dofinal([B)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lorg/bouncycastle/math/ec/ECPoint;->getEncoded()[B

    move-result-object p0

    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->byteToHex([B)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->byteToHex([B)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-static {v1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->byteToHex([B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->hexToByte(Ljava/lang/String;)[B

    move-result-object p0

    return-object p0

    :cond_3
    :goto_1
    return-object v0
.end method

.method public static gMtuj7([B[B)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-eqz p0, :cond_3

    array-length v1, p0

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    if-eqz p1, :cond_3

    array-length v1, p1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->byteToHex([B)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const/16 v2, 0x82

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->hexToByte(Ljava/lang/String;)[B

    move-result-object v1

    array-length p1, p1

    add-int/lit8 p1, p1, -0x61

    mul-int/lit8 p1, p1, 0x2

    add-int/lit16 v3, p1, 0x82

    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->hexToByte(Ljava/lang/String;)[B

    move-result-object v2

    add-int/lit16 p1, p1, 0xc2

    invoke-virtual {v0, v3, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->hexToByte(Ljava/lang/String;)[B

    move-result-object p1

    invoke-static {}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->yBbra7()LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;

    move-result-object v0

    new-instance v3, Ljava/math/BigInteger;

    const/4 v4, 0x1

    invoke-direct {v3, v4, p0}, Ljava/math/BigInteger;-><init>(I[B)V

    iget-object p0, v0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_curve:Lorg/bouncycastle/math/ec/ECCurve;

    invoke-virtual {p0, v1}, Lorg/bouncycastle/math/ec/ECCurve;->decodePoint([B)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p0

    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;-><init>()V

    invoke-virtual {v0, v3, p0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->Init_dec(Ljava/math/BigInteger;Lorg/bouncycastle/math/ec/ECPoint;)V

    invoke-virtual {v0, v2}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->Decrypt([B)V

    invoke-virtual {v0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->Dofinal([B)V

    return-object v2

    :cond_3
    :goto_1
    return-object v0
.end method

.method public static generateKeyPair()LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->yBbra7()LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;

    move-result-object v0

    iget-object v0, v0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_key_pair_generator:Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;

    invoke-virtual {v0}, Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;->generateKeyPair()Lorg/bouncycastle/crypto/AsymmetricCipherKeyPair;

    move-result-object v0

    invoke-virtual {v0}, Lorg/bouncycastle/crypto/AsymmetricCipherKeyPair;->getPrivate()Lorg/bouncycastle/crypto/params/AsymmetricKeyParameter;

    move-result-object v1

    check-cast v1, Lorg/bouncycastle/crypto/params/ECPrivateKeyParameters;

    invoke-virtual {v0}, Lorg/bouncycastle/crypto/AsymmetricCipherKeyPair;->getPublic()Lorg/bouncycastle/crypto/params/AsymmetricKeyParameter;

    move-result-object v0

    check-cast v0, Lorg/bouncycastle/crypto/params/ECPublicKeyParameters;

    invoke-virtual {v1}, Lorg/bouncycastle/crypto/params/ECPrivateKeyParameters;->getD()Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {v0}, Lorg/bouncycastle/crypto/params/ECPublicKeyParameters;->getQ()Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v0

    new-instance v2, LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;

    invoke-direct {v2}, LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;-><init>()V

    invoke-static {v1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object v1

    invoke-virtual {v2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;->setPrivatekey([B)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lorg/bouncycastle/math/ec/ECPoint;->getEncoded(Z)[B

    move-result-object v0

    invoke-virtual {v2, v0}, LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;->setPublickey([B)V

    return-object v2
.end method

.method public static opIhx6([B[B[B[B)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-eqz p1, :cond_3

    array-length v1, p1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    if-eqz p2, :cond_3

    array-length v1, p2

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->yBbra7()LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;

    move-result-object v2

    iget-object v1, v2, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_curve:Lorg/bouncycastle/math/ec/ECCurve;

    invoke-virtual {v1, p1}, Lorg/bouncycastle/math/ec/ECCurve;->decodePoint([B)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v4

    new-instance p1, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    invoke-direct {p1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;-><init>()V

    invoke-virtual {v2, p0, v4}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->sm2GetZ([BLorg/bouncycastle/math/ec/ECPoint;)[B

    move-result-object p0

    array-length v1, p0

    invoke-virtual {p1, p0, v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    array-length p0, p2

    invoke-virtual {p1, p2, v0, p0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    const/16 p0, 0x20

    new-array v3, p0, [B

    invoke-virtual {p1, v3, v0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->doFinal([BI)I

    invoke-static {p3}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->byteToHex([B)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->kDMWh5(Ljava/lang/String;)[B

    move-result-object p1

    const/4 p2, 0x1

    invoke-static {p1, p2, p0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->ke8Ht5([BII)[B

    move-result-object p2

    invoke-static {p2}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->ibnLm6([B)Ljava/math/BigInteger;

    move-result-object p2

    const/16 p3, 0x21

    invoke-static {p1, p3, p0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->ke8Ht5([BII)[B

    move-result-object p0

    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->ibnLm6([B)Ljava/math/BigInteger;

    move-result-object p0

    new-instance p1, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;

    invoke-direct {p1}, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;-><init>()V

    iput-object p2, p1, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->r:Ljava/math/BigInteger;

    iput-object p0, p1, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->s:Ljava/math/BigInteger;

    iget-object v5, p1, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->r:Ljava/math/BigInteger;

    iget-object v6, p1, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->s:Ljava/math/BigInteger;

    move-object v7, p1

    invoke-virtual/range {v2 .. v7}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->sm2Verify([BLorg/bouncycastle/math/ec/ECPoint;Ljava/math/BigInteger;Ljava/math/BigInteger;LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;)V

    iget-object p0, p1, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->r:Ljava/math/BigInteger;

    iget-object p1, p1, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->R:Ljava/math/BigInteger;

    invoke-virtual {p0, p1}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0

    :cond_3
    :goto_1
    return v0
.end method

.method public static pj0iK6([B[B[B)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-eqz p1, :cond_3

    array-length v1, p1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    if-eqz p2, :cond_3

    array-length v1, p2

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->yBbra7()LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;

    move-result-object v0

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->ibnLm6([B)Ljava/math/BigInteger;

    move-result-object p1

    iget-object v1, v0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_point_g:Lorg/bouncycastle/math/ec/ECPoint;

    invoke-virtual {v1, p1}, Lorg/bouncycastle/math/ec/ECPoint;->multiply(Ljava/math/BigInteger;)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v1

    new-instance v2, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    invoke-direct {v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;-><init>()V

    invoke-virtual {v0, p0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->sm2GetZ([BLorg/bouncycastle/math/ec/ECPoint;)[B

    move-result-object p0

    array-length v3, p0

    const/4 v4, 0x0

    invoke-virtual {v2, p0, v4, v3}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    array-length p0, p2

    invoke-virtual {v2, p2, v4, p0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    const/16 p0, 0x20

    new-array p0, p0, [B

    invoke-virtual {v2, p0, v4}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->doFinal([BI)I

    new-instance p2, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;

    invoke-direct {p2}, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;-><init>()V

    invoke-virtual {v0, p0, p1, v1, p2}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->sm2Sign([BLjava/math/BigInteger;Lorg/bouncycastle/math/ec/ECPoint;LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;)V

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Dnaq"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p2, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->r:Ljava/math/BigInteger;

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object p1

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->spfXn3([B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    iget-object p1, p2, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->s:Ljava/math/BigInteger;

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object p1

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->spfXn3([B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->kDMWh5(Ljava/lang/String;)[B

    move-result-object p0

    return-object p0

    :cond_3
    :goto_1
    return-object v0
.end method
