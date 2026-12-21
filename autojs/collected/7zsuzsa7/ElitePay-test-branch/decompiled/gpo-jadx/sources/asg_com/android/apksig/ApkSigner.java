package asg_com.android.apksig;

import asg_com.android.apksig.ApkSigner;
import asg_com.android.apksig.ApkSignerEngine;
import asg_com.android.apksig.DefaultApkSignerEngine;
import asg_com.android.apksig.Hints;
import asg_com.android.apksig.KeyConfig;
import asg_com.android.apksig.apk.ApkFormatException;
import asg_com.android.apksig.apk.ApkSigningBlockNotFoundException;
import asg_com.android.apksig.apk.ApkUtils;
import asg_com.android.apksig.apk.MinSdkVersionException;
import asg_com.android.apksig.internal.util.ByteBufferDataSource;
import asg_com.android.apksig.internal.zip.CentralDirectoryRecord;
import asg_com.android.apksig.internal.zip.EocdRecord;
import asg_com.android.apksig.internal.zip.LocalFileRecord;
import asg_com.android.apksig.internal.zip.ZipUtils;
import asg_com.android.apksig.util.DataSink;
import asg_com.android.apksig.util.DataSinks;
import asg_com.android.apksig.util.DataSource;
import asg_com.android.apksig.util.DataSources;
import asg_com.android.apksig.util.ReadableDataSink;
import asg_com.android.apksig.zip.ZipFormatException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SignatureException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import mx_android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes5.dex */
public class ApkSigner {
    private static final short ALIGNMENT_ZIP_EXTRA_DATA_FIELD_HEADER_ID = -9931;
    private static final short ALIGNMENT_ZIP_EXTRA_DATA_FIELD_MIN_SIZE_BYTES = 6;
    private static final short ANDROID_FILE_ALIGNMENT_BYTES = 4096;
    private static final String ANDROID_MANIFEST_ZIP_ENTRY_NAME = "AndroidManifest.xml";
    private final boolean mAlignFileSize;
    private final boolean mAlignmentPreserved;
    private final String mCreatedBy;
    private final boolean mDebuggableApkPermitted;
    private final boolean mForceSourceStampOverwrite;
    private final DataSource mInputApkDataSource;
    private final File mInputApkFile;
    private final int mLibraryPageAlignmentBytes;
    private final Integer mMinSdkVersion;
    private final boolean mOtherSignersSignaturesPreserved;
    private final DataSink mOutputApkDataSink;
    private final DataSource mOutputApkDataSource;
    private final File mOutputApkFile;
    private final File mOutputV4File;
    private final int mRotationMinSdkVersion;
    private final boolean mRotationTargetsDevRelease;
    private final List<SignerConfig> mSignerConfigs;
    private final ApkSignerEngine mSignerEngine;
    private final SigningCertificateLineage mSigningCertificateLineage;
    private final SignerConfig mSourceStampSignerConfig;
    private final SigningCertificateLineage mSourceStampSigningCertificateLineage;
    private final boolean mSourceStampTimestampEnabled;
    private final boolean mV1SigningEnabled;
    private final boolean mV2SigningEnabled;
    private final boolean mV3SigningEnabled;
    private final boolean mV4ErrorReportingEnabled;
    private final boolean mV4SigningEnabled;
    private final boolean mVerityEnabled;

    /* synthetic */ ApkSigner(List list, SignerConfig signerConfig, SigningCertificateLineage signingCertificateLineage, boolean z, boolean z2, Integer num, int i, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, int i2, String str, ApkSignerEngine apkSignerEngine, File file, DataSource dataSource, File file2, DataSink dataSink, DataSource dataSource2, File file3, SigningCertificateLineage signingCertificateLineage2, AnonymousClass1 anonymousClass1) {
        this(list, signerConfig, signingCertificateLineage, z, z2, num, i, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, i2, str, apkSignerEngine, file, dataSource, file2, dataSink, dataSource2, file3, signingCertificateLineage2);
    }

    private ApkSigner(List<SignerConfig> signerConfigs, SignerConfig sourceStampSignerConfig, SigningCertificateLineage sourceStampSigningCertificateLineage, boolean forceSourceStampOverwrite, boolean sourceStampTimestampEnabled, Integer minSdkVersion, int rotationMinSdkVersion, boolean rotationTargetsDevRelease, boolean v1SigningEnabled, boolean v2SigningEnabled, boolean v3SigningEnabled, boolean v4SigningEnabled, boolean alignFileSize, boolean verityEnabled, boolean v4ErrorReportingEnabled, boolean debuggableApkPermitted, boolean otherSignersSignaturesPreserved, boolean alignmentPreserved, int libraryPageAlignmentBytes, String createdBy, ApkSignerEngine signerEngine, File inputApkFile, DataSource inputApkDataSource, File outputApkFile, DataSink outputApkDataSink, DataSource outputApkDataSource, File outputV4File, SigningCertificateLineage signingCertificateLineage) {
        this.mSignerConfigs = signerConfigs;
        this.mSourceStampSignerConfig = sourceStampSignerConfig;
        this.mSourceStampSigningCertificateLineage = sourceStampSigningCertificateLineage;
        this.mForceSourceStampOverwrite = forceSourceStampOverwrite;
        this.mSourceStampTimestampEnabled = sourceStampTimestampEnabled;
        this.mMinSdkVersion = minSdkVersion;
        this.mRotationMinSdkVersion = rotationMinSdkVersion;
        this.mRotationTargetsDevRelease = rotationTargetsDevRelease;
        this.mV1SigningEnabled = v1SigningEnabled;
        this.mV2SigningEnabled = v2SigningEnabled;
        this.mV3SigningEnabled = v3SigningEnabled;
        this.mV4SigningEnabled = v4SigningEnabled;
        this.mAlignFileSize = alignFileSize;
        this.mVerityEnabled = verityEnabled;
        this.mV4ErrorReportingEnabled = v4ErrorReportingEnabled;
        this.mDebuggableApkPermitted = debuggableApkPermitted;
        this.mOtherSignersSignaturesPreserved = otherSignersSignaturesPreserved;
        this.mAlignmentPreserved = alignmentPreserved;
        this.mLibraryPageAlignmentBytes = libraryPageAlignmentBytes;
        this.mCreatedBy = createdBy;
        this.mSignerEngine = signerEngine;
        this.mInputApkFile = inputApkFile;
        this.mInputApkDataSource = inputApkDataSource;
        this.mOutputApkFile = outputApkFile;
        this.mOutputApkDataSink = outputApkDataSink;
        this.mOutputApkDataSource = outputApkDataSource;
        this.mOutputV4File = outputV4File;
        this.mSigningCertificateLineage = signingCertificateLineage;
    }

