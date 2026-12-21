package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class Address {
    final CertificatePinner certificatePinner;
    final List<ConnectionSpec> connectionSpecs;
    final Dns dns;
    final HostnameVerifier hostnameVerifier;
    final List<Protocol> protocols;
    final Proxy proxy;
    final Authenticator proxyAuthenticator;
    final ProxySelector proxySelector;
    final SocketFactory socketFactory;
    final SSLSocketFactory sslSocketFactory;
    final HttpUrl url;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Address(java.lang.String r3, int r4, okhttp3.Dns r5, javax.net.SocketFactory r6, javax.net.ssl.SSLSocketFactory r7, javax.net.ssl.HostnameVerifier r8, okhttp3.CertificatePinner r9, okhttp3.Authenticator r10, java.net.Proxy r11, java.util.List<okhttp3.Protocol> r12, java.util.List<okhttp3.ConnectionSpec> r13, java.net.ProxySelector r14) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            okhttp3.HttpUrl$Builder r0 = new okhttp3.HttpUrl$Builder
            r0.<init>()
            if (r7 == 0) goto L12
            java.lang.String r1 = "https"
            goto L14
        L12:
            java.lang.String r1 = "http"
        L14:
            okhttp3.HttpUrl$Builder r0 = r0.scheme(r1)
            okhttp3.HttpUrl$Builder r3 = r0.host(r3)
            okhttp3.HttpUrl$Builder r3 = r3.port(r4)
            okhttp3.HttpUrl r3 = r3.build()
            r2.url = r3
            if (r5 == 0) goto L77
            r2.dns = r5
            if (r6 == 0) goto L6f
            r2.socketFactory = r6
            if (r10 == 0) goto L67
            r2.proxyAuthenticator = r10
            if (r12 == 0) goto L5f
            java.util.List r3 = okhttp3.internal.Util.immutableList(r12)
            r2.protocols = r3
            if (r13 == 0) goto L57
            java.util.List r3 = okhttp3.internal.Util.immutableList(r13)
            r2.connectionSpecs = r3
            if (r14 == 0) goto L4f
            r2.proxySelector = r14
            r2.proxy = r11
            r2.sslSocketFactory = r7
            r2.hostnameVerifier = r8
            r2.certificatePinner = r9
            return
        L4f:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "proxySelector == null"
            r3.<init>(r4)
            throw r3
        L57:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "connectionSpecs == null"
            r3.<init>(r4)
            throw r3
        L5f:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "protocols == null"
            r3.<init>(r4)
            throw r3
        L67:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "proxyAuthenticator == null"
            r3.<init>(r4)
            throw r3
        L6f:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "socketFactory == null"
            r3.<init>(r4)
            throw r3
        L77:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "dns == null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.<init>(java.lang.String, int, okhttp3.Dns, javax.net.SocketFactory, javax.net.ssl.SSLSocketFactory, javax.net.ssl.HostnameVerifier, okhttp3.CertificatePinner, okhttp3.Authenticator, java.net.Proxy, java.util.List, java.util.List, java.net.ProxySelector):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.HttpUrl url() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl r0 = r1.url
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.url():okhttp3.HttpUrl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.Dns dns() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Dns r0 = r1.dns
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.dns():okhttp3.Dns");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public javax.net.SocketFactory socketFactory() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.net.SocketFactory r0 = r1.socketFactory
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.socketFactory():javax.net.SocketFactory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.Authenticator proxyAuthenticator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Authenticator r0 = r1.proxyAuthenticator
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.proxyAuthenticator():okhttp3.Authenticator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<okhttp3.Protocol> protocols() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<okhttp3.Protocol> r0 = r1.protocols
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.protocols():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<okhttp3.ConnectionSpec> connectionSpecs() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<okhttp3.ConnectionSpec> r0 = r1.connectionSpecs
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.connectionSpecs():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.net.ProxySelector proxySelector() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.net.ProxySelector r0 = r1.proxySelector
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.proxySelector():java.net.ProxySelector");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.net.Proxy proxy() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.net.Proxy r0 = r1.proxy
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.proxy():java.net.Proxy");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public javax.net.ssl.SSLSocketFactory sslSocketFactory() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.net.ssl.SSLSocketFactory r0 = r1.sslSocketFactory
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.sslSocketFactory():javax.net.ssl.SSLSocketFactory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public javax.net.ssl.HostnameVerifier hostnameVerifier() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.net.ssl.HostnameVerifier r0 = r1.hostnameVerifier
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.hostnameVerifier():javax.net.ssl.HostnameVerifier");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.CertificatePinner certificatePinner() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.CertificatePinner r0 = r1.certificatePinner
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.certificatePinner():okhttp3.CertificatePinner");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4 instanceof okhttp3.Address
            r1 = 0
            if (r0 == 0) goto L71
            okhttp3.Address r4 = (okhttp3.Address) r4
            okhttp3.HttpUrl r0 = r3.url
            okhttp3.HttpUrl r2 = r4.url
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L71
            okhttp3.Dns r0 = r3.dns
            okhttp3.Dns r2 = r4.dns
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L71
            okhttp3.Authenticator r0 = r3.proxyAuthenticator
            okhttp3.Authenticator r2 = r4.proxyAuthenticator
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L71
            java.util.List<okhttp3.Protocol> r0 = r3.protocols
            java.util.List<okhttp3.Protocol> r2 = r4.protocols
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L71
            java.util.List<okhttp3.ConnectionSpec> r0 = r3.connectionSpecs
            java.util.List<okhttp3.ConnectionSpec> r2 = r4.connectionSpecs
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L71
            java.net.ProxySelector r0 = r3.proxySelector
            java.net.ProxySelector r2 = r4.proxySelector
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L71
            java.net.Proxy r0 = r3.proxy
            java.net.Proxy r2 = r4.proxy
            boolean r0 = okhttp3.internal.Util.equal(r0, r2)
            if (r0 == 0) goto L71
            javax.net.ssl.SSLSocketFactory r0 = r3.sslSocketFactory
            javax.net.ssl.SSLSocketFactory r2 = r4.sslSocketFactory
            boolean r0 = okhttp3.internal.Util.equal(r0, r2)
            if (r0 == 0) goto L71
            javax.net.ssl.HostnameVerifier r0 = r3.hostnameVerifier
            javax.net.ssl.HostnameVerifier r2 = r4.hostnameVerifier
            boolean r0 = okhttp3.internal.Util.equal(r0, r2)
            if (r0 == 0) goto L71
            okhttp3.CertificatePinner r0 = r3.certificatePinner
            okhttp3.CertificatePinner r4 = r4.certificatePinner
            boolean r4 = okhttp3.internal.Util.equal(r0, r4)
            if (r4 == 0) goto L71
            r1 = 1
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl r0 = r3.url
            int r0 = r0.hashCode()
            r1 = 527(0x20f, float:7.38E-43)
            int r1 = r1 + r0
            int r1 = r1 * 31
            okhttp3.Dns r0 = r3.dns
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            okhttp3.Authenticator r0 = r3.proxyAuthenticator
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.List<okhttp3.Protocol> r0 = r3.protocols
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.List<okhttp3.ConnectionSpec> r0 = r3.connectionSpecs
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.net.ProxySelector r0 = r3.proxySelector
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.net.Proxy r0 = r3.proxy
            r2 = 0
            if (r0 == 0) goto L47
            int r0 = r0.hashCode()
            goto L48
        L47:
            r0 = r2
        L48:
            int r1 = r1 + r0
            int r1 = r1 * 31
            javax.net.ssl.SSLSocketFactory r0 = r3.sslSocketFactory
            if (r0 == 0) goto L54
            int r0 = r0.hashCode()
            goto L55
        L54:
            r0 = r2
        L55:
            int r1 = r1 + r0
            int r1 = r1 * 31
            javax.net.ssl.HostnameVerifier r0 = r3.hostnameVerifier
            if (r0 == 0) goto L61
            int r0 = r0.hashCode()
            goto L62
        L61:
            r0 = r2
        L62:
            int r1 = r1 + r0
            int r1 = r1 * 31
            okhttp3.CertificatePinner r0 = r3.certificatePinner
            if (r0 == 0) goto L6d
            int r2 = r0.hashCode()
        L6d:
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Address{"
            r0.<init>(r1)
            okhttp3.HttpUrl r1 = r3.url
            java.lang.String r1 = r1.host()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ":"
            java.lang.StringBuilder r0 = r0.append(r1)
            okhttp3.HttpUrl r1 = r3.url
            int r1 = r1.port()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.net.Proxy r1 = r3.proxy
            if (r1 == 0) goto L36
            java.lang.String r1 = ", proxy="
            java.lang.StringBuilder r1 = r0.append(r1)
            java.net.Proxy r2 = r3.proxy
            r1.append(r2)
            goto L41
        L36:
            java.lang.String r1 = ", proxySelector="
            java.lang.StringBuilder r1 = r0.append(r1)
            java.net.ProxySelector r2 = r3.proxySelector
            r1.append(r2)
        L41:
            java.lang.String r1 = "}"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Address.toString():java.lang.String");
    }
}
