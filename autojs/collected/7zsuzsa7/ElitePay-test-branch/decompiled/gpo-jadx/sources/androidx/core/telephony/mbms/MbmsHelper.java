package androidx.core.telephony.mbms;

/* JADX INFO: loaded from: classes.dex */
public final class MbmsHelper {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MbmsHelper() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.telephony.mbms.MbmsHelper.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.CharSequence getBestNameForService(android.content.Context r2, android.telephony.mbms.ServiceInfo r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L10
            java.lang.CharSequence r2 = androidx.core.telephony.mbms.MbmsHelper.Api28Impl.getBestNameForService(r2, r3)
            return r2
        L10:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.telephony.mbms.MbmsHelper.getBestNameForService(android.content.Context, android.telephony.mbms.ServiceInfo):java.lang.CharSequence");
    }

    static class Api28Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api28Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.telephony.mbms.MbmsHelper.Api28Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static java.lang.CharSequence getBestNameForService(android.content.Context r5, android.telephony.mbms.ServiceInfo r6) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set r0 = r6.getNamedContentLocales()
                boolean r1 = r0.isEmpty()
                r2 = 0
                if (r1 == 0) goto L11
                return r2
            L11:
                int r0 = r0.size()
                java.lang.String[] r0 = new java.lang.String[r0]
                java.util.Set r1 = r6.getNamedContentLocales()
                java.util.Iterator r1 = r1.iterator()
                r3 = 0
            L20:
                boolean r4 = r1.hasNext()
                if (r4 == 0) goto L35
                java.lang.Object r4 = r1.next()
                java.util.Locale r4 = (java.util.Locale) r4
                java.lang.String r4 = r4.toLanguageTag()
                r0[r3] = r4
                int r3 = r3 + 1
                goto L20
            L35:
                android.content.res.Resources r5 = r5.getResources()
                android.content.res.Configuration r5 = r5.getConfiguration()
                android.os.LocaleList r5 = r5.getLocales()
                java.util.Locale r5 = r5.getFirstMatch(r0)
                if (r5 != 0) goto L48
                goto L4c
            L48:
                java.lang.CharSequence r2 = r6.getNameForLocale(r5)
            L4c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.telephony.mbms.MbmsHelper.Api28Impl.getBestNameForService(android.content.Context, android.telephony.mbms.ServiceInfo):java.lang.CharSequence");
        }
    }
}
