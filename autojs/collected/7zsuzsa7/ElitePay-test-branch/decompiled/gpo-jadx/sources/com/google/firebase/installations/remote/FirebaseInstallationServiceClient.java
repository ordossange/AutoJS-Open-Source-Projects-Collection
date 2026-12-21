package com.google.firebase.installations.remote;

import android.content.Context;
import com.google.firebase.heartbeatinfo.HeartBeatController;
import com.google.firebase.inject.Provider;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationServiceClient {
    private static final String ACCEPT_HEADER_KEY = "Accept";
    private static final String API_KEY_HEADER = "x-goog-api-key";
    private static final String CACHE_CONTROL_DIRECTIVE = "no-cache";
    private static final String CACHE_CONTROL_HEADER_KEY = "Cache-Control";
    private static final String CONTENT_ENCODING_HEADER_KEY = "Content-Encoding";
    private static final String CONTENT_TYPE_HEADER_KEY = "Content-Type";
    private static final String CREATE_REQUEST_RESOURCE_NAME_FORMAT = "projects/%s/installations";
    private static final String DELETE_REQUEST_RESOURCE_NAME_FORMAT = "projects/%s/installations/%s";
    private static final Pattern EXPIRATION_TIMESTAMP_PATTERN;
    private static final String FIREBASE_INSTALLATIONS_API_DOMAIN = "firebaseinstallations.googleapis.com";
    private static final String FIREBASE_INSTALLATIONS_API_VERSION = "v1";
    private static final String FIREBASE_INSTALLATIONS_ID_HEARTBEAT_TAG = "fire-installations-id";
    private static final String FIREBASE_INSTALLATION_AUTH_VERSION = "FIS_v2";
    private static final String FIS_TAG = "Firebase-Installations";
    private static final String GENERATE_AUTH_TOKEN_REQUEST_RESOURCE_NAME_FORMAT = "projects/%s/installations/%s/authTokens:generate";
    private static final String GZIP_CONTENT_ENCODING = "gzip";
    private static final String HEART_BEAT_HEADER = "x-firebase-client";
    private static final String JSON_CONTENT_TYPE = "application/json";
    private static final int MAX_RETRIES = 1;
    private static final int NETWORK_TIMEOUT_MILLIS = 10000;
    static final String PARSING_EXPIRATION_TIME_ERROR_MESSAGE = "Invalid Expiration Timestamp.";
    private static final String SDK_VERSION_PREFIX = "a:";
    private static final int TRAFFIC_STATS_CREATE_INSTALLATION_TAG = 32769;
    private static final int TRAFFIC_STATS_DELETE_INSTALLATION_TAG = 32770;
    private static final int TRAFFIC_STATS_FIREBASE_INSTALLATIONS_TAG = 32768;
    private static final int TRAFFIC_STATS_GENERATE_AUTH_TOKEN_TAG = 32771;
    private static final Charset UTF_8;
    private static final String X_ANDROID_CERT_HEADER_KEY = "X-Android-Cert";
    private static final String X_ANDROID_IID_MIGRATION_KEY = "x-goog-fis-android-iid-migration-auth";
    private static final String X_ANDROID_PACKAGE_HEADER_KEY = "X-Android-Package";
    private final Context context;
    private final Provider<HeartBeatController> heartBeatProvider;
    private final RequestLimiter requestLimiter;
    private boolean shouldServerErrorRetry;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isSuccessfulResponseCode(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 < r0) goto Lf
            r0 = 300(0x12c, float:4.2E-43)
            if (r1 >= r0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.isSuccessfulResponseCode(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "[0-9]+s"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.firebase.installations.remote.FirebaseInstallationServiceClient.EXPIRATION_TIMESTAMP_PATTERN = r0
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.firebase.installations.remote.FirebaseInstallationServiceClient.UTF_8 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FirebaseInstallationServiceClient(android.content.Context r2, com.google.firebase.inject.Provider<com.google.firebase.heartbeatinfo.HeartBeatController> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.context = r2
            r1.heartBeatProvider = r3
            com.google.firebase.installations.remote.RequestLimiter r2 = new com.google.firebase.installations.remote.RequestLimiter
            r2.<init>()
            r1.requestLimiter = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.<init>(android.content.Context, com.google.firebase.inject.Provider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.installations.remote.InstallationResponse createFirebaseInstallation(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) throws com.google.firebase.installations.FirebaseInstallationsException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.installations.remote.RequestLimiter r0 = r7.requestLimiter
            boolean r0 = r0.isRequestAllowed()
            java.lang.String r1 = "Firebase Installations Service is unavailable. Please try again later."
            if (r0 == 0) goto L9c
            java.lang.String r0 = "projects/%s/installations"
            java.lang.Object[] r2 = new java.lang.Object[]{r10}
            java.lang.String r0 = java.lang.String.format(r0, r2)
            java.net.URL r0 = r7.getFullyQualifiedRequestUri(r0)
            r2 = 0
        L1e:
            r3 = 1
            if (r2 > r3) goto L94
            r4 = 32769(0x8001, float:4.5919E-41)
            android.net.TrafficStats.setThreadStatsTag(r4)
            java.net.HttpURLConnection r4 = r7.openHttpURLConnection(r0, r8)
            java.lang.String r5 = "POST"
            r4.setRequestMethod(r5)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
            r4.setDoOutput(r3)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
            if (r12 == 0) goto L3a
            java.lang.String r3 = "x-goog-fis-android-iid-migration-auth"
            r4.addRequestProperty(r3, r12)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
        L3a:
            r7.writeFIDCreateRequestBodyToOutputStream(r4, r9, r11)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
            int r3 = r4.getResponseCode()     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
            com.google.firebase.installations.remote.RequestLimiter r5 = r7.requestLimiter     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
            r5.setNextRequestTime(r3)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
            boolean r5 = isSuccessfulResponseCode(r3)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
            if (r5 == 0) goto L57
            com.google.firebase.installations.remote.InstallationResponse r8 = r7.readCreateResponse(r4)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b
        L50:
            r4.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            return r8
        L57:
            logFisCommunicationError(r4, r11, r8, r10)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            r5 = 429(0x1ad, float:6.01E-43)
            if (r3 == r5) goto L79
            r5 = 500(0x1f4, float:7.0E-43)
            if (r3 < r5) goto L67
            r5 = 600(0x258, float:8.41E-43)
            if (r3 >= r5) goto L67
            goto L8b
        L67:
            logBadConfigError()     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            com.google.firebase.installations.remote.InstallationResponse$Builder r3 = com.google.firebase.installations.remote.InstallationResponse.builder()     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            com.google.firebase.installations.remote.InstallationResponse$ResponseCode r5 = com.google.firebase.installations.remote.InstallationResponse.ResponseCode.BAD_CONFIG     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            com.google.firebase.installations.remote.InstallationResponse$Builder r3 = r3.setResponseCode(r5)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            com.google.firebase.installations.remote.InstallationResponse r8 = r3.build()     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            goto L50
        L79:
            com.google.firebase.installations.FirebaseInstallationsException r3 = new com.google.firebase.installations.FirebaseInstallationsException     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            java.lang.String r5 = "Firebase servers have received too many requests from this client in a short period of time. Please try again later."
            com.google.firebase.installations.FirebaseInstallationsException$Status r6 = com.google.firebase.installations.FirebaseInstallationsException.Status.TOO_MANY_REQUESTS     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            r3.<init>(r5, r6)     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
            throw r3     // Catch: java.lang.Throwable -> L83 java.lang.Throwable -> L8b java.lang.Throwable -> L8b
        L83:
            r8 = move-exception
            r4.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            throw r8
        L8b:
            r4.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            int r2 = r2 + 1
            goto L1e
        L94:
            com.google.firebase.installations.FirebaseInstallationsException r8 = new com.google.firebase.installations.FirebaseInstallationsException
            com.google.firebase.installations.FirebaseInstallationsException$Status r9 = com.google.firebase.installations.FirebaseInstallationsException.Status.UNAVAILABLE
            r8.<init>(r1, r9)
            throw r8
        L9c:
            com.google.firebase.installations.FirebaseInstallationsException r8 = new com.google.firebase.installations.FirebaseInstallationsException
            com.google.firebase.installations.FirebaseInstallationsException$Status r9 = com.google.firebase.installations.FirebaseInstallationsException.Status.UNAVAILABLE
            r8.<init>(r1, r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.createFirebaseInstallation(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.google.firebase.installations.remote.InstallationResponse");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeFIDCreateRequestBodyToOutputStream(java.net.HttpURLConnection r2, java.lang.String r3, java.lang.String r4) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONObject r3 = buildCreateFirebaseInstallationRequestBody(r3, r4)
            byte[] r3 = getJsonBytes(r3)
            writeRequestBodyToOutputStream(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.writeFIDCreateRequestBodyToOutputStream(java.net.HttpURLConnection, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static byte[] getJsonBytes(org.json.JSONObject r1) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "UTF-8"
            byte[] r1 = r1.getBytes(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.getJsonBytes(org.json.JSONObject):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void writeRequestBodyToOutputStream(java.net.URLConnection r1, byte[] r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.OutputStream r1 = r1.getOutputStream()
            if (r1 == 0) goto L22
            java.util.zip.GZIPOutputStream r0 = new java.util.zip.GZIPOutputStream
            r0.<init>(r1)
            r0.write(r2)     // Catch: java.lang.Throwable -> L1a
            r0.close()     // Catch: java.io.IOException -> L19
            r1.close()     // Catch: java.io.IOException -> L19
        L19:
            return
        L1a:
            r2 = move-exception
            r0.close()     // Catch: java.io.IOException -> L21
            r1.close()     // Catch: java.io.IOException -> L21
        L21:
            throw r2
        L22:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Cannot send request to FIS servers. No OutputStream available."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.writeRequestBodyToOutputStream(java.net.URLConnection, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static org.json.JSONObject buildCreateFirebaseInstallationRequestBody(java.lang.String r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L23
            r0.<init>()     // Catch: org.json.JSONException -> L23
            java.lang.String r1 = "fid"
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L23
            java.lang.String r2 = "appId"
            r0.put(r2, r3)     // Catch: org.json.JSONException -> L23
            java.lang.String r2 = "authVersion"
            java.lang.String r3 = "FIS_v2"
            r0.put(r2, r3)     // Catch: org.json.JSONException -> L23
            java.lang.String r2 = "sdkVersion"
            java.lang.String r3 = "a:17.1.0"
            r0.put(r2, r3)     // Catch: org.json.JSONException -> L23
            return r0
        L23:
            r2 = move-exception
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.buildCreateFirebaseInstallationRequestBody(java.lang.String, java.lang.String):org.json.JSONObject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeGenerateAuthTokenRequestBodyToOutputStream(java.net.HttpURLConnection r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONObject r0 = buildGenerateAuthTokenRequestBody()
            byte[] r0 = getJsonBytes(r0)
            writeRequestBodyToOutputStream(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.writeGenerateAuthTokenRequestBodyToOutputStream(java.net.HttpURLConnection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static org.json.JSONObject buildGenerateAuthTokenRequestBody() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L1c
            r0.<init>()     // Catch: org.json.JSONException -> L1c
            java.lang.String r1 = "sdkVersion"
            java.lang.String r2 = "a:17.1.0"
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L1c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L1c
            r1.<init>()     // Catch: org.json.JSONException -> L1c
            java.lang.String r2 = "installation"
            r1.put(r2, r0)     // Catch: org.json.JSONException -> L1c
            return r1
        L1c:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.buildGenerateAuthTokenRequestBody():org.json.JSONObject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void deleteFirebaseInstallation(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) throws com.google.firebase.installations.FirebaseInstallationsException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "projects/%s/installations/%s"
            java.lang.Object[] r7 = new java.lang.Object[]{r8, r7}
            java.lang.String r7 = java.lang.String.format(r0, r7)
            java.net.URL r7 = r5.getFullyQualifiedRequestUri(r7)
            r0 = 0
        L14:
            r1 = 1
            if (r0 > r1) goto L85
            r1 = 32770(0x8002, float:4.592E-41)
            android.net.TrafficStats.setThreadStatsTag(r1)
            java.net.HttpURLConnection r1 = r5.openHttpURLConnection(r7, r6)
            java.lang.String r2 = "DELETE"
            r1.setRequestMethod(r2)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            java.lang.String r2 = "Authorization"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            r3.<init>()     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            java.lang.String r4 = "FIS_v2 "
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            java.lang.StringBuilder r3 = r3.append(r9)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            java.lang.String r3 = r3.toString()     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            r1.addRequestProperty(r2, r3)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            int r2 = r1.getResponseCode()     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            r3 = 200(0xc8, float:2.8E-43)
            if (r2 == r3) goto L76
            r3 = 401(0x191, float:5.62E-43)
            if (r2 == r3) goto L76
            r3 = 404(0x194, float:5.66E-43)
            if (r2 != r3) goto L4f
            goto L76
        L4f:
            r3 = 0
            logFisCommunicationError(r1, r3, r6, r8)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            r3 = 429(0x1ad, float:6.01E-43)
            if (r2 == r3) goto L6d
            r3 = 500(0x1f4, float:7.0E-43)
            if (r2 < r3) goto L60
            r3 = 600(0x258, float:8.41E-43)
            if (r2 >= r3) goto L60
            goto L6d
        L60:
            logBadConfigError()     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            com.google.firebase.installations.FirebaseInstallationsException r2 = new com.google.firebase.installations.FirebaseInstallationsException     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            java.lang.String r3 = "Bad config while trying to delete FID"
            com.google.firebase.installations.FirebaseInstallationsException$Status r4 = com.google.firebase.installations.FirebaseInstallationsException.Status.BAD_CONFIG     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            r2.<init>(r3, r4)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
            throw r2     // Catch: java.io.IOException -> L6d java.lang.Throwable -> L7d
        L6d:
            int r0 = r0 + 1
            r1.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            goto L14
        L76:
            r1.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            return
        L7d:
            r6 = move-exception
            r1.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            throw r6
        L85:
            com.google.firebase.installations.FirebaseInstallationsException r6 = new com.google.firebase.installations.FirebaseInstallationsException
            java.lang.String r7 = "Firebase Installations Service is unavailable. Please try again later."
            com.google.firebase.installations.FirebaseInstallationsException$Status r8 = com.google.firebase.installations.FirebaseInstallationsException.Status.UNAVAILABLE
            r6.<init>(r7, r8)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.deleteFirebaseInstallation(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.net.URL getFullyQualifiedRequestUri(java.lang.String r5) throws com.google.firebase.installations.FirebaseInstallationsException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.net.URL r0 = new java.net.URL     // Catch: java.net.MalformedURLException -> L19
            java.lang.String r1 = "https://%s/%s/%s"
            java.lang.String r2 = "firebaseinstallations.googleapis.com"
            java.lang.String r3 = "v1"
            java.lang.Object[] r5 = new java.lang.Object[]{r2, r3, r5}     // Catch: java.net.MalformedURLException -> L19
            java.lang.String r5 = java.lang.String.format(r1, r5)     // Catch: java.net.MalformedURLException -> L19
            r0.<init>(r5)     // Catch: java.net.MalformedURLException -> L19
            return r0
        L19:
            r5 = move-exception
            com.google.firebase.installations.FirebaseInstallationsException r0 = new com.google.firebase.installations.FirebaseInstallationsException
            java.lang.String r5 = r5.getMessage()
            com.google.firebase.installations.FirebaseInstallationsException$Status r1 = com.google.firebase.installations.FirebaseInstallationsException.Status.UNAVAILABLE
            r0.<init>(r5, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.getFullyQualifiedRequestUri(java.lang.String):java.net.URL");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.installations.remote.TokenResult generateAuthToken(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) throws com.google.firebase.installations.FirebaseInstallationsException {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.generateAuthToken(java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.google.firebase.installations.remote.TokenResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void logBadConfigError() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Firebase-Installations"
            java.lang.String r1 = "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase."
            android.util.Log.e(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.logBadConfigError():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.net.HttpURLConnection openHttpURLConnection(java.net.URL r5, java.lang.String r6) throws com.google.firebase.installations.FirebaseInstallationsException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Failed to get heartbeats header"
            java.lang.String r1 = "ContentValues"
            java.net.URLConnection r5 = r5.openConnection()     // Catch: java.io.IOException -> L79
            java.net.HttpURLConnection r5 = (java.net.HttpURLConnection) r5     // Catch: java.io.IOException -> L79
            r2 = 10000(0x2710, float:1.4013E-41)
            r5.setConnectTimeout(r2)
            r3 = 0
            r5.setUseCaches(r3)
            r5.setReadTimeout(r2)
            java.lang.String r2 = "Content-Type"
            java.lang.String r3 = "application/json"
            r5.addRequestProperty(r2, r3)
            java.lang.String r2 = "Accept"
            r5.addRequestProperty(r2, r3)
            java.lang.String r2 = "Content-Encoding"
            java.lang.String r3 = "gzip"
            r5.addRequestProperty(r2, r3)
            java.lang.String r2 = "Cache-Control"
            java.lang.String r3 = "no-cache"
            r5.addRequestProperty(r2, r3)
            android.content.Context r2 = r4.context
            java.lang.String r2 = r2.getPackageName()
            java.lang.String r3 = "X-Android-Package"
            r5.addRequestProperty(r3, r2)
            com.google.firebase.inject.Provider<com.google.firebase.heartbeatinfo.HeartBeatController> r2 = r4.heartBeatProvider
            java.lang.Object r2 = r2.get()
            com.google.firebase.heartbeatinfo.HeartBeatController r2 = (com.google.firebase.heartbeatinfo.HeartBeatController) r2
            if (r2 == 0) goto L6a
            java.lang.String r3 = "x-firebase-client"
            com.google.android.gms.tasks.Task r2 = r2.getHeartBeatsHeader()     // Catch: java.lang.InterruptedException -> L5a java.util.concurrent.ExecutionException -> L66
            java.lang.Object r2 = com.google.android.gms.tasks.Tasks.await(r2)     // Catch: java.lang.InterruptedException -> L5a java.util.concurrent.ExecutionException -> L66
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.InterruptedException -> L5a java.util.concurrent.ExecutionException -> L66
            r5.addRequestProperty(r3, r2)     // Catch: java.lang.InterruptedException -> L5a java.util.concurrent.ExecutionException -> L66
            goto L6a
        L5a:
            r2 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.interrupt()
            android.util.Log.w(r1, r0, r2)
            goto L6a
        L66:
            r2 = move-exception
            android.util.Log.w(r1, r0, r2)
        L6a:
            java.lang.String r0 = "X-Android-Cert"
            java.lang.String r1 = r4.getFingerprintHashForPackage()
            r5.addRequestProperty(r0, r1)
            java.lang.String r0 = "x-goog-api-key"
            r5.addRequestProperty(r0, r6)
            return r5
        L79:
            com.google.firebase.installations.FirebaseInstallationsException r5 = new com.google.firebase.installations.FirebaseInstallationsException
            java.lang.String r6 = "Firebase Installations Service is unavailable. Please try again later."
            com.google.firebase.installations.FirebaseInstallationsException$Status r0 = com.google.firebase.installations.FirebaseInstallationsException.Status.UNAVAILABLE
            r5.<init>(r6, r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.openHttpURLConnection(java.net.URL, java.lang.String):java.net.HttpURLConnection");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.installations.remote.InstallationResponse readCreateResponse(java.net.HttpURLConnection r6) throws java.lang.AssertionError, java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r6 = r6.getInputStream()
            android.util.JsonReader r0 = new android.util.JsonReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.nio.charset.Charset r2 = com.google.firebase.installations.remote.FirebaseInstallationServiceClient.UTF_8
            r1.<init>(r6, r2)
            r0.<init>(r1)
            com.google.firebase.installations.remote.TokenResult$Builder r1 = com.google.firebase.installations.remote.TokenResult.builder()
            com.google.firebase.installations.remote.InstallationResponse$Builder r2 = com.google.firebase.installations.remote.InstallationResponse.builder()
            r0.beginObject()
        L20:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto La8
            java.lang.String r3 = r0.nextName()
            java.lang.String r4 = "name"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L3a
            java.lang.String r3 = r0.nextString()
            r2.setUri(r3)
            goto L20
        L3a:
            java.lang.String r4 = "fid"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L4a
            java.lang.String r3 = r0.nextString()
            r2.setFid(r3)
            goto L20
        L4a:
            java.lang.String r4 = "refreshToken"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L5a
            java.lang.String r3 = r0.nextString()
            r2.setRefreshToken(r3)
            goto L20
        L5a:
            java.lang.String r4 = "authToken"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto La3
            r0.beginObject()
        L65:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L97
            java.lang.String r3 = r0.nextName()
            java.lang.String r4 = "token"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L7f
            java.lang.String r3 = r0.nextString()
            r1.setToken(r3)
            goto L65
        L7f:
            java.lang.String r4 = "expiresIn"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L93
            java.lang.String r3 = r0.nextString()
            long r3 = parseTokenExpirationTimestamp(r3)
            r1.setTokenExpirationTimestamp(r3)
            goto L65
        L93:
            r0.skipValue()
            goto L65
        L97:
            com.google.firebase.installations.remote.TokenResult r3 = r1.build()
            r2.setAuthToken(r3)
            r0.endObject()
            goto L20
        La3:
            r0.skipValue()
            goto L20
        La8:
            r0.endObject()
            r0.close()
            r6.close()
            com.google.firebase.installations.remote.InstallationResponse$ResponseCode r6 = com.google.firebase.installations.remote.InstallationResponse.ResponseCode.OK
            com.google.firebase.installations.remote.InstallationResponse$Builder r6 = r2.setResponseCode(r6)
            com.google.firebase.installations.remote.InstallationResponse r6 = r6.build()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.readCreateResponse(java.net.HttpURLConnection):com.google.firebase.installations.remote.InstallationResponse");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.installations.remote.TokenResult readGenerateAuthTokenResponse(java.net.HttpURLConnection r5) throws java.lang.AssertionError, java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r5 = r5.getInputStream()
            android.util.JsonReader r0 = new android.util.JsonReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.nio.charset.Charset r2 = com.google.firebase.installations.remote.FirebaseInstallationServiceClient.UTF_8
            r1.<init>(r5, r2)
            r0.<init>(r1)
            com.google.firebase.installations.remote.TokenResult$Builder r1 = com.google.firebase.installations.remote.TokenResult.builder()
            r0.beginObject()
        L1c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4e
            java.lang.String r2 = r0.nextName()
            java.lang.String r3 = "token"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L36
            java.lang.String r2 = r0.nextString()
            r1.setToken(r2)
            goto L1c
        L36:
            java.lang.String r3 = "expiresIn"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L4a
            java.lang.String r2 = r0.nextString()
            long r2 = parseTokenExpirationTimestamp(r2)
            r1.setTokenExpirationTimestamp(r2)
            goto L1c
        L4a:
            r0.skipValue()
            goto L1c
        L4e:
            r0.endObject()
            r0.close()
            r5.close()
            com.google.firebase.installations.remote.TokenResult$ResponseCode r5 = com.google.firebase.installations.remote.TokenResult.ResponseCode.OK
            com.google.firebase.installations.remote.TokenResult$Builder r5 = r1.setResponseCode(r5)
            com.google.firebase.installations.remote.TokenResult r5 = r5.build()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.readGenerateAuthTokenResponse(java.net.HttpURLConnection):com.google.firebase.installations.remote.TokenResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String getFingerprintHashForPackage() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "ContentValues"
            java.lang.String r1 = "Could not get fingerprint hash for package: "
            r2 = 0
            android.content.Context r3 = r5.context     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            java.lang.String r4 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            byte[] r3 = com.google.android.gms.common.util.AndroidUtilsLight.getPackageCertificateHashBytes(r3, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            if (r3 != 0) goto L2d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            r3.<init>(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            android.content.Context r1 = r5.context     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            java.lang.String r1 = r1.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            java.lang.StringBuilder r1 = r3.append(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            java.lang.String r1 = r1.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            android.util.Log.e(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            return r2
        L2d:
            r1 = 0
            java.lang.String r0 = com.google.android.gms.common.util.Hex.bytesToStringUppercase(r3, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L33
            return r0
        L33:
            r1 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "No such package: "
            r3.<init>(r4)
            android.content.Context r4 = r5.context
            java.lang.String r4 = r4.getPackageName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r0, r3, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.getFingerprintHashForPackage():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static long parseTokenExpirationTimestamp(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Pattern r0 = com.google.firebase.installations.remote.FirebaseInstallationServiceClient.EXPIRATION_TIMESTAMP_PATTERN
            java.util.regex.Matcher r0 = r0.matcher(r2)
            boolean r0 = r0.matches()
            java.lang.String r1 = "Invalid Expiration Timestamp."
            com.google.android.gms.common.internal.Preconditions.checkArgument(r0, r1)
            if (r2 == 0) goto L2d
            int r0 = r2.length()
            if (r0 != 0) goto L1d
            goto L2d
        L1d:
            int r0 = r2.length()
            int r0 = r0 + (-1)
            r1 = 0
            java.lang.String r2 = r2.substring(r1, r0)
            long r0 = java.lang.Long.parseLong(r2)
            goto L2f
        L2d:
            r0 = 0
        L2f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.parseTokenExpirationTimestamp(java.lang.String):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void logFisCommunicationError(java.net.HttpURLConnection r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = readErrorResponse(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "Firebase-Installations"
            android.util.Log.w(r0, r1)
            java.lang.String r1 = availableFirebaseOptions(r2, r3, r4)
            android.util.Log.w(r0, r1)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.logFisCommunicationError(java.net.HttpURLConnection, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String availableFirebaseOptions(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Le
            java.lang.String r2 = ""
            goto L1d
        Le:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ", "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
        L1d:
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r4, r2}
            java.lang.String r3 = "Firebase options used while communicating with Firebase server APIs: %s, %s%s"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.availableFirebaseOptions(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String readErrorResponse(java.net.HttpURLConnection r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r0 = r5.getErrorStream()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.io.BufferedReader r2 = new java.io.BufferedReader
            java.io.InputStreamReader r3 = new java.io.InputStreamReader
            java.nio.charset.Charset r4 = com.google.firebase.installations.remote.FirebaseInstallationServiceClient.UTF_8
            r3.<init>(r0, r4)
            r2.<init>(r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            r0.<init>()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
        L1e:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            if (r3 == 0) goto L2e
            java.lang.StringBuilder r3 = r0.append(r3)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            r4 = 10
            r3.append(r4)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            goto L1e
        L2e:
            java.lang.String r3 = "Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]"
            int r4 = r5.getResponseCode()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            java.lang.String r5 = r5.getResponseMessage()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            java.lang.Object[] r5 = new java.lang.Object[]{r4, r5, r0}     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            java.lang.String r5 = java.lang.String.format(r3, r5)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4d
            r2.close()     // Catch: java.io.IOException -> L47
        L47:
            return r5
        L48:
            r5 = move-exception
            r2.close()     // Catch: java.io.IOException -> L4c
        L4c:
            throw r5
        L4d:
            r2.close()     // Catch: java.io.IOException -> L50
        L50:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.FirebaseInstallationServiceClient.readErrorResponse(java.net.HttpURLConnection):java.lang.String");
    }
}
