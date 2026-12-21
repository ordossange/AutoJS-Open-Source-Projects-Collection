package asg_com.android.apksig;

import asg_com.android.apksig.apk.ApkFormatException;
import asg_com.android.apksig.util.DataSink;
import asg_com.android.apksig.util.DataSource;
import asg_com.android.apksig.util.RunnablesExecutor;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface ApkSignerEngine extends Closeable {

    public interface InspectJarEntryRequest {
        void done();

        DataSink getDataSink();

        String getEntryName();
    }

    @Deprecated
    public interface OutputApkSigningBlockRequest {
        void done();

        byte[] getApkSigningBlock();
    }

    public interface OutputApkSigningBlockRequest2 {
        void done();

        byte[] getApkSigningBlock();

        int getPaddingSizeBeforeApkSigningBlock();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    byte[] generateSourceStampCertificateDigest() throws SignatureException;

    Set<String> initWith(byte[] manifestBytes, Set<String> entryNames);

    void inputApkSigningBlock(DataSource apkSigningBlock) throws ApkFormatException, IllegalStateException, IOException;

    InputJarEntryInstructions inputJarEntry(String entryName) throws IllegalStateException;

    InputJarEntryInstructions.OutputPolicy inputJarEntryRemoved(String entryName) throws IllegalStateException;

    boolean isEligibleForSourceStamp();

    void outputDone() throws IllegalStateException;

    OutputJarSignatureRequest outputJarEntries() throws ApkFormatException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException;

    InspectJarEntryRequest outputJarEntry(String entryName) throws IllegalStateException;

    void outputJarEntryRemoved(String entryName) throws IllegalStateException;

    @Deprecated
    OutputApkSigningBlockRequest outputZipSections(DataSource zipEntries, DataSource zipCentralDirectory, DataSource zipEocd) throws ApkFormatException, IllegalStateException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException;

    OutputApkSigningBlockRequest2 outputZipSections2(DataSource zipEntries, DataSource zipCentralDirectory, DataSource zipEocd) throws ApkFormatException, IllegalStateException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException;

    void setExecutor(RunnablesExecutor executor);

    void signV4(DataSource data, File outputFile, boolean ignoreFailures) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, IOException;

    /* JADX INFO: renamed from: asg_com.android.apksig.ApkSignerEngine$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$isEligibleForSourceStamp(ApkSignerEngine _this) {
            return false;
        }

        public static void $default$setExecutor(ApkSignerEngine _this, RunnablesExecutor executor) {
            throw new UnsupportedOperationException("setExecutor method is not implemented");
        }

        public static Set $default$initWith(ApkSignerEngine _this, byte[] manifestBytes, Set entryNames) {
            throw new UnsupportedOperationException("initWith method is not implemented");
        }

        public static byte[] $default$generateSourceStampCertificateDigest(ApkSignerEngine _this) throws SignatureException {
            return new byte[0];
        }
    }

    public static class InputJarEntryInstructions {
        private final InspectJarEntryRequest mInspectJarEntryRequest;
        private final OutputPolicy mOutputPolicy;

        public enum OutputPolicy {
            SKIP,
            OUTPUT,
            OUTPUT_BY_ENGINE
        }

        public InputJarEntryInstructions(OutputPolicy outputPolicy) {
            this(outputPolicy, null);
        }

        public InputJarEntryInstructions(OutputPolicy outputPolicy, InspectJarEntryRequest inspectJarEntryRequest) {
            this.mOutputPolicy = outputPolicy;
            this.mInspectJarEntryRequest = inspectJarEntryRequest;
        }

        public OutputPolicy getOutputPolicy() {
            return this.mOutputPolicy;
        }

        public InspectJarEntryRequest getInspectJarEntryRequest() {
            return this.mInspectJarEntryRequest;
        }
    }

    public interface OutputJarSignatureRequest {
        void done();

        List<JarEntry> getAdditionalJarEntries();

        public static class JarEntry {
            private final byte[] mData;
            private final String mName;

            public JarEntry(String name, byte[] data) {
                this.mName = name;
                this.mData = (byte[]) data.clone();
            }

            public String getName() {
                return this.mName;
            }

            public byte[] getData() {
                return (byte[]) this.mData.clone();
            }
        }
    }
}
