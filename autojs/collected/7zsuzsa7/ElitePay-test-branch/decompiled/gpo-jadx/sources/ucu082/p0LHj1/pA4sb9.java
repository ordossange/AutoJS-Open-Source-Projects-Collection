package ucu082.p0LHj1;

/* JADX INFO: loaded from: classes3.dex */
public class pA4sb9 {
    static final int IPv4_LOCATION = 0;
    static final int IPv6_LOCATION = 1;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public pA4sb9() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.p0LHj1.pA4sb9.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean[] t0pIW7() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            boolean[] r0 = new boolean[r0]
            r1 = 1
            r2 = 0
            java.util.Enumeration r3 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: java.net.SocketException -> L7a
            if (r3 != 0) goto L12
            return r0
        L12:
            r4 = r2
        L13:
            boolean r5 = r3.hasMoreElements()     // Catch: java.net.SocketException -> L78
            if (r5 == 0) goto L77
            java.lang.Object r5 = r3.nextElement()     // Catch: java.net.SocketException -> L78
            java.net.NetworkInterface r5 = (java.net.NetworkInterface) r5     // Catch: java.net.SocketException -> L78
            java.util.List r6 = r5.getInterfaceAddresses()     // Catch: java.net.SocketException -> L78
            java.util.Iterator r6 = r6.iterator()     // Catch: java.net.SocketException -> L78
        L27:
            boolean r7 = r6.hasNext()     // Catch: java.net.SocketException -> L78
            if (r7 == 0) goto L76
            java.lang.Object r7 = r6.next()     // Catch: java.net.SocketException -> L78
            java.net.InterfaceAddress r7 = (java.net.InterfaceAddress) r7     // Catch: java.net.SocketException -> L78
            java.net.InetAddress r8 = r7.getAddress()     // Catch: java.net.SocketException -> L78
            java.net.InetAddress r9 = r7.getAddress()     // Catch: java.net.SocketException -> L78
            boolean r9 = r9 instanceof java.net.Inet4Address     // Catch: java.net.SocketException -> L78
            java.lang.String r10 = "Dn1n"
            java.lang.String r10 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r10)
            if (r9 == 0) goto L58
            boolean r9 = r8.isLoopbackAddress()     // Catch: java.net.SocketException -> L78
            if (r9 != 0) goto L27
            java.lang.String r9 = r5.getName()     // Catch: java.net.SocketException -> L78
            boolean r9 = r9.startsWith(r10)     // Catch: java.net.SocketException -> L78
            if (r9 == 0) goto L56
            goto L27
        L56:
            r0[r2] = r1     // Catch: java.net.SocketException -> L78
        L58:
            java.net.InetAddress r7 = r7.getAddress()     // Catch: java.net.SocketException -> L78
            boolean r7 = r7 instanceof java.net.Inet6Address     // Catch: java.net.SocketException -> L78
            if (r7 == 0) goto L75
            boolean r7 = r8.isLoopbackAddress()     // Catch: java.net.SocketException -> L78
            if (r7 != 0) goto L74
            java.lang.String r7 = r5.getName()     // Catch: java.net.SocketException -> L78
            boolean r7 = r7.startsWith(r10)     // Catch: java.net.SocketException -> L78
            if (r7 == 0) goto L71
            goto L74
        L71:
            r0[r1] = r1     // Catch: java.net.SocketException -> L78
            goto L75
        L74:
            r4 = r1
        L75:
            goto L27
        L76:
            goto L13
        L77:
            goto L7c
        L78:
            r3 = move-exception
            goto L7c
        L7a:
            r3 = move-exception
            r4 = r2
        L7c:
            if (r4 == 0) goto L84
            boolean r2 = r0[r2]
            if (r2 == 0) goto L84
            r0[r1] = r1
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.p0LHj1.pA4sb9.t0pIW7():boolean[]");
    }
}
