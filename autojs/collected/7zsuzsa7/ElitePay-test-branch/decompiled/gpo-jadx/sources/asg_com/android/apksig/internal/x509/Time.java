package asg_com.android.apksig.internal.x509;

import asg_com.android.apksig.internal.asn1.Asn1Class;
import asg_com.android.apksig.internal.asn1.Asn1Field;
import asg_com.android.apksig.internal.asn1.Asn1Type;

/* JADX INFO: loaded from: classes5.dex */
@Asn1Class(type = Asn1Type.CHOICE)
public class Time {

    @Asn1Field(type = Asn1Type.GENERALIZED_TIME)
    public String generalizedTime;

    @Asn1Field(type = Asn1Type.UTC_TIME)
    public String utcTime;
}