    public void sign() throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th;
        DataSource dataSourceAsDataSource;
        DataSource dataSourceAsDataSource2;
        RandomAccessFile randomAccessFile2 = null;
        try {
            DataSource dataSource = this.mInputApkDataSource;
            if (dataSource != null) {
                dataSourceAsDataSource = dataSource;
                randomAccessFile = null;
            } else if (this.mInputApkFile != null) {
                randomAccessFile = new RandomAccessFile(this.mInputApkFile, "r");
                try {
                    dataSourceAsDataSource = DataSources.asDataSource(randomAccessFile);
                } catch (Throwable th2) {
                    th = th2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    throw th;
                }
            } else {
                throw new IllegalStateException("Input APK not specified");
            }
            try {
                DataSink dataSink = this.mOutputApkDataSink;
                if (dataSink != null) {
                    dataSourceAsDataSource2 = this.mOutputApkDataSource;
                } else if (this.mOutputApkFile != null) {
                    RandomAccessFile randomAccessFile3 = new RandomAccessFile(this.mOutputApkFile, "rw");
                    try {
                        randomAccessFile3.setLength(0L);
                        DataSink dataSinkAsDataSink = DataSinks.asDataSink(randomAccessFile3);
                        dataSourceAsDataSource2 = DataSources.asDataSource(randomAccessFile3);
                        dataSink = dataSinkAsDataSink;
                        randomAccessFile2 = randomAccessFile3;
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile2 = randomAccessFile3;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("Output APK not specified");
                }
                sign(dataSourceAsDataSource, dataSink, dataSourceAsDataSource2);
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            randomAccessFile = null;
            th = th5;
        }
    }

    private void sign(DataSource inputApk, DataSink outputApkOut, DataSource outputApkIn) throws ApkFormatException, SignatureException, NoSuchAlgorithmException, IOException, InvalidKeyException {
        long zipCentralDirectoryOffset;
        DataSource contents;
        int minSdkVersionFromApk;
        ArrayList arrayList;
        ApkSignerEngine apkSignerEngineBuild;
        int i;
        int i2;
        ApkSigner apkSigner;
        DataSource dataSource;
        ArrayList arrayList2;
        ApkSignerEngine apkSignerEngine;
        ApkUtils.ZipSections zipSections;
        ApkSigner apkSigner2;
        DataSink dataSink;
        boolean z;
        int i3;
        byte[] bArr;
        String str;
        ApkUtils.ZipSections zipSections2;
        int i4;
        ArrayList arrayList3;
        ApkSignerEngine apkSignerEngine2;
        HashMap map;
        Hints.ByteRange byteRangeClampToAbsoluteByteRange;
        try {
            ApkUtils.ZipSections zipSectionsFindZipSections = ApkUtils.findZipSections(inputApk);
            try {
                ApkUtils.ApkSigningBlock apkSigningBlockFindApkSigningBlock = ApkUtils.findApkSigningBlock(inputApk, zipSectionsFindZipSections);
                zipCentralDirectoryOffset = apkSigningBlockFindApkSigningBlock.getStartOffset();
                try {
                    contents = apkSigningBlockFindApkSigningBlock.getContents();
                } catch (ApkSigningBlockNotFoundException unused) {
                    contents = null;
                }
            } catch (ApkSigningBlockNotFoundException unused2) {
                zipCentralDirectoryOffset = -1;
            }
            if (zipCentralDirectoryOffset == -1) {
                zipCentralDirectoryOffset = zipSectionsFindZipSections.getZipCentralDirectoryOffset();
            }
            DataSource dataSourceSlice = inputApk.slice(0L, zipCentralDirectoryOffset);
            List<CentralDirectoryRecord> zipCentralDirectory = parseZipCentralDirectory(getZipCentralDirectory(inputApk, zipSectionsFindZipSections), zipSectionsFindZipSections);
            List<Hints.PatternWithRange> listExtractPinPatterns = extractPinPatterns(zipCentralDirectory, dataSourceSlice);
            ArrayList arrayList4 = listExtractPinPatterns == null ? null : new ArrayList();
            ApkSignerEngine apkSignerEngine3 = this.mSignerEngine;
            if (apkSignerEngine3 != null) {
                apkSignerEngineBuild = apkSignerEngine3;
                arrayList = arrayList4;
            } else {
                Integer num = this.mMinSdkVersion;
                if (num != null) {
                    minSdkVersionFromApk = num.intValue();
                } else {
                    minSdkVersionFromApk = getMinSdkVersionFromApk(zipCentralDirectory, dataSourceSlice);
                }
                ArrayList arrayList5 = new ArrayList(this.mSignerConfigs.size());
                Iterator<SignerConfig> it = this.mSignerConfigs.iterator();
                while (it.hasNext()) {
                    SignerConfig next = it.next();
                    Iterator<SignerConfig> it2 = it;
                    ArrayList arrayList6 = arrayList4;
                    DefaultApkSignerEngine.SignerConfig.Builder builder = new DefaultApkSignerEngine.SignerConfig.Builder(next.getName(), next.getKeyConfig(), next.getCertificates(), next.getDeterministicDsaSigning());
                    int minSdkVersion = next.getMinSdkVersion();
                    SigningCertificateLineage signingCertificateLineage = next.getSigningCertificateLineage();
                    if (minSdkVersion > 0) {
                        builder.setLineageForMinSdkVersion(signingCertificateLineage, minSdkVersion);
                    }
                    arrayList5.add(builder.build());
                    it = it2;
                    arrayList4 = arrayList6;
                }
                arrayList = arrayList4;
                DefaultApkSignerEngine.Builder rotationTargetsDevRelease = new DefaultApkSignerEngine.Builder(arrayList5, minSdkVersionFromApk).setV1SigningEnabled(this.mV1SigningEnabled).setV2SigningEnabled(this.mV2SigningEnabled).setV3SigningEnabled(this.mV3SigningEnabled).setVerityEnabled(this.mVerityEnabled).setDebuggableApkPermitted(this.mDebuggableApkPermitted).setOtherSignersSignaturesPreserved(this.mOtherSignersSignaturesPreserved).setSigningCertificateLineage(this.mSigningCertificateLineage).setMinSdkVersionForRotation(this.mRotationMinSdkVersion).setRotationTargetsDevRelease(this.mRotationTargetsDevRelease);
                String str2 = this.mCreatedBy;
                if (str2 != null) {
                    rotationTargetsDevRelease.setCreatedBy(str2);
                }
                SignerConfig signerConfig = this.mSourceStampSignerConfig;
                if (signerConfig != null) {
                    rotationTargetsDevRelease.setStampSignerConfig(new DefaultApkSignerEngine.SignerConfig.Builder(signerConfig.getName(), this.mSourceStampSignerConfig.getKeyConfig(), this.mSourceStampSignerConfig.getCertificates(), this.mSourceStampSignerConfig.getDeterministicDsaSigning()).build());
                    rotationTargetsDevRelease.setSourceStampTimestampEnabled(this.mSourceStampTimestampEnabled);
                }
                SigningCertificateLineage signingCertificateLineage2 = this.mSourceStampSigningCertificateLineage;
                if (signingCertificateLineage2 != null) {
                    rotationTargetsDevRelease.setSourceStampSigningCertificateLineage(signingCertificateLineage2);
                }
                apkSignerEngineBuild = rotationTargetsDevRelease.build();
            }
            if (contents != null) {
                apkSignerEngineBuild.inputApkSigningBlock(contents);
            }
            ArrayList<CentralDirectoryRecord> arrayList7 = new ArrayList(zipCentralDirectory);
            Collections.sort(arrayList7, CentralDirectoryRecord.BY_LOCAL_FILE_HEADER_OFFSET_COMPARATOR);
            HashMap map2 = new HashMap(zipCentralDirectory.size());
            long j = 0;
            int i5 = -1;
            int i6 = -1;
            byte[] uncompressedData = null;
            long jOutputDataToOutputApk = 0;
            for (CentralDirectoryRecord centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset : arrayList7) {
                String name = centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset.getName();
                int i7 = i5;
                if (!Hints.PIN_BYTE_RANGE_ZIP_ENTRY_NAME.equals(name)) {
                    if ("stamp-cert-sha256".equals(name)) {
                        try {
                            uncompressedData = LocalFileRecord.getUncompressedData(dataSourceSlice, centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset, dataSourceSlice.size());
                        } catch (ZipFormatException unused3) {
                            throw new ApkFormatException("Bad source stamp entry");
                        }
                    } else {
                        ApkSignerEngine.InputJarEntryInstructions inputJarEntryInstructionsInputJarEntry = apkSignerEngineBuild.inputJarEntry(name);
                        int i8 = AnonymousClass1.$SwitchMap$asg_com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[inputJarEntryInstructionsInputJarEntry.getOutputPolicy().ordinal()];
                        if (i8 == 1) {
                            z = true;
                        } else {
                            if (i8 != 2 && i8 != 3) {
                                throw new RuntimeException("Unknown output policy: " + inputJarEntryInstructionsInputJarEntry.getOutputPolicy());
                            }
                            z = false;
                        }
                        long localFileHeaderOffset = centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset.getLocalFileHeaderOffset();
                        if (localFileHeaderOffset > j) {
                            long j2 = localFileHeaderOffset - j;
                            str = name;
                            i3 = i6;
                            zipSections2 = zipSectionsFindZipSections;
                            i4 = i7;
                            bArr = uncompressedData;
                            dataSourceSlice.feed(j, j2, outputApkOut);
                            jOutputDataToOutputApk += j2;
                            j = localFileHeaderOffset;
                        } else {
                            i3 = i6;
                            bArr = uncompressedData;
                            str = name;
                            zipSections2 = zipSectionsFindZipSections;
                            i4 = i7;
                        }
                        try {
                            LocalFileRecord record = LocalFileRecord.getRecord(dataSourceSlice, centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset, dataSourceSlice.size());
                            long size = j + record.getSize();
                            ApkSignerEngine.InspectJarEntryRequest inspectJarEntryRequest = inputJarEntryInstructionsInputJarEntry.getInspectJarEntryRequest();
                            if (inspectJarEntryRequest != null) {
                                fulfillInspectInputJarEntryRequest(dataSourceSlice, record, inspectJarEntryRequest);
                            }
                            if (z) {
                                int lastModificationDate = centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset.getLastModificationDate();
                                int lastModificationTime = centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset.getLastModificationTime();
                                if (i4 == -1 || lastModificationDate > i4 || (lastModificationDate == i4 && lastModificationTime > i3)) {
                                    i4 = lastModificationDate;
                                    i3 = lastModificationTime;
                                }
                                ApkSignerEngine.InspectJarEntryRequest inspectJarEntryRequestOutputJarEntry = apkSignerEngineBuild.outputJarEntry(str);
                                if (inspectJarEntryRequestOutputJarEntry != null) {
                                    fulfillInspectInputJarEntryRequest(dataSourceSlice, record, inspectJarEntryRequestOutputJarEntry);
                                }
                                long j3 = jOutputDataToOutputApk;
                                int i9 = i3;
                                arrayList3 = arrayList;
                                apkSignerEngine2 = apkSignerEngineBuild;
                                OutputSizeAndDataOffset outputSizeAndDataOffsetOutputInputJarEntryLfhRecord = outputInputJarEntryLfhRecord(dataSourceSlice, record, outputApkOut, j3);
                                long j4 = outputSizeAndDataOffsetOutputInputJarEntryLfhRecord.outputBytes + j3;
                                HashMap map3 = map2;
                                long j5 = outputSizeAndDataOffsetOutputInputJarEntryLfhRecord.dataOffsetBytes + j3;
                                if (listExtractPinPatterns != null) {
                                    Iterator<Hints.PatternWithRange> it3 = listExtractPinPatterns.iterator();
                                    boolean z2 = false;
                                    while (it3.hasNext()) {
                                        Hints.PatternWithRange next2 = it3.next();
                                        Iterator<Hints.PatternWithRange> it4 = it3;
                                        if (next2.matcher(centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset.getName()).matches() && (byteRangeClampToAbsoluteByteRange = next2.ClampToAbsoluteByteRange(new Hints.ByteRange(j5, j4))) != null) {
                                            arrayList3.add(byteRangeClampToAbsoluteByteRange);
                                            z2 = true;
                                        }
                                        it3 = it4;
                                    }
                                    if (z2) {
                                        arrayList3.add(new Hints.ByteRange(j3, j5));
                                    }
                                }
                                if (j3 != record.getStartOffsetInArchive()) {
                                    centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset = centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset.createWithModifiedLocalFileHeaderOffset(j3);
                                }
                                map = map3;
                                map.put(str, centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset);
                                i6 = i9;
                                jOutputDataToOutputApk = j4;
                            } else {
                                int i10 = i3;
                                arrayList3 = arrayList;
                                apkSignerEngine2 = apkSignerEngineBuild;
                                map = map2;
                                i6 = i10;
                            }
                            i5 = i4;
                            map2 = map;
                            apkSignerEngineBuild = apkSignerEngine2;
                            zipSectionsFindZipSections = zipSections2;
                            j = size;
                            uncompressedData = bArr;
                            arrayList = arrayList3;
                        } catch (ZipFormatException e) {
                            throw new ApkFormatException("Malformed ZIP entry: " + centralDirectoryRecordCreateWithModifiedLocalFileHeaderOffset.getName(), e);
                        }
                    }
                }
                i5 = i7;
            }
            int i11 = i6;
            byte[] bArr2 = uncompressedData;
            ApkUtils.ZipSections zipSections3 = zipSectionsFindZipSections;
            ArrayList arrayList8 = arrayList;
            int i12 = i5;
            ApkSignerEngine apkSignerEngine4 = apkSignerEngineBuild;
            HashMap map4 = map2;
            long size2 = dataSourceSlice.size();
            if (j < size2) {
                long j6 = size2 - j;
                dataSourceSlice.feed(j, j6, outputApkOut);
                jOutputDataToOutputApk += j6;
            }
            ArrayList arrayList9 = new ArrayList(zipCentralDirectory.size() + 10);
            Iterator<CentralDirectoryRecord> it5 = zipCentralDirectory.iterator();
            while (it5.hasNext()) {
                CentralDirectoryRecord centralDirectoryRecord = (CentralDirectoryRecord) map4.get(it5.next().getName());
                if (centralDirectoryRecord != null) {
                    arrayList9.add(centralDirectoryRecord);
                }
            }
            if (i12 == -1) {
                i2 = 14881;
                i = 0;
            } else {
                i = i11;
                i2 = i12;
            }
            if (apkSignerEngine4.isEligibleForSourceStamp()) {
                byte[] bArrGenerateSourceStampCertificateDigest = apkSignerEngine4.generateSourceStampCertificateDigest();
                apkSigner = this;
                if (apkSigner.mForceSourceStampOverwrite || bArr2 == null || Arrays.equals(bArrGenerateSourceStampCertificateDigest, bArr2)) {
                    zipSections = zipSections3;
                    dataSource = outputApkIn;
                    arrayList2 = arrayList8;
                    apkSignerEngine = apkSignerEngine4;
                    jOutputDataToOutputApk += outputDataToOutputApk("stamp-cert-sha256", bArrGenerateSourceStampCertificateDigest, jOutputDataToOutputApk, arrayList9, i, i2, outputApkOut);
                } else {
                    throw new ApkFormatException(String.format("Cannot generate SourceStamp. APK contains an existing entry with the name: %s, and it is different than the provided source stamp certificate", "stamp-cert-sha256"));
                }
            } else {
                apkSigner = this;
                dataSource = outputApkIn;
                arrayList2 = arrayList8;
                apkSignerEngine = apkSignerEngine4;
                zipSections = zipSections3;
            }
            long jOutputDataToOutputApk2 = jOutputDataToOutputApk;
            if (arrayList2 != null) {
                arrayList2.add(new Hints.ByteRange(jOutputDataToOutputApk2, Long.MAX_VALUE));
                byte[] bArrEncodeByteRangeList = Hints.encodeByteRangeList(arrayList2);
                requestOutputEntryInspection(apkSignerEngine, Hints.PIN_BYTE_RANGE_ZIP_ENTRY_NAME, bArrEncodeByteRangeList);
                jOutputDataToOutputApk2 += outputDataToOutputApk(Hints.PIN_BYTE_RANGE_ZIP_ENTRY_NAME, bArrEncodeByteRangeList, jOutputDataToOutputApk2, arrayList9, i, i2, outputApkOut);
            }
            ApkSignerEngine.OutputJarSignatureRequest outputJarSignatureRequestOutputJarEntries = apkSignerEngine.outputJarEntries();
            if (outputJarSignatureRequestOutputJarEntries != null) {
                long jOutputDataToOutputApk3 = jOutputDataToOutputApk2;
                for (ApkSignerEngine.OutputJarSignatureRequest.JarEntry jarEntry : outputJarSignatureRequestOutputJarEntries.getAdditionalJarEntries()) {
                    String name2 = jarEntry.getName();
                    byte[] data = jarEntry.getData();
                    requestOutputEntryInspection(apkSignerEngine, name2, data);
                    jOutputDataToOutputApk3 += outputDataToOutputApk(name2, data, jOutputDataToOutputApk3, arrayList9, i, i2, outputApkOut);
                }
                outputJarSignatureRequestOutputJarEntries.done();
                jOutputDataToOutputApk2 = jOutputDataToOutputApk3;
            }
            Iterator it6 = arrayList9.iterator();
            long size3 = 0;
            while (it6.hasNext()) {
                size3 += (long) ((CentralDirectoryRecord) it6.next()).getSize();
            }
            if (size3 > 2147483647L) {
                throw new IOException("Output ZIP Central Directory too large: " + size3 + " bytes");
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) size3);
            Iterator it7 = arrayList9.iterator();
            while (it7.hasNext()) {
                ((CentralDirectoryRecord) it7.next()).copyTo(byteBufferAllocate);
            }
            byteBufferAllocate.flip();
            ByteBufferDataSource byteBufferDataSource = new ByteBufferDataSource(byteBufferAllocate);
            ByteBuffer byteBufferCreateWithModifiedCentralDirectoryInfo = EocdRecord.createWithModifiedCentralDirectoryInfo(zipSections.getZipEndOfCentralDirectory(), arrayList9.size(), byteBufferDataSource.size(), jOutputDataToOutputApk2);
            ApkSignerEngine.OutputApkSigningBlockRequest2 outputApkSigningBlockRequest2OutputZipSections2 = apkSignerEngine.outputZipSections2(dataSource, byteBufferDataSource, DataSources.asDataSource(byteBufferCreateWithModifiedCentralDirectoryInfo));
            if (outputApkSigningBlockRequest2OutputZipSections2 != null) {
                int paddingSizeBeforeApkSigningBlock = outputApkSigningBlockRequest2OutputZipSections2.getPaddingSizeBeforeApkSigningBlock();
                byte[] apkSigningBlock = outputApkSigningBlockRequest2OutputZipSections2.getApkSigningBlock();
                outputApkSigningBlockRequest2OutputZipSections2.done();
                long j7 = paddingSizeBeforeApkSigningBlock;
                long size4 = byteBufferDataSource.size() + jOutputDataToOutputApk2 + j7 + ((long) apkSigningBlock.length) + ((long) byteBufferCreateWithModifiedCentralDirectoryInfo.remaining());
                apkSigner2 = this;
                if (apkSigner2.mAlignFileSize) {
                    long j8 = size4 % PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                    if (j8 != 0) {
                        byteBufferCreateWithModifiedCentralDirectoryInfo = EocdRecord.createWithPaddedComment(byteBufferCreateWithModifiedCentralDirectoryInfo, (int) (PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM - j8));
                        ApkSignerEngine.OutputApkSigningBlockRequest2 outputApkSigningBlockRequest2OutputZipSections22 = apkSignerEngine.outputZipSections2(dataSource, new ByteBufferDataSource(byteBufferAllocate), DataSources.asDataSource(byteBufferCreateWithModifiedCentralDirectoryInfo));
                        apkSigningBlock = outputApkSigningBlockRequest2OutputZipSections22.getApkSigningBlock();
                        outputApkSigningBlockRequest2OutputZipSections22.done();
                    }
                }
                dataSink = outputApkOut;
                dataSink.consume(ByteBuffer.allocate(paddingSizeBeforeApkSigningBlock));
                dataSink.consume(apkSigningBlock, 0, apkSigningBlock.length);
                ZipUtils.setZipEocdCentralDirectoryOffset(byteBufferCreateWithModifiedCentralDirectoryInfo, jOutputDataToOutputApk2 + j7 + ((long) apkSigningBlock.length));
            } else {
                apkSigner2 = apkSigner;
                dataSink = outputApkOut;
            }
            DataSource dataSource2 = dataSource;
            ApkSignerEngine apkSignerEngine5 = apkSignerEngine;
            byteBufferDataSource.feed(0L, byteBufferDataSource.size(), outputApkOut);
            dataSink.consume(byteBufferCreateWithModifiedCentralDirectoryInfo);
            apkSignerEngine5.outputDone();
            if (apkSigner2.mV4SigningEnabled) {
                apkSignerEngine5.signV4(dataSource2, apkSigner2.mOutputV4File, !apkSigner2.mV4ErrorReportingEnabled);
            }
        } catch (ZipFormatException e2) {
            throw new ApkFormatException("Malformed APK: not a ZIP archive", e2);
        }
    }

