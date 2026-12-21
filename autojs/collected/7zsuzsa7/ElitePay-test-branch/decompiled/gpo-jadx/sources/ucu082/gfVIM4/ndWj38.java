package ucu082.gfVIM4;

import android.app.Service;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* JADX INFO: loaded from: classes3.dex */
public class ndWj38 extends Service implements LocationListener {
    private static final long MIN_DISTANCE_CHANGE_FOR_UPDATES = 10;
    private static final long MIN_TIME_BW_UPDATES = 60000;
    private static ndWj38 instance;
    private Location location;
    protected LocationManager locationManager;
    private String locationState;
    private String wifiSSIDStatus;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$pKZlq5, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m1723$$iiRPU3$pKZlq5(ucu082.gfVIM4.ndWj38 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zXiKl2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.m1723$$iiRPU3$pKZlq5(ucu082.gfVIM4.ndWj38):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ndWj38() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.String r0 = "Dnrn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.locationState = r0
            java.lang.String r0 = "DnrD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.wifiSSIDStatus = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static ucu082.gfVIM4.ndWj38 getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ndWj38 r0 = ucu082.gfVIM4.ndWj38.instance
            if (r0 != 0) goto L10
            ucu082.gfVIM4.ndWj38 r0 = new ucu082.gfVIM4.ndWj38
            r0.<init>()
            ucu082.gfVIM4.ndWj38.instance = r0
        L10:
            ucu082.gfVIM4.ndWj38 r0 = ucu082.gfVIM4.ndWj38.instance
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.getInstance():ucu082.gfVIM4.ndWj38");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static double getLatitude() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ndWj38 r0 = getInstance()
            double r0 = r0._getLatitude()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.getLatitude():double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static double getLongitude() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ndWj38 r0 = getInstance()
            double r0 = r0._getLongitude()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.getLongitude():double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getState() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ndWj38 r0 = getInstance()
            java.lang.String r0 = r0.locationState
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.getState():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String ohRhb1() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ndWj38 r0 = getInstance()
            java.lang.String r0 = r0.wifiSSIDStatus
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.ohRhb1():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void requestLocationUpdates(java.lang.String r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L35
            android.location.LocationManager r0 = r7.locationManager
            if (r0 == 0) goto L35
            android.location.LocationManager r1 = r7.locationManager
            r3 = 60000(0xea60, double:2.9644E-319)
            r5 = 1092616192(0x41200000, float:10.0)
            r6 = r7
            r2 = r8
            r1.requestLocationUpdates(r2, r3, r5, r6)
            java.lang.String r8 = "DnrL"
            java.lang.String r8 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r8)
            r7.locationState = r8
            java.lang.String r8 = "Dnrt"
            java.lang.String r8 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r8)
            r7.wifiSSIDStatus = r8
            android.location.LocationManager r8 = r7.locationManager
            android.location.Location r8 = r8.getLastKnownLocation(r2)
            if (r8 == 0) goto L35
            r7.location = r8
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.requestLocationUpdates(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String tztj55() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ndWj38 r0 = getInstance()
            java.lang.String r0 = r0.getSsid()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.tztj55():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void zXiKl2() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Dnr7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "Dnr8"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.content.Context r2 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()     // Catch: java.lang.Exception -> L61
            java.lang.String r3 = "location"
            java.lang.Object r2 = r2.getSystemService(r3)     // Catch: java.lang.Exception -> L61
            android.location.LocationManager r2 = (android.location.LocationManager) r2     // Catch: java.lang.Exception -> L61
            r5.locationManager = r2     // Catch: java.lang.Exception -> L61
            android.location.LocationManager r2 = r5.locationManager     // Catch: java.lang.Exception -> L61
            java.lang.String r3 = "Dnre"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.String r4 = "Dnrm"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            if (r2 != 0) goto L34
            r5.locationState = r4     // Catch: java.lang.Exception -> L61
            r5.wifiSSIDStatus = r3     // Catch: java.lang.Exception -> L61
            return
        L34:
            android.location.LocationManager r2 = r5.locationManager     // Catch: java.lang.Exception -> L61
            boolean r2 = r2.isProviderEnabled(r1)     // Catch: java.lang.Exception -> L61
            if (r2 == 0) goto L3f
            r5.requestLocationUpdates(r1)     // Catch: java.lang.Exception -> L61
        L3f:
            android.location.LocationManager r2 = r5.locationManager     // Catch: java.lang.Exception -> L61
            boolean r2 = r2.isProviderEnabled(r0)     // Catch: java.lang.Exception -> L61
            if (r2 == 0) goto L4a
            r5.requestLocationUpdates(r0)     // Catch: java.lang.Exception -> L61
        L4a:
            android.location.LocationManager r2 = r5.locationManager     // Catch: java.lang.Exception -> L61
            boolean r0 = r2.isProviderEnabled(r0)     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L5c
            android.location.LocationManager r0 = r5.locationManager     // Catch: java.lang.Exception -> L61
            boolean r0 = r0.isProviderEnabled(r1)     // Catch: java.lang.Exception -> L61
            if (r0 != 0) goto L5b
            goto L5c
        L5b:
            goto L72
        L5c:
            r5.locationState = r4     // Catch: java.lang.Exception -> L61
            r5.wifiSSIDStatus = r3     // Catch: java.lang.Exception -> L61
            return
        L61:
            r0 = move-exception
            java.lang.String r0 = "DnrI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r5.locationState = r0
            java.lang.String r0 = "Dnr0"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r5.wifiSSIDStatus = r0
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.zXiKl2():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public double _getLatitude() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.location.Location r0 = r2.location
            if (r0 != 0) goto Lc
            r2.getLocation()
        Lc:
            android.location.Location r0 = r2.location
            if (r0 == 0) goto L17
            android.location.Location r0 = r2.location
            double r0 = r0.getLatitude()
            return r0
        L17:
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            java.lang.String r1 = "Dnrx"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            int r0 = r0.checkCallingOrSelfPermission(r1)
            if (r0 != 0) goto L2f
            java.lang.String r0 = "Dnr2"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.locationState = r0
        L2f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38._getLatitude():double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public double _getLongitude() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.location.Location r0 = r2.location
            if (r0 != 0) goto Lc
            r2.getLocation()
        Lc:
            android.location.Location r0 = r2.location
            if (r0 == 0) goto L17
            android.location.Location r0 = r2.location
            double r0 = r0.getLongitude()
            return r0
        L17:
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            java.lang.String r1 = "DnrT"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            int r0 = r0.checkCallingOrSelfPermission(r1)
            if (r0 != 0) goto L2f
            java.lang.String r0 = "DnrY"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.locationState = r0
        L2f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38._getLongitude():double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getLocation() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            java.lang.String r1 = "DnrE"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            int r0 = r0.checkCallingOrSelfPermission(r1)
            r1 = -1
            if (r0 != r1) goto L37
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            java.lang.String r2 = "DnrA"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            int r0 = r0.checkCallingOrSelfPermission(r2)
            if (r0 != r1) goto L37
            java.lang.String r0 = "Dnr6"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.locationState = r0
            java.lang.String r0 = "Dnr5"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.wifiSSIDStatus = r0
            return
        L37:
            java.lang.String r0 = "Dnr9"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.locationState = r0
            java.lang.String r0 = "Dnrr"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.wifiSSIDStatus = r0
            android.os.Handler r0 = new android.os.Handler
            android.content.Context r1 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            android.os.Looper r1 = r1.getMainLooper()
            r0.<init>(r1)
            ucu082.gfVIM4.ndWj38$1 r1 = new ucu082.gfVIM4.ndWj38$1
            r1.<init>(r3)
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.getLocation():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getSsid() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnrX"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            android.content.Context r1 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()     // Catch: java.lang.Exception -> L68
            java.lang.String r2 = "wifi"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch: java.lang.Exception -> L68
            android.net.wifi.WifiManager r1 = (android.net.wifi.WifiManager) r1     // Catch: java.lang.Exception -> L68
            android.net.wifi.WifiInfo r1 = r1.getConnectionInfo()     // Catch: java.lang.Exception -> L68
            int r2 = r1.getNetworkId()     // Catch: java.lang.Exception -> L68
            r3 = -1
            if (r2 != r3) goto L55
            java.lang.String r2 = "Location services enabled no wifi connection"
            r5.wifiSSIDStatus = r2     // Catch: java.lang.Exception -> L68
            android.content.Context r2 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()     // Catch: java.lang.Exception -> L68
            java.lang.String r4 = "android.permission.ACCESS_FINE_LOCATION"
            int r2 = r2.checkCallingOrSelfPermission(r4)     // Catch: java.lang.Exception -> L68
            if (r2 != r3) goto L43
            android.content.Context r2 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()     // Catch: java.lang.Exception -> L68
            java.lang.String r4 = "android.permission.ACCESS_COARSE_LOCATION"
            int r2 = r2.checkCallingOrSelfPermission(r4)     // Catch: java.lang.Exception -> L68
            if (r2 != r3) goto L43
            java.lang.String r2 = "This application is not authorized to use location services cant get WifiSsid"
            r5.wifiSSIDStatus = r2     // Catch: java.lang.Exception -> L68
            goto L55
        L43:
            android.location.LocationManager r2 = r5.locationManager     // Catch: java.lang.Exception -> L68
            if (r2 == 0) goto L55
            android.location.LocationManager r2 = r5.locationManager     // Catch: java.lang.Exception -> L68
            java.lang.String r3 = "gps"
            boolean r2 = r2.isProviderEnabled(r3)     // Catch: java.lang.Exception -> L68
            if (r2 != 0) goto L55
            java.lang.String r2 = "Location Services is disable cant get WifiSsid"
            r5.wifiSSIDStatus = r2     // Catch: java.lang.Exception -> L68
        L55:
            java.lang.String r2 = r1.getSSID()     // Catch: java.lang.Exception -> L68
            java.lang.String r1 = r1.getSSID()     // Catch: java.lang.Exception -> L68
            java.lang.String r3 = "<unknown ssid>"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Exception -> L68
            if (r1 == 0) goto L66
            goto L67
        L66:
            r0 = r2
        L67:
            return r0
        L68:
            r1 = move-exception
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.getSsid():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.onBind(android.content.Intent):android.os.IBinder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.location.LocationListener
    public void onLocationChanged(android.location.Location r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.location = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.onLocationChanged(android.location.Location):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.location.LocationListener
    public void onProviderDisabled(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.getLocation()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.onProviderDisabled(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.location.LocationListener
    public void onProviderEnabled(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.getLocation()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.onProviderEnabled(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.location.LocationListener
    public void onStatusChanged(java.lang.String r2, int r3, android.os.Bundle r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.getLocation()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ndWj38.onStatusChanged(java.lang.String, int, android.os.Bundle):void");
    }
}
