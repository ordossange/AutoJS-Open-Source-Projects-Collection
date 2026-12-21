package androidx.core.text.util;

import android.text.style.URLSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class LinkifyCompat {
    private static final Comparator<LinkSpec> COMPARATOR;
    private static final String[] EMPTY_STRING;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LinkifyMask {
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
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            androidx.core.text.util.LinkifyCompat.EMPTY_STRING = r0
            androidx.core.text.util.LinkifyCompat$$ExternalSyntheticLambda0 r0 = new androidx.core.text.util.LinkifyCompat$$ExternalSyntheticLambda0
            r0.<init>()
            androidx.core.text.util.LinkifyCompat.COMPARATOR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int lambda$static$0(androidx.core.text.util.LinkifyCompat.LinkSpec r2, androidx.core.text.util.LinkifyCompat.LinkSpec r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.start
            int r1 = r3.start
            if (r0 >= r1) goto Ld
            r2 = -1
            return r2
        Ld:
            int r0 = r2.start
            int r1 = r3.start
            if (r0 <= r1) goto L15
            r2 = 1
            return r2
        L15:
            int r3 = r3.end
            int r2 = r2.end
            int r2 = java.lang.Integer.compare(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.lambda$static$0(androidx.core.text.util.LinkifyCompat$LinkSpec, androidx.core.text.util.LinkifyCompat$LinkSpec):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean addLinks(android.text.Spannable r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = shouldAddLinksFallbackToFramework()
            if (r0 == 0) goto L10
            boolean r10 = android.text.util.Linkify.addLinks(r10, r11)
            return r10
        L10:
            r0 = 0
            if (r11 != 0) goto L14
            return r0
        L14:
            int r1 = r10.length()
            java.lang.Class<android.text.style.URLSpan> r2 = android.text.style.URLSpan.class
            java.lang.Object[] r1 = r10.getSpans(r0, r1, r2)
            android.text.style.URLSpan[] r1 = (android.text.style.URLSpan[]) r1
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
        L23:
            if (r2 < 0) goto L2d
            r4 = r1[r2]
            r10.removeSpan(r4)
            int r2 = r2 + (-1)
            goto L23
        L2d:
            r1 = r11 & 4
            if (r1 == 0) goto L35
            r1 = 4
            android.text.util.Linkify.addLinks(r10, r1)
        L35:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = r11 & 1
            if (r2 == 0) goto L58
            java.util.regex.Pattern r6 = androidx.core.util.PatternsCompat.AUTOLINK_WEB_URL
            r2 = 3
            java.lang.String[] r7 = new java.lang.String[r2]
            java.lang.String r2 = "http://"
            r7[r0] = r2
            java.lang.String r2 = "https://"
            r7[r3] = r2
            java.lang.String r2 = "rtsp://"
            r4 = 2
            r7[r4] = r2
            android.text.util.Linkify$MatchFilter r8 = android.text.util.Linkify.sUrlMatchFilter
            r9 = 0
            r4 = r1
            r5 = r10
            gatherLinks(r4, r5, r6, r7, r8, r9)
        L58:
            r2 = r11 & 2
            if (r2 == 0) goto L6b
            java.util.regex.Pattern r6 = androidx.core.util.PatternsCompat.AUTOLINK_EMAIL_ADDRESS
            java.lang.String[] r7 = new java.lang.String[r3]
            java.lang.String r2 = "mailto:"
            r7[r0] = r2
            r8 = 0
            r9 = 0
            r4 = r1
            r5 = r10
            gatherLinks(r4, r5, r6, r7, r8, r9)
        L6b:
            r11 = r11 & 8
            if (r11 == 0) goto L72
            gatherMapLinks(r1, r10)
        L72:
            pruneOverlaps(r1, r10)
            int r11 = r1.size()
            if (r11 != 0) goto L7c
            return r0
        L7c:
            java.util.Iterator r11 = r1.iterator()
        L80:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r11.next()
            androidx.core.text.util.LinkifyCompat$LinkSpec r0 = (androidx.core.text.util.LinkifyCompat.LinkSpec) r0
            android.text.style.URLSpan r1 = r0.frameworkAddedSpan
            if (r1 != 0) goto L80
            java.lang.String r1 = r0.url
            int r2 = r0.start
            int r0 = r0.end
            applyLink(r1, r2, r0, r10)
            goto L80
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinks(android.text.Spannable, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean addLinks(android.widget.TextView r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = shouldAddLinksFallbackToFramework()
            if (r0 == 0) goto L10
            boolean r4 = android.text.util.Linkify.addLinks(r4, r5)
            return r4
        L10:
            r0 = 0
            if (r5 != 0) goto L14
            return r0
        L14:
            java.lang.CharSequence r1 = r4.getText()
            boolean r2 = r1 instanceof android.text.Spannable
            r3 = 1
            if (r2 == 0) goto L29
            android.text.Spannable r1 = (android.text.Spannable) r1
            boolean r5 = addLinks(r1, r5)
            if (r5 == 0) goto L3a
            addLinkMovementMethod(r4)
            return r3
        L29:
            android.text.SpannableString r1 = android.text.SpannableString.valueOf(r1)
            boolean r5 = addLinks(r1, r5)
            if (r5 == 0) goto L3a
            addLinkMovementMethod(r4)
            r4.setText(r1)
            return r3
        L3a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinks(android.widget.TextView, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void addLinks(android.widget.TextView r7, java.util.regex.Pattern r8, java.lang.String r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = shouldAddLinksFallbackToFramework()
            if (r0 == 0) goto Lf
            android.text.util.Linkify.addLinks(r7, r8, r9)
            return
        Lf:
            r5 = 0
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            addLinks(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinks(android.widget.TextView, java.util.regex.Pattern, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void addLinks(android.widget.TextView r7, java.util.regex.Pattern r8, java.lang.String r9, android.text.util.Linkify.MatchFilter r10, android.text.util.Linkify.TransformFilter r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = shouldAddLinksFallbackToFramework()
            if (r0 == 0) goto Lf
            android.text.util.Linkify.addLinks(r7, r8, r9, r10, r11)
            return
        Lf:
            r4 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            addLinks(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinks(android.widget.TextView, java.util.regex.Pattern, java.lang.String, android.text.util.Linkify$MatchFilter, android.text.util.Linkify$TransformFilter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void addLinks(android.widget.TextView r7, java.util.regex.Pattern r8, java.lang.String r9, java.lang.String[] r10, android.text.util.Linkify.MatchFilter r11, android.text.util.Linkify.TransformFilter r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = shouldAddLinksFallbackToFramework()
            if (r0 == 0) goto Lf
            androidx.core.text.util.LinkifyCompat.Api24Impl.addLinks(r7, r8, r9, r10, r11, r12)
            return
        Lf:
            java.lang.CharSequence r0 = r7.getText()
            android.text.SpannableString r0 = android.text.SpannableString.valueOf(r0)
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            boolean r8 = addLinks(r1, r2, r3, r4, r5, r6)
            if (r8 == 0) goto L29
            r7.setText(r0)
            addLinkMovementMethod(r7)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinks(android.widget.TextView, java.util.regex.Pattern, java.lang.String, java.lang.String[], android.text.util.Linkify$MatchFilter, android.text.util.Linkify$TransformFilter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean addLinks(android.text.Spannable r6, java.util.regex.Pattern r7, java.lang.String r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = shouldAddLinksFallbackToFramework()
            if (r0 == 0) goto L10
            boolean r6 = android.text.util.Linkify.addLinks(r6, r7, r8)
            return r6
        L10:
            r4 = 0
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            boolean r6 = addLinks(r0, r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinks(android.text.Spannable, java.util.regex.Pattern, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean addLinks(android.text.Spannable r6, java.util.regex.Pattern r7, java.lang.String r8, android.text.util.Linkify.MatchFilter r9, android.text.util.Linkify.TransformFilter r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = shouldAddLinksFallbackToFramework()
            if (r0 == 0) goto L10
            boolean r6 = android.text.util.Linkify.addLinks(r6, r7, r8, r9, r10)
            return r6
        L10:
            r3 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r9
            r5 = r10
            boolean r6 = addLinks(r0, r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinks(android.text.Spannable, java.util.regex.Pattern, java.lang.String, android.text.util.Linkify$MatchFilter, android.text.util.Linkify$TransformFilter):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean addLinks(android.text.Spannable r6, java.util.regex.Pattern r7, java.lang.String r8, java.lang.String[] r9, android.text.util.Linkify.MatchFilter r10, android.text.util.Linkify.TransformFilter r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = shouldAddLinksFallbackToFramework()
            if (r0 == 0) goto L10
            boolean r6 = androidx.core.text.util.LinkifyCompat.Api24Impl.addLinks(r6, r7, r8, r9, r10, r11)
            return r6
        L10:
            java.lang.String r0 = ""
            if (r8 != 0) goto L15
            r8 = r0
        L15:
            r1 = 1
            if (r9 == 0) goto L1b
            int r2 = r9.length
            if (r2 >= r1) goto L1d
        L1b:
            java.lang.String[] r9 = androidx.core.text.util.LinkifyCompat.EMPTY_STRING
        L1d:
            int r2 = r9.length
            int r2 = r2 + r1
            java.lang.String[] r2 = new java.lang.String[r2]
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r8 = r8.toLowerCase(r3)
            r3 = 0
            r2[r3] = r8
            r8 = r3
        L2b:
            int r4 = r9.length
            if (r8 >= r4) goto L3f
            r4 = r9[r8]
            int r8 = r8 + 1
            if (r4 != 0) goto L36
            r4 = r0
            goto L3c
        L36:
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r5)
        L3c:
            r2[r8] = r4
            goto L2b
        L3f:
            java.util.regex.Matcher r7 = r7.matcher(r6)
            r8 = r3
        L44:
            boolean r9 = r7.find()
            if (r9 == 0) goto L6b
            int r9 = r7.start()
            int r0 = r7.end()
            java.lang.String r4 = r7.group(r3)
            if (r10 == 0) goto L5d
            boolean r5 = r10.acceptMatch(r6, r9, r0)
            goto L5e
        L5d:
            r5 = r1
        L5e:
            if (r5 == 0) goto L44
            if (r4 == 0) goto L44
            java.lang.String r8 = makeUrl(r4, r2, r7, r11)
            applyLink(r8, r9, r0, r6)
            r8 = r1
            goto L44
        L6b:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinks(android.text.Spannable, java.util.regex.Pattern, java.lang.String, java.lang.String[], android.text.util.Linkify$MatchFilter, android.text.util.Linkify$TransformFilter):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean shouldAddLinksFallbackToFramework() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void addLinkMovementMethod(android.widget.TextView r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.method.MovementMethod r0 = r1.getMovementMethod()
            boolean r0 = r0 instanceof android.text.method.LinkMovementMethod
            if (r0 != 0) goto L1a
            boolean r0 = r1.getLinksClickable()
            if (r0 == 0) goto L1a
            android.text.method.MovementMethod r0 = android.text.method.LinkMovementMethod.getInstance()
            r1.setMovementMethod(r0)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.addLinkMovementMethod(android.widget.TextView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String makeUrl(java.lang.String r8, java.lang.String[] r9, java.util.regex.Matcher r10, android.text.util.Linkify.TransformFilter r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r11 == 0) goto Lb
            java.lang.String r8 = r11.transformUrl(r10, r8)
        Lb:
            int r10 = r9.length
            r11 = 0
            r6 = r11
        Le:
            if (r6 >= r10) goto L4e
            r7 = r9[r6]
            r4 = 0
            int r5 = r7.length()
            r1 = 1
            r2 = 0
            r0 = r8
            r3 = r7
            boolean r0 = r0.regionMatches(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L4b
            r4 = 0
            int r5 = r7.length()
            r1 = 0
            r2 = 0
            r0 = r8
            r3 = r7
            boolean r10 = r0.regionMatches(r1, r2, r3, r4, r5)
            r0 = 1
            if (r10 != 0) goto L4f
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.StringBuilder r10 = r10.append(r7)
            int r1 = r7.length()
            java.lang.String r8 = r8.substring(r1)
            java.lang.StringBuilder r8 = r10.append(r8)
            java.lang.String r8 = r8.toString()
            goto L4f
        L4b:
            int r6 = r6 + 1
            goto Le
        L4e:
            r0 = r11
        L4f:
            if (r0 != 0) goto L67
            int r10 = r9.length
            if (r10 <= 0) goto L67
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r9 = r9[r11]
            java.lang.StringBuilder r9 = r10.append(r9)
            java.lang.StringBuilder r8 = r9.append(r8)
            java.lang.String r8 = r8.toString()
        L67:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.makeUrl(java.lang.String, java.lang.String[], java.util.regex.Matcher, android.text.util.Linkify$TransformFilter):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void gatherLinks(java.util.ArrayList<androidx.core.text.util.LinkifyCompat.LinkSpec> r4, android.text.Spannable r5, java.util.regex.Pattern r6, java.lang.String[] r7, android.text.util.Linkify.MatchFilter r8, android.text.util.Linkify.TransformFilter r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Matcher r6 = r6.matcher(r5)
        L9:
            boolean r0 = r6.find()
            if (r0 == 0) goto L39
            int r0 = r6.start()
            int r1 = r6.end()
            r2 = 0
            java.lang.String r2 = r6.group(r2)
            if (r8 == 0) goto L24
            boolean r3 = r8.acceptMatch(r5, r0, r1)
            if (r3 == 0) goto L9
        L24:
            if (r2 == 0) goto L9
            androidx.core.text.util.LinkifyCompat$LinkSpec r3 = new androidx.core.text.util.LinkifyCompat$LinkSpec
            r3.<init>()
            java.lang.String r2 = makeUrl(r2, r7, r6, r9)
            r3.url = r2
            r3.start = r0
            r3.end = r1
            r4.add(r3)
            goto L9
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.gatherLinks(java.util.ArrayList, android.text.Spannable, java.util.regex.Pattern, java.lang.String[], android.text.util.Linkify$MatchFilter, android.text.util.Linkify$TransformFilter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void applyLink(java.lang.String r1, int r2, int r3, android.text.Spannable r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.style.URLSpan r0 = new android.text.style.URLSpan
            r0.<init>(r1)
            r1 = 33
            r4.setSpan(r0, r2, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.applyLink(java.lang.String, int, int, android.text.Spannable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void gatherMapLinks(java.util.ArrayList<androidx.core.text.util.LinkifyCompat.LinkSpec> r5, android.text.Spannable r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r6 = r6.toString()
            r0 = 0
        La:
            java.lang.String r1 = findAddress(r6)     // Catch: java.lang.UnsupportedOperationException -> L4a
            if (r1 == 0) goto L4a
            int r2 = r6.indexOf(r1)     // Catch: java.lang.UnsupportedOperationException -> L4a
            if (r2 >= 0) goto L17
            goto L4a
        L17:
            androidx.core.text.util.LinkifyCompat$LinkSpec r3 = new androidx.core.text.util.LinkifyCompat$LinkSpec     // Catch: java.lang.UnsupportedOperationException -> L4a
            r3.<init>()     // Catch: java.lang.UnsupportedOperationException -> L4a
            int r4 = r1.length()     // Catch: java.lang.UnsupportedOperationException -> L4a
            int r4 = r4 + r2
            int r2 = r2 + r0
            r3.start = r2     // Catch: java.lang.UnsupportedOperationException -> L4a
            int r0 = r0 + r4
            r3.end = r0     // Catch: java.lang.UnsupportedOperationException -> L4a
            java.lang.String r6 = r6.substring(r4)     // Catch: java.lang.UnsupportedOperationException -> L4a
            java.lang.String r2 = "UTF-8"
            java.lang.String r1 = java.net.URLEncoder.encode(r1, r2)     // Catch: java.io.UnsupportedEncodingException -> La java.lang.UnsupportedOperationException -> L4a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.UnsupportedOperationException -> L4a
            r2.<init>()     // Catch: java.lang.UnsupportedOperationException -> L4a
            java.lang.String r4 = "geo:0,0?q="
            java.lang.StringBuilder r2 = r2.append(r4)     // Catch: java.lang.UnsupportedOperationException -> L4a
            java.lang.StringBuilder r1 = r2.append(r1)     // Catch: java.lang.UnsupportedOperationException -> L4a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.UnsupportedOperationException -> L4a
            r3.url = r1     // Catch: java.lang.UnsupportedOperationException -> L4a
            r5.add(r3)     // Catch: java.lang.UnsupportedOperationException -> L4a
            goto La
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.gatherMapLinks(java.util.ArrayList, android.text.Spannable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String findAddress(java.lang.String r2) {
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
            java.lang.String r2 = android.webkit.WebView.findAddress(r2)
            return r2
        L10:
            java.lang.String r2 = androidx.core.text.util.FindAddress.findAddress(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.findAddress(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void pruneOverlaps(java.util.ArrayList<androidx.core.text.util.LinkifyCompat.LinkSpec> r9, android.text.Spannable r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r10.length()
            java.lang.Class<android.text.style.URLSpan> r1 = android.text.style.URLSpan.class
            r2 = 0
            java.lang.Object[] r0 = r10.getSpans(r2, r0, r1)
            android.text.style.URLSpan[] r0 = (android.text.style.URLSpan[]) r0
            int r1 = r0.length
            r3 = r2
        L14:
            if (r3 >= r1) goto L31
            r4 = r0[r3]
            androidx.core.text.util.LinkifyCompat$LinkSpec r5 = new androidx.core.text.util.LinkifyCompat$LinkSpec
            r5.<init>()
            r5.frameworkAddedSpan = r4
            int r6 = r10.getSpanStart(r4)
            r5.start = r6
            int r4 = r10.getSpanEnd(r4)
            r5.end = r4
            r9.add(r5)
            int r3 = r3 + 1
            goto L14
        L31:
            java.util.Comparator<androidx.core.text.util.LinkifyCompat$LinkSpec> r0 = androidx.core.text.util.LinkifyCompat.COMPARATOR
            java.util.Collections.sort(r9, r0)
            int r0 = r9.size()
        L3a:
            int r1 = r0 + (-1)
            if (r2 >= r1) goto L94
            java.lang.Object r1 = r9.get(r2)
            androidx.core.text.util.LinkifyCompat$LinkSpec r1 = (androidx.core.text.util.LinkifyCompat.LinkSpec) r1
            int r3 = r2 + 1
            java.lang.Object r4 = r9.get(r3)
            androidx.core.text.util.LinkifyCompat$LinkSpec r4 = (androidx.core.text.util.LinkifyCompat.LinkSpec) r4
            int r5 = r1.start
            int r6 = r4.start
            if (r5 > r6) goto L92
            int r5 = r1.end
            int r6 = r4.start
            if (r5 <= r6) goto L92
            int r5 = r4.end
            int r6 = r1.end
            r7 = -1
            if (r5 > r6) goto L61
        L5f:
            r1 = r3
            goto L7d
        L61:
            int r5 = r1.end
            int r6 = r1.start
            int r5 = r5 - r6
            int r6 = r4.end
            int r8 = r4.start
            int r6 = r6 - r8
            if (r5 <= r6) goto L6e
            goto L5f
        L6e:
            int r5 = r1.end
            int r1 = r1.start
            int r5 = r5 - r1
            int r1 = r4.end
            int r4 = r4.start
            int r1 = r1 - r4
            if (r5 >= r1) goto L7c
            r1 = r2
            goto L7d
        L7c:
            r1 = r7
        L7d:
            if (r1 == r7) goto L92
            java.lang.Object r3 = r9.get(r1)
            androidx.core.text.util.LinkifyCompat$LinkSpec r3 = (androidx.core.text.util.LinkifyCompat.LinkSpec) r3
            android.text.style.URLSpan r3 = r3.frameworkAddedSpan
            if (r3 == 0) goto L8c
            r10.removeSpan(r3)
        L8c:
            r9.remove(r1)
            int r0 = r0 + (-1)
            goto L3a
        L92:
            r2 = r3
            goto L3a
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.pruneOverlaps(java.util.ArrayList, android.text.Spannable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private LinkifyCompat() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.<init>():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class LinkSpec {
        int end;
        URLSpan frameworkAddedSpan;
        int start;
        String url;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LinkSpec() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.LinkSpec.<init>():void");
        }
    }

    static class Api24Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api24Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.Api24Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void addLinks(android.widget.TextView r1, java.util.regex.Pattern r2, java.lang.String r3, java.lang.String[] r4, android.text.util.Linkify.MatchFilter r5, android.text.util.Linkify.TransformFilter r6) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.text.util.Linkify.addLinks(r1, r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.Api24Impl.addLinks(android.widget.TextView, java.util.regex.Pattern, java.lang.String, java.lang.String[], android.text.util.Linkify$MatchFilter, android.text.util.Linkify$TransformFilter):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean addLinks(android.text.Spannable r1, java.util.regex.Pattern r2, java.lang.String r3, java.lang.String[] r4, android.text.util.Linkify.MatchFilter r5, android.text.util.Linkify.TransformFilter r6) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = android.text.util.Linkify.addLinks(r1, r2, r3, r4, r5, r6)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.util.LinkifyCompat.Api24Impl.addLinks(android.text.Spannable, java.util.regex.Pattern, java.lang.String, java.lang.String[], android.text.util.Linkify$MatchFilter, android.text.util.Linkify$TransformFilter):boolean");
        }
    }
}
