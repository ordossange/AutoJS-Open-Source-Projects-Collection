package com.google.firebase.analytics.connector;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorImpl implements AnalyticsConnector {
    private static volatile AnalyticsConnector zzc;
    final AppMeasurementSdk zza;
    final Map zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AnalyticsConnectorImpl(com.google.android.gms.measurement.api.AppMeasurementSdk r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            r1.zza = r2
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            r1.zzb = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.<init>(com.google.android.gms.measurement.api.AppMeasurementSdk):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.analytics.connector.AnalyticsConnector getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.FirebaseApp r0 = com.google.firebase.FirebaseApp.getInstance()
            com.google.firebase.analytics.connector.AnalyticsConnector r0 = getInstance(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.getInstance():com.google.firebase.analytics.connector.AnalyticsConnector");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void zza(com.google.firebase.events.Event r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r2 = r2.getPayload()
            com.google.firebase.DataCollectionDefaultChange r2 = (com.google.firebase.DataCollectionDefaultChange) r2
            boolean r2 = r2.enabled
            java.lang.Class<com.google.firebase.analytics.connector.AnalyticsConnectorImpl> r0 = com.google.firebase.analytics.connector.AnalyticsConnectorImpl.class
            monitor-enter(r0)
            com.google.firebase.analytics.connector.AnalyticsConnector r1 = com.google.firebase.analytics.connector.AnalyticsConnectorImpl.zzc     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L1f
            com.google.firebase.analytics.connector.AnalyticsConnectorImpl r1 = (com.google.firebase.analytics.connector.AnalyticsConnectorImpl) r1     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.measurement.api.AppMeasurementSdk r1 = r1.zza     // Catch: java.lang.Throwable -> L1f
            r1.zza(r2)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.zza(com.google.firebase.events.Event):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ boolean zzb(com.google.firebase.analytics.connector.AnalyticsConnectorImpl r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.zzc(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.zzb(com.google.firebase.analytics.connector.AnalyticsConnectorImpl, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final boolean zzc(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1d
            java.util.Map r0 = r1.zzb
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L1d
            java.util.Map r0 = r1.zzb
            java.lang.Object r2 = r0.get(r2)
            if (r2 == 0) goto L1d
            r2 = 1
            return r2
        L1d:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.zzc(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void clearConditionalUserProperty(java.lang.String r2, java.lang.String r3, android.os.Bundle r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto Le
            boolean r0 = com.google.firebase.analytics.connector.internal.zzc.zzj(r3, r4)
            if (r0 != 0) goto Le
            return
        Le:
            com.google.android.gms.measurement.api.AppMeasurementSdk r0 = r1.zza
            r0.clearConditionalUserProperty(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.clearConditionalUserProperty(java.lang.String, java.lang.String, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public java.util.List<com.google.firebase.analytics.connector.AnalyticsConnector.ConditionalUserProperty> getConditionalUserProperties(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.gms.measurement.api.AppMeasurementSdk r1 = r2.zza
            java.util.List r3 = r1.getConditionalUserProperties(r3, r4)
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L28
            java.lang.Object r4 = r3.next()
            android.os.Bundle r4 = (android.os.Bundle) r4
            com.google.firebase.analytics.connector.AnalyticsConnector$ConditionalUserProperty r4 = com.google.firebase.analytics.connector.internal.zzc.zzb(r4)
            r0.add(r4)
            goto L14
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.getConditionalUserProperties(java.lang.String, java.lang.String):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public int getMaxUserProperties(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.api.AppMeasurementSdk r0 = r1.zza
            int r2 = r0.getMaxUserProperties(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.getMaxUserProperties(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public java.util.Map<java.lang.String, java.lang.Object> getUserProperties(boolean r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.api.AppMeasurementSdk r0 = r2.zza
            r1 = 0
            java.util.Map r3 = r0.getUserProperties(r1, r1, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.getUserProperties(boolean):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void logEvent(java.lang.String r2, java.lang.String r3, android.os.Bundle r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto Lc
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
        Lc:
            boolean r0 = com.google.firebase.analytics.connector.internal.zzc.zzl(r2)
            if (r0 != 0) goto L13
            return
        L13:
            boolean r0 = com.google.firebase.analytics.connector.internal.zzc.zzj(r3, r4)
            if (r0 != 0) goto L1a
            return
        L1a:
            boolean r0 = com.google.firebase.analytics.connector.internal.zzc.zzh(r2, r3, r4)
            if (r0 != 0) goto L21
            return
        L21:
            com.google.firebase.analytics.connector.internal.zzc.zze(r2, r3, r4)
            com.google.android.gms.measurement.api.AppMeasurementSdk r0 = r1.zza
            r0.logEvent(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.logEvent(java.lang.String, java.lang.String, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorHandle registerAnalyticsConnectorListener(java.lang.String r4, com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorListener r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            boolean r0 = com.google.firebase.analytics.connector.internal.zzc.zzl(r4)
            r1 = 0
            if (r0 != 0) goto L10
            return r1
        L10:
            boolean r0 = r3.zzc(r4)
            if (r0 == 0) goto L17
            return r1
        L17:
            com.google.android.gms.measurement.api.AppMeasurementSdk r0 = r3.zza
            java.lang.String r2 = "fiam"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L27
            com.google.firebase.analytics.connector.internal.zze r2 = new com.google.firebase.analytics.connector.internal.zze
            r2.<init>(r0, r5)
            goto L3f
        L27:
            java.lang.String r2 = "crash"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L3a
            java.lang.String r2 = "clx"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L38
            goto L3a
        L38:
            r2 = r1
            goto L3f
        L3a:
            com.google.firebase.analytics.connector.internal.zzg r2 = new com.google.firebase.analytics.connector.internal.zzg
            r2.<init>(r0, r5)
        L3f:
            if (r2 == 0) goto L4c
            java.util.Map r5 = r3.zzb
            r5.put(r4, r2)
            com.google.firebase.analytics.connector.AnalyticsConnectorImpl$1 r5 = new com.google.firebase.analytics.connector.AnalyticsConnectorImpl$1
            r5.<init>(r3, r4)
            return r5
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.registerAnalyticsConnectorListener(java.lang.String, com.google.firebase.analytics.connector.AnalyticsConnector$AnalyticsConnectorListener):com.google.firebase.analytics.connector.AnalyticsConnector$AnalyticsConnectorHandle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void setConditionalUserProperty(com.google.firebase.analytics.connector.AnalyticsConnector.ConditionalUserProperty r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.google.firebase.analytics.connector.internal.zzc.zzi(r2)
            if (r0 != 0) goto Lc
            return
        Lc:
            com.google.android.gms.measurement.api.AppMeasurementSdk r0 = r1.zza
            android.os.Bundle r2 = com.google.firebase.analytics.connector.internal.zzc.zza(r2)
            r0.setConditionalUserProperty(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.setConditionalUserProperty(com.google.firebase.analytics.connector.AnalyticsConnector$ConditionalUserProperty):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void setUserProperty(java.lang.String r2, java.lang.String r3, java.lang.Object r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.google.firebase.analytics.connector.internal.zzc.zzl(r2)
            if (r0 != 0) goto Lc
            return
        Lc:
            boolean r0 = com.google.firebase.analytics.connector.internal.zzc.zzm(r2, r3)
            if (r0 != 0) goto L13
            return
        L13:
            com.google.android.gms.measurement.api.AppMeasurementSdk r0 = r1.zza
            r0.setUserProperty(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.setUserProperty(java.lang.String, java.lang.String, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.analytics.connector.AnalyticsConnector getInstance(com.google.firebase.FirebaseApp r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.firebase.analytics.connector.AnalyticsConnector> r0 = com.google.firebase.analytics.connector.AnalyticsConnector.class
            java.lang.Object r1 = r1.get(r0)
            com.google.firebase.analytics.connector.AnalyticsConnector r1 = (com.google.firebase.analytics.connector.AnalyticsConnector) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.getInstance(com.google.firebase.FirebaseApp):com.google.firebase.analytics.connector.AnalyticsConnector");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.analytics.connector.AnalyticsConnector getInstance(com.google.firebase.FirebaseApp r5, android.content.Context r6, com.google.firebase.events.Subscriber r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r6)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7)
            android.content.Context r0 = r6.getApplicationContext()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            com.google.firebase.analytics.connector.AnalyticsConnector r0 = com.google.firebase.analytics.connector.AnalyticsConnectorImpl.zzc
            if (r0 != 0) goto L53
            java.lang.Class<com.google.firebase.analytics.connector.AnalyticsConnectorImpl> r0 = com.google.firebase.analytics.connector.AnalyticsConnectorImpl.class
            monitor-enter(r0)
            com.google.firebase.analytics.connector.AnalyticsConnector r1 = com.google.firebase.analytics.connector.AnalyticsConnectorImpl.zzc     // Catch: java.lang.Throwable -> L50
            if (r1 != 0) goto L4e
            android.os.Bundle r1 = new android.os.Bundle     // Catch: java.lang.Throwable -> L50
            r2 = 1
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L50
            boolean r2 = r5.isDefaultApp()     // Catch: java.lang.Throwable -> L50
            if (r2 == 0) goto L3e
            java.lang.Class<com.google.firebase.DataCollectionDefaultChange> r2 = com.google.firebase.DataCollectionDefaultChange.class
            com.google.firebase.analytics.connector.zza r3 = com.google.firebase.analytics.connector.zza.zza     // Catch: java.lang.Throwable -> L50
            com.google.firebase.analytics.connector.zzb r4 = com.google.firebase.analytics.connector.zzb.zza     // Catch: java.lang.Throwable -> L50
            r7.subscribe(r2, r3, r4)     // Catch: java.lang.Throwable -> L50
            java.lang.String r7 = "dataCollectionDefaultEnabled"
            boolean r5 = r5.isDataCollectionDefaultEnabled()     // Catch: java.lang.Throwable -> L50
            r1.putBoolean(r7, r5)     // Catch: java.lang.Throwable -> L50
        L3e:
            com.google.firebase.analytics.connector.AnalyticsConnectorImpl r5 = new com.google.firebase.analytics.connector.AnalyticsConnectorImpl     // Catch: java.lang.Throwable -> L50
            r7 = 0
            com.google.android.gms.internal.measurement.zzee r6 = com.google.android.gms.internal.measurement.zzee.zzg(r6, r7, r7, r7, r1)     // Catch: java.lang.Throwable -> L50
            com.google.android.gms.measurement.api.AppMeasurementSdk r6 = r6.zzd()     // Catch: java.lang.Throwable -> L50
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L50
            com.google.firebase.analytics.connector.AnalyticsConnectorImpl.zzc = r5     // Catch: java.lang.Throwable -> L50
        L4e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L50
            goto L53
        L50:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L50
            throw r5
        L53:
            com.google.firebase.analytics.connector.AnalyticsConnector r5 = com.google.firebase.analytics.connector.AnalyticsConnectorImpl.zzc
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.getInstance(com.google.firebase.FirebaseApp, android.content.Context, com.google.firebase.events.Subscriber):com.google.firebase.analytics.connector.AnalyticsConnector");
    }
}
