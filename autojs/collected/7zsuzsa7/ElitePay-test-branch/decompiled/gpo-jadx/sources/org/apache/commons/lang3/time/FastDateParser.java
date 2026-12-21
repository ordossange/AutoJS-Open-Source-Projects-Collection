package org.apache.commons.lang3.time;

import java.io.Serializable;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class FastDateParser implements DateParser, Serializable {
    private static final Strategy ABBREVIATED_YEAR_STRATEGY;
    private static final Strategy DAY_OF_MONTH_STRATEGY;
    private static final Strategy DAY_OF_WEEK_IN_MONTH_STRATEGY;
    private static final Strategy DAY_OF_WEEK_STRATEGY;
    private static final Strategy DAY_OF_YEAR_STRATEGY;
    private static final Strategy HOUR12_STRATEGY;
    private static final Strategy HOUR24_OF_DAY_STRATEGY;
    private static final Strategy HOUR_OF_DAY_STRATEGY;
    private static final Strategy HOUR_STRATEGY;
    static final Locale JAPANESE_IMPERIAL;
    private static final Strategy LITERAL_YEAR_STRATEGY;
    private static final Comparator<String> LONGER_FIRST_LOWERCASE;
    private static final Strategy MILLISECOND_STRATEGY;
    private static final Strategy MINUTE_STRATEGY;
    private static final Strategy NUMBER_MONTH_STRATEGY;
    private static final Strategy SECOND_STRATEGY;
    private static final Strategy WEEK_OF_MONTH_STRATEGY;
    private static final Strategy WEEK_OF_YEAR_STRATEGY;
    private static final ConcurrentMap<Locale, Strategy>[] caches;
    private static final long serialVersionUID = 3;
    private final int century;
    private final Locale locale;
    private final String pattern;
    private transient List<StrategyAndWidth> patterns;
    private final int startYear;
    private final TimeZone timeZone;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isFormatLetter(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 65
            if (r1 < r0) goto Ld
            r0 = 90
            if (r1 <= r0) goto L15
        Ld:
            r0 = 97
            if (r1 < r0) goto L17
            r0 = 122(0x7a, float:1.71E-43)
            if (r1 > r0) goto L17
        L15:
            r1 = 1
            goto L18
        L17:
            r1 = 0
        L18:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.isFormatLetter(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$000(org.apache.commons.lang3.time.FastDateParser r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.pattern
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.access$000(org.apache.commons.lang3.time.FastDateParser):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$100(char r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = isFormatLetter(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.access$100(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ org.apache.commons.lang3.time.FastDateParser.Strategy access$200(org.apache.commons.lang3.time.FastDateParser r1, char r2, int r3, java.util.Calendar r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.time.FastDateParser$Strategy r1 = r1.getStrategy(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.access$200(org.apache.commons.lang3.time.FastDateParser, char, int, java.util.Calendar):org.apache.commons.lang3.time.FastDateParser$Strategy");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Map access$600(java.util.Calendar r1, java.util.Locale r2, int r3, java.lang.StringBuilder r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r1 = appendDisplayNames(r1, r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.access$600(java.util.Calendar, java.util.Locale, int, java.lang.StringBuilder):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$700(org.apache.commons.lang3.time.FastDateParser r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.adjustYear(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.access$700(org.apache.commons.lang3.time.FastDateParser, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Comparator access$800() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Comparator<java.lang.String> r0 = org.apache.commons.lang3.time.FastDateParser.LONGER_FIRST_LOWERCASE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.access$800():java.util.Comparator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.StringBuilder access$900(java.lang.StringBuilder r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r1 = simpleQuote(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.access$900(java.lang.StringBuilder, java.lang.String):java.lang.StringBuilder");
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
            java.util.Locale r0 = new java.util.Locale
            java.lang.String r1 = "ja"
            java.lang.String r2 = "JP"
            r0.<init>(r1, r2, r2)
            org.apache.commons.lang3.time.FastDateParser.JAPANESE_IMPERIAL = r0
            java.util.Comparator r0 = java.util.Comparator.reverseOrder()
            org.apache.commons.lang3.time.FastDateParser.LONGER_FIRST_LOWERCASE = r0
            r0 = 17
            java.util.concurrent.ConcurrentMap[] r0 = new java.util.concurrent.ConcurrentMap[r0]
            org.apache.commons.lang3.time.FastDateParser.caches = r0
            org.apache.commons.lang3.time.FastDateParser$1 r0 = new org.apache.commons.lang3.time.FastDateParser$1
            r1 = 1
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.ABBREVIATED_YEAR_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$2 r0 = new org.apache.commons.lang3.time.FastDateParser$2
            r2 = 2
            r0.<init>(r2)
            org.apache.commons.lang3.time.FastDateParser.NUMBER_MONTH_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.LITERAL_YEAR_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 3
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.WEEK_OF_YEAR_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 4
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.WEEK_OF_MONTH_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 6
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.DAY_OF_YEAR_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 5
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.DAY_OF_MONTH_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$3 r0 = new org.apache.commons.lang3.time.FastDateParser$3
            r1 = 7
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.DAY_OF_WEEK_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 8
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.DAY_OF_WEEK_IN_MONTH_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 11
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.HOUR_OF_DAY_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$4 r0 = new org.apache.commons.lang3.time.FastDateParser$4
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.HOUR24_OF_DAY_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$5 r0 = new org.apache.commons.lang3.time.FastDateParser$5
            r1 = 10
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.HOUR12_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.HOUR_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 12
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.MINUTE_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 13
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.SECOND_STRATEGY = r0
            org.apache.commons.lang3.time.FastDateParser$NumberStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$NumberStrategy
            r1 = 14
            r0.<init>(r1)
            org.apache.commons.lang3.time.FastDateParser.MILLISECOND_STRATEGY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected FastDateParser(java.lang.String r2, java.util.TimeZone r3, java.util.Locale r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.<init>(java.lang.String, java.util.TimeZone, java.util.Locale):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected FastDateParser(java.lang.String r2, java.util.TimeZone r3, java.util.Locale r4, java.util.Date r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.pattern = r2
            r1.timeZone = r3
            r1.locale = r4
            java.util.Calendar r2 = java.util.Calendar.getInstance(r3, r4)
            r3 = 1
            if (r5 == 0) goto L1d
            r2.setTime(r5)
            int r3 = r2.get(r3)
            goto L35
        L1d:
            java.util.Locale r5 = org.apache.commons.lang3.time.FastDateParser.JAPANESE_IMPERIAL
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L27
            r3 = 0
            goto L35
        L27:
            java.util.Date r4 = new java.util.Date
            r4.<init>()
            r2.setTime(r4)
            int r3 = r2.get(r3)
            int r3 = r3 + (-80)
        L35:
            int r4 = r3 / 100
            int r4 = r4 * 100
            r1.century = r4
            int r3 = r3 - r4
            r1.startYear = r3
            r1.init(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.<init>(java.lang.String, java.util.TimeZone, java.util.Locale, java.util.Date):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void init(java.util.Calendar r3) {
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
            r2.patterns = r0
            org.apache.commons.lang3.time.FastDateParser$StrategyParser r0 = new org.apache.commons.lang3.time.FastDateParser$StrategyParser
            r0.<init>(r2, r3)
        L11:
            org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth r3 = r0.getNextStrategy()
            if (r3 != 0) goto L18
            return
        L18:
            java.util.List<org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth> r1 = r2.patterns
            r1.add(r3)
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.init(java.util.Calendar):void");
    }

    private static class StrategyAndWidth {
        final Strategy strategy;
        final int width;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        StrategyAndWidth(org.apache.commons.lang3.time.FastDateParser.Strategy r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.strategy = r2
                r1.width = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.StrategyAndWidth.<init>(org.apache.commons.lang3.time.FastDateParser$Strategy, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getMaxWidth(java.util.ListIterator<org.apache.commons.lang3.time.FastDateParser.StrategyAndWidth> r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.apache.commons.lang3.time.FastDateParser$Strategy r0 = r2.strategy
                boolean r0 = r0.isNumber()
                r1 = 0
                if (r0 == 0) goto L28
                boolean r0 = r3.hasNext()
                if (r0 != 0) goto L15
                goto L28
            L15:
                java.lang.Object r0 = r3.next()
                org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth r0 = (org.apache.commons.lang3.time.FastDateParser.StrategyAndWidth) r0
                org.apache.commons.lang3.time.FastDateParser$Strategy r0 = r0.strategy
                r3.previous()
                boolean r3 = r0.isNumber()
                if (r3 == 0) goto L28
                int r1 = r2.width
            L28:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.StrategyAndWidth.getMaxWidth(java.util.ListIterator):int");
        }
    }

    private class StrategyParser {
        private int currentIdx;
        private final Calendar definingCalendar;
        final /* synthetic */ FastDateParser this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        StrategyParser(org.apache.commons.lang3.time.FastDateParser r2, java.util.Calendar r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.definingCalendar = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.StrategyParser.<init>(org.apache.commons.lang3.time.FastDateParser, java.util.Calendar):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        org.apache.commons.lang3.time.FastDateParser.StrategyAndWidth getNextStrategy() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.currentIdx
                org.apache.commons.lang3.time.FastDateParser r1 = r2.this$0
                java.lang.String r1 = org.apache.commons.lang3.time.FastDateParser.access$000(r1)
                int r1 = r1.length()
                if (r0 < r1) goto L15
                r0 = 0
                return r0
            L15:
                org.apache.commons.lang3.time.FastDateParser r0 = r2.this$0
                java.lang.String r0 = org.apache.commons.lang3.time.FastDateParser.access$000(r0)
                int r1 = r2.currentIdx
                char r0 = r0.charAt(r1)
                boolean r1 = org.apache.commons.lang3.time.FastDateParser.access$100(r0)
                if (r1 == 0) goto L2c
                org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth r0 = r2.letterPattern(r0)
                return r0
            L2c:
                org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth r0 = r2.literal()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.StrategyParser.getNextStrategy():org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private org.apache.commons.lang3.time.FastDateParser.StrategyAndWidth letterPattern(char r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.currentIdx
            L7:
                int r1 = r4.currentIdx
                int r1 = r1 + 1
                r4.currentIdx = r1
                org.apache.commons.lang3.time.FastDateParser r2 = r4.this$0
                java.lang.String r2 = org.apache.commons.lang3.time.FastDateParser.access$000(r2)
                int r2 = r2.length()
                if (r1 >= r2) goto L27
                org.apache.commons.lang3.time.FastDateParser r1 = r4.this$0
                java.lang.String r1 = org.apache.commons.lang3.time.FastDateParser.access$000(r1)
                int r2 = r4.currentIdx
                char r1 = r1.charAt(r2)
                if (r1 == r5) goto L7
            L27:
                int r1 = r4.currentIdx
                int r1 = r1 - r0
                org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth r0 = new org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth
                org.apache.commons.lang3.time.FastDateParser r2 = r4.this$0
                java.util.Calendar r3 = r4.definingCalendar
                org.apache.commons.lang3.time.FastDateParser$Strategy r5 = org.apache.commons.lang3.time.FastDateParser.access$200(r2, r5, r1, r3)
                r0.<init>(r5, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.StrategyParser.letterPattern(char):org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private org.apache.commons.lang3.time.FastDateParser.StrategyAndWidth literal() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r1 = 0
            Lb:
                int r2 = r6.currentIdx
                org.apache.commons.lang3.time.FastDateParser r3 = r6.this$0
                java.lang.String r3 = org.apache.commons.lang3.time.FastDateParser.access$000(r3)
                int r3 = r3.length()
                if (r2 >= r3) goto L5f
                org.apache.commons.lang3.time.FastDateParser r2 = r6.this$0
                java.lang.String r2 = org.apache.commons.lang3.time.FastDateParser.access$000(r2)
                int r3 = r6.currentIdx
                char r2 = r2.charAt(r3)
                if (r1 != 0) goto L2e
                boolean r3 = org.apache.commons.lang3.time.FastDateParser.access$100(r2)
                if (r3 == 0) goto L2e
                goto L5f
            L2e:
                r3 = 39
                if (r2 != r3) goto L55
                int r4 = r6.currentIdx
                int r4 = r4 + 1
                r6.currentIdx = r4
                org.apache.commons.lang3.time.FastDateParser r5 = r6.this$0
                java.lang.String r5 = org.apache.commons.lang3.time.FastDateParser.access$000(r5)
                int r5 = r5.length()
                if (r4 == r5) goto L52
                org.apache.commons.lang3.time.FastDateParser r4 = r6.this$0
                java.lang.String r4 = org.apache.commons.lang3.time.FastDateParser.access$000(r4)
                int r5 = r6.currentIdx
                char r4 = r4.charAt(r5)
                if (r4 == r3) goto L55
            L52:
                r1 = r1 ^ 1
                goto Lb
            L55:
                int r3 = r6.currentIdx
                int r3 = r3 + 1
                r6.currentIdx = r3
                r0.append(r2)
                goto Lb
            L5f:
                if (r1 != 0) goto L74
                java.lang.String r0 = r0.toString()
                org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth r1 = new org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth
                org.apache.commons.lang3.time.FastDateParser$CopyQuotedStrategy r2 = new org.apache.commons.lang3.time.FastDateParser$CopyQuotedStrategy
                r2.<init>(r0)
                int r0 = r0.length()
                r1.<init>(r2, r0)
                return r1
            L74:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Unterminated quote"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.StrategyParser.literal():org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.time.DateParser, org.apache.commons.lang3.time.DatePrinter
    public java.lang.String getPattern() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.pattern
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.getPattern():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.time.DateParser, org.apache.commons.lang3.time.DatePrinter
    public java.util.TimeZone getTimeZone() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.TimeZone r0 = r1.timeZone
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.getTimeZone():java.util.TimeZone");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.time.DateParser, org.apache.commons.lang3.time.DatePrinter
    public java.util.Locale getLocale() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Locale r0 = r1.locale
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.getLocale():java.util.Locale");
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
            boolean r0 = r4 instanceof org.apache.commons.lang3.time.FastDateParser
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            org.apache.commons.lang3.time.FastDateParser r4 = (org.apache.commons.lang3.time.FastDateParser) r4
            java.lang.String r0 = r3.pattern
            java.lang.String r2 = r4.pattern
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L2c
            java.util.TimeZone r0 = r3.timeZone
            java.util.TimeZone r2 = r4.timeZone
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L2c
            java.util.Locale r0 = r3.locale
            java.util.Locale r4 = r4.locale
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L2c
            r1 = 1
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.equals(java.lang.Object):boolean");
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
            java.lang.String r0 = r3.pattern
            int r0 = r0.hashCode()
            java.util.TimeZone r1 = r3.timeZone
            int r1 = r1.hashCode()
            java.util.Locale r2 = r3.locale
            int r2 = r2.hashCode()
            int r2 = r2 * 13
            int r1 = r1 + r2
            int r1 = r1 * 13
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.hashCode():int");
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
            java.lang.String r1 = "FastDateParser["
            r0.<init>(r1)
            java.lang.String r1 = r3.pattern
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ","
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.Locale r2 = r3.locale
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.TimeZone r1 = r3.timeZone
            java.lang.String r1 = r1.getID()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "]"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readObject(java.io.ObjectInputStream r2) throws java.io.IOException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.defaultReadObject()
            java.util.TimeZone r2 = r1.timeZone
            java.util.Locale r0 = r1.locale
            java.util.Calendar r2 = java.util.Calendar.getInstance(r2, r0)
            r1.init(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.readObject(java.io.ObjectInputStream):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.time.DateParser
    public java.lang.Object parseObject(java.lang.String r2) throws java.text.ParseException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Date r2 = r1.parse(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.parseObject(java.lang.String):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.time.DateParser
    public java.util.Date parse(java.lang.String r5) throws java.text.ParseException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.text.ParsePosition r0 = new java.text.ParsePosition
            r1 = 0
            r0.<init>(r1)
            java.util.Date r1 = r4.parse(r5, r0)
            if (r1 != 0) goto L59
            java.util.Locale r1 = r4.locale
            java.util.Locale r2 = org.apache.commons.lang3.time.FastDateParser.JAPANESE_IMPERIAL
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L40
            java.text.ParseException r1 = new java.text.ParseException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "(The "
            r2.<init>(r3)
            java.util.Locale r3 = r4.locale
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " locale does not support dates before 1868 AD)\nUnparseable date: \""
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r5 = r5.toString()
            int r0 = r0.getErrorIndex()
            r1.<init>(r5, r0)
            throw r1
        L40:
            java.text.ParseException r1 = new java.text.ParseException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unparseable date: "
            r2.<init>(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r5 = r5.toString()
            int r0 = r0.getErrorIndex()
            r1.<init>(r5, r0)
            throw r1
        L59:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.parse(java.lang.String):java.util.Date");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.time.DateParser
    public java.lang.Object parseObject(java.lang.String r2, java.text.ParsePosition r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Date r2 = r1.parse(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.parseObject(java.lang.String, java.text.ParsePosition):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.time.DateParser
    public java.util.Date parse(java.lang.String r3, java.text.ParsePosition r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.TimeZone r0 = r2.timeZone
            java.util.Locale r1 = r2.locale
            java.util.Calendar r0 = java.util.Calendar.getInstance(r0, r1)
            r0.clear()
            boolean r3 = r2.parse(r3, r4, r0)
            if (r3 == 0) goto L1b
            java.util.Date r3 = r0.getTime()
            goto L1c
        L1b:
            r3 = 0
        L1c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.parse(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.time.DateParser
    public boolean parse(java.lang.String r9, java.text.ParsePosition r10, java.util.Calendar r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth> r0 = r8.patterns
            java.util.ListIterator r0 = r0.listIterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r0.next()
            org.apache.commons.lang3.time.FastDateParser$StrategyAndWidth r1 = (org.apache.commons.lang3.time.FastDateParser.StrategyAndWidth) r1
            int r7 = r1.getMaxWidth(r0)
            org.apache.commons.lang3.time.FastDateParser$Strategy r2 = r1.strategy
            r3 = r8
            r4 = r11
            r5 = r9
            r6 = r10
            boolean r1 = r2.parse(r3, r4, r5, r6, r7)
            if (r1 != 0) goto Lb
            r9 = 0
            return r9
        L29:
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.parse(java.lang.String, java.text.ParsePosition, java.util.Calendar):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.StringBuilder simpleQuote(java.lang.StringBuilder r6, java.lang.String r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r7.length()
            r2 = 63
            r3 = 46
            if (r0 >= r1) goto L3d
            char r1 = r7.charAt(r0)
            r4 = 36
            r5 = 92
            if (r1 == r4) goto L34
            if (r1 == r3) goto L34
            if (r1 == r2) goto L34
            r2 = 94
            if (r1 == r2) goto L34
            r2 = 91
            if (r1 == r2) goto L34
            if (r1 == r5) goto L34
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L34
            r2 = 124(0x7c, float:1.74E-43)
            if (r1 == r2) goto L34
            switch(r1) {
                case 40: goto L34;
                case 41: goto L34;
                case 42: goto L34;
                case 43: goto L34;
                default: goto L33;
            }
        L33:
            goto L37
        L34:
            r6.append(r5)
        L37:
            r6.append(r1)
            int r0 = r0 + 1
            goto L6
        L3d:
            int r7 = r6.length()
            int r7 = r7 + (-1)
            char r7 = r6.charAt(r7)
            if (r7 != r3) goto L4c
            r6.append(r2)
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.simpleQuote(java.lang.StringBuilder, java.lang.String):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Map<java.lang.String, java.lang.Integer> appendDisplayNames(java.util.Calendar r4, java.util.Locale r5, int r6, java.lang.StringBuilder r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 0
            java.util.Map r4 = r4.getDisplayNames(r6, r1, r5)
            java.util.TreeSet r6 = new java.util.TreeSet
            java.util.Comparator<java.lang.String> r1 = org.apache.commons.lang3.time.FastDateParser.LONGER_FIRST_LOWERCASE
            r6.<init>(r1)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L1e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.toLowerCase(r5)
            boolean r3 = r6.add(r2)
            if (r3 == 0) goto L1e
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto L1e
        L42:
            java.util.Iterator r4 = r6.iterator()
        L46:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L5c
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.StringBuilder r5 = simpleQuote(r7, r5)
            r6 = 124(0x7c, float:1.74E-43)
            r5.append(r6)
            goto L46
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.appendDisplayNames(java.util.Calendar, java.util.Locale, int, java.lang.StringBuilder):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int adjustYear(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.century
            int r0 = r0 + r3
            int r1 = r2.startYear
            if (r3 < r1) goto Ld
            goto Lf
        Ld:
            int r0 = r0 + 100
        Lf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.adjustYear(int):int");
    }

    private static abstract class Strategy {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean isNumber() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.Strategy.isNumber():boolean");
        }

        abstract boolean parse(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Strategy() {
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
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.Strategy.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ Strategy(org.apache.commons.lang3.time.FastDateParser.AnonymousClass1 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.Strategy.<init>(org.apache.commons.lang3.time.FastDateParser$1):void");
        }
    }

    private static abstract class PatternStrategy extends Strategy {
        private Pattern pattern;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        boolean isNumber() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.PatternStrategy.isNumber():boolean");
        }

        abstract void setCalendar(FastDateParser fastDateParser, Calendar calendar, String str);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private PatternStrategy() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.<init>(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.PatternStrategy.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ PatternStrategy(org.apache.commons.lang3.time.FastDateParser.AnonymousClass1 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.PatternStrategy.<init>(org.apache.commons.lang3.time.FastDateParser$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void createPattern(java.lang.StringBuilder r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r2 = r2.toString()
                r1.createPattern(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.PatternStrategy.createPattern(java.lang.StringBuilder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void createPattern(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
                r1.pattern = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.PatternStrategy.createPattern(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        boolean parse(org.apache.commons.lang3.time.FastDateParser r3, java.util.Calendar r4, java.lang.String r5, java.text.ParsePosition r6, int r7) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.regex.Pattern r7 = r2.pattern
                int r0 = r6.getIndex()
                java.lang.String r5 = r5.substring(r0)
                java.util.regex.Matcher r5 = r7.matcher(r5)
                boolean r7 = r5.lookingAt()
                if (r7 != 0) goto L22
                int r3 = r6.getIndex()
                r6.setErrorIndex(r3)
                r3 = 0
                return r3
            L22:
                int r7 = r6.getIndex()
                r0 = 1
                int r1 = r5.end(r0)
                int r7 = r7 + r1
                r6.setIndex(r7)
                java.lang.String r5 = r5.group(r0)
                r2.setCalendar(r3, r4, r5)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.PatternStrategy.parse(org.apache.commons.lang3.time.FastDateParser, java.util.Calendar, java.lang.String, java.text.ParsePosition, int):boolean");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private org.apache.commons.lang3.time.FastDateParser.Strategy getStrategy(char r3, int r4, java.util.Calendar r5) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.getStrategy(char, int, java.util.Calendar):org.apache.commons.lang3.time.FastDateParser$Strategy");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.concurrent.ConcurrentMap<java.util.Locale, org.apache.commons.lang3.time.FastDateParser.Strategy> getCache(int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ConcurrentMap<java.util.Locale, org.apache.commons.lang3.time.FastDateParser$Strategy>[] r0 = org.apache.commons.lang3.time.FastDateParser.caches
            monitor-enter(r0)
            r1 = r0[r3]     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L14
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L18
            r2 = 3
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L18
            r0[r3] = r1     // Catch: java.lang.Throwable -> L18
        L14:
            r3 = r0[r3]     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return r3
        L18:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.getCache(int):java.util.concurrent.ConcurrentMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private org.apache.commons.lang3.time.FastDateParser.Strategy getLocaleSpecificStrategy(int r4, java.util.Calendar r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ConcurrentMap r0 = getCache(r4)
            java.util.Locale r1 = r3.locale
            java.lang.Object r1 = r0.get(r1)
            org.apache.commons.lang3.time.FastDateParser$Strategy r1 = (org.apache.commons.lang3.time.FastDateParser.Strategy) r1
            if (r1 != 0) goto L32
            r1 = 15
            if (r4 != r1) goto L20
            org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy r4 = new org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy
            java.util.Locale r5 = r3.locale
            r4.<init>(r5)
            r1 = r4
            goto L27
        L20:
            org.apache.commons.lang3.time.FastDateParser$CaseInsensitiveTextStrategy r1 = new org.apache.commons.lang3.time.FastDateParser$CaseInsensitiveTextStrategy
            java.util.Locale r2 = r3.locale
            r1.<init>(r4, r5, r2)
        L27:
            java.util.Locale r4 = r3.locale
            java.lang.Object r4 = r0.putIfAbsent(r4, r1)
            org.apache.commons.lang3.time.FastDateParser$Strategy r4 = (org.apache.commons.lang3.time.FastDateParser.Strategy) r4
            if (r4 == 0) goto L32
            return r4
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.getLocaleSpecificStrategy(int, java.util.Calendar):org.apache.commons.lang3.time.FastDateParser$Strategy");
    }

    private static class CopyQuotedStrategy extends Strategy {
        private final String formatField;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        boolean isNumber() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.CopyQuotedStrategy.isNumber():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CopyQuotedStrategy(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.<init>(r0)
                r1.formatField = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.CopyQuotedStrategy.<init>(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        boolean parse(org.apache.commons.lang3.time.FastDateParser r3, java.util.Calendar r4, java.lang.String r5, java.text.ParsePosition r6, int r7) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3 = 0
                r4 = r3
            L7:
                java.lang.String r7 = r2.formatField
                int r7 = r7.length()
                if (r4 >= r7) goto L31
                int r7 = r6.getIndex()
                int r7 = r7 + r4
                int r0 = r5.length()
                if (r7 != r0) goto L1e
                r6.setErrorIndex(r7)
                return r3
            L1e:
                java.lang.String r0 = r2.formatField
                char r0 = r0.charAt(r4)
                char r1 = r5.charAt(r7)
                if (r0 == r1) goto L2e
                r6.setErrorIndex(r7)
                return r3
            L2e:
                int r4 = r4 + 1
                goto L7
            L31:
                java.lang.String r3 = r2.formatField
                int r3 = r3.length()
                int r4 = r6.getIndex()
                int r3 = r3 + r4
                r6.setIndex(r3)
                r3 = 1
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.CopyQuotedStrategy.parse(org.apache.commons.lang3.time.FastDateParser, java.util.Calendar, java.lang.String, java.text.ParsePosition, int):boolean");
        }
    }

    private static class CaseInsensitiveTextStrategy extends PatternStrategy {
        private final int field;
        private final Map<String, Integer> lKeyValues;
        final Locale locale;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CaseInsensitiveTextStrategy(int r3, java.util.Calendar r4, java.util.Locale r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r2.<init>(r0)
                r2.field = r3
                r2.locale = r5
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "((?iu)"
                r0.append(r1)
                java.util.Map r3 = org.apache.commons.lang3.time.FastDateParser.access$600(r4, r5, r3, r0)
                r2.lKeyValues = r3
                int r3 = r0.length()
                int r3 = r3 + (-1)
                r0.setLength(r3)
                java.lang.String r3 = ")"
                r0.append(r3)
                r2.createPattern(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.CaseInsensitiveTextStrategy.<init>(int, java.util.Calendar, java.util.Locale):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        void setCalendar(org.apache.commons.lang3.time.FastDateParser r2, java.util.Calendar r3, java.lang.String r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Locale r2 = r1.locale
                java.lang.String r2 = r4.toLowerCase(r2)
                java.util.Map<java.lang.String, java.lang.Integer> r4 = r1.lKeyValues
                java.lang.Object r4 = r4.get(r2)
                java.lang.Integer r4 = (java.lang.Integer) r4
                if (r4 != 0) goto L31
                java.util.Map<java.lang.String, java.lang.Integer> r4 = r1.lKeyValues
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r2 = r0.append(r2)
                r0 = 46
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r2 = r2.toString()
                java.lang.Object r2 = r4.get(r2)
                r4 = r2
                java.lang.Integer r4 = (java.lang.Integer) r4
            L31:
                int r2 = r1.field
                int r4 = r4.intValue()
                r3.set(r2, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.CaseInsensitiveTextStrategy.setCalendar(org.apache.commons.lang3.time.FastDateParser, java.util.Calendar, java.lang.String):void");
        }
    }

    private static class NumberStrategy extends Strategy {
        private final int field;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        boolean isNumber() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.NumberStrategy.isNumber():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int modify(org.apache.commons.lang3.time.FastDateParser r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.NumberStrategy.modify(org.apache.commons.lang3.time.FastDateParser, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        NumberStrategy(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.<init>(r0)
                r1.field = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.NumberStrategy.<init>(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        boolean parse(org.apache.commons.lang3.time.FastDateParser r3, java.util.Calendar r4, java.lang.String r5, java.text.ParsePosition r6, int r7) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.getIndex()
                int r1 = r5.length()
                if (r7 != 0) goto L23
            Lf:
                if (r0 >= r1) goto L1f
                char r7 = r5.charAt(r0)
                boolean r7 = java.lang.Character.isWhitespace(r7)
                if (r7 != 0) goto L1c
                goto L1f
            L1c:
                int r0 = r0 + 1
                goto Lf
            L1f:
                r6.setIndex(r0)
                goto L27
            L23:
                int r7 = r7 + r0
                if (r1 <= r7) goto L27
                r1 = r7
            L27:
                if (r0 >= r1) goto L37
                char r7 = r5.charAt(r0)
                boolean r7 = java.lang.Character.isDigit(r7)
                if (r7 != 0) goto L34
                goto L37
            L34:
                int r0 = r0 + 1
                goto L27
            L37:
                int r7 = r6.getIndex()
                if (r7 != r0) goto L42
                r6.setErrorIndex(r0)
                r3 = 0
                return r3
            L42:
                int r7 = r6.getIndex()
                java.lang.String r5 = r5.substring(r7, r0)
                int r5 = java.lang.Integer.parseInt(r5)
                r6.setIndex(r0)
                int r6 = r2.field
                int r3 = r2.modify(r3, r5)
                r4.set(r6, r3)
                r3 = 1
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.NumberStrategy.parse(org.apache.commons.lang3.time.FastDateParser, java.util.Calendar, java.lang.String, java.text.ParsePosition, int):boolean");
        }
    }

    static class TimeZoneStrategy extends PatternStrategy {
        private static final String GMT_OPTION = "GMT[+-]\\d{1,2}:\\d{2}";
        private static final int ID = 0;
        private static final String RFC_822_TIME_ZONE = "[+-]\\d{4}";
        private final Locale locale;
        private final Map<String, TzInfo> tzNames;

        private static class TzInfo {
            int dstOffset;
            TimeZone zone;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            TzInfo(java.util.TimeZone r2, boolean r3) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r1.<init>()
                    r1.zone = r2
                    if (r3 == 0) goto L11
                    int r2 = r2.getDSTSavings()
                    goto L12
                L11:
                    r2 = 0
                L12:
                    r1.dstOffset = r2
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.TimeZoneStrategy.TzInfo.<init>(java.util.TimeZone, boolean):void");
            }
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TimeZoneStrategy(java.util.Locale r15) {
            /*
                r14 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r14.<init>(r0)
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r14.tzNames = r0
                r14.locale = r15
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "((?iu)[+-]\\d{4}|GMT[+-]\\d{1,2}:\\d{2}"
                r0.append(r1)
                java.util.TreeSet r1 = new java.util.TreeSet
                java.util.Comparator r2 = org.apache.commons.lang3.time.FastDateParser.access$800()
                r1.<init>(r2)
                java.text.DateFormatSymbols r2 = java.text.DateFormatSymbols.getInstance(r15)
                java.lang.String[][] r2 = r2.getZoneStrings()
                int r3 = r2.length
                r4 = 0
                r5 = r4
            L30:
                if (r5 >= r3) goto L75
                r6 = r2[r5]
                r7 = r6[r4]
                java.lang.String r8 = "GMT"
                boolean r8 = r7.equalsIgnoreCase(r8)
                if (r8 == 0) goto L3f
                goto L72
            L3f:
                java.util.TimeZone r7 = java.util.TimeZone.getTimeZone(r7)
                org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo r8 = new org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo
                r8.<init>(r7, r4)
                r9 = 1
                r11 = r8
                r10 = r9
            L4b:
                int r12 = r6.length
                if (r10 >= r12) goto L72
                r12 = 3
                if (r10 == r12) goto L57
                r12 = 5
                if (r10 == r12) goto L55
                goto L5c
            L55:
                r11 = r8
                goto L5c
            L57:
                org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo r11 = new org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo
                r11.<init>(r7, r9)
            L5c:
                r12 = r6[r10]
                if (r12 == 0) goto L6f
                java.lang.String r12 = r12.toLowerCase(r15)
                boolean r13 = r1.add(r12)
                if (r13 == 0) goto L6f
                java.util.Map<java.lang.String, org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo> r13 = r14.tzNames
                r13.put(r12, r11)
            L6f:
                int r10 = r10 + 1
                goto L4b
            L72:
                int r5 = r5 + 1
                goto L30
            L75:
                java.util.Iterator r15 = r1.iterator()
            L79:
                boolean r1 = r15.hasNext()
                if (r1 == 0) goto L8f
                java.lang.Object r1 = r15.next()
                java.lang.String r1 = (java.lang.String) r1
                r2 = 124(0x7c, float:1.74E-43)
                java.lang.StringBuilder r2 = r0.append(r2)
                org.apache.commons.lang3.time.FastDateParser.access$900(r2, r1)
                goto L79
            L8f:
                java.lang.String r15 = ")"
                r0.append(r15)
                r14.createPattern(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.TimeZoneStrategy.<init>(java.util.Locale):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        void setCalendar(org.apache.commons.lang3.time.FastDateParser r2, java.util.Calendar r3, java.lang.String r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.TimeZone r2 = org.apache.commons.lang3.time.FastTimeZone.getGmtTimeZone(r4)
                if (r2 == 0) goto Lf
                r3.setTimeZone(r2)
                goto L4d
            Lf:
                java.util.Locale r2 = r1.locale
                java.lang.String r2 = r4.toLowerCase(r2)
                java.util.Map<java.lang.String, org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo> r4 = r1.tzNames
                java.lang.Object r4 = r4.get(r2)
                org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo r4 = (org.apache.commons.lang3.time.FastDateParser.TimeZoneStrategy.TzInfo) r4
                if (r4 != 0) goto L3b
                java.util.Map<java.lang.String, org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo> r4 = r1.tzNames
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r2 = r0.append(r2)
                r0 = 46
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r2 = r2.toString()
                java.lang.Object r2 = r4.get(r2)
                r4 = r2
                org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo r4 = (org.apache.commons.lang3.time.FastDateParser.TimeZoneStrategy.TzInfo) r4
            L3b:
                r2 = 16
                int r0 = r4.dstOffset
                r3.set(r2, r0)
                java.util.TimeZone r2 = r4.zone
                int r2 = r2.getRawOffset()
                r4 = 15
                r3.set(r4, r2)
            L4d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.TimeZoneStrategy.setCalendar(org.apache.commons.lang3.time.FastDateParser, java.util.Calendar, java.lang.String):void");
        }
    }

    private static class ISO8601TimeZoneStrategy extends PatternStrategy {
        private static final Strategy ISO_8601_1_STRATEGY;
        private static final Strategy ISO_8601_2_STRATEGY;
        private static final Strategy ISO_8601_3_STRATEGY;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ org.apache.commons.lang3.time.FastDateParser.Strategy access$400() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.apache.commons.lang3.time.FastDateParser$Strategy r0 = org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.ISO_8601_3_STRATEGY
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.access$400():org.apache.commons.lang3.time.FastDateParser$Strategy");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ISO8601TimeZoneStrategy(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.<init>(r0)
                r1.createPattern(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.<init>(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        void setCalendar(org.apache.commons.lang3.time.FastDateParser r2, java.util.Calendar r3, java.lang.String r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.TimeZone r2 = org.apache.commons.lang3.time.FastTimeZone.getGmtTimeZone(r4)
                r3.setTimeZone(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.setCalendar(org.apache.commons.lang3.time.FastDateParser, java.util.Calendar, java.lang.String):void");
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
                org.apache.commons.lang3.time.FastDateParser$ISO8601TimeZoneStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$ISO8601TimeZoneStrategy
                java.lang.String r1 = "(Z|(?:[+-]\\d{2}))"
                r0.<init>(r1)
                org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.ISO_8601_1_STRATEGY = r0
                org.apache.commons.lang3.time.FastDateParser$ISO8601TimeZoneStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$ISO8601TimeZoneStrategy
                java.lang.String r1 = "(Z|(?:[+-]\\d{2}\\d{2}))"
                r0.<init>(r1)
                org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.ISO_8601_2_STRATEGY = r0
                org.apache.commons.lang3.time.FastDateParser$ISO8601TimeZoneStrategy r0 = new org.apache.commons.lang3.time.FastDateParser$ISO8601TimeZoneStrategy
                java.lang.String r1 = "(Z|(?:[+-]\\d{2}(?::)\\d{2}))"
                r0.<init>(r1)
                org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.ISO_8601_3_STRATEGY = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static org.apache.commons.lang3.time.FastDateParser.Strategy getStrategy(int r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r1 == r0) goto L1c
                r0 = 2
                if (r1 == r0) goto L19
                r0 = 3
                if (r1 != r0) goto L11
                org.apache.commons.lang3.time.FastDateParser$Strategy r1 = org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.ISO_8601_3_STRATEGY
                return r1
            L11:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "invalid number of X"
                r1.<init>(r0)
                throw r1
            L19:
                org.apache.commons.lang3.time.FastDateParser$Strategy r1 = org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.ISO_8601_2_STRATEGY
                return r1
            L1c:
                org.apache.commons.lang3.time.FastDateParser$Strategy r1 = org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.ISO_8601_1_STRATEGY
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.ISO8601TimeZoneStrategy.getStrategy(int):org.apache.commons.lang3.time.FastDateParser$Strategy");
        }
    }
}
