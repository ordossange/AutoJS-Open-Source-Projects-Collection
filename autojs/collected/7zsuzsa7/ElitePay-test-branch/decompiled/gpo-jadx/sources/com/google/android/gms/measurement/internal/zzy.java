package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzy {
    final String zzb;
    final int zzc;
    Boolean zzd;
    Boolean zze;
    Long zzf;
    Long zzg;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzy(java.lang.String r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.zzb = r2
            r1.zzc = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Boolean zzd(java.lang.String r2, int r3, boolean r4, java.lang.String r5, java.util.List r6, java.lang.String r7, com.google.android.gms.measurement.internal.zzfa r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 7
            r1 = 0
            if (r3 != r0) goto L13
            if (r6 == 0) goto L12
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L12
            goto L16
        L12:
            return r1
        L13:
            if (r5 != 0) goto L16
            return r1
        L16:
            if (r4 != 0) goto L21
            r0 = 2
            if (r3 == r0) goto L21
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r2 = r2.toUpperCase(r0)
        L21:
            int r3 = r3 + (-1)
            switch(r3) {
                case 1: goto L57;
                case 2: goto L4e;
                case 3: goto L45;
                case 4: goto L3c;
                case 5: goto L33;
                case 6: goto L27;
                default: goto L26;
            }
        L26:
            return r1
        L27:
            if (r6 != 0) goto L2a
            return r1
        L2a:
            boolean r2 = r6.contains(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L33:
            boolean r2 = r2.equals(r5)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L3c:
            boolean r2 = r2.contains(r5)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L45:
            boolean r2 = r2.endsWith(r5)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L4e:
            boolean r2 = r2.startsWith(r5)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L57:
            if (r7 != 0) goto L5a
            return r1
        L5a:
            r3 = 1
            if (r3 == r4) goto L60
            r3 = 66
            goto L61
        L60:
            r3 = 0
        L61:
            java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r7, r3)     // Catch: java.util.regex.PatternSyntaxException -> L72
            java.util.regex.Matcher r2 = r3.matcher(r2)     // Catch: java.util.regex.PatternSyntaxException -> L72
            boolean r2 = r2.matches()     // Catch: java.util.regex.PatternSyntaxException -> L72
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.util.regex.PatternSyntaxException -> L72
            return r2
        L72:
            if (r8 == 0) goto L7d
            com.google.android.gms.measurement.internal.zzey r2 = r8.zzk()
            java.lang.String r3 = "Invalid regular expression in REGEXP audience filter. expression"
            r2.zzb(r3, r7)
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.zzd(java.lang.String, int, boolean, java.lang.String, java.util.List, java.lang.String, com.google.android.gms.measurement.internal.zzfa):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Boolean zze(java.math.BigDecimal r8, com.google.android.gms.internal.measurement.zzeq r9, double r10) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.zze(java.math.BigDecimal, com.google.android.gms.internal.measurement.zzeq, double):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Boolean zzf(java.lang.String r10, com.google.android.gms.internal.measurement.zzex r11, com.google.android.gms.measurement.internal.zzfa r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r11)
            r0 = 0
            if (r10 != 0) goto Lc
            return r0
        Lc:
            boolean r1 = r11.zzi()
            if (r1 == 0) goto L93
            int r1 = r11.zzj()
            r2 = 1
            if (r1 != r2) goto L1b
            goto L93
        L1b:
            int r1 = r11.zzj()
            r2 = 7
            if (r1 != r2) goto L2a
            int r1 = r11.zza()
            if (r1 == 0) goto L29
            goto L31
        L29:
            return r0
        L2a:
            boolean r1 = r11.zzh()
            if (r1 != 0) goto L31
            return r0
        L31:
            int r4 = r11.zzj()
            boolean r5 = r11.zzf()
            r1 = 2
            if (r5 != 0) goto L4c
            if (r4 == r1) goto L4c
            if (r4 != r2) goto L41
            goto L4c
        L41:
            java.lang.String r2 = r11.zzd()
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.String r2 = r2.toUpperCase(r3)
            goto L50
        L4c:
            java.lang.String r2 = r11.zzd()
        L50:
            r6 = r2
            int r2 = r11.zza()
            if (r2 != 0) goto L59
            r7 = r0
            goto L87
        L59:
            java.util.List r11 = r11.zze()
            if (r5 != 0) goto L86
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r11.size()
            r2.<init>(r3)
            java.util.Iterator r11 = r11.iterator()
        L6c:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L82
            java.lang.Object r3 = r11.next()
            java.lang.String r3 = (java.lang.String) r3
            java.util.Locale r7 = java.util.Locale.ENGLISH
            java.lang.String r3 = r3.toUpperCase(r7)
            r2.add(r3)
            goto L6c
        L82:
            java.util.List r11 = java.util.Collections.unmodifiableList(r2)
        L86:
            r7 = r11
        L87:
            if (r4 != r1) goto L8b
            r8 = r6
            goto L8c
        L8b:
            r8 = r0
        L8c:
            r3 = r10
            r9 = r12
            java.lang.Boolean r10 = zzd(r3, r4, r5, r6, r7, r8, r9)
            return r10
        L93:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.zzf(java.lang.String, com.google.android.gms.internal.measurement.zzex, com.google.android.gms.measurement.internal.zzfa):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Boolean zzg(double r1, com.google.android.gms.internal.measurement.zzeq r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.math.BigDecimal r0 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L13
            r0.<init>(r1)     // Catch: java.lang.NumberFormatException -> L13
            double r1 = java.lang.Math.ulp(r1)     // Catch: java.lang.NumberFormatException -> L13
            java.lang.Boolean r1 = zze(r0, r3, r1)     // Catch: java.lang.NumberFormatException -> L13
            return r1
        L13:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.zzg(double, com.google.android.gms.internal.measurement.zzeq):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Boolean zzh(long r1, com.google.android.gms.internal.measurement.zzeq r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.math.BigDecimal r0 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L11
            r0.<init>(r1)     // Catch: java.lang.NumberFormatException -> L11
            r1 = 0
            java.lang.Boolean r1 = zze(r0, r3, r1)     // Catch: java.lang.NumberFormatException -> L11
            return r1
        L11:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.zzh(long, com.google.android.gms.internal.measurement.zzeq):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Boolean zzi(java.lang.String r4, com.google.android.gms.internal.measurement.zzeq r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.google.android.gms.measurement.internal.zzln.zzx(r4)
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.math.BigDecimal r0 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L19
            r0.<init>(r4)     // Catch: java.lang.NumberFormatException -> L19
            r2 = 0
            java.lang.Boolean r4 = zze(r0, r5, r2)     // Catch: java.lang.NumberFormatException -> L19
            return r4
        L19:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.zzi(java.lang.String, com.google.android.gms.internal.measurement.zzeq):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Boolean zzj(java.lang.Boolean r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != 0) goto L9
            r1 = 0
            return r1
        L9:
            boolean r1 = r1.booleanValue()
            if (r1 == r2) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.zzj(java.lang.Boolean, boolean):java.lang.Boolean");
    }

    abstract int zza();

    abstract boolean zzb();

    abstract boolean zzc();
}