    /* JADX INFO: renamed from: asg_com.android.apksig.ApkSigner$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$asg_com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

        static {
            int[] iArr = new int[ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.values().length];
            $SwitchMap$asg_com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy = iArr;
            try {
                iArr[ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$asg_com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.OUTPUT_BY_ENGINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$asg_com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy[ApkSignerEngine.InputJarEntryInstructions.OutputPolicy.SKIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static void requestOutputEntryInspection(ApkSignerEngine signerEngine, String entryName, byte[] uncompressedData) throws IOException {
        ApkSignerEngine.InspectJarEntryRequest inspectJarEntryRequestOutputJarEntry = signerEngine.outputJarEntry(entryName);
        if (inspectJarEntryRequestOutputJarEntry != null) {
            inspectJarEntryRequestOutputJarEntry.getDataSink().consume(uncompressedData, 0, uncompressedData.length);
            inspectJarEntryRequestOutputJarEntry.done();
        }
    }

    private static long outputDataToOutputApk(String entryName, byte[] uncompressedData, long localFileHeaderOffset, List<CentralDirectoryRecord> outputCdRecords, int lastModifiedTimeForNewEntries, int lastModifiedDateForNewEntries, DataSink outputApkOut) throws IOException {
        ZipUtils.DeflateResult deflateResultDeflate = ZipUtils.deflate(ByteBuffer.wrap(uncompressedData));
        byte[] bArr = deflateResultDeflate.output;
        long j = deflateResultDeflate.inputCrc32;
        long jOutputRecordWithDeflateCompressedData = LocalFileRecord.outputRecordWithDeflateCompressedData(entryName, lastModifiedTimeForNewEntries, lastModifiedDateForNewEntries, bArr, j, uncompressedData.length, outputApkOut);
        outputCdRecords.add(CentralDirectoryRecord.createWithDeflateCompressedData(entryName, lastModifiedTimeForNewEntries, lastModifiedDateForNewEntries, j, bArr.length, uncompressedData.length, localFileHeaderOffset));
        return jOutputRecordWithDeflateCompressedData;
    }

    private static void fulfillInspectInputJarEntryRequest(DataSource lfhSection, LocalFileRecord localFileRecord, ApkSignerEngine.InspectJarEntryRequest inspectEntryRequest) throws ApkFormatException, IOException {
        try {
            localFileRecord.outputUncompressedData(lfhSection, inspectEntryRequest.getDataSink());
            inspectEntryRequest.done();
        } catch (ZipFormatException e) {
            throw new ApkFormatException("Malformed ZIP entry: " + localFileRecord.getName(), e);
        }
    }

    private static class OutputSizeAndDataOffset {
        public long dataOffsetBytes;
        public long outputBytes;

        public OutputSizeAndDataOffset(long outputBytes, long dataOffsetBytes) {
            this.outputBytes = outputBytes;
            this.dataOffsetBytes = dataOffsetBytes;
        }
    }

    private OutputSizeAndDataOffset outputInputJarEntryLfhRecord(DataSource inputLfhSection, LocalFileRecord inputRecord, DataSink outputLfhSection, long outputOffset) throws IOException {
        long startOffsetInArchive = inputRecord.getStartOffsetInArchive();
        if (startOffsetInArchive == outputOffset && this.mAlignmentPreserved) {
            return new OutputSizeAndDataOffset(inputRecord.outputRecord(inputLfhSection, outputLfhSection), inputRecord.getDataStartOffsetInRecord());
        }
        int inputJarEntryDataAlignmentMultiple = getInputJarEntryDataAlignmentMultiple(inputRecord);
        if (inputJarEntryDataAlignmentMultiple > 1) {
            long j = inputJarEntryDataAlignmentMultiple;
            if (startOffsetInArchive % j != outputOffset % j || !this.mAlignmentPreserved) {
                if ((startOffsetInArchive + ((long) inputRecord.getDataStartOffsetInRecord())) % j != 0 && this.mAlignmentPreserved) {
                    return new OutputSizeAndDataOffset(inputRecord.outputRecord(inputLfhSection, outputLfhSection), inputRecord.getDataStartOffsetInRecord());
                }
                ByteBuffer byteBufferCreateExtraFieldToAlignData = createExtraFieldToAlignData(inputRecord.getExtra(), outputOffset + ((long) inputRecord.getExtraFieldStartOffsetInsideRecord()), inputJarEntryDataAlignmentMultiple);
                return new OutputSizeAndDataOffset(inputRecord.outputRecordWithModifiedExtra(inputLfhSection, byteBufferCreateExtraFieldToAlignData, outputLfhSection), (((long) inputRecord.getDataStartOffsetInRecord()) + ((long) byteBufferCreateExtraFieldToAlignData.remaining())) - ((long) inputRecord.getExtra().remaining()));
            }
        }
        return new OutputSizeAndDataOffset(inputRecord.outputRecord(inputLfhSection, outputLfhSection), inputRecord.getDataStartOffsetInRecord());
    }

    private int getInputJarEntryDataAlignmentMultiple(LocalFileRecord entry) {
        if (entry.isDataCompressed()) {
            return 1;
        }
        ByteBuffer extra = entry.getExtra();
        if (extra.hasRemaining()) {
            extra.order(ByteOrder.LITTLE_ENDIAN);
            while (true) {
                if (extra.remaining() < 4) {
                    break;
                }
                short s = extra.getShort();
                int unsignedInt16 = ZipUtils.getUnsignedInt16(extra);
                if (unsignedInt16 > extra.remaining()) {
                    break;
                }
                if (s != -9931) {
                    extra.position(extra.position() + unsignedInt16);
                } else if (unsignedInt16 >= 2) {
                    return ZipUtils.getUnsignedInt16(extra);
                }
            }
        }
        if (entry.getName().endsWith(".so")) {
            return this.mLibraryPageAlignmentBytes;
        }
        return 4;
    }

    private static ByteBuffer createExtraFieldToAlignData(ByteBuffer original, long extraStartOffset, int dataAlignmentMultiple) {
        if (dataAlignmentMultiple <= 1) {
            return original;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(original.remaining() + 5 + dataAlignmentMultiple);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        while (original.remaining() >= 4) {
            short s = original.getShort();
            int unsignedInt16 = ZipUtils.getUnsignedInt16(original);
            if (unsignedInt16 > original.remaining()) {
                break;
            }
            if ((s == 0 && unsignedInt16 == 0) || s == -9931) {
                original.position(original.position() + unsignedInt16);
            } else {
                original.position(original.position() - 4);
                int iLimit = original.limit();
                original.limit(original.position() + 4 + unsignedInt16);
                byteBufferAllocate.put(original);
                original.limit(iLimit);
            }
        }
        int iPosition = (dataAlignmentMultiple - ((int) (((extraStartOffset + ((long) byteBufferAllocate.position())) + 6) % ((long) dataAlignmentMultiple)))) % dataAlignmentMultiple;
        byteBufferAllocate.putShort(ALIGNMENT_ZIP_EXTRA_DATA_FIELD_HEADER_ID);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, iPosition + 2);
        ZipUtils.putUnsignedInt16(byteBufferAllocate, dataAlignmentMultiple);
        byteBufferAllocate.position(byteBufferAllocate.position() + iPosition);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private static ByteBuffer getZipCentralDirectory(DataSource apk, ApkUtils.ZipSections apkSections) throws ApkFormatException, IOException {
        long zipCentralDirectorySizeBytes = apkSections.getZipCentralDirectorySizeBytes();
        if (zipCentralDirectorySizeBytes > 2147483647L) {
            throw new ApkFormatException("ZIP Central Directory too large: " + zipCentralDirectorySizeBytes);
        }
        ByteBuffer byteBuffer = apk.getByteBuffer(apkSections.getZipCentralDirectoryOffset(), (int) zipCentralDirectorySizeBytes);
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return byteBuffer;
    }

    private static List<CentralDirectoryRecord> parseZipCentralDirectory(ByteBuffer cd, ApkUtils.ZipSections apkSections) throws ApkFormatException {
        long zipCentralDirectoryOffset = apkSections.getZipCentralDirectoryOffset();
        int zipCentralDirectoryRecordCount = apkSections.getZipCentralDirectoryRecordCount();
        ArrayList arrayList = new ArrayList(zipCentralDirectoryRecordCount);
        HashSet hashSet = new HashSet(zipCentralDirectoryRecordCount);
        for (int i = 0; i < zipCentralDirectoryRecordCount; i++) {
            int iPosition = cd.position();
            try {
                CentralDirectoryRecord record = CentralDirectoryRecord.getRecord(cd);
                String name = record.getName();
                if (!hashSet.add(name)) {
                    throw new ApkFormatException("Multiple ZIP entries with the same name: " + name);
                }
                arrayList.add(record);
            } catch (ZipFormatException e) {
                throw new ApkFormatException("Malformed ZIP Central Directory record #" + (i + 1) + " at file offset " + (zipCentralDirectoryOffset + ((long) iPosition)), e);
            }
        }
        if (!cd.hasRemaining()) {
            return arrayList;
        }
        throw new ApkFormatException("Unused space at the end of ZIP Central Directory: " + cd.remaining() + " bytes starting at file offset " + (zipCentralDirectoryOffset + ((long) cd.position())));
    }

    private static CentralDirectoryRecord findCdRecord(List<CentralDirectoryRecord> cdRecords, String name) {
        for (CentralDirectoryRecord centralDirectoryRecord : cdRecords) {
            if (name.equals(centralDirectoryRecord.getName())) {
                return centralDirectoryRecord;
            }
        }
        return null;
    }

    static ByteBuffer getAndroidManifestFromApk(List<CentralDirectoryRecord> cdRecords, DataSource lhfSection) throws ApkFormatException, IOException, ZipFormatException {
        CentralDirectoryRecord centralDirectoryRecordFindCdRecord = findCdRecord(cdRecords, "AndroidManifest.xml");
        if (centralDirectoryRecordFindCdRecord == null) {
            throw new ApkFormatException("Missing AndroidManifest.xml");
        }
        return ByteBuffer.wrap(LocalFileRecord.getUncompressedData(lhfSection, centralDirectoryRecordFindCdRecord, lhfSection.size()));
    }

    private static List<Hints.PatternWithRange> extractPinPatterns(List<CentralDirectoryRecord> cdRecords, DataSource lhfSection) throws ApkFormatException, IOException {
        CentralDirectoryRecord centralDirectoryRecordFindCdRecord = findCdRecord(cdRecords, Hints.PIN_HINT_ASSET_ZIP_ENTRY_NAME);
        if (centralDirectoryRecordFindCdRecord == null) {
            return null;
        }
        new ArrayList();
        try {
            return Hints.parsePinPatterns(LocalFileRecord.getUncompressedData(lhfSection, centralDirectoryRecordFindCdRecord, lhfSection.size()));
        } catch (ZipFormatException unused) {
            throw new ApkFormatException("Bad " + centralDirectoryRecordFindCdRecord);
        }
    }

    private static int getMinSdkVersionFromApk(List<CentralDirectoryRecord> cdRecords, DataSource lhfSection) throws MinSdkVersionException, IOException {
        try {
            return ApkUtils.getMinSdkVersionFromBinaryAndroidManifest(getAndroidManifestFromApk(cdRecords, lhfSection));
        } catch (ApkFormatException | ZipFormatException e) {
            throw new MinSdkVersionException("Failed to determine APK's minimum supported Android platform version", e);
        }
    }

    public static class SignerConfig {
        private final List<X509Certificate> mCertificates;
        private final boolean mDeterministicDsaSigning;
        private final KeyConfig mKeyConfig;
        private final int mMinSdkVersion;
        private final String mName;
        private final SigningCertificateLineage mSigningCertificateLineage;

        static /* synthetic */ PrivateKey lambda$getPrivateKey$1(KeyConfig.Kms kms) {
            return null;
        }

