package com.google.firebase.installations.local;

import com.google.firebase.FirebaseApp;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class PersistedInstallation {
    private static final String AUTH_TOKEN_KEY = "AuthToken";
    private static final String EXPIRES_IN_SECONDS_KEY = "ExpiresInSecs";
    private static final String FIREBASE_INSTALLATION_ID_KEY = "Fid";
    private static final String FIS_ERROR_KEY = "FisError";
    private static final String PERSISTED_STATUS_KEY = "Status";
    private static final String REFRESH_TOKEN_KEY = "RefreshToken";
    private static final String SETTINGS_FILE_NAME_PREFIX = "PersistedInstallation";
    private static final String TOKEN_CREATION_TIME_IN_SECONDS_KEY = "TokenCreationEpochInSecs";
    private File dataFile;
    private final FirebaseApp firebaseApp;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class RegistrationStatus {
        private static final /* synthetic */ RegistrationStatus[] $VALUES;
        public static final RegistrationStatus ATTEMPT_MIGRATION;
        public static final RegistrationStatus NOT_GENERATED;
        public static final RegistrationStatus REGISTERED;
        public static final RegistrationStatus REGISTER_ERROR;
        public static final RegistrationStatus UNREGISTERED;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private RegistrationStatus(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus> r0 = com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus r1 = (com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.valueOf(java.lang.String):com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus[] r0 = com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus[] r0 = (com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.values():com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus[]");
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
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus r0 = new com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus
                java.lang.String r1 = "ATTEMPT_MIGRATION"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION = r0
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus r1 = new com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus
                java.lang.String r2 = "NOT_GENERATED"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.NOT_GENERATED = r1
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus r2 = new com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus
                java.lang.String r3 = "UNREGISTERED"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.UNREGISTERED = r2
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus r3 = new com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus
                java.lang.String r4 = "REGISTERED"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.REGISTERED = r3
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus r4 = new com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus
                java.lang.String r5 = "REGISTER_ERROR"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.REGISTER_ERROR = r4
                com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus[] r0 = new com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus[]{r0, r1, r2, r3, r4}
                com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.<clinit>():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PersistedInstallation(com.google.firebase.FirebaseApp r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.firebaseApp = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.<init>(com.google.firebase.FirebaseApp):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.io.File getDataFile() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "PersistedInstallation."
            java.io.File r1 = r4.dataFile
            if (r1 != 0) goto L3f
            monitor-enter(r4)
            java.io.File r1 = r4.dataFile     // Catch: java.lang.Throwable -> L3c
            if (r1 != 0) goto L3a
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L3c
            com.google.firebase.FirebaseApp r2 = r4.firebaseApp     // Catch: java.lang.Throwable -> L3c
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L3c
            java.io.File r2 = r2.getFilesDir()     // Catch: java.lang.Throwable -> L3c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L3c
            com.google.firebase.FirebaseApp r0 = r4.firebaseApp     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r0.getPersistenceKey()     // Catch: java.lang.Throwable -> L3c
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = ".json"
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L3c
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L3c
            r4.dataFile = r1     // Catch: java.lang.Throwable -> L3c
        L3a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            goto L3f
        L3c:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r0
        L3f:
            java.io.File r0 = r4.dataFile
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.getDataFile():java.io.File");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.installations.local.PersistedInstallationEntry readPersistedInstallationEntryValue() {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONObject r0 = r11.readJSONFromFile()
            java.lang.String r1 = "Fid"
            r2 = 0
            java.lang.String r1 = r0.optString(r1, r2)
            com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus r3 = com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION
            int r3 = r3.ordinal()
            java.lang.String r4 = "Status"
            int r3 = r0.optInt(r4, r3)
            java.lang.String r4 = "AuthToken"
            java.lang.String r4 = r0.optString(r4, r2)
            java.lang.String r5 = "RefreshToken"
            java.lang.String r5 = r0.optString(r5, r2)
            java.lang.String r6 = "TokenCreationEpochInSecs"
            r7 = 0
            long r9 = r0.optLong(r6, r7)
            java.lang.String r6 = "ExpiresInSecs"
            long r6 = r0.optLong(r6, r7)
            java.lang.String r8 = "FisError"
            java.lang.String r0 = r0.optString(r8, r2)
            com.google.firebase.installations.local.PersistedInstallationEntry$Builder r2 = com.google.firebase.installations.local.PersistedInstallationEntry.builder()
            com.google.firebase.installations.local.PersistedInstallationEntry$Builder r1 = r2.setFirebaseInstallationId(r1)
            com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus[] r2 = com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus.values()
            r2 = r2[r3]
            com.google.firebase.installations.local.PersistedInstallationEntry$Builder r1 = r1.setRegistrationStatus(r2)
            com.google.firebase.installations.local.PersistedInstallationEntry$Builder r1 = r1.setAuthToken(r4)
            com.google.firebase.installations.local.PersistedInstallationEntry$Builder r1 = r1.setRefreshToken(r5)
            com.google.firebase.installations.local.PersistedInstallationEntry$Builder r1 = r1.setTokenCreationEpochInSecs(r9)
            com.google.firebase.installations.local.PersistedInstallationEntry$Builder r1 = r1.setExpiresInSecs(r6)
            com.google.firebase.installations.local.PersistedInstallationEntry$Builder r0 = r1.setFisError(r0)
            com.google.firebase.installations.local.PersistedInstallationEntry r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.readPersistedInstallationEntryValue():com.google.firebase.installations.local.PersistedInstallationEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private org.json.JSONObject readJSONFromFile() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 16384(0x4000, float:2.2959E-41)
            byte[] r2 = new byte[r1]
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L39
            java.io.File r4 = r6.getDataFile()     // Catch: java.lang.Throwable -> L39
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L39
        L17:
            r4 = 0
            int r5 = r3.read(r2, r4, r1)     // Catch: java.lang.Throwable -> L2f
            if (r5 >= 0) goto L2b
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            r3.close()     // Catch: java.lang.Throwable -> L39 java.lang.Throwable -> L39
            return r1
        L2b:
            r0.write(r2, r4, r5)     // Catch: java.lang.Throwable -> L2f
            goto L17
        L2f:
            r0 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L34
            goto L38
        L34:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch: java.lang.Throwable -> L39 java.lang.Throwable -> L39
        L38:
            throw r0     // Catch: java.lang.Throwable -> L39 java.lang.Throwable -> L39
        L39:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.readJSONFromFile():org.json.JSONObject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.installations.local.PersistedInstallationEntry insertOrUpdatePersistedInstallationEntry(com.google.firebase.installations.local.PersistedInstallationEntry r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L87
            r0.<init>()     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "Fid"
            java.lang.String r2 = r5.getFirebaseInstallationId()     // Catch: java.lang.Throwable -> L87
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "Status"
            com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus r2 = r5.getRegistrationStatus()     // Catch: java.lang.Throwable -> L87
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L87
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "AuthToken"
            java.lang.String r2 = r5.getAuthToken()     // Catch: java.lang.Throwable -> L87
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "RefreshToken"
            java.lang.String r2 = r5.getRefreshToken()     // Catch: java.lang.Throwable -> L87
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "TokenCreationEpochInSecs"
            long r2 = r5.getTokenCreationEpochInSecs()     // Catch: java.lang.Throwable -> L87
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "ExpiresInSecs"
            long r2 = r5.getExpiresInSecs()     // Catch: java.lang.Throwable -> L87
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "FisError"
            java.lang.String r2 = r5.getFisError()     // Catch: java.lang.Throwable -> L87
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "PersistedInstallation"
            java.lang.String r2 = "tmp"
            com.google.firebase.FirebaseApp r3 = r4.firebaseApp     // Catch: java.lang.Throwable -> L87
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L87
            java.io.File r3 = r3.getFilesDir()     // Catch: java.lang.Throwable -> L87
            java.io.File r1 = java.io.File.createTempFile(r1, r2, r3)     // Catch: java.lang.Throwable -> L87
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L87
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L87
            java.lang.String r3 = "UTF-8"
            byte[] r0 = r0.getBytes(r3)     // Catch: java.lang.Throwable -> L87
            r2.write(r0)     // Catch: java.lang.Throwable -> L87
            r2.close()     // Catch: java.lang.Throwable -> L87
            java.io.File r0 = r4.getDataFile()     // Catch: java.lang.Throwable -> L87
            boolean r0 = r1.renameTo(r0)     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L7f
            goto L87
        L7f:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "unable to rename the tmpfile to PersistedInstallation"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L87
            throw r0     // Catch: java.lang.Throwable -> L87
        L87:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.insertOrUpdatePersistedInstallationEntry(com.google.firebase.installations.local.PersistedInstallationEntry):com.google.firebase.installations.local.PersistedInstallationEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clearForTesting() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r0 = r1.getDataFile()
            r0.delete()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.local.PersistedInstallation.clearForTesting():void");
    }
}
