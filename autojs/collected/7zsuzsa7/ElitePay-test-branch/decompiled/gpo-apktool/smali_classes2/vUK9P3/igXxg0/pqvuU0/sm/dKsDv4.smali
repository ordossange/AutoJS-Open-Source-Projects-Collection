.class public LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;
.super Ljava/lang/Object;


# static fields
.field public static ecc_param:[Ljava/lang/String;


# instance fields
.field public final ecc_a:Ljava/math/BigInteger;

.field public final ecc_b:Ljava/math/BigInteger;

.field public final ecc_bc_spec:Lorg/bouncycastle/crypto/params/ECDomainParameters;

.field public final ecc_curve:Lorg/bouncycastle/math/ec/ECCurve;

.field public final ecc_gx:Ljava/math/BigInteger;

.field public final ecc_gx_fieldelement:Lorg/bouncycastle/math/ec/ECFieldElement;

.field public final ecc_gy:Ljava/math/BigInteger;

.field public final ecc_gy_fieldelement:Lorg/bouncycastle/math/ec/ECFieldElement;

.field public final ecc_key_pair_generator:Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;

.field public final ecc_n:Ljava/math/BigInteger;

.field public final ecc_p:Ljava/math/BigInteger;

.field public final ecc_point_g:Lorg/bouncycastle/math/ec/ECPoint;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x6

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "Dnau"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "Dnac"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "DnaO"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "Dnao"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "Dnai"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const-string v2, "DnaC"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    sput-object v0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_param:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/math/BigInteger;

    sget-object v1, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_param:[Ljava/lang/String;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    const/16 v2, 0x10

    invoke-direct {v0, v1, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_p:Ljava/math/BigInteger;

    new-instance v1, Ljava/math/BigInteger;

    sget-object v3, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_param:[Ljava/lang/String;

    const/4 v4, 0x1

    aget-object v3, v3, v4

    invoke-direct {v1, v3, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    iput-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_a:Ljava/math/BigInteger;

    new-instance v3, Ljava/math/BigInteger;

    sget-object v4, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_param:[Ljava/lang/String;

    const/4 v5, 0x2

    aget-object v4, v4, v5

    invoke-direct {v3, v4, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    iput-object v3, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_b:Ljava/math/BigInteger;

    new-instance v4, Ljava/math/BigInteger;

    sget-object v5, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_param:[Ljava/lang/String;

    const/4 v6, 0x3

    aget-object v5, v5, v6

    invoke-direct {v4, v5, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    iput-object v4, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_n:Ljava/math/BigInteger;

    new-instance v5, Ljava/math/BigInteger;

    sget-object v6, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_param:[Ljava/lang/String;

    const/4 v7, 0x4

    aget-object v6, v6, v7

    invoke-direct {v5, v6, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    iput-object v5, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_gx:Ljava/math/BigInteger;

    new-instance v6, Ljava/math/BigInteger;

    sget-object v7, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_param:[Ljava/lang/String;

    const/4 v8, 0x5

    aget-object v7, v7, v8

    invoke-direct {v6, v7, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    iput-object v6, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_gy:Ljava/math/BigInteger;

    new-instance v2, Lorg/bouncycastle/math/ec/ECFieldElement$Fp;

    invoke-direct {v2, v0, v5}, Lorg/bouncycastle/math/ec/ECFieldElement$Fp;-><init>(Ljava/math/BigInteger;Ljava/math/BigInteger;)V

    iput-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_gx_fieldelement:Lorg/bouncycastle/math/ec/ECFieldElement;

    new-instance v5, Lorg/bouncycastle/math/ec/ECFieldElement$Fp;

    invoke-direct {v5, v0, v6}, Lorg/bouncycastle/math/ec/ECFieldElement$Fp;-><init>(Ljava/math/BigInteger;Ljava/math/BigInteger;)V

    iput-object v5, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_gy_fieldelement:Lorg/bouncycastle/math/ec/ECFieldElement;

    new-instance v6, Lorg/bouncycastle/math/ec/ECCurve$Fp;

    invoke-direct {v6, v0, v1, v3}, Lorg/bouncycastle/math/ec/ECCurve$Fp;-><init>(Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;)V

    iput-object v6, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_curve:Lorg/bouncycastle/math/ec/ECCurve;

    new-instance v0, Lorg/bouncycastle/math/ec/ECPoint$Fp;

    invoke-direct {v0, v6, v2, v5}, Lorg/bouncycastle/math/ec/ECPoint$Fp;-><init>(Lorg/bouncycastle/math/ec/ECCurve;Lorg/bouncycastle/math/ec/ECFieldElement;Lorg/bouncycastle/math/ec/ECFieldElement;)V

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_point_g:Lorg/bouncycastle/math/ec/ECPoint;

    new-instance v1, Lorg/bouncycastle/crypto/params/ECDomainParameters;

    invoke-direct {v1, v6, v0, v4}, Lorg/bouncycastle/crypto/params/ECDomainParameters;-><init>(Lorg/bouncycastle/math/ec/ECCurve;Lorg/bouncycastle/math/ec/ECPoint;Ljava/math/BigInteger;)V

    iput-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_bc_spec:Lorg/bouncycastle/crypto/params/ECDomainParameters;

    new-instance v0, Lorg/bouncycastle/crypto/params/ECKeyGenerationParameters;

    new-instance v2, Ljava/security/SecureRandom;

    invoke-direct {v2}, Ljava/security/SecureRandom;-><init>()V

    invoke-direct {v0, v1, v2}, Lorg/bouncycastle/crypto/params/ECKeyGenerationParameters;-><init>(Lorg/bouncycastle/crypto/params/ECDomainParameters;Ljava/security/SecureRandom;)V

    new-instance v1, Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;

    invoke-direct {v1}, Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;-><init>()V

    iput-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_key_pair_generator:Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;

    invoke-virtual {v1, v0}, Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;->init(Lorg/bouncycastle/crypto/KeyGenerationParameters;)V

    return-void
.end method

.method public static yBbra7()LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;-><init>()V

    return-object v0
.end method


# virtual methods
.method public sm2GetZ([BLorg/bouncycastle/math/ec/ECPoint;)[B
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    invoke-direct {v0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;-><init>()V

    array-length v1, p1

    mul-int/lit8 v1, v1, 0x8

    shr-int/lit8 v2, v1, 0x8

    and-int/lit16 v2, v2, 0xff

    int-to-byte v2, v2

    invoke-virtual {v0, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update(B)V

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update(B)V

    array-length v1, p1

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    iget-object p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_a:Ljava/math/BigInteger;

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object p1

    array-length v1, p1

    invoke-virtual {v0, p1, v2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    iget-object p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_b:Ljava/math/BigInteger;

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object p1

    array-length v1, p1

    invoke-virtual {v0, p1, v2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    iget-object p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_gx:Ljava/math/BigInteger;

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object p1

    array-length v1, p1

    invoke-virtual {v0, p1, v2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    iget-object p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_gy:Ljava/math/BigInteger;

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object p1

    array-length v1, p1

    invoke-virtual {v0, p1, v2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    invoke-virtual {p2}, Lorg/bouncycastle/math/ec/ECPoint;->getX()Lorg/bouncycastle/math/ec/ECFieldElement;

    move-result-object p1

    invoke-virtual {p1}, Lorg/bouncycastle/math/ec/ECFieldElement;->toBigInteger()Ljava/math/BigInteger;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object p1

    array-length v1, p1

    invoke-virtual {v0, p1, v2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    invoke-virtual {p2}, Lorg/bouncycastle/math/ec/ECPoint;->getY()Lorg/bouncycastle/math/ec/ECFieldElement;

    move-result-object p1

    invoke-virtual {p1}, Lorg/bouncycastle/math/ec/ECFieldElement;->toBigInteger()Ljava/math/BigInteger;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->z8tYl5(Ljava/math/BigInteger;)[B

    move-result-object p1

    array-length p2, p1

    invoke-virtual {v0, p1, v2, p2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    invoke-virtual {v0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->getDigestSize()I

    move-result p1

    new-array p1, p1, [B

    invoke-virtual {v0, p1, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->doFinal([BI)I

    return-object p1
.end method

.method public sm2Sign([BLjava/math/BigInteger;Lorg/bouncycastle/math/ec/ECPoint;LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p3, Ljava/math/BigInteger;

    const/4 v0, 0x1

    invoke-direct {p3, v0, p1}, Ljava/math/BigInteger;-><init>(I[B)V

    :cond_1
    iget-object p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_key_pair_generator:Lorg/bouncycastle/crypto/generators/ECKeyPairGenerator;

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

    invoke-virtual {p1}, Lorg/bouncycastle/math/ec/ECPoint;->getX()Lorg/bouncycastle/math/ec/ECFieldElement;

    move-result-object p1

    invoke-virtual {p1}, Lorg/bouncycastle/math/ec/ECFieldElement;->toBigInteger()Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_n:Ljava/math/BigInteger;

    invoke-virtual {p1, v1}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    sget-object v1, Ljava/math/BigInteger;->ZERO:Ljava/math/BigInteger;

    invoke-virtual {p1, v1}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p1, v0}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_n:Ljava/math/BigInteger;

    invoke-virtual {v1, v2}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    sget-object v1, Ljava/math/BigInteger;->ONE:Ljava/math/BigInteger;

    invoke-virtual {p2, v1}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_n:Ljava/math/BigInteger;

    invoke-virtual {v1, v2}, Ljava/math/BigInteger;->modInverse(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {p1, p2}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/math/BigInteger;->subtract(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_n:Ljava/math/BigInteger;

    invoke-virtual {v0, v2}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_n:Ljava/math/BigInteger;

    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v0

    sget-object v1, Ljava/math/BigInteger;->ZERO:Ljava/math/BigInteger;

    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iput-object p1, p4, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->r:Ljava/math/BigInteger;

    iput-object v0, p4, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->s:Ljava/math/BigInteger;

    return-void
.end method

.method public sm2Verify([BLorg/bouncycastle/math/ec/ECPoint;Ljava/math/BigInteger;Ljava/math/BigInteger;LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p5, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->R:Ljava/math/BigInteger;

    new-instance v0, Ljava/math/BigInteger;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, Ljava/math/BigInteger;-><init>(I[B)V

    invoke-virtual {p3, p4}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    iget-object p3, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_n:Ljava/math/BigInteger;

    invoke-virtual {p1, p3}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    sget-object p3, Ljava/math/BigInteger;->ZERO:Ljava/math/BigInteger;

    invoke-virtual {p1, p3}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_1

    return-void

    :cond_1
    iget-object p3, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_point_g:Lorg/bouncycastle/math/ec/ECPoint;

    iget-object p4, p5, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->s:Ljava/math/BigInteger;

    invoke-virtual {p3, p4}, Lorg/bouncycastle/math/ec/ECPoint;->multiply(Ljava/math/BigInteger;)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p3

    invoke-virtual {p2, p1}, Lorg/bouncycastle/math/ec/ECPoint;->multiply(Ljava/math/BigInteger;)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p1

    invoke-virtual {p3, p1}, Lorg/bouncycastle/math/ec/ECPoint;->add(Lorg/bouncycastle/math/ec/ECPoint;)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p1

    invoke-virtual {p1}, Lorg/bouncycastle/math/ec/ECPoint;->getX()Lorg/bouncycastle/math/ec/ECFieldElement;

    move-result-object p1

    invoke-virtual {p1}, Lorg/bouncycastle/math/ec/ECFieldElement;->toBigInteger()Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/igXxg0/pqvuU0/sm/dKsDv4;->ecc_n:Ljava/math/BigInteger;

    invoke-virtual {p1, p2}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    iput-object p1, p5, LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;->R:Ljava/math/BigInteger;

    return-void
.end method
