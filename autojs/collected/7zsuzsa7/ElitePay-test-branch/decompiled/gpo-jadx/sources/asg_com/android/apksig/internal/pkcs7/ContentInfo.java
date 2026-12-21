package asg_com.android.apksig.internal.pkcs7;

import asg_com.android.apksig.internal.asn1.Asn1Class;
import asg_com.android.apksig.internal.asn1.Asn1Field;
import asg_com.android.apksig.internal.asn1.Asn1OpaqueObject;
import asg_com.android.apksig.internal.asn1.Asn1Tagging;
import asg_com.android.apksig.internal.asn1.Asn1Type;

/* JADX INFO: loaded from: classes5.dex */
@Asn1Class(type = Asn1Type.SEQUENCE)
public class ContentInfo {

    @Asn1Field(index = 2, tagNumber = 0, tagging = Asn1Tagging.EXPLICIT, type = Asn1Type.ANY)
    public Asn1OpaqueObject content;

    @Asn1Field(index = 1, type = Asn1Type.OBJECT_IDENTIFIER)
    public String contentType;
}
