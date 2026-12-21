package asg_com.android.apksig.internal.x509;

import asg_com.android.apksig.internal.asn1.Asn1Class;
import asg_com.android.apksig.internal.asn1.Asn1Field;
import asg_com.android.apksig.internal.asn1.Asn1Type;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Asn1Class(type = Asn1Type.CHOICE)
public class Name {

    @Asn1Field(index = 0, type = Asn1Type.SEQUENCE_OF)
    public List<RelativeDistinguishedName> relativeDistinguishedNames;
}
