package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes.dex */
public class Utilities {
    private static final char[] HEX_CHARACTERS;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int compareInts(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 >= r2) goto L9
            r1 = -1
            return r1
        L9:
            if (r1 != r2) goto Ld
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.compareInts(int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int compareLongs(long r1, long r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto Lb
            r1 = -1
            return r1
        Lb:
            if (r1 != 0) goto Lf
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.compareLongs(long, long):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Utilities() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.<init>():void");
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
            java.lang.String r0 = "0123456789abcdef"
            char[] r0 = r0.toCharArray()
            com.google.firebase.database.core.utilities.Utilities.HEX_CHARACTERS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.utilities.ParsedUrl parseUrl(java.lang.String r8) throws com.google.firebase.database.DatabaseException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.net.Uri r0 = android.net.Uri.parse(r8)     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = r0.getScheme()     // Catch: java.lang.Exception -> La6
            if (r1 == 0) goto L9e
            java.lang.String r2 = r0.getHost()     // Catch: java.lang.Exception -> La6
            if (r2 == 0) goto L96
            java.lang.String r3 = "ns"
            java.lang.String r3 = r0.getQueryParameter(r3)     // Catch: java.lang.Exception -> La6
            r4 = 0
            r5 = -1
            if (r3 != 0) goto L2d
            java.lang.String r3 = "\\."
            java.lang.String[] r3 = r2.split(r3, r5)     // Catch: java.lang.Exception -> La6
            r3 = r3[r4]     // Catch: java.lang.Exception -> La6
            java.util.Locale r6 = java.util.Locale.US     // Catch: java.lang.Exception -> La6
            java.lang.String r3 = r3.toLowerCase(r6)     // Catch: java.lang.Exception -> La6
        L2d:
            com.google.firebase.database.core.RepoInfo r6 = new com.google.firebase.database.core.RepoInfo     // Catch: java.lang.Exception -> La6
            r6.<init>()     // Catch: java.lang.Exception -> La6
            java.util.Locale r7 = java.util.Locale.US     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = r2.toLowerCase(r7)     // Catch: java.lang.Exception -> La6
            r6.host = r2     // Catch: java.lang.Exception -> La6
            int r0 = r0.getPort()     // Catch: java.lang.Exception -> La6
            r2 = 1
            if (r0 == r5) goto L70
            java.lang.String r5 = "https"
            boolean r5 = r1.equals(r5)     // Catch: java.lang.Exception -> La6
            if (r5 != 0) goto L51
            java.lang.String r5 = "wss"
            boolean r1 = r1.equals(r5)     // Catch: java.lang.Exception -> La6
            if (r1 == 0) goto L52
        L51:
            r4 = r2
        L52:
            r6.secure = r4     // Catch: java.lang.Exception -> La6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La6
            r1.<init>()     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = r6.host     // Catch: java.lang.Exception -> La6
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = ":"
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Exception -> La6
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> La6
            r6.host = r0     // Catch: java.lang.Exception -> La6
            goto L72
        L70:
            r6.secure = r2     // Catch: java.lang.Exception -> La6
        L72:
            java.lang.String r0 = r6.host     // Catch: java.lang.Exception -> La6
            r6.internalHost = r0     // Catch: java.lang.Exception -> La6
            r6.namespace = r3     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = extractPathString(r8)     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = "+"
            java.lang.String r2 = " "
            java.lang.String r0 = r0.replace(r1, r2)     // Catch: java.lang.Exception -> La6
            com.google.firebase.database.core.utilities.Validation.validateRootPathString(r0)     // Catch: java.lang.Exception -> La6
            com.google.firebase.database.core.utilities.ParsedUrl r1 = new com.google.firebase.database.core.utilities.ParsedUrl     // Catch: java.lang.Exception -> La6
            r1.<init>()     // Catch: java.lang.Exception -> La6
            com.google.firebase.database.core.Path r2 = new com.google.firebase.database.core.Path     // Catch: java.lang.Exception -> La6
            r2.<init>(r0)     // Catch: java.lang.Exception -> La6
            r1.path = r2     // Catch: java.lang.Exception -> La6
            r1.repoInfo = r6     // Catch: java.lang.Exception -> La6
            return r1
        L96:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = "Database URL does not specify a valid host"
            r0.<init>(r1)     // Catch: java.lang.Exception -> La6
            throw r0     // Catch: java.lang.Exception -> La6
        L9e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = "Database URL does not specify a URL scheme"
            r0.<init>(r1)     // Catch: java.lang.Exception -> La6
            throw r0     // Catch: java.lang.Exception -> La6
        La6:
            r0 = move-exception
            com.google.firebase.database.DatabaseException r1 = new com.google.firebase.database.DatabaseException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid Firebase Database url specified: "
            r2.<init>(r3)
            java.lang.StringBuilder r8 = r2.append(r8)
            java.lang.String r8 = r8.toString()
            r1.<init>(r8, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.parseUrl(java.lang.String):com.google.firebase.database.core.utilities.ParsedUrl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String extractPathString(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "//"
            int r0 = r3.indexOf(r0)
            r1 = -1
            if (r0 == r1) goto L35
            int r0 = r0 + 2
            java.lang.String r3 = r3.substring(r0)
            java.lang.String r0 = "/"
            int r0 = r3.indexOf(r0)
            if (r0 == r1) goto L32
            java.lang.String r2 = "?"
            int r2 = r3.indexOf(r2)
            if (r2 == r1) goto L2b
            int r0 = r0 + 1
            java.lang.String r3 = r3.substring(r0, r2)
            return r3
        L2b:
            int r0 = r0 + 1
            java.lang.String r3 = r3.substring(r0)
            return r3
        L32:
            java.lang.String r3 = ""
            return r3
        L35:
            com.google.firebase.database.DatabaseException r3 = new com.google.firebase.database.DatabaseException
            java.lang.String r0 = "Firebase Database URL is missing URL scheme"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.extractPathString(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String sha1HexDigest(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "SHA-1"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.io.UnsupportedEncodingException -> L1e java.security.NoSuchAlgorithmException -> L26
            java.lang.String r1 = "UTF-8"
            byte[] r2 = r2.getBytes(r1)     // Catch: java.io.UnsupportedEncodingException -> L1e java.security.NoSuchAlgorithmException -> L26
            r0.update(r2)     // Catch: java.io.UnsupportedEncodingException -> L1e java.security.NoSuchAlgorithmException -> L26
            byte[] r2 = r0.digest()     // Catch: java.io.UnsupportedEncodingException -> L1e java.security.NoSuchAlgorithmException -> L26
            r0 = 2
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r0)     // Catch: java.io.UnsupportedEncodingException -> L1e java.security.NoSuchAlgorithmException -> L26
            return r2
        L1e:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "UTF-8 encoding is required for Firebase Database to run!"
            r2.<init>(r0)
            throw r2
        L26:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Missing SHA-1 MessageDigest provider."
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.sha1HexDigest(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String stringHashV2Representation(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 92
            int r0 = r4.indexOf(r0)
            r1 = -1
            if (r0 == r1) goto L17
            java.lang.String r0 = "\\"
            java.lang.String r2 = "\\\\"
            java.lang.String r0 = r4.replace(r0, r2)
            goto L18
        L17:
            r0 = r4
        L18:
            r2 = 34
            int r4 = r4.indexOf(r2)
            java.lang.String r3 = "\""
            if (r4 == r1) goto L28
            java.lang.String r4 = "\\\""
            java.lang.String r0 = r0.replace(r3, r4)
        L28:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.stringHashV2Representation(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String doubleToHashString(double r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 16
            r0.<init>(r1)
            long r6 = java.lang.Double.doubleToLongBits(r6)
            r1 = 7
        L11:
            if (r1 < 0) goto L30
            int r2 = r1 * 8
            long r2 = r6 >>> r2
            r4 = 255(0xff, double:1.26E-321)
            long r2 = r2 & r4
            int r2 = (int) r2
            int r3 = r2 >> 4
            r3 = r3 & 15
            r2 = r2 & 15
            char[] r4 = com.google.firebase.database.core.utilities.Utilities.HEX_CHARACTERS
            char r3 = r4[r3]
            r0.append(r3)
            char r2 = r4[r2]
            r0.append(r2)
            int r1 = r1 + (-1)
            goto L11
        L30:
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.doubleToHashString(double):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.Integer tryParseInt(java.lang.String r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length()
            r1 = 11
            r2 = 0
            if (r0 > r1) goto L68
            int r0 = r8.length()
            if (r0 != 0) goto L15
            goto L68
        L15:
            r0 = 0
            char r1 = r8.charAt(r0)
            r3 = 45
            if (r1 != r3) goto L28
            int r0 = r8.length()
            r1 = 1
            if (r0 != r1) goto L26
            return r2
        L26:
            r0 = r1
            goto L29
        L28:
            r1 = r0
        L29:
            r3 = 0
        L2b:
            int r5 = r8.length()
            if (r0 >= r5) goto L49
            char r5 = r8.charAt(r0)
            r6 = 48
            if (r5 < r6) goto L48
            r6 = 57
            if (r5 <= r6) goto L3e
            goto L48
        L3e:
            r6 = 10
            long r3 = r3 * r6
            int r5 = r5 + (-48)
            long r5 = (long) r5
            long r3 = r3 + r5
            int r0 = r0 + 1
            goto L2b
        L48:
            return r2
        L49:
            if (r1 == 0) goto L5a
            long r0 = -r3
            r3 = -2147483648(0xffffffff80000000, double:NaN)
            int r8 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r8 >= 0) goto L54
            return r2
        L54:
            int r8 = (int) r0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            return r8
        L5a:
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r8 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r8 <= 0) goto L62
            return r2
        L62:
            int r8 = (int) r3
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            return r8
        L68:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.tryParseInt(java.lang.String):java.lang.Integer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <C> C castOrNull(java.lang.Object r1, java.lang.Class<C> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r1.getClass()
            boolean r2 = r2.isAssignableFrom(r0)
            if (r2 == 0) goto L10
            return r1
        L10:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.castOrNull(java.lang.Object, java.lang.Class):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <C> C getOrNull(java.lang.Object r2, java.lang.String r3, java.lang.Class<C> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r2 != 0) goto L9
            return r0
        L9:
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.Object r2 = castOrNull(r2, r1)
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r2 = r2.get(r3)
            if (r2 == 0) goto L1c
            java.lang.Object r2 = castOrNull(r2, r4)
            return r2
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.getOrNull(java.lang.Object, java.lang.String, java.lang.Class):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void hardAssert(boolean r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ""
            hardAssert(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.hardAssert(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void hardAssert(boolean r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != 0) goto L1b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Assertion failed: "
            r1.<init>(r0)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FirebaseDatabase"
            android.util.Log.w(r2, r1)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.hardAssert(boolean, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.utilities.Pair<com.google.android.gms.tasks.Task<java.lang.Void>, com.google.firebase.database.DatabaseReference.CompletionListener> wrapOnComplete(com.google.firebase.database.DatabaseReference.CompletionListener r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L1b
            com.google.android.gms.tasks.TaskCompletionSource r2 = new com.google.android.gms.tasks.TaskCompletionSource
            r2.<init>()
            com.google.firebase.database.core.utilities.Utilities$1 r0 = new com.google.firebase.database.core.utilities.Utilities$1
            r0.<init>(r2)
            com.google.firebase.database.core.utilities.Pair r1 = new com.google.firebase.database.core.utilities.Pair
            com.google.android.gms.tasks.Task r2 = r2.getTask()
            r1.<init>(r2, r0)
            return r1
        L1b:
            com.google.firebase.database.core.utilities.Pair r0 = new com.google.firebase.database.core.utilities.Pair
            r1 = 0
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.wrapOnComplete(com.google.firebase.database.DatabaseReference$CompletionListener):com.google.firebase.database.core.utilities.Pair");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean equals(java.lang.Object r1, java.lang.Object r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != r2) goto L9
            r1 = 1
            return r1
        L9:
            if (r1 == 0) goto L13
            if (r2 != 0) goto Le
            goto L13
        Le:
            boolean r1 = r1.equals(r2)
            return r1
        L13:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.Utilities.equals(java.lang.Object, java.lang.Object):boolean");
    }
}
