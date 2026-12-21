package com.google.android.gms.common.internal;

import androidx.collection.SimpleArrayMap;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zac {
    private static final SimpleArrayMap<String, String> zaa;
    private static Locale zab;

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
            androidx.collection.SimpleArrayMap r0 = new androidx.collection.SimpleArrayMap
            r0.<init>()
            com.google.android.gms.common.internal.zac.zaa = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zaa(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.getPackageName()
            com.google.android.gms.common.wrappers.PackageManagerWrapper r1 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r2)     // Catch: java.lang.Throwable -> L16
            java.lang.CharSequence r1 = r1.getApplicationLabel(r0)     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = r1.toString()     // Catch: java.lang.Throwable -> L16
            return r2
        L16:
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()
            java.lang.String r2 = r2.name
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 == 0) goto L23
            return r0
        L23:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zaa(android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zab(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r1 = r1.getResources()
            int r0 = com.google.android.gms.base.R.string.common_google_play_services_notification_channel_name
            java.lang.String r1 = r1.getString(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zab(android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zac(android.content.Context r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r1 = r1.getResources()
            r0 = 1
            if (r2 == r0) goto L28
            r0 = 2
            if (r2 == r0) goto L21
            r0 = 3
            if (r2 == r0) goto L1a
            r2 = 17039370(0x104000a, float:2.42446E-38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L1a:
            int r2 = com.google.android.gms.base.R.string.common_google_play_services_enable_button
            java.lang.String r1 = r1.getString(r2)
            return r1
        L21:
            int r2 = com.google.android.gms.base.R.string.common_google_play_services_update_button
            java.lang.String r1 = r1.getString(r2)
            return r1
        L28:
            int r2 = com.google.android.gms.base.R.string.common_google_play_services_install_button
            java.lang.String r1 = r1.getString(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zac(android.content.Context, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zad(android.content.Context r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r0 = r3.getResources()
            java.lang.String r1 = zaa(r3)
            r2 = 1
            if (r4 == r2) goto L8e
            r2 = 2
            if (r4 == r2) goto L76
            r2 = 3
            if (r4 == r2) goto L6b
            r2 = 5
            if (r4 == r2) goto L64
            r2 = 7
            if (r4 == r2) goto L5d
            r2 = 9
            if (r4 == r2) goto L52
            r2 = 20
            if (r4 == r2) goto L4b
            switch(r4) {
                case 16: goto L44;
                case 17: goto L3d;
                case 18: goto L32;
                default: goto L27;
            }
        L27:
            int r3 = com.google.android.gms.common.R.string.common_google_play_services_unknown_issue
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L32:
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_updating_text
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L3d:
            java.lang.String r4 = "common_google_play_services_sign_in_failed_text"
            java.lang.String r3 = zah(r3, r4, r1)
            return r3
        L44:
            java.lang.String r4 = "common_google_play_services_api_unavailable_text"
            java.lang.String r3 = zah(r3, r4, r1)
            return r3
        L4b:
            java.lang.String r4 = "common_google_play_services_restricted_profile_text"
            java.lang.String r3 = zah(r3, r4, r1)
            return r3
        L52:
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_unsupported_text
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L5d:
            java.lang.String r4 = "common_google_play_services_network_error_text"
            java.lang.String r3 = zah(r3, r4, r1)
            return r3
        L64:
            java.lang.String r4 = "common_google_play_services_invalid_account_text"
            java.lang.String r3 = zah(r3, r4, r1)
            return r3
        L6b:
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_enable_text
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L76:
            boolean r3 = com.google.android.gms.common.util.DeviceProperties.isWearableWithoutPlayStore(r3)
            if (r3 == 0) goto L83
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_wear_update_text
            java.lang.String r3 = r0.getString(r3)
            return r3
        L83:
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_update_text
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L8e:
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_install_text
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zad(android.content.Context, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zaf(android.content.Context r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 6
            if (r2 != r0) goto Lf
            java.lang.String r2 = "common_google_play_services_resolution_required_title"
            java.lang.String r2 = zai(r1, r2)
            goto L13
        Lf:
            java.lang.String r2 = zag(r1, r2)
        L13:
            if (r2 != 0) goto L20
            android.content.res.Resources r1 = r1.getResources()
            int r2 = com.google.android.gms.base.R.string.common_google_play_services_notification_ticker
            java.lang.String r1 = r1.getString(r2)
            return r1
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zaf(android.content.Context, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zag(android.content.Context r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r0 = r3.getResources()
            r1 = 0
            java.lang.String r2 = "GoogleApiAvailability"
            switch(r4) {
                case 1: goto L83;
                case 2: goto L7c;
                case 3: goto L75;
                case 4: goto L74;
                case 5: goto L68;
                case 6: goto L74;
                case 7: goto L5c;
                case 8: goto L56;
                case 9: goto L50;
                case 10: goto L4a;
                case 11: goto L44;
                case 12: goto Lf;
                case 13: goto Lf;
                case 14: goto Lf;
                case 15: goto Lf;
                case 16: goto L3e;
                case 17: goto L32;
                case 18: goto L74;
                case 19: goto Lf;
                case 20: goto L26;
                default: goto Lf;
            }
        Lf:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r0 = 33
            r3.<init>(r0)
            java.lang.String r0 = "Unexpected error code "
            r3.append(r0)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r2, r3)
            return r1
        L26:
            java.lang.String r4 = "The current user profile is restricted and could not use authenticated features."
            android.util.Log.e(r2, r4)
            java.lang.String r4 = "common_google_play_services_restricted_profile_title"
            java.lang.String r3 = zai(r3, r4)
            return r3
        L32:
            java.lang.String r4 = "The specified account could not be signed in."
            android.util.Log.e(r2, r4)
            java.lang.String r4 = "common_google_play_services_sign_in_failed_title"
            java.lang.String r3 = zai(r3, r4)
            return r3
        L3e:
            java.lang.String r3 = "One of the API components you attempted to connect to is not available."
            android.util.Log.e(r2, r3)
            return r1
        L44:
            java.lang.String r3 = "The application is not licensed to the user."
            android.util.Log.e(r2, r3)
            return r1
        L4a:
            java.lang.String r3 = "Developer error occurred. Please see logs for detailed information"
            android.util.Log.e(r2, r3)
            return r1
        L50:
            java.lang.String r3 = "Google Play services is invalid. Cannot recover."
            android.util.Log.e(r2, r3)
            return r1
        L56:
            java.lang.String r3 = "Internal error occurred. Please see logs for detailed information"
            android.util.Log.e(r2, r3)
            return r1
        L5c:
            java.lang.String r4 = "Network error occurred. Please retry request later."
            android.util.Log.e(r2, r4)
            java.lang.String r4 = "common_google_play_services_network_error_title"
            java.lang.String r3 = zai(r3, r4)
            return r3
        L68:
            java.lang.String r4 = "An invalid account was specified when connecting. Please provide a valid account."
            android.util.Log.e(r2, r4)
            java.lang.String r4 = "common_google_play_services_invalid_account_title"
            java.lang.String r3 = zai(r3, r4)
            return r3
        L74:
            return r1
        L75:
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_enable_title
            java.lang.String r3 = r0.getString(r3)
            return r3
        L7c:
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_update_title
            java.lang.String r3 = r0.getString(r3)
            return r3
        L83:
            int r3 = com.google.android.gms.base.R.string.common_google_play_services_install_title
            java.lang.String r3 = r0.getString(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zag(android.content.Context, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String zah(android.content.Context r1, java.lang.String r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r0 = r1.getResources()
            java.lang.String r1 = zai(r1, r2)
            if (r1 != 0) goto L15
            int r1 = com.google.android.gms.common.R.string.common_google_play_services_unknown_issue
            java.lang.String r1 = r0.getString(r1)
        L15:
            android.content.res.Configuration r2 = r0.getConfiguration()
            java.util.Locale r2 = r2.locale
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r1 = java.lang.String.format(r2, r1, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zah(android.content.Context, java.lang.String, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String zai(android.content.Context r4, java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.SimpleArrayMap<java.lang.String, java.lang.String> r0 = com.google.android.gms.common.internal.zac.zaa
            monitor-enter(r0)
            android.content.res.Resources r1 = r4.getResources()     // Catch: java.lang.Throwable -> L84
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L84
            androidx.core.os.LocaleListCompat r1 = androidx.core.os.ConfigurationCompat.getLocales(r1)     // Catch: java.lang.Throwable -> L84
            r2 = 0
            java.util.Locale r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L84
            java.util.Locale r2 = com.google.android.gms.common.internal.zac.zab     // Catch: java.lang.Throwable -> L84
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Throwable -> L84
            if (r2 != 0) goto L26
            r0.clear()     // Catch: java.lang.Throwable -> L84
            com.google.android.gms.common.internal.zac.zab = r1     // Catch: java.lang.Throwable -> L84
        L26:
            java.lang.Object r1 = r0.get(r5)     // Catch: java.lang.Throwable -> L84
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L84
            if (r1 == 0) goto L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            return r1
        L30:
            android.content.res.Resources r4 = com.google.android.gms.common.GooglePlayServicesUtil.getRemoteResource(r4)     // Catch: java.lang.Throwable -> L84
            r1 = 0
            if (r4 != 0) goto L39
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            return r1
        L39:
            java.lang.String r2 = "string"
            java.lang.String r3 = "com.google.android.gms"
            int r2 = r4.getIdentifier(r5, r2, r3)     // Catch: java.lang.Throwable -> L84
            if (r2 != 0) goto L5c
            java.lang.String r4 = "GoogleApiAvailability"
            java.lang.String r2 = "Missing resource: "
            int r3 = r5.length()     // Catch: java.lang.Throwable -> L84
            if (r3 == 0) goto L52
            java.lang.String r5 = r2.concat(r5)     // Catch: java.lang.Throwable -> L84
            goto L57
        L52:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L84
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L84
        L57:
            android.util.Log.w(r4, r5)     // Catch: java.lang.Throwable -> L84
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            return r1
        L5c:
            java.lang.String r4 = r4.getString(r2)     // Catch: java.lang.Throwable -> L84
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L84
            if (r2 == 0) goto L7f
            java.lang.String r4 = "GoogleApiAvailability"
            java.lang.String r2 = "Got empty resource: "
            int r3 = r5.length()     // Catch: java.lang.Throwable -> L84
            if (r3 == 0) goto L75
            java.lang.String r5 = r2.concat(r5)     // Catch: java.lang.Throwable -> L84
            goto L7a
        L75:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L84
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L84
        L7a:
            android.util.Log.w(r4, r5)     // Catch: java.lang.Throwable -> L84
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            return r1
        L7f:
            r0.put(r5, r4)     // Catch: java.lang.Throwable -> L84
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            return r4
        L84:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zai(android.content.Context, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zae(android.content.Context r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 6
            if (r2 == r0) goto L12
            r0 = 19
            if (r2 != r0) goto Ld
            goto L12
        Ld:
            java.lang.String r1 = zad(r1, r2)
            return r1
        L12:
            java.lang.String r2 = "common_google_play_services_resolution_required_text"
            java.lang.String r0 = zaa(r1)
            java.lang.String r1 = zah(r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.zac.zae(android.content.Context, int):java.lang.String");
    }
}
