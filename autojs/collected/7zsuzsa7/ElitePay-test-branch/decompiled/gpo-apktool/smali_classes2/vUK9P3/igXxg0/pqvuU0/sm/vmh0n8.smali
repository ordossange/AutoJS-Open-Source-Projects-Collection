.class public LvUK9P3/igXxg0/pqvuU0/sm/vmh0n8;
.super Ljava/lang/Object;


# instance fields
.field public R:Ljava/math/BigInteger;

.field public keyra:Lorg/bouncycastle/math/ec/ECPoint;

.field public keyrb:Lorg/bouncycastle/math/ec/ECPoint;

.field public r:Ljava/math/BigInteger;

.field public s:Ljava/math/BigInteger;

.field public s1:[B

.field public s2:[B

.field public sa:[B

.field public sb:[B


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
