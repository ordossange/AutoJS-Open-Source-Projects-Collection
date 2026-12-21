package asg_com.android.apksig.internal.pkcs7;

import asg_com.android.apksig.internal.asn1.Asn1Class;
import asg_com.android.apksig.internal.asn1.Asn1Field;
import asg_com.android.apksig.internal.asn1.Asn1Tagging;
import asg_com.android.apksig.internal.asn1.Asn1Type;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Asn1Class(type = Asn1Type.SEQUENCE)
public class EncapsulatedContentInfo {

    @Asn1Field(index = 1, optional = true, tagNumber = 0, tagging = Asn1Tagging.EXPLICIT, type = Asn1Type.OCTET_STRING)
    public ByteBuffer content;

    @Asn1Field(index = 0, type = Asn1Type.OBJECT_IDENTIFIER)
    public String contentType;

    public EncapsulatedContentInfo() {
    }

    public EncapsulatedContentInfo(String contentTypeOid) {
        this.contentType = contentTypeOid;
    }
}
