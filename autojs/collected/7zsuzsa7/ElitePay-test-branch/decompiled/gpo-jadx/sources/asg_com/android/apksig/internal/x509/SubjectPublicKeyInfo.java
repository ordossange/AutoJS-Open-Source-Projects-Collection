package asg_com.android.apksig.internal.x509;

import asg_com.android.apksig.internal.asn1.Asn1Class;
import asg_com.android.apksig.internal.asn1.Asn1Field;
import asg_com.android.apksig.internal.asn1.Asn1Type;
import asg_com.android.apksig.internal.pkcs7.AlgorithmIdentifier;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Asn1Class(type = Asn1Type.SEQUENCE)
public class SubjectPublicKeyInfo {

    @Asn1Field(index = 0, type = Asn1Type.SEQUENCE)
    public AlgorithmIdentifier algorithmIdentifier;

    @Asn1Field(index = 1, type = Asn1Type.BIT_STRING)
    public ByteBuffer subjectPublicKey;
}
