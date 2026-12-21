package okhttp3.internal.connection;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Address;
import okhttp3.Route;

/* JADX INFO: loaded from: classes2.dex */
public final class RouteSelector {
    private final Address address;
    private List<InetSocketAddress> inetSocketAddresses;
    private InetSocketAddress lastInetSocketAddress;
    private Proxy lastProxy;
    private int nextInetSocketAddressIndex;
    private int nextProxyIndex;
    private final List<Route> postponedRoutes;
    private List<Proxy> proxies;
    private final RouteDatabase routeDatabase;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RouteSelector(okhttp3.Address r2, okhttp3.internal.connection.RouteDatabase r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.List r0 = java.util.Collections.emptyList()
            r1.proxies = r0
            java.util.List r0 = java.util.Collections.emptyList()
            r1.inetSocketAddresses = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.postponedRoutes = r0
            r1.address = r2
            r1.routeDatabase = r3
            okhttp3.HttpUrl r3 = r2.url()
            java.net.Proxy r2 = r2.proxy()
            r1.resetNextProxy(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.<init>(okhttp3.Address, okhttp3.internal.connection.RouteDatabase):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasNext() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.hasNextInetSocketAddress()
            if (r0 != 0) goto L1a
            boolean r0 = r1.hasNextProxy()
            if (r0 != 0) goto L1a
            boolean r0 = r1.hasNextPostponed()
            if (r0 == 0) goto L18
            goto L1a
        L18:
            r0 = 0
            goto L1b
        L1a:
            r0 = 1
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.hasNext():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.Route next() throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.hasNextInetSocketAddress()
            if (r0 != 0) goto L28
            boolean r0 = r4.hasNextProxy()
            if (r0 != 0) goto L22
            boolean r0 = r4.hasNextPostponed()
            if (r0 == 0) goto L1c
            okhttp3.Route r0 = r4.nextPostponed()
            return r0
        L1c:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L22:
            java.net.Proxy r0 = r4.nextProxy()
            r4.lastProxy = r0
        L28:
            java.net.InetSocketAddress r0 = r4.nextInetSocketAddress()
            r4.lastInetSocketAddress = r0
            okhttp3.Route r0 = new okhttp3.Route
            okhttp3.Address r1 = r4.address
            java.net.Proxy r2 = r4.lastProxy
            java.net.InetSocketAddress r3 = r4.lastInetSocketAddress
            r0.<init>(r1, r2, r3)
            okhttp3.internal.connection.RouteDatabase r1 = r4.routeDatabase
            boolean r1 = r1.shouldPostpone(r0)
            if (r1 == 0) goto L4a
            java.util.List<okhttp3.Route> r1 = r4.postponedRoutes
            r1.add(r0)
            okhttp3.Route r0 = r4.next()
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.next():okhttp3.Route");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void connectFailed(okhttp3.Route r4, java.io.IOException r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.net.Proxy r0 = r4.proxy()
            java.net.Proxy$Type r0 = r0.type()
            java.net.Proxy$Type r1 = java.net.Proxy.Type.DIRECT
            if (r0 == r1) goto L34
            okhttp3.Address r0 = r3.address
            java.net.ProxySelector r0 = r0.proxySelector()
            if (r0 == 0) goto L34
            okhttp3.Address r0 = r3.address
            java.net.ProxySelector r0 = r0.proxySelector()
            okhttp3.Address r1 = r3.address
            okhttp3.HttpUrl r1 = r1.url()
            java.net.URI r1 = r1.uri()
            java.net.Proxy r2 = r4.proxy()
            java.net.SocketAddress r2 = r2.address()
            r0.connectFailed(r1, r2, r5)
        L34:
            okhttp3.internal.connection.RouteDatabase r5 = r3.routeDatabase
            r5.failed(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.connectFailed(okhttp3.Route, java.io.IOException):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resetNextProxy(okhttp3.HttpUrl r2, java.net.Proxy r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r3 == 0) goto Lf
            java.util.List r2 = java.util.Collections.singletonList(r3)
            r1.proxies = r2
            goto L37
        Lf:
            okhttp3.Address r3 = r1.address
            java.net.ProxySelector r3 = r3.proxySelector()
            java.net.URI r2 = r2.uri()
            java.util.List r2 = r3.select(r2)
            if (r2 == 0) goto L2a
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L2a
            java.util.List r2 = okhttp3.internal.Util.immutableList(r2)
            goto L35
        L2a:
            r2 = 1
            java.net.Proxy[] r2 = new java.net.Proxy[r2]
            java.net.Proxy r3 = java.net.Proxy.NO_PROXY
            r2[r0] = r3
            java.util.List r2 = okhttp3.internal.Util.immutableList(r2)
        L35:
            r1.proxies = r2
        L37:
            r1.nextProxyIndex = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.resetNextProxy(okhttp3.HttpUrl, java.net.Proxy):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean hasNextProxy() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.nextProxyIndex
            java.util.List<java.net.Proxy> r1 = r2.proxies
            int r1 = r1.size()
            if (r0 >= r1) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.hasNextProxy():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.net.Proxy nextProxy() throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.hasNextProxy()
            if (r0 == 0) goto L1d
            java.util.List<java.net.Proxy> r0 = r3.proxies
            int r1 = r3.nextProxyIndex
            int r2 = r1 + 1
            r3.nextProxyIndex = r2
            java.lang.Object r0 = r0.get(r1)
            java.net.Proxy r0 = (java.net.Proxy) r0
            r3.resetNextInetSocketAddress(r0)
            return r0
        L1d:
            java.net.SocketException r0 = new java.net.SocketException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No route to "
            r1.<init>(r2)
            okhttp3.Address r2 = r3.address
            okhttp3.HttpUrl r2 = r2.url()
            java.lang.String r2 = r2.host()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "; exhausted proxy configurations: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.List<java.net.Proxy> r2 = r3.proxies
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.nextProxy():java.net.Proxy");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resetNextInetSocketAddress(java.net.Proxy r8) throws java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.inetSocketAddresses = r0
            java.net.Proxy$Type r0 = r8.type()
            java.net.Proxy$Type r1 = java.net.Proxy.Type.DIRECT
            if (r0 == r1) goto L49
            java.net.Proxy$Type r0 = r8.type()
            java.net.Proxy$Type r1 = java.net.Proxy.Type.SOCKS
            if (r0 != r1) goto L1d
            goto L49
        L1d:
            java.net.SocketAddress r0 = r8.address()
            boolean r1 = r0 instanceof java.net.InetSocketAddress
            if (r1 == 0) goto L30
            java.net.InetSocketAddress r0 = (java.net.InetSocketAddress) r0
            java.lang.String r1 = getHostString(r0)
            int r0 = r0.getPort()
            goto L5d
        L30:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Proxy.address() is not an InetSocketAddress: "
            r1.<init>(r2)
            java.lang.Class r0 = r0.getClass()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L49:
            okhttp3.Address r0 = r7.address
            okhttp3.HttpUrl r0 = r0.url()
            java.lang.String r1 = r0.host()
            okhttp3.Address r0 = r7.address
            okhttp3.HttpUrl r0 = r0.url()
            int r0 = r0.port()
        L5d:
            r2 = 1
            if (r0 < r2) goto L9f
            r2 = 65535(0xffff, float:9.1834E-41)
            if (r0 > r2) goto L9f
            java.net.Proxy$Type r8 = r8.type()
            java.net.Proxy$Type r2 = java.net.Proxy.Type.SOCKS
            r3 = 0
            if (r8 != r2) goto L78
            java.util.List<java.net.InetSocketAddress> r8 = r7.inetSocketAddresses
            java.net.InetSocketAddress r0 = java.net.InetSocketAddress.createUnresolved(r1, r0)
            r8.add(r0)
            goto L9c
        L78:
            okhttp3.Address r8 = r7.address
            okhttp3.Dns r8 = r8.dns()
            java.util.List r8 = r8.lookup(r1)
            int r1 = r8.size()
            r2 = r3
        L87:
            if (r2 >= r1) goto L9c
            java.lang.Object r4 = r8.get(r2)
            java.net.InetAddress r4 = (java.net.InetAddress) r4
            java.util.List<java.net.InetSocketAddress> r5 = r7.inetSocketAddresses
            java.net.InetSocketAddress r6 = new java.net.InetSocketAddress
            r6.<init>(r4, r0)
            r5.add(r6)
            int r2 = r2 + 1
            goto L87
        L9c:
            r7.nextInetSocketAddressIndex = r3
            return
        L9f:
            java.net.SocketException r8 = new java.net.SocketException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "No route to "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ":"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "; port is out of range"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.resetNextInetSocketAddress(java.net.Proxy):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String getHostString(java.net.InetSocketAddress r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.net.InetAddress r0 = r1.getAddress()
            if (r0 != 0) goto L10
            java.lang.String r1 = r1.getHostName()
            return r1
        L10:
            java.lang.String r1 = r0.getHostAddress()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.getHostString(java.net.InetSocketAddress):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean hasNextInetSocketAddress() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.nextInetSocketAddressIndex
            java.util.List<java.net.InetSocketAddress> r1 = r2.inetSocketAddresses
            int r1 = r1.size()
            if (r0 >= r1) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.hasNextInetSocketAddress():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.net.InetSocketAddress nextInetSocketAddress() throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.hasNextInetSocketAddress()
            if (r0 == 0) goto L1a
            java.util.List<java.net.InetSocketAddress> r0 = r3.inetSocketAddresses
            int r1 = r3.nextInetSocketAddressIndex
            int r2 = r1 + 1
            r3.nextInetSocketAddressIndex = r2
            java.lang.Object r0 = r0.get(r1)
            java.net.InetSocketAddress r0 = (java.net.InetSocketAddress) r0
            return r0
        L1a:
            java.net.SocketException r0 = new java.net.SocketException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No route to "
            r1.<init>(r2)
            okhttp3.Address r2 = r3.address
            okhttp3.HttpUrl r2 = r2.url()
            java.lang.String r2 = r2.host()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "; exhausted inet socket addresses: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.List<java.net.InetSocketAddress> r2 = r3.inetSocketAddresses
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.nextInetSocketAddress():java.net.InetSocketAddress");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean hasNextPostponed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<okhttp3.Route> r0 = r1.postponedRoutes
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.hasNextPostponed():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okhttp3.Route nextPostponed() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<okhttp3.Route> r0 = r2.postponedRoutes
            r1 = 0
            java.lang.Object r0 = r0.remove(r1)
            okhttp3.Route r0 = (okhttp3.Route) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RouteSelector.nextPostponed():okhttp3.Route");
    }
}
