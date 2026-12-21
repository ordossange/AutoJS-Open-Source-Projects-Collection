package asg_com.android.apksig.internal.pkcs7;

import asg_com.android.apksig.internal.asn1.Asn1Class;
import asg_com.android.apksig.internal.asn1.Asn1Field;
import asg_com.android.apksig.internal.asn1.Asn1OpaqueObject;
import asg_com.android.apksig.internal.asn1.Asn1Type;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
@Asn1Class(type = Asn1Type.SEQUENCE)
public class IssuerAndSerialNumber {

    @Asn1Field(index = 1, type = Asn1Type.INTEGER)
    public BigInteger certificateSerialNumber;

    @Asn1Field(index = 0, type = Asn1Type.ANY)
    public Asn1OpaqueObject issuer;

    public IssuerAndSerialNumber() {
    }

    public IssuerAndSerialNumber(Asn1OpaqueObject issuer, BigInteger certificateSerialNumber) {
        this.issuer = issuer;
        this.certificateSerialNumber = certificateSerialNumber;
    }
}
