package okhttp3.internal.tls;

import javax.net.ssl.HostnameVerifier;

/* JADX INFO: loaded from: classes2.dex */
public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;
    public static final OkHostnameVerifier INSTANCE;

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
            okhttp3.internal.tls.OkHostnameVerifier r0 = new okhttp3.internal.tls.OkHostnameVerifier
            r0.<init>()
            okhttp3.internal.tls.OkHostnameVerifier.INSTANCE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private OkHostnameVerifier() {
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
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(java.lang.String r2, javax.net.ssl.SSLSession r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.security.cert.Certificate[] r3 = r3.getPeerCertificates()     // Catch: javax.net.ssl.SSLException -> L13
            r3 = r3[r0]     // Catch: javax.net.ssl.SSLException -> L13
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3     // Catch: javax.net.ssl.SSLException -> L13
            boolean r2 = r1.verify(r2, r3)     // Catch: javax.net.ssl.SSLException -> L13
            return r2
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.verify(java.lang.String, javax.net.ssl.SSLSession):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean verify(java.lang.String r2, java.security.cert.X509Certificate r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = okhttp3.internal.Util.verifyAsIpAddress(r2)
            if (r0 == 0) goto L10
            boolean r2 = r1.verifyIpAddress(r2, r3)
            goto L14
        L10:
            boolean r2 = r1.verifyHostname(r2, r3)
        L14:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.verify(java.lang.String, java.security.cert.X509Certificate):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean verifyIpAddress(java.lang.String r5, java.security.cert.X509Certificate r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 7
            java.util.List r6 = getSubjectAltNames(r6, r0)
            int r0 = r6.size()
            r1 = 0
            r2 = r1
        L10:
            if (r2 >= r0) goto L23
            java.lang.Object r3 = r6.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 == 0) goto L20
            r5 = 1
            return r5
        L20:
            int r2 = r2 + 1
            goto L10
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.verifyIpAddress(java.lang.String, java.security.cert.X509Certificate):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean verifyHostname(java.lang.String r7, java.security.cert.X509Certificate r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r7 = r7.toLowerCase(r0)
            r0 = 2
            java.util.List r0 = getSubjectAltNames(r8, r0)
            int r1 = r0.size()
            r2 = 0
            r3 = r2
            r4 = r3
        L17:
            if (r3 >= r1) goto L2b
            java.lang.Object r4 = r0.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r6.verifyHostname(r7, r4)
            r5 = 1
            if (r4 == 0) goto L27
            return r5
        L27:
            int r3 = r3 + 1
            r4 = r5
            goto L17
        L2b:
            if (r4 != 0) goto L43
            javax.security.auth.x500.X500Principal r8 = r8.getSubjectX500Principal()
            okhttp3.internal.tls.DistinguishedNameParser r0 = new okhttp3.internal.tls.DistinguishedNameParser
            r0.<init>(r8)
            java.lang.String r8 = "cn"
            java.lang.String r8 = r0.findMostSpecific(r8)
            if (r8 == 0) goto L43
            boolean r7 = r6.verifyHostname(r7, r8)
            return r7
        L43:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.verifyHostname(java.lang.String, java.security.cert.X509Certificate):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.lang.String> allSubjectAltNames(java.security.cert.X509Certificate r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 7
            java.util.List r0 = getSubjectAltNames(r4, r0)
            r1 = 2
            java.util.List r4 = getSubjectAltNames(r4, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            int r3 = r4.size()
            int r2 = r2 + r3
            r1.<init>(r2)
            r1.addAll(r0)
            r1.addAll(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.allSubjectAltNames(java.security.cert.X509Certificate):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<java.lang.String> getSubjectAltNames(java.security.cert.X509Certificate r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Collection r4 = r4.getSubjectAlternativeNames()     // Catch: java.security.cert.CertificateParsingException -> L4d
            if (r4 != 0) goto L15
            java.util.List r4 = java.util.Collections.emptyList()     // Catch: java.security.cert.CertificateParsingException -> L4d
            return r4
        L15:
            java.util.Iterator r4 = r4.iterator()     // Catch: java.security.cert.CertificateParsingException -> L4d
        L19:
            boolean r1 = r4.hasNext()     // Catch: java.security.cert.CertificateParsingException -> L4d
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r4.next()     // Catch: java.security.cert.CertificateParsingException -> L4d
            java.util.List r1 = (java.util.List) r1     // Catch: java.security.cert.CertificateParsingException -> L4d
            if (r1 == 0) goto L19
            int r2 = r1.size()     // Catch: java.security.cert.CertificateParsingException -> L4d
            r3 = 2
            if (r2 >= r3) goto L2f
            goto L19
        L2f:
            r2 = 0
            java.lang.Object r2 = r1.get(r2)     // Catch: java.security.cert.CertificateParsingException -> L4d
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.security.cert.CertificateParsingException -> L4d
            if (r2 != 0) goto L39
            goto L19
        L39:
            int r2 = r2.intValue()     // Catch: java.security.cert.CertificateParsingException -> L4d
            if (r2 != r5) goto L19
            r2 = 1
            java.lang.Object r1 = r1.get(r2)     // Catch: java.security.cert.CertificateParsingException -> L4d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.security.cert.CertificateParsingException -> L4d
            if (r1 == 0) goto L19
            r0.add(r1)     // Catch: java.security.cert.CertificateParsingException -> L4d
            goto L19
        L4c:
            return r0
        L4d:
            java.util.List r4 = java.util.Collections.emptyList()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.getSubjectAltNames(java.security.cert.X509Certificate, int):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean verifyHostname(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r8 == 0) goto Lbd
            int r1 = r8.length()
            if (r1 == 0) goto Lbd
            java.lang.String r1 = "."
            boolean r2 = r8.startsWith(r1)
            if (r2 != 0) goto Lbd
            java.lang.String r2 = ".."
            boolean r3 = r8.endsWith(r2)
            if (r3 == 0) goto L20
            goto Lbd
        L20:
            if (r9 == 0) goto Lbd
            int r3 = r9.length()
            if (r3 == 0) goto Lbd
            boolean r3 = r9.startsWith(r1)
            if (r3 != 0) goto Lbd
            boolean r2 = r9.endsWith(r2)
            if (r2 == 0) goto L36
            goto Lbd
        L36:
            boolean r2 = r8.endsWith(r1)
            r3 = 46
            if (r2 != 0) goto L4f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r8 = r2.append(r8)
            java.lang.StringBuilder r8 = r8.append(r3)
            java.lang.String r8 = r8.toString()
        L4f:
            boolean r1 = r9.endsWith(r1)
            if (r1 != 0) goto L66
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r9 = r1.append(r9)
            java.lang.StringBuilder r9 = r9.append(r3)
            java.lang.String r9 = r9.toString()
        L66:
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r9 = r9.toLowerCase(r1)
            java.lang.String r1 = "*"
            boolean r1 = r9.contains(r1)
            if (r1 != 0) goto L79
            boolean r8 = r8.equals(r9)
            return r8
        L79:
            java.lang.String r1 = "*."
            boolean r2 = r9.startsWith(r1)
            if (r2 == 0) goto Lbd
            r2 = 42
            r4 = 1
            int r2 = r9.indexOf(r2, r4)
            r5 = -1
            if (r2 == r5) goto L8c
            goto Lbd
        L8c:
            int r2 = r8.length()
            int r6 = r9.length()
            if (r2 >= r6) goto L97
            return r0
        L97:
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L9e
            return r0
        L9e:
            java.lang.String r9 = r9.substring(r4)
            boolean r1 = r8.endsWith(r9)
            if (r1 != 0) goto La9
            return r0
        La9:
            int r1 = r8.length()
            int r9 = r9.length()
            int r1 = r1 - r9
            if (r1 <= 0) goto Lbc
            int r1 = r1 - r4
            int r8 = r8.lastIndexOf(r3, r1)
            if (r8 == r5) goto Lbc
            return r0
        Lbc:
            return r4
        Lbd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.verifyHostname(java.lang.String, java.lang.String):boolean");
    }
}
