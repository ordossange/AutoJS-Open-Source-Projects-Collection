package org.apache.commons.lang3;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public class LocaleUtils {
    private static final ConcurrentMap<String, List<Locale>> cCountriesByLanguage;
    private static final ConcurrentMap<String, List<Locale>> cLanguagesByCountry;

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
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            org.apache.commons.lang3.LocaleUtils.cLanguagesByCountry = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            org.apache.commons.lang3.LocaleUtils.cCountriesByLanguage = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LocaleUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Locale toLocale(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.toLocale(java.lang.String):java.util.Locale");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Locale parseLocale(java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isISO639LanguageCode(r6)
            if (r0 == 0) goto L11
            java.util.Locale r0 = new java.util.Locale
            r0.<init>(r6)
            return r0
        L11:
            java.lang.String r0 = "_"
            r1 = -1
            java.lang.String[] r0 = r6.split(r0, r1)
            r1 = 0
            r1 = r0[r1]
            int r2 = r0.length
            r3 = 1
            r4 = 2
            if (r2 != r4) goto L3a
            r0 = r0[r3]
            boolean r2 = isISO639LanguageCode(r1)
            if (r2 == 0) goto L2e
            boolean r2 = isISO3166CountryCode(r0)
            if (r2 != 0) goto L34
        L2e:
            boolean r2 = isNumericAreaCode(r0)
            if (r2 == 0) goto L66
        L34:
            java.util.Locale r6 = new java.util.Locale
            r6.<init>(r1, r0)
            return r6
        L3a:
            int r2 = r0.length
            r5 = 3
            if (r2 != r5) goto L66
            r2 = r0[r3]
            r0 = r0[r4]
            boolean r3 = isISO639LanguageCode(r1)
            if (r3 == 0) goto L66
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L5a
            boolean r3 = isISO3166CountryCode(r2)
            if (r3 != 0) goto L5a
            boolean r3 = isNumericAreaCode(r2)
            if (r3 == 0) goto L66
        L5a:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L66
            java.util.Locale r6 = new java.util.Locale
            r6.<init>(r1, r2, r0)
            return r6
        L66:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid locale format: "
            r1.<init>(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.parseLocale(java.lang.String):java.util.Locale");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isISO639LanguageCode(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isAllLowerCase(r2)
            if (r0 == 0) goto L1b
            int r0 = r2.length()
            r1 = 2
            if (r0 == r1) goto L19
            int r2 = r2.length()
            r0 = 3
            if (r2 != r0) goto L1b
        L19:
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.isISO639LanguageCode(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isISO3166CountryCode(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isAllUpperCase(r1)
            if (r0 == 0) goto L14
            int r1 = r1.length()
            r0 = 2
            if (r1 != r0) goto L14
            r1 = 1
            goto L15
        L14:
            r1 = 0
        L15:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.isISO3166CountryCode(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isNumericAreaCode(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isNumeric(r1)
            if (r0 == 0) goto L14
            int r1 = r1.length()
            r0 = 3
            if (r1 != r0) goto L14
            r1 = 1
            goto L15
        L14:
            r1 = 0
        L15:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.isNumericAreaCode(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.util.Locale> localeLookupList(java.util.Locale r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = localeLookupList(r1, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.localeLookupList(java.util.Locale):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.util.Locale> localeLookupList(java.util.Locale r4, java.util.Locale r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 4
            r0.<init>(r1)
            if (r4 == 0) goto L4b
            r0.add(r4)
            java.lang.String r1 = r4.getVariant()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2a
            java.util.Locale r1 = new java.util.Locale
            java.lang.String r2 = r4.getLanguage()
            java.lang.String r3 = r4.getCountry()
            r1.<init>(r2, r3)
            r0.add(r1)
        L2a:
            java.lang.String r1 = r4.getCountry()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L42
            java.util.Locale r1 = new java.util.Locale
            java.lang.String r4 = r4.getLanguage()
            java.lang.String r2 = ""
            r1.<init>(r4, r2)
            r0.add(r1)
        L42:
            boolean r4 = r0.contains(r5)
            if (r4 != 0) goto L4b
            r0.add(r5)
        L4b:
            java.util.List r4 = java.util.Collections.unmodifiableList(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.localeLookupList(java.util.Locale, java.util.Locale):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.util.Locale> availableLocaleList() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = org.apache.commons.lang3.LocaleUtils.SyncAvoid.access$000()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.availableLocaleList():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Set<java.util.Locale> availableLocaleSet() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set r0 = org.apache.commons.lang3.LocaleUtils.SyncAvoid.access$100()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.availableLocaleSet():java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isAvailableLocale(java.util.Locale r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = availableLocaleList()
            boolean r1 = r0.contains(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.isAvailableLocale(java.util.Locale):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.util.Locale> languagesByCountry(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto Lc
            java.util.List r4 = java.util.Collections.emptyList()
            return r4
        Lc:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<java.util.Locale>> r0 = org.apache.commons.lang3.LocaleUtils.cLanguagesByCountry
            java.lang.Object r0 = r0.get(r4)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = availableLocaleList()
            java.util.Iterator r1 = r1.iterator()
        L23:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L47
            java.lang.Object r2 = r1.next()
            java.util.Locale r2 = (java.util.Locale) r2
            java.lang.String r3 = r2.getCountry()
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L23
            java.lang.String r3 = r2.getVariant()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L23
            r0.add(r2)
            goto L23
        L47:
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<java.util.Locale>> r1 = org.apache.commons.lang3.LocaleUtils.cLanguagesByCountry
            r1.putIfAbsent(r4, r0)
            java.lang.Object r4 = r1.get(r4)
            r0 = r4
            java.util.List r0 = (java.util.List) r0
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.languagesByCountry(java.lang.String):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.util.Locale> countriesByLanguage(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto Lc
            java.util.List r4 = java.util.Collections.emptyList()
            return r4
        Lc:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<java.util.Locale>> r0 = org.apache.commons.lang3.LocaleUtils.cCountriesByLanguage
            java.lang.Object r0 = r0.get(r4)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L61
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = availableLocaleList()
            java.util.Iterator r1 = r1.iterator()
        L23:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r1.next()
            java.util.Locale r2 = (java.util.Locale) r2
            java.lang.String r3 = r2.getLanguage()
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L23
            java.lang.String r3 = r2.getCountry()
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L23
            java.lang.String r3 = r2.getVariant()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L23
            r0.add(r2)
            goto L23
        L51:
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.List<java.util.Locale>> r1 = org.apache.commons.lang3.LocaleUtils.cCountriesByLanguage
            r1.putIfAbsent(r4, r0)
            java.lang.Object r4 = r1.get(r4)
            r0 = r4
            java.util.List r0 = (java.util.List) r0
        L61:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.countriesByLanguage(java.lang.String):java.util.List");
    }

    static class SyncAvoid {
        private static final List<Locale> AVAILABLE_LOCALE_LIST;
        private static final Set<Locale> AVAILABLE_LOCALE_SET;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SyncAvoid() {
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
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.SyncAvoid.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$000() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.util.Locale> r0 = org.apache.commons.lang3.LocaleUtils.SyncAvoid.AVAILABLE_LOCALE_LIST
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.SyncAvoid.access$000():java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.Set access$100() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<java.util.Locale> r0 = org.apache.commons.lang3.LocaleUtils.SyncAvoid.AVAILABLE_LOCALE_SET
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.SyncAvoid.access$100():java.util.Set");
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
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.Locale[] r1 = java.util.Locale.getAvailableLocales()
                java.util.List r1 = java.util.Arrays.asList(r1)
                r0.<init>(r1)
                java.util.List r1 = java.util.Collections.unmodifiableList(r0)
                org.apache.commons.lang3.LocaleUtils.SyncAvoid.AVAILABLE_LOCALE_LIST = r1
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>(r0)
                java.util.Set r0 = java.util.Collections.unmodifiableSet(r1)
                org.apache.commons.lang3.LocaleUtils.SyncAvoid.AVAILABLE_LOCALE_SET = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.LocaleUtils.SyncAvoid.<clinit>():void");
        }
    }
}
