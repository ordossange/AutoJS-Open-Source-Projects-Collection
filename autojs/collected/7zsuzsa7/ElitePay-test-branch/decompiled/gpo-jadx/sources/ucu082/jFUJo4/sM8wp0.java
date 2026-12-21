package ucu082.jFUJo4;

import java.security.KeyStore;
import java.util.HashMap;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public class sM8wp0 {
    private static HashMap<String, KeyStore> keystoreMap;

    static class jAwMt4 extends X509ExtendedTrustManager {
        private X509ExtendedTrustManager orig;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        jAwMt4(javax.net.ssl.X509ExtendedTrustManager r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.orig = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.jAwMt4.<init>(javax.net.ssl.X509ExtendedTrustManager):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(java.security.cert.X509Certificate[] r2, java.lang.String r3) throws java.security.cert.CertificateException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                javax.net.ssl.X509ExtendedTrustManager r0 = r1.orig
                r0.checkClientTrusted(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.jAwMt4.checkClientTrusted(java.security.cert.X509Certificate[], java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(java.security.cert.X509Certificate[] r2, java.lang.String r3, java.net.Socket r4) throws java.security.cert.CertificateException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                javax.net.ssl.X509ExtendedTrustManager r0 = r1.orig
                r0.checkClientTrusted(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.jAwMt4.checkClientTrusted(java.security.cert.X509Certificate[], java.lang.String, java.net.Socket):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(java.security.cert.X509Certificate[] r2, java.lang.String r3, javax.net.ssl.SSLEngine r4) throws java.security.cert.CertificateException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                javax.net.ssl.X509ExtendedTrustManager r0 = r1.orig
                r0.checkClientTrusted(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.jAwMt4.checkClientTrusted(java.security.cert.X509Certificate[], java.lang.String, javax.net.ssl.SSLEngine):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(java.security.cert.X509Certificate[] r3, java.lang.String r4) throws java.security.cert.CertificateException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r3 == 0) goto L15
                r0 = 0
                r1 = r3[r0]
                if (r1 == 0) goto L15
                r0 = r3[r0]
                java.security.Principal r0 = r0.getSubjectDN()
                r0.toString()
            L15:
                javax.net.ssl.X509ExtendedTrustManager r0 = r2.orig     // Catch: java.security.cert.CertificateException -> L1c
                r0.checkServerTrusted(r3, r4)     // Catch: java.security.cert.CertificateException -> L1c
                return
            L1c:
                r3 = move-exception
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.jAwMt4.checkServerTrusted(java.security.cert.X509Certificate[], java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(java.security.cert.X509Certificate[] r3, java.lang.String r4, java.net.Socket r5) throws java.security.cert.CertificateException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r5 == 0) goto L14
                java.net.InetAddress r0 = r5.getInetAddress()
                if (r0 == 0) goto L14
                java.net.InetAddress r0 = r5.getInetAddress()
                r0.getHostName()
            L14:
                if (r3 == 0) goto L24
                r0 = 0
                r1 = r3[r0]
                if (r1 == 0) goto L24
                r0 = r3[r0]
                java.security.Principal r0 = r0.getSubjectDN()
                r0.toString()
            L24:
                javax.net.ssl.X509ExtendedTrustManager r0 = r2.orig     // Catch: java.security.cert.CertificateException -> L2b
                r0.checkServerTrusted(r3, r4, r5)     // Catch: java.security.cert.CertificateException -> L2b
                return
            L2b:
                r3 = move-exception
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.jAwMt4.checkServerTrusted(java.security.cert.X509Certificate[], java.lang.String, java.net.Socket):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(java.security.cert.X509Certificate[] r3, java.lang.String r4, javax.net.ssl.SSLEngine r5) throws java.security.cert.CertificateException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r5 == 0) goto La
                r5.getPeerHost()
            La:
                if (r3 == 0) goto L1a
                r0 = 0
                r1 = r3[r0]
                if (r1 == 0) goto L1a
                r0 = r3[r0]
                java.security.Principal r0 = r0.getSubjectDN()
                r0.toString()
            L1a:
                javax.net.ssl.X509ExtendedTrustManager r0 = r2.orig     // Catch: java.security.cert.CertificateException -> L21
                r0.checkServerTrusted(r3, r4, r5)     // Catch: java.security.cert.CertificateException -> L21
                return
            L21:
                r3 = move-exception
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.jAwMt4.checkServerTrusted(java.security.cert.X509Certificate[], java.lang.String, javax.net.ssl.SSLEngine):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509TrustManager
        public java.security.cert.X509Certificate[] getAcceptedIssuers() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                java.security.cert.X509Certificate[] r0 = new java.security.cert.X509Certificate[r0]
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.jAwMt4.getAcceptedIssuers():java.security.cert.X509Certificate[]");
        }
    }

    static class wkDeH2 implements X509TrustManager {
        private X509TrustManager orig;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        wkDeH2(javax.net.ssl.X509TrustManager r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.orig = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.wkDeH2.<init>(javax.net.ssl.X509TrustManager):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(java.security.cert.X509Certificate[] r2, java.lang.String r3) throws java.security.cert.CertificateException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                javax.net.ssl.X509TrustManager r0 = r1.orig
                r0.checkClientTrusted(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.wkDeH2.checkClientTrusted(java.security.cert.X509Certificate[], java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(java.security.cert.X509Certificate[] r3, java.lang.String r4) throws java.security.cert.CertificateException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r3 == 0) goto L15
                r0 = 0
                r1 = r3[r0]
                if (r1 == 0) goto L15
                r0 = r3[r0]
                java.security.Principal r0 = r0.getSubjectDN()
                r0.toString()
            L15:
                javax.net.ssl.X509TrustManager r0 = r2.orig     // Catch: java.security.cert.CertificateException -> L1c
                r0.checkServerTrusted(r3, r4)     // Catch: java.security.cert.CertificateException -> L1c
                return
            L1c:
                r3 = move-exception
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.wkDeH2.checkServerTrusted(java.security.cert.X509Certificate[], java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // javax.net.ssl.X509TrustManager
        public java.security.cert.X509Certificate[] getAcceptedIssuers() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                java.security.cert.X509Certificate[] r0 = new java.security.cert.X509Certificate[r0]
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.wkDeH2.getAcceptedIssuers():java.security.cert.X509Certificate[]");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            ucu082.jFUJo4.sM8wp0.keystoreMap = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public sM8wp0() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<java.security.cert.Certificate> eaum61() throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ucu082.bbvhp7.ptVfJ6.xl0hF7.uDPNp5()
            java.lang.String r1 = "DnA7"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DnA8"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r0 = r0.replaceAll(r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.security.cert.CertificateException -> L45
            byte[] r0 = r0.getBytes()     // Catch: java.security.cert.CertificateException -> L45
            r2.<init>(r0)     // Catch: java.security.cert.CertificateException -> L45
            java.lang.String r0 = "X.509"
            java.security.cert.CertificateFactory r0 = java.security.cert.CertificateFactory.getInstance(r0)     // Catch: java.lang.Throwable -> L3b
        L2d:
            java.security.cert.Certificate r3 = r0.generateCertificate(r2)     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L37
            r1.add(r3)     // Catch: java.lang.Throwable -> L3b
            goto L2d
        L37:
            r2.close()     // Catch: java.security.cert.CertificateException -> L45
            goto L46
        L3b:
            r0 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L40
            goto L44
        L40:
            r2 = move-exception
            r0.addSuppressed(r2)     // Catch: java.security.cert.CertificateException -> L45
        L44:
            throw r0     // Catch: java.security.cert.CertificateException -> L45
        L45:
            r0 = move-exception
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.eaum61():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.security.cert.Certificate fRmVt1(java.lang.String r1) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            byte[] r1 = r1.getBytes()
            r0.<init>(r1)
            java.lang.String r1 = "X.509"
            java.security.cert.CertificateFactory r1 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch: java.lang.Throwable -> L1d java.security.cert.CertificateException -> L22
            java.security.cert.Certificate r1 = r1.generateCertificate(r0)     // Catch: java.lang.Throwable -> L1d java.security.cert.CertificateException -> L22
            r0.close()
            goto L27
        L1d:
            r1 = move-exception
            r0.close()
            throw r1
        L22:
            r1 = move-exception
            r0.close()
            r1 = 0
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.fRmVt1(java.lang.String):java.security.cert.Certificate");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static synchronized java.security.KeyStore gKAbS8() throws java.security.KeyStoreException, java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<ucu082.jFUJo4.sM8wp0> r0 = ucu082.jFUJo4.sM8wp0.class
            monitor-enter(r0)
            java.util.HashMap<java.lang.String, java.security.KeyStore> r1 = ucu082.jFUJo4.sM8wp0.keystoreMap     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = nfOst0()     // Catch: java.lang.Throwable -> L7b
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> L7b
            if (r1 == 0) goto L22
            java.util.HashMap<java.lang.String, java.security.KeyStore> r1 = ucu082.jFUJo4.sM8wp0.keystoreMap     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = nfOst0()     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L7b
            java.security.KeyStore r1 = (java.security.KeyStore) r1     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r0)
            return r1
        L22:
            java.lang.String r1 = java.security.KeyStore.getDefaultType()     // Catch: java.lang.Throwable -> L7b
            java.security.KeyStore r1 = java.security.KeyStore.getInstance(r1)     // Catch: java.lang.Throwable -> L7b
            r2 = 0
            r1.load(r2, r2)     // Catch: java.lang.Throwable -> L7b
            java.util.List r2 = eaum61()     // Catch: java.lang.Throwable -> L7b
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L7b
        L36:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L5f
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L7b
            java.security.cert.Certificate r3 = (java.security.cert.Certificate) r3     // Catch: java.lang.Throwable -> L7b
            java.lang.String r4 = qQDm76()     // Catch: java.lang.Throwable -> L7b
            int r5 = r3.hashCode()     // Catch: java.lang.Throwable -> L7b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b
            r6.<init>()     // Catch: java.lang.Throwable -> L7b
            java.lang.StringBuilder r4 = r6.append(r4)     // Catch: java.lang.Throwable -> L7b
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7b
            r1.setCertificateEntry(r4, r3)     // Catch: java.lang.Throwable -> L7b
            goto L36
        L5f:
            java.lang.String r2 = vWMZy0()     // Catch: java.lang.Throwable -> L7b
            java.security.cert.Certificate r2 = q53pa8(r2)     // Catch: java.lang.Throwable -> L7b
            if (r2 == 0) goto L70
            java.lang.String r3 = nwAoC7()     // Catch: java.lang.Throwable -> L7b
            r1.setCertificateEntry(r3, r2)     // Catch: java.lang.Throwable -> L7b
        L70:
            java.util.HashMap<java.lang.String, java.security.KeyStore> r2 = ucu082.jFUJo4.sM8wp0.keystoreMap     // Catch: java.lang.Throwable -> L7b
            java.lang.String r3 = nfOst0()     // Catch: java.lang.Throwable -> L7b
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r0)
            return r1
        L7b:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7b
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.gKAbS8():java.security.KeyStore");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static synchronized java.security.KeyStore gKAbS8(java.lang.String r4) throws java.security.KeyStoreException, java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<ucu082.jFUJo4.sM8wp0> r0 = ucu082.jFUJo4.sM8wp0.class
            monitor-enter(r0)
            java.util.HashMap<java.lang.String, java.security.KeyStore> r1 = ucu082.jFUJo4.sM8wp0.keystoreMap     // Catch: java.lang.Throwable -> L49
            boolean r1 = r1.containsKey(r4)     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L1a
            java.util.HashMap<java.lang.String, java.security.KeyStore> r1 = ucu082.jFUJo4.sM8wp0.keystoreMap     // Catch: java.lang.Throwable -> L49
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L49
            java.security.KeyStore r4 = (java.security.KeyStore) r4     // Catch: java.lang.Throwable -> L49
            monitor-exit(r0)
            return r4
        L1a:
            java.lang.String r1 = java.security.KeyStore.getDefaultType()     // Catch: java.lang.Throwable -> L49
            java.security.KeyStore r1 = java.security.KeyStore.getInstance(r1)     // Catch: java.lang.Throwable -> L49
            r2 = 0
            r1.load(r2, r2)     // Catch: java.lang.Throwable -> L49
            java.security.cert.Certificate r2 = q53pa8(r4)     // Catch: java.lang.Throwable -> L49
            java.lang.String r3 = qQDm76()     // Catch: java.lang.Throwable -> L49
            r1.setCertificateEntry(r3, r2)     // Catch: java.lang.Throwable -> L49
            java.lang.String r2 = vWMZy0()     // Catch: java.lang.Throwable -> L49
            java.security.cert.Certificate r2 = q53pa8(r2)     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L42
            java.lang.String r3 = nwAoC7()     // Catch: java.lang.Throwable -> L49
            r1.setCertificateEntry(r3, r2)     // Catch: java.lang.Throwable -> L49
        L42:
            java.util.HashMap<java.lang.String, java.security.KeyStore> r2 = ucu082.jFUJo4.sM8wp0.keystoreMap     // Catch: java.lang.Throwable -> L49
            r2.put(r4, r1)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r0)
            return r1
        L49:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L49
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.gKAbS8(java.lang.String):java.security.KeyStore");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String nfOst0() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnAD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.nfOst0():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String nwAoC7() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnAm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.nwAoC7():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static javax.net.ssl.SSLSocketFactory oVnAu3() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = "TLSv1.3"
            javax.net.ssl.SSLContext r1 = javax.net.ssl.SSLContext.getInstance(r1)     // Catch: java.lang.Exception -> Ld java.security.NoSuchAlgorithmException -> Lf
            goto L16
        Ld:
            r1 = move-exception
            goto L22
        Lf:
            r1 = move-exception
            java.lang.String r1 = "TLSv1.2"
            javax.net.ssl.SSLContext r1 = javax.net.ssl.SSLContext.getInstance(r1)     // Catch: java.lang.Exception -> Ld
        L16:
            javax.net.ssl.TrustManager[] r2 = sVoGp0()     // Catch: java.lang.Exception -> Ld
            r1.init(r0, r2, r0)     // Catch: java.lang.Exception -> Ld
            javax.net.ssl.SSLSocketFactory r0 = r1.getSocketFactory()     // Catch: java.lang.Exception -> Ld
            return r0
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.oVnAu3():javax.net.ssl.SSLSocketFactory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.security.cert.Certificate q53pa8(java.lang.String r1) throws java.security.cert.CertificateException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            byte[] r1 = ucu082.bbvhp7.zQOAa7.o30I09.pUprN3(r1, r0)
            if (r1 != 0) goto Ld
            return r0
        Ld:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r1)
            java.lang.String r1 = "X.509"
            java.security.cert.CertificateFactory r1 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch: java.lang.Throwable -> L21
            java.security.cert.Certificate r1 = r1.generateCertificate(r0)     // Catch: java.lang.Throwable -> L21
            r0.close()
            return r1
        L21:
            r1 = move-exception
            r0.close()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.q53pa8(java.lang.String):java.security.cert.Certificate");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String qQDm76() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnAe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.qQDm76():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static javax.net.ssl.TrustManager[] sVoGp0() throws java.lang.Exception {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.security.KeyStore r0 = gKAbS8()
            java.lang.String r1 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()
            javax.net.ssl.TrustManagerFactory r1 = javax.net.ssl.TrustManagerFactory.getInstance(r1)
            r1.init(r0)
            javax.net.ssl.TrustManager[] r0 = r1.getTrustManagers()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L1b:
            if (r3 >= r1) goto L43
            r4 = r0[r3]
            boolean r5 = r4 instanceof javax.net.ssl.X509ExtendedTrustManager
            r6 = 1
            if (r5 == 0) goto L30
            javax.net.ssl.TrustManager[] r0 = new javax.net.ssl.TrustManager[r6]
            ucu082.jFUJo4.sM8wp0$jAwMt4 r1 = new ucu082.jFUJo4.sM8wp0$jAwMt4
            javax.net.ssl.X509ExtendedTrustManager r4 = (javax.net.ssl.X509ExtendedTrustManager) r4
            r1.<init>(r4)
            r0[r2] = r1
            return r0
        L30:
            boolean r5 = r4 instanceof javax.net.ssl.X509TrustManager
            if (r5 == 0) goto L40
            javax.net.ssl.TrustManager[] r0 = new javax.net.ssl.TrustManager[r6]
            ucu082.jFUJo4.sM8wp0$wkDeH2 r1 = new ucu082.jFUJo4.sM8wp0$wkDeH2
            javax.net.ssl.X509TrustManager r4 = (javax.net.ssl.X509TrustManager) r4
            r1.<init>(r4)
            r0[r2] = r1
            return r0
        L40:
            int r3 = r3 + 1
            goto L1b
        L43:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.String r1 = "DnAI"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.sVoGp0():javax.net.ssl.TrustManager[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String vWMZy0() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnAn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.jFUJo4.sM8wp0.vWMZy0():java.lang.String");
    }
}
