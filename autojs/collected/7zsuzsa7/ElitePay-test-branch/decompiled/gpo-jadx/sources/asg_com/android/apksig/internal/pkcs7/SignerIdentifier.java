package asg_com.android.apksig.internal.pkcs7;

import asg_com.android.apksig.internal.asn1.Asn1Class;
import asg_com.android.apksig.internal.asn1.Asn1Field;
import asg_com.android.apksig.internal.asn1.Asn1Tagging;
import asg_com.android.apksig.internal.asn1.Asn1Type;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Asn1Class(type = Asn1Type.CHOICE)
public class SignerIdentifier {

    @Asn1Field(type = Asn1Type.SEQUENCE)
    public IssuerAndSerialNumber issuerAndSerialNumber;

    @Asn1Field(tagNumber = 0, tagging = Asn1Tagging.IMPLICIT, type = Asn1Type.OCTET_STRING)
    public ByteBuffer subjectKeyIdentifier;

    public SignerIdentifier() {
    }

    public SignerIdentifier(IssuerAndSerialNumber issuerAndSerialNumber) {
        this.issuerAndSerialNumber = issuerAndSerialNumber;
    }
}