        /* synthetic */ SignerConfig(Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private SignerConfig(Builder builder) {
            this.mName = builder.mName;
            this.mKeyConfig = builder.mKeyConfig;
            this.mCertificates = Collections.unmodifiableList(new ArrayList(builder.mCertificates));
            this.mDeterministicDsaSigning = builder.mDeterministicDsaSigning;
            this.mMinSdkVersion = builder.mMinSdkVersion;
            this.mSigningCertificateLineage = builder.mSigningCertificateLineage;
        }

        public String getName() {
            return this.mName;
        }

        @Deprecated
        public PrivateKey getPrivateKey() {
            return (PrivateKey) this.mKeyConfig.match(new Function() { // from class: asg_com.android.apksig.ApkSigner$SignerConfig$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((KeyConfig.Jca) obj).privateKey;
                }
            }, new Function() { // from class: asg_com.android.apksig.ApkSigner$SignerConfig$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ApkSigner.SignerConfig.lambda$getPrivateKey$1((KeyConfig.Kms) obj);
                }
            });
        }

        public KeyConfig getKeyConfig() {
            return this.mKeyConfig;
        }

        public List<X509Certificate> getCertificates() {
            return this.mCertificates;
        }

        public boolean getDeterministicDsaSigning() {
            return this.mDeterministicDsaSigning;
        }

        public int getMinSdkVersion() {
            return this.mMinSdkVersion;
        }

        public SigningCertificateLineage getSigningCertificateLineage() {
            return this.mSigningCertificateLineage;
        }

        public static class Builder {
            private final List<X509Certificate> mCertificates;
            private final boolean mDeterministicDsaSigning;
            private final KeyConfig mKeyConfig;
            private int mMinSdkVersion;
            private final String mName;
            private SigningCertificateLineage mSigningCertificateLineage;

            @Deprecated
            public Builder(String name, PrivateKey privateKey, List<X509Certificate> certificates) {
                this(name, privateKey, certificates, false);
            }

            @Deprecated
            public Builder(String name, PrivateKey privateKey, List<X509Certificate> certificates, boolean deterministicDsaSigning) {
                if (name.isEmpty()) {
                    throw new IllegalArgumentException("Empty name");
                }
                this.mName = name;
                this.mKeyConfig = new KeyConfig.Jca(privateKey);
                this.mCertificates = new ArrayList(certificates);
                this.mDeterministicDsaSigning = deterministicDsaSigning;
            }

            public Builder(String name, KeyConfig keyConfig, List<X509Certificate> certificates) {
                this(name, keyConfig, certificates, false);
            }

            public Builder(String name, KeyConfig keyConfig, List<X509Certificate> certificates, boolean deterministicDsaSigning) {
                if (name.isEmpty()) {
                    throw new IllegalArgumentException("Empty name");
                }
                this.mName = name;
                this.mKeyConfig = keyConfig;
                this.mCertificates = new ArrayList(certificates);
                this.mDeterministicDsaSigning = deterministicDsaSigning;
            }

            public Builder setMinSdkVersion(int minSdkVersion) {
                return setLineageForMinSdkVersion(null, minSdkVersion);
            }

            public Builder setLineageForMinSdkVersion(SigningCertificateLineage lineage, int minSdkVersion) {
                if (minSdkVersion < 28) {
                    throw new IllegalArgumentException("SDK targeted signing config is only supported with the V3 signature scheme on Android P (SDK version 28) and later");
                }
                if (minSdkVersion < 33) {
                    minSdkVersion = 28;
                }
                this.mMinSdkVersion = minSdkVersion;
                if (lineage != null && !lineage.isCertificateInLineage(this.mCertificates.get(0))) {
                    throw new IllegalArgumentException("The provided lineage does not contain the signing certificate, " + this.mCertificates.get(0).getSubjectDN() + ", for this SignerConfig");
                }
                this.mSigningCertificateLineage = lineage;
                return this;
            }

            public SignerConfig build() {
                return new SignerConfig(this, null);
            }
        }
    }

    public static class Builder {
        private boolean mAlignFileSize;
        private boolean mAlignmentPreserved;
        private String mCreatedBy;
        private boolean mDebuggableApkPermitted;
        private boolean mForceSourceStampOverwrite;
        private DataSource mInputApkDataSource;
        private File mInputApkFile;
        private int mLibraryPageAlignmentBytes;
        private Integer mMinSdkVersion;
        private boolean mOtherSignersSignaturesPreserved;
        private DataSink mOutputApkDataSink;
        private DataSource mOutputApkDataSource;
        private File mOutputApkFile;
        private File mOutputV4File;
        private int mRotationMinSdkVersion;
        private boolean mRotationTargetsDevRelease;
        private final List<SignerConfig> mSignerConfigs;
        private final ApkSignerEngine mSignerEngine;
        private SigningCertificateLineage mSigningCertificateLineage;
        private SignerConfig mSourceStampSignerConfig;
        private SigningCertificateLineage mSourceStampSigningCertificateLineage;
        private boolean mSourceStampTimestampEnabled;
        private boolean mV1SigningEnabled;
        private boolean mV2SigningEnabled;
        private boolean mV3SigningEnabled;
        private boolean mV3SigningExplicitlyDisabled;
        private boolean mV3SigningExplicitlyEnabled;
        private boolean mV4ErrorReportingEnabled;
        private boolean mV4SigningEnabled;
        private boolean mVerityEnabled;

        public Builder(List<SignerConfig> signerConfigs) {
            this.mForceSourceStampOverwrite = false;
            this.mSourceStampTimestampEnabled = true;
            this.mV1SigningEnabled = true;
            this.mV2SigningEnabled = true;
            this.mV3SigningEnabled = true;
            this.mV4SigningEnabled = false;
            this.mAlignFileSize = false;
            this.mVerityEnabled = false;
            this.mV4ErrorReportingEnabled = false;
            this.mDebuggableApkPermitted = true;
            this.mAlignmentPreserved = false;
            this.mLibraryPageAlignmentBytes = 16384;
            this.mRotationMinSdkVersion = 33;
            this.mRotationTargetsDevRelease = false;
            this.mV3SigningExplicitlyDisabled = false;
            this.mV3SigningExplicitlyEnabled = false;
            if (signerConfigs.isEmpty()) {
                throw new IllegalArgumentException("At least one signer config must be provided");
            }
            if (signerConfigs.size() > 1) {
                this.mV3SigningEnabled = false;
            }
            this.mSignerConfigs = new ArrayList(signerConfigs);
            this.mSignerEngine = null;
        }

        public Builder(ApkSignerEngine signerEngine) {
            this.mForceSourceStampOverwrite = false;
            this.mSourceStampTimestampEnabled = true;
            this.mV1SigningEnabled = true;
            this.mV2SigningEnabled = true;
            this.mV3SigningEnabled = true;
            this.mV4SigningEnabled = false;
            this.mAlignFileSize = false;
            this.mVerityEnabled = false;
            this.mV4ErrorReportingEnabled = false;
            this.mDebuggableApkPermitted = true;
            this.mAlignmentPreserved = false;
            this.mLibraryPageAlignmentBytes = 16384;
            this.mRotationMinSdkVersion = 33;
            this.mRotationTargetsDevRelease = false;
            this.mV3SigningExplicitlyDisabled = false;
            this.mV3SigningExplicitlyEnabled = false;
            if (signerEngine == null) {
                throw new NullPointerException("signerEngine == null");
            }
            this.mSignerEngine = signerEngine;
            this.mSignerConfigs = null;
        }

        public Builder setSourceStampSignerConfig(SignerConfig sourceStampSignerConfig) {
            this.mSourceStampSignerConfig = sourceStampSignerConfig;
            return this;
        }

        public Builder setSourceStampSigningCertificateLineage(SigningCertificateLineage sourceStampSigningCertificateLineage) {
            this.mSourceStampSigningCertificateLineage = sourceStampSigningCertificateLineage;
            return this;
        }

        public Builder setForceSourceStampOverwrite(boolean force) {
            this.mForceSourceStampOverwrite = force;
            return this;
        }

        public Builder setSourceStampTimestampEnabled(boolean value) {
            this.mSourceStampTimestampEnabled = value;
            return this;
        }

        public Builder setInputApk(File inputApk) {
            if (inputApk == null) {
                throw new NullPointerException("inputApk == null");
            }
            this.mInputApkFile = inputApk;
            this.mInputApkDataSource = null;
            return this;
        }

        public Builder setInputApk(DataSource inputApk) {
            if (inputApk == null) {
                throw new NullPointerException("inputApk == null");
            }
            this.mInputApkDataSource = inputApk;
            this.mInputApkFile = null;
            return this;
        }

        public Builder setOutputApk(File outputApk) {
            if (outputApk == null) {
                throw new NullPointerException("outputApk == null");
            }
            this.mOutputApkFile = outputApk;
            this.mOutputApkDataSink = null;
            this.mOutputApkDataSource = null;
            return this;
        }

        public Builder setOutputApk(ReadableDataSink outputApk) {
            if (outputApk == null) {
                throw new NullPointerException("outputApk == null");
            }
            return setOutputApk(outputApk, outputApk);
        }

        public Builder setOutputApk(DataSink outputApkOut, DataSource outputApkIn) {
            if (outputApkOut == null) {
                throw new NullPointerException("outputApkOut == null");
            }
            if (outputApkIn == null) {
                throw new NullPointerException("outputApkIn == null");
            }
            this.mOutputApkFile = null;
            this.mOutputApkDataSink = outputApkOut;
            this.mOutputApkDataSource = outputApkIn;
            return this;
        }

        public Builder setV4SignatureOutputFile(File v4SignatureOutputFile) {
            if (v4SignatureOutputFile == null) {
                throw new NullPointerException("v4HashRootOutputFile == null");
            }
            this.mOutputV4File = v4SignatureOutputFile;
            return this;
        }

        public Builder setMinSdkVersion(int minSdkVersion) {
            checkInitializedWithoutEngine();
            this.mMinSdkVersion = Integer.valueOf(minSdkVersion);
            return this;
        }

        public Builder setMinSdkVersionForRotation(int minSdkVersion) {
            checkInitializedWithoutEngine();
            if (minSdkVersion < 33) {
                this.mRotationMinSdkVersion = 28;
            } else {
                this.mRotationMinSdkVersion = minSdkVersion;
            }
            return this;
        }

        public Builder setRotationTargetsDevRelease(boolean enabled) {
            checkInitializedWithoutEngine();
            this.mRotationTargetsDevRelease = enabled;
            return this;
        }

        public Builder setV1SigningEnabled(boolean enabled) {
            checkInitializedWithoutEngine();
            this.mV1SigningEnabled = enabled;
            return this;
        }

        public Builder setV2SigningEnabled(boolean enabled) {
            checkInitializedWithoutEngine();
            this.mV2SigningEnabled = enabled;
            return this;
        }

        public Builder setV3SigningEnabled(boolean enabled) {
            checkInitializedWithoutEngine();
            this.mV3SigningEnabled = enabled;
            if (enabled) {
                this.mV3SigningExplicitlyEnabled = true;
            } else {
                this.mV3SigningExplicitlyDisabled = true;
            }
            return this;
        }

        public Builder setV4SigningEnabled(boolean enabled) {
            checkInitializedWithoutEngine();
            this.mV4SigningEnabled = enabled;
            this.mV4ErrorReportingEnabled = enabled;
            return this;
        }

        public Builder setV4ErrorReportingEnabled(boolean enabled) {
            checkInitializedWithoutEngine();
            this.mV4ErrorReportingEnabled = enabled;
            return this;
        }

        public Builder setAlignFileSize(boolean alignFileSize) {
            checkInitializedWithoutEngine();
            this.mAlignFileSize = alignFileSize;
            return this;
        }

        public Builder setVerityEnabled(boolean enabled) {
            checkInitializedWithoutEngine();
            this.mVerityEnabled = enabled;
            return this;
        }

        public Builder setDebuggableApkPermitted(boolean permitted) {
            checkInitializedWithoutEngine();
            this.mDebuggableApkPermitted = permitted;
            return this;
        }

        public Builder setOtherSignersSignaturesPreserved(boolean preserved) {
            checkInitializedWithoutEngine();
            this.mOtherSignersSignaturesPreserved = preserved;
            return this;
        }

        public Builder setCreatedBy(String createdBy) {
            checkInitializedWithoutEngine();
            createdBy.getClass();
            this.mCreatedBy = createdBy;
            return this;
        }

        private void checkInitializedWithoutEngine() {
            if (this.mSignerEngine != null) {
                throw new IllegalStateException("Operation is not available when builder initialized with an engine");
            }
        }

        public Builder setSigningCertificateLineage(SigningCertificateLineage signingCertificateLineage) {
            if (signingCertificateLineage != null) {
                this.mV3SigningEnabled = true;
                this.mSigningCertificateLineage = signingCertificateLineage;
            }
            return this;
        }

        public Builder setAlignmentPreserved(boolean alignmentPreserved) {
            this.mAlignmentPreserved = alignmentPreserved;
            return this;
        }

        public Builder setLibraryPageAlignmentBytes(int libraryPageAlignmentBytes) {
            this.mLibraryPageAlignmentBytes = libraryPageAlignmentBytes;
            return this;
        }

        public ApkSigner build() {
            boolean z = this.mV3SigningExplicitlyDisabled;
            if (z && this.mV3SigningExplicitlyEnabled) {
                throw new IllegalStateException("Builder configured to both enable and disable APK Signature Scheme v3 signing");
            }
            if (z) {
                this.mV3SigningEnabled = false;
            }
            if (this.mV3SigningExplicitlyEnabled) {
                this.mV3SigningEnabled = true;
            }
            if (this.mV4SigningEnabled && !this.mV2SigningEnabled && !this.mV3SigningEnabled) {
                if (!this.mV4ErrorReportingEnabled) {
                    this.mV4SigningEnabled = false;
                } else {
                    throw new IllegalStateException("APK Signature Scheme v4 signing requires at least v2 or v3 signing to be enabled");
                }
            }
            return new ApkSigner(this.mSignerConfigs, this.mSourceStampSignerConfig, this.mSourceStampSigningCertificateLineage, this.mForceSourceStampOverwrite, this.mSourceStampTimestampEnabled, this.mMinSdkVersion, this.mRotationMinSdkVersion, this.mRotationTargetsDevRelease, this.mV1SigningEnabled, this.mV2SigningEnabled, this.mV3SigningEnabled, this.mV4SigningEnabled, this.mAlignFileSize, this.mVerityEnabled, this.mV4ErrorReportingEnabled, this.mDebuggableApkPermitted, this.mOtherSignersSignaturesPreserved, this.mAlignmentPreserved, this.mLibraryPageAlignmentBytes, this.mCreatedBy, this.mSignerEngine, this.mInputApkFile, this.mInputApkDataSource, this.mOutputApkFile, this.mOutputApkDataSink, this.mOutputApkDataSource, this.mOutputV4File, this.mSigningCertificateLineage, null);
        }
    }
}
