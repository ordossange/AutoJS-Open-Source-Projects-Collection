package asg_com.android.apksig.internal.x509;

import asg_com.android.apksig.internal.asn1.Asn1Class;
import asg_com.android.apksig.internal.asn1.Asn1Field;
import asg_com.android.apksig.internal.asn1.Asn1Type;

/* JADX INFO: loaded from: classes5.dex */
@Asn1Class(type = Asn1Type.SEQUENCE)
public class Validity {

    @Asn1Field(index = 1, type = Asn1Type.CHOICE)
    public Time notAfter;

    @Asn1Field(index = 0, type = Asn1Type.CHOICE)
    public Time notBefore;
}
