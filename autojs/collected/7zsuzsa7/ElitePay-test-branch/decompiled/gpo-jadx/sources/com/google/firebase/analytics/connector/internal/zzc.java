package com.google.firebase.analytics.connector.internal;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzc {
    private static final Set zza;
    private static final List zzb;
    private static final List zzc;
    private static final List zzd;
    private static final List zze;
    private static final List zzf;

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
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.os.Bundle zza(com.google.firebase.analytics.connector.AnalyticsConnector.ConditionalUserProperty r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r4.origin
            if (r1 == 0) goto L15
            java.lang.String r1 = "origin"
            java.lang.String r2 = r4.origin
            r0.putString(r1, r2)
        L15:
            java.lang.String r1 = r4.name
            if (r1 == 0) goto L20
            java.lang.String r1 = "name"
            java.lang.String r2 = r4.name
            r0.putString(r1, r2)
        L20:
            java.lang.Object r1 = r4.value
            if (r1 == 0) goto L29
            java.lang.Object r1 = r4.value
            com.google.android.gms.measurement.internal.zzhg.zzb(r0, r1)
        L29:
            java.lang.String r1 = r4.triggerEventName
            if (r1 == 0) goto L34
            java.lang.String r1 = "trigger_event_name"
            java.lang.String r2 = r4.triggerEventName
            r0.putString(r1, r2)
        L34:
            java.lang.String r1 = "trigger_timeout"
            long r2 = r4.triggerTimeout
            r0.putLong(r1, r2)
            java.lang.String r1 = r4.timedOutEventName
            if (r1 == 0) goto L46
            java.lang.String r1 = "timed_out_event_name"
            java.lang.String r2 = r4.timedOutEventName
            r0.putString(r1, r2)
        L46:
            android.os.Bundle r1 = r4.timedOutEventParams
            if (r1 == 0) goto L51
            java.lang.String r1 = "timed_out_event_params"
            android.os.Bundle r2 = r4.timedOutEventParams
            r0.putBundle(r1, r2)
        L51:
            java.lang.String r1 = r4.triggeredEventName
            if (r1 == 0) goto L5c
            java.lang.String r1 = "triggered_event_name"
            java.lang.String r2 = r4.triggeredEventName
            r0.putString(r1, r2)
        L5c:
            android.os.Bundle r1 = r4.triggeredEventParams
            if (r1 == 0) goto L67
            java.lang.String r1 = "triggered_event_params"
            android.os.Bundle r2 = r4.triggeredEventParams
            r0.putBundle(r1, r2)
        L67:
            java.lang.String r1 = "time_to_live"
            long r2 = r4.timeToLive
            r0.putLong(r1, r2)
            java.lang.String r1 = r4.expiredEventName
            if (r1 == 0) goto L79
            java.lang.String r1 = "expired_event_name"
            java.lang.String r2 = r4.expiredEventName
            r0.putString(r1, r2)
        L79:
            android.os.Bundle r1 = r4.expiredEventParams
            if (r1 == 0) goto L84
            java.lang.String r1 = "expired_event_params"
            android.os.Bundle r2 = r4.expiredEventParams
            r0.putBundle(r1, r2)
        L84:
            java.lang.String r1 = "creation_timestamp"
            long r2 = r4.creationTimestamp
            r0.putLong(r1, r2)
            java.lang.String r1 = "active"
            boolean r2 = r4.active
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "triggered_timestamp"
            long r2 = r4.triggeredTimestamp
            r0.putLong(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zza(com.google.firebase.analytics.connector.AnalyticsConnector$ConditionalUserProperty):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.analytics.connector.AnalyticsConnector.ConditionalUserProperty zzb(android.os.Bundle r6) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzb(android.os.Bundle):com.google.firebase.analytics.connector.AnalyticsConnector$ConditionalUserProperty");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zzc(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = com.google.android.gms.measurement.internal.zzhh.zza(r1)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzc(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zzd(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = com.google.android.gms.measurement.internal.zzhh.zzb(r1)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzd(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void zze(java.lang.String r2, java.lang.String r3, android.os.Bundle r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "clx"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L1c
            java.lang.String r2 = "_ae"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1c
            java.lang.String r2 = "_r"
            r0 = 1
            r4.putLong(r2, r0)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zze(java.lang.String, java.lang.String, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzf(java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto L9
            return r0
        L9:
            int r1 = r6.length()
            if (r1 != 0) goto L10
            return r0
        L10:
            int r1 = r6.codePointAt(r0)
            boolean r2 = java.lang.Character.isLetter(r1)
            r3 = 95
            if (r2 != 0) goto L20
            if (r1 != r3) goto L1f
            goto L20
        L1f:
            return r0
        L20:
            int r2 = r6.length()
            int r1 = java.lang.Character.charCount(r1)
        L28:
            if (r1 >= r2) goto L3e
            int r4 = r6.codePointAt(r1)
            if (r4 == r3) goto L38
            boolean r5 = java.lang.Character.isLetterOrDigit(r4)
            if (r5 == 0) goto L37
            goto L38
        L37:
            return r0
        L38:
            int r4 = java.lang.Character.charCount(r4)
            int r1 = r1 + r4
            goto L28
        L3e:
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzf(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzg(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 != 0) goto L9
            return r0
        L9:
            int r1 = r5.length()
            if (r1 != 0) goto L10
            return r0
        L10:
            int r1 = r5.codePointAt(r0)
            boolean r2 = java.lang.Character.isLetter(r1)
            if (r2 != 0) goto L1b
            return r0
        L1b:
            int r2 = r5.length()
            int r1 = java.lang.Character.charCount(r1)
        L23:
            if (r1 >= r2) goto L3b
            int r3 = r5.codePointAt(r1)
            r4 = 95
            if (r3 == r4) goto L35
            boolean r4 = java.lang.Character.isLetterOrDigit(r3)
            if (r4 == 0) goto L34
            goto L35
        L34:
            return r0
        L35:
            int r3 = java.lang.Character.charCount(r3)
            int r1 = r1 + r3
            goto L23
        L3b:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzg(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzh(java.lang.String r4, java.lang.String r5, android.os.Bundle r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_cmp"
            boolean r5 = r0.equals(r5)
            r0 = 1
            if (r5 != 0) goto Lf
            return r0
        Lf:
            boolean r5 = zzl(r4)
            r1 = 0
            if (r5 != 0) goto L17
            return r1
        L17:
            if (r6 != 0) goto L1a
            return r1
        L1a:
            java.util.List r5 = com.google.firebase.analytics.connector.internal.zzc.zzd
            java.util.Iterator r5 = r5.iterator()
        L20:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r6.containsKey(r2)
            if (r2 == 0) goto L20
            return r1
        L33:
            int r5 = r4.hashCode()
            r2 = 101200(0x18b50, float:1.41811E-40)
            r3 = 2
            if (r5 == r2) goto L5c
            r2 = 101230(0x18b6e, float:1.41853E-40)
            if (r5 == r2) goto L52
            r2 = 3142703(0x2ff42f, float:4.403865E-39)
            if (r5 == r2) goto L48
            goto L66
        L48:
            java.lang.String r5 = "fiam"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L66
            r4 = r3
            goto L67
        L52:
            java.lang.String r5 = "fdl"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L66
            r4 = r0
            goto L67
        L5c:
            java.lang.String r5 = "fcm"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L66
            r4 = r1
            goto L67
        L66:
            r4 = -1
        L67:
            java.lang.String r5 = "_cis"
            if (r4 == 0) goto L7c
            if (r4 == r0) goto L76
            if (r4 == r3) goto L70
            return r1
        L70:
            java.lang.String r4 = "fiam_integration"
            r6.putString(r5, r4)
            return r0
        L76:
            java.lang.String r4 = "fdl_integration"
            r6.putString(r5, r4)
            return r0
        L7c:
            java.lang.String r4 = "fcm_integration"
            r6.putString(r5, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzh(java.lang.String, java.lang.String, android.os.Bundle):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzi(com.google.firebase.analytics.connector.AnalyticsConnector.ConditionalUserProperty r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 != 0) goto L9
            return r0
        L9:
            java.lang.String r1 = r4.origin
            if (r1 == 0) goto L85
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L15
            goto L85
        L15:
            java.lang.Object r2 = r4.value
            if (r2 == 0) goto L23
            java.lang.Object r2 = r4.value
            java.lang.Object r2 = com.google.android.gms.measurement.internal.zziv.zza(r2)
            if (r2 == 0) goto L22
            goto L23
        L22:
            return r0
        L23:
            boolean r2 = zzl(r1)
            if (r2 != 0) goto L2a
            return r0
        L2a:
            java.lang.String r2 = r4.name
            boolean r2 = zzm(r1, r2)
            if (r2 != 0) goto L33
            return r0
        L33:
            java.lang.String r2 = r4.expiredEventName
            if (r2 == 0) goto L4e
            java.lang.String r2 = r4.expiredEventName
            android.os.Bundle r3 = r4.expiredEventParams
            boolean r2 = zzj(r2, r3)
            if (r2 != 0) goto L42
            return r0
        L42:
            java.lang.String r2 = r4.expiredEventName
            android.os.Bundle r3 = r4.expiredEventParams
            boolean r2 = zzh(r1, r2, r3)
            if (r2 == 0) goto L4d
            goto L4e
        L4d:
            return r0
        L4e:
            java.lang.String r2 = r4.triggeredEventName
            if (r2 == 0) goto L69
            java.lang.String r2 = r4.triggeredEventName
            android.os.Bundle r3 = r4.triggeredEventParams
            boolean r2 = zzj(r2, r3)
            if (r2 != 0) goto L5d
            return r0
        L5d:
            java.lang.String r2 = r4.triggeredEventName
            android.os.Bundle r3 = r4.triggeredEventParams
            boolean r2 = zzh(r1, r2, r3)
            if (r2 == 0) goto L68
            goto L69
        L68:
            return r0
        L69:
            java.lang.String r2 = r4.timedOutEventName
            if (r2 == 0) goto L83
            java.lang.String r2 = r4.timedOutEventName
            android.os.Bundle r3 = r4.timedOutEventParams
            boolean r2 = zzj(r2, r3)
            if (r2 != 0) goto L78
            return r0
        L78:
            java.lang.String r2 = r4.timedOutEventName
            android.os.Bundle r4 = r4.timedOutEventParams
            boolean r4 = zzh(r1, r2, r4)
            if (r4 != 0) goto L83
            return r0
        L83:
            r4 = 1
            return r4
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzi(com.google.firebase.analytics.connector.AnalyticsConnector$ConditionalUserProperty):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzj(java.lang.String r2, android.os.Bundle r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = com.google.firebase.analytics.connector.internal.zzc.zzb
            boolean r2 = r0.contains(r2)
            r0 = 0
            if (r2 == 0) goto Lf
            return r0
        Lf:
            if (r3 == 0) goto L2a
            java.util.List r2 = com.google.firebase.analytics.connector.internal.zzc.zzd
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r3.containsKey(r1)
            if (r1 == 0) goto L17
            return r0
        L2a:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzj(java.lang.String, android.os.Bundle):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzk(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = com.google.firebase.analytics.connector.internal.zzc.zza
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzk(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzl(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = com.google.firebase.analytics.connector.internal.zzc.zzc
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzl(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzm(java.lang.String r4, java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_ce1"
            boolean r0 = r0.equals(r5)
            java.lang.String r1 = "fcm"
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L56
            java.lang.String r0 = "_ce2"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L1a
            goto L56
        L1a:
            java.lang.String r0 = "_ln"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L33
            boolean r5 = r4.equals(r1)
            if (r5 != 0) goto L32
            java.lang.String r5 = "fiam"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L31
            goto L32
        L31:
            return r3
        L32:
            return r2
        L33:
            java.util.List r4 = com.google.firebase.analytics.connector.internal.zzc.zze
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L3c
            return r3
        L3c:
            java.util.List r4 = com.google.firebase.analytics.connector.internal.zzc.zzf
            java.util.Iterator r4 = r4.iterator()
        L42:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r5.matches(r0)
            if (r0 == 0) goto L42
            return r3
        L55:
            return r2
        L56:
            boolean r5 = r4.equals(r1)
            if (r5 != 0) goto L66
            java.lang.String r5 = "frc"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L65
            goto L66
        L65:
            return r3
        L66:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.zzc.zzm(java.lang.String, java.lang.String):boolean");
    }
}
