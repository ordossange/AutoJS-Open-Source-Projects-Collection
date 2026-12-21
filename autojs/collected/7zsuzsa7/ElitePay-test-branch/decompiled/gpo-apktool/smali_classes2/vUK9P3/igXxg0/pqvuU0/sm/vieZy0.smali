.class public LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;
.super Ljava/lang/Object;


# instance fields
.field private ct:I

.field private key:[B

.field private keyOff:B

.field private p2:Lorg/bouncycastle/math/ec/ECPoint;

.field private sm3c3:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

.field private sm3keybase:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;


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

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->ct:I

    const/16 v0, 0x20

    new-array v0, v0, [B

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->key:[B

    const/4 v0, 0x0

    iput-byte v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->keyOff:B

    return-void
.end method

.method private jHP0g9()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;-><init>()V

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3keybase:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;-><init>()V

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3c3:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->p2:Lorg/bouncycastle/math/ec/ECPoint;

    invoke-virtual {v0}, Lorg/bouncycastle/math/ec/ECPoint;->getX()Lorg/bouncycastle/math/ec/ECFieldElement;

    move-result-object v0

    invoke-virtual {v0}, Lorg/bouncycastle/math/ec/ECFieldElement;->toBigInteger()Ljava/math/BigInteger;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object v0

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3keybase:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    array-length v2, v0

    const/4 v3, 0x0

    invoke-virtual {v1, v0, v3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3c3:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    array-length v2, v0

    invoke-virtual {v1, v0, v3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->p2:Lorg/bouncycastle/math/ec/ECPoint;

    invoke-virtual {v0}, Lorg/bouncycastle/math/ec/ECPoint;->getY()Lorg/bouncycastle/math/ec/ECFieldElement;

    move-result-object v0

    invoke-virtual {v0}, Lorg/bouncycastle/math/ec/ECFieldElement;->toBigInteger()Ljava/math/BigInteger;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object v0

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3keybase:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    array-length v2, v0

    invoke-virtual {v1, v0, v3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->ct:I

    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->yUHUT0()V

    return-void
.end method

.method private yUHUT0()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3keybase:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    invoke-direct {v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;-><init>(LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;)V

    iget v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->ct:I

    shr-int/lit8 v1, v1, 0x18

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update(B)V

    iget v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->ct:I

    shr-int/lit8 v1, v1, 0x10

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update(B)V

    iget v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->ct:I

    shr-int/lit8 v1, v1, 0x8

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update(B)V

    iget v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->ct:I

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update(B)V

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->key:[B

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->doFinal([BI)I

    iput-byte v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->keyOff:B

    iget v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->ct:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->ct:I

    return-void
.end method


# virtual methods
.method public Decrypt([B)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    array-length v2, p1

    if-lt v1, v2, :cond_1

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3c3:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    array-length v2, p1

    invoke-virtual {v1, p1, v0, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    return-void

    :cond_1
    iget-byte v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->keyOff:B

    iget-object v3, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->key:[B

    array-length v3, v3

    if-ne v2, v3, :cond_2

    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->yUHUT0()V

    :cond_2
    aget-byte v2, p1, v1

    iget-object v3, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->key:[B

    iget-byte v4, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->keyOff:B

    add-int/lit8 v5, v4, 0x1

    int-to-byte v5, v5

    iput-byte v5, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->keyOff:B

    aget-byte v3, v3, v4

    xor-int/2addr v2, v3

    int-to-byte v2, v2

    aput-byte v2, p1, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method

.method public Dofinal([B)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->p2:Lorg/bouncycastle/math/ec/ECPoint;

    invoke-virtual {v0}, Lorg/bouncycastle/math/ec/ECPoint;->getY()Lorg/bouncycastle/math/ec/ECFieldElement;

    move-result-object v0

    invoke-virtual {v0}, Lorg/bouncycastle/math/ec/ECFieldElement;->toBigInteger()Ljava/math/BigInteger;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object v0

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3c3:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    array-length v2, v0

    const/4 v3, 0x0

    invoke-virtual {v1, v0, v3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3c3:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    invoke-virtual {v0, p1, v3}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->doFinal([BI)I

    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->jHP0g9()V

    return-void
.end method

.method public Encrypt([B)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->sm3c3:LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    array-length v1, p1

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    :goto_1
    array-length v0, p1

    if-lt v2, v0, :cond_1

    return-void

    :cond_1
    iget-byte v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->keyOff:B

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->key:[B

    array-length v1, v1

    if-ne v0, v1, :cond_2

    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->yUHUT0()V

    :cond_2
    aget-byte v0, p1, v2

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->key:[B

    iget-byte v3, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->keyOff:B

    add-int/lit8 v4, v3, 0x1

    int-to-byte v4, v4

    iput-byte v4, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->keyOff:B

    aget-byte v1, v1, v3

    xor-int/2addr v0, v1

    int-to-byte v0, v0

    aput-byte v0, p1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method public Init_dec(Ljava/math/BigInteger;Lorg/bouncycastle/math/ec/ECPoint;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2, p1}, Lorg/bouncycastle/math/ec/ECPoint;->multiply(Ljava/math/BigInteger;)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->p2:Lorg/bouncycastle/math/ec/ECPoint;

    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->jHP0g9()V

    return-void
.end method

.method public Init_enc(LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;Lorg/bouncycastle/math/ec/ECPoint;)Lorg/bouncycastle/math/ec/ECPoint;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p1, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_key_pair_generator:Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;

    invoke-virtual {p1}, Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;->generateKeyPair()Lorg/bouncycastle/crypto/AsymmetricCipherKeyPair;

    move-result-object p1

    invoke-virtual {p1}, Lorg/bouncycastle/crypto/AsymmetricCipherKeyPair;->getPrivate()Lorg/bouncycastle/crypto/params/AsymmetricKeyParameter;

    move-result-object v0

    check-cast v0, Lorg/bouncycastle/crypto/params/ECPrivateKeyParameters;

    invoke-virtual {p1}, Lorg/bouncycastle/crypto/AsymmetricCipherKeyPair;->getPublic()Lorg/bouncycastle/crypto/params/AsymmetricKeyParameter;

    move-result-object p1

    check-cast p1, Lorg/bouncycastle/crypto/params/ECPublicKeyParameters;

    invoke-virtual {v0}, Lorg/bouncycastle/crypto/params/ECPrivateKeyParameters;->getD()Ljava/math/BigInteger;

    move-result-object v0

    invoke-virtual {p1}, Lorg/bouncycastle/crypto/params/ECPublicKeyParameters;->getQ()Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p1

    invoke-virtual {p2, v0}, Lorg/bouncycastle/math/ec/ECPoint;->multiply(Ljava/math/BigInteger;)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p2

    iput-object p2, p0, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->p2:Lorg/bouncycastle/math/ec/ECPoint;

    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/vieZy0;->jHP0g9()V

    return-object p1
.end method
