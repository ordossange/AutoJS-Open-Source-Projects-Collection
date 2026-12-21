package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.MetadataRepo;

/* JADX INFO: loaded from: classes.dex */
final class EmojiProcessor {
    private static final int ACTION_ADVANCE_BOTH = 1;
    private static final int ACTION_ADVANCE_END = 2;
    private static final int ACTION_FLUSH = 3;
    private final int[] mEmojiAsDefaultStyleExceptions;
    private EmojiCompat.GlyphChecker mGlyphChecker;
    private final MetadataRepo mMetadataRepo;
    private final EmojiCompat.SpanFactory mSpanFactory;
    private final boolean mUseEmojiAsDefaultStyle;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean hasInvalidSelection(int r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r1 == r0) goto Lf
            if (r2 == r0) goto Lf
            if (r1 == r2) goto Ld
            goto Lf
        Ld:
            r1 = 0
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.hasInvalidSelection(int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    EmojiProcessor(androidx.emoji2.text.MetadataRepo r2, androidx.emoji2.text.EmojiCompat.SpanFactory r3, androidx.emoji2.text.EmojiCompat.GlyphChecker r4, boolean r5, int[] r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mSpanFactory = r3
            r1.mMetadataRepo = r2
            r1.mGlyphChecker = r4
            r1.mUseEmojiAsDefaultStyle = r5
            r1.mEmojiAsDefaultStyleExceptions = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.<init>(androidx.emoji2.text.MetadataRepo, androidx.emoji2.text.EmojiCompat$SpanFactory, androidx.emoji2.text.EmojiCompat$GlyphChecker, boolean, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getEmojiMatch(java.lang.CharSequence r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.MetadataRepo r0 = r1.mMetadataRepo
            int r0 = r0.getMetadataVersion()
            int r2 = r1.getEmojiMatch(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.getEmojiMatch(java.lang.CharSequence):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getEmojiMatch(java.lang.CharSequence r12, int r13) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.EmojiProcessor$ProcessorSm r0 = new androidx.emoji2.text.EmojiProcessor$ProcessorSm
            androidx.emoji2.text.MetadataRepo r1 = r11.mMetadataRepo
            androidx.emoji2.text.MetadataRepo$Node r1 = r1.getRootNode()
            boolean r2 = r11.mUseEmojiAsDefaultStyle
            int[] r3 = r11.mEmojiAsDefaultStyleExceptions
            r0.<init>(r1, r2, r3)
            int r1 = r12.length()
            r2 = 0
            r3 = r2
            r4 = r3
            r5 = r4
        L1c:
            r6 = 2
            r7 = 1
            if (r3 >= r1) goto L58
            int r8 = java.lang.Character.codePointAt(r12, r3)
            int r9 = r0.check(r8)
            androidx.emoji2.text.EmojiMetadata r10 = r0.getCurrentMetadata()
            if (r9 == r7) goto L47
            if (r9 == r6) goto L41
            r6 = 3
            if (r9 == r6) goto L34
            goto L4d
        L34:
            androidx.emoji2.text.EmojiMetadata r10 = r0.getFlushMetadata()
            short r6 = r10.getCompatAdded()
            if (r6 > r13) goto L4d
            int r4 = r4 + 1
            goto L4d
        L41:
            int r6 = java.lang.Character.charCount(r8)
            int r3 = r3 + r6
            goto L4d
        L47:
            int r5 = java.lang.Character.charCount(r8)
            int r3 = r3 + r5
            r5 = r2
        L4d:
            if (r10 == 0) goto L1c
            short r6 = r10.getCompatAdded()
            if (r6 > r13) goto L1c
            int r5 = r5 + 1
            goto L1c
        L58:
            if (r4 == 0) goto L5b
            return r6
        L5b:
            boolean r12 = r0.isInFlushableState()
            if (r12 == 0) goto L6c
            androidx.emoji2.text.EmojiMetadata r12 = r0.getCurrentMetadata()
            short r12 = r12.getCompatAdded()
            if (r12 > r13) goto L6c
            return r7
        L6c:
            if (r5 != 0) goto L6f
            return r2
        L6f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.getEmojiMatch(java.lang.CharSequence, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.CharSequence process(java.lang.CharSequence r10, int r11, int r12, int r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.process(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean handleOnKeyDown(android.text.Editable r3, int r4, android.view.KeyEvent r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 67
            r1 = 1
            r2 = 0
            if (r4 == r0) goto L16
            r0 = 112(0x70, float:1.57E-43)
            if (r4 == r0) goto L11
            r4 = r2
            goto L1a
        L11:
            boolean r4 = delete(r3, r5, r1)
            goto L1a
        L16:
            boolean r4 = delete(r3, r5, r2)
        L1a:
            if (r4 == 0) goto L20
            android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(r3)
            return r1
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.handleOnKeyDown(android.text.Editable, int, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean delete(android.text.Editable r6, android.view.KeyEvent r7, boolean r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r7 = hasModifiers(r7)
            r0 = 0
            if (r7 == 0) goto Ld
            return r0
        Ld:
            int r7 = android.text.Selection.getSelectionStart(r6)
            int r1 = android.text.Selection.getSelectionEnd(r6)
            boolean r2 = hasInvalidSelection(r7, r1)
            if (r2 == 0) goto L1c
            return r0
        L1c:
            java.lang.Class<androidx.emoji2.text.EmojiSpan> r2 = androidx.emoji2.text.EmojiSpan.class
            java.lang.Object[] r1 = r6.getSpans(r7, r1, r2)
            androidx.emoji2.text.EmojiSpan[] r1 = (androidx.emoji2.text.EmojiSpan[]) r1
            if (r1 == 0) goto L4b
            int r2 = r1.length
            if (r2 <= 0) goto L4b
            int r2 = r1.length
            r3 = r0
        L2b:
            if (r3 >= r2) goto L4b
            r4 = r1[r3]
            int r5 = r6.getSpanStart(r4)
            int r4 = r6.getSpanEnd(r4)
            if (r8 == 0) goto L3b
            if (r5 == r7) goto L43
        L3b:
            if (r8 != 0) goto L3f
            if (r4 == r7) goto L43
        L3f:
            if (r7 <= r5) goto L48
            if (r7 >= r4) goto L48
        L43:
            r6.delete(r5, r4)
            r6 = 1
            return r6
        L48:
            int r3 = r3 + 1
            goto L2b
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.delete(android.text.Editable, android.view.KeyEvent, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean handleDeleteSurroundingText(android.view.inputmethod.InputConnection r5, android.text.Editable r6, int r7, int r8, boolean r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 == 0) goto L84
            if (r5 != 0) goto Lc
            goto L84
        Lc:
            if (r7 < 0) goto L84
            if (r8 >= 0) goto L12
            goto L84
        L12:
            int r1 = android.text.Selection.getSelectionStart(r6)
            int r2 = android.text.Selection.getSelectionEnd(r6)
            boolean r3 = hasInvalidSelection(r1, r2)
            if (r3 == 0) goto L21
            return r0
        L21:
            if (r9 == 0) goto L39
            int r7 = java.lang.Math.max(r7, r0)
            int r7 = androidx.emoji2.text.EmojiProcessor.CodepointIndexFinder.findIndexBackward(r6, r1, r7)
            int r8 = java.lang.Math.max(r8, r0)
            int r8 = androidx.emoji2.text.EmojiProcessor.CodepointIndexFinder.findIndexForward(r6, r2, r8)
            r9 = -1
            if (r7 == r9) goto L38
            if (r8 != r9) goto L47
        L38:
            return r0
        L39:
            int r1 = r1 - r7
            int r7 = java.lang.Math.max(r1, r0)
            int r2 = r2 + r8
            int r8 = r6.length()
            int r8 = java.lang.Math.min(r2, r8)
        L47:
            java.lang.Class<androidx.emoji2.text.EmojiSpan> r9 = androidx.emoji2.text.EmojiSpan.class
            java.lang.Object[] r9 = r6.getSpans(r7, r8, r9)
            androidx.emoji2.text.EmojiSpan[] r9 = (androidx.emoji2.text.EmojiSpan[]) r9
            if (r9 == 0) goto L84
            int r1 = r9.length
            if (r1 <= 0) goto L84
            int r1 = r9.length
            r2 = r0
        L56:
            if (r2 >= r1) goto L6d
            r3 = r9[r2]
            int r4 = r6.getSpanStart(r3)
            int r3 = r6.getSpanEnd(r3)
            int r7 = java.lang.Math.min(r4, r7)
            int r8 = java.lang.Math.max(r3, r8)
            int r2 = r2 + 1
            goto L56
        L6d:
            int r7 = java.lang.Math.max(r7, r0)
            int r9 = r6.length()
            int r8 = java.lang.Math.min(r8, r9)
            r5.beginBatchEdit()
            r6.delete(r7, r8)
            r5.endBatchEdit()
            r5 = 1
            return r5
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.handleDeleteSurroundingText(android.view.inputmethod.InputConnection, android.text.Editable, int, int, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean hasModifiers(android.view.KeyEvent r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.getMetaState()
            boolean r1 = android.view.KeyEvent.metaStateHasNoModifiers(r1)
            r1 = r1 ^ 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.hasModifiers(android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addEmoji(android.text.Spannable r2, androidx.emoji2.text.EmojiMetadata r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.EmojiCompat$SpanFactory r0 = r1.mSpanFactory
            androidx.emoji2.text.EmojiSpan r3 = r0.createSpan(r3)
            r0 = 33
            r2.setSpan(r3, r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.addEmoji(android.text.Spannable, androidx.emoji2.text.EmojiMetadata, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean hasGlyph(java.lang.CharSequence r3, int r4, int r5, androidx.emoji2.text.EmojiMetadata r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getHasGlyph()
            if (r0 != 0) goto L18
            androidx.emoji2.text.EmojiCompat$GlyphChecker r0 = r2.mGlyphChecker
            short r1 = r6.getSdkAdded()
            boolean r3 = r0.hasGlyph(r3, r4, r5, r1)
            r6.setHasGlyph(r3)
        L18:
            int r3 = r6.getHasGlyph()
            r4 = 2
            if (r3 != r4) goto L21
            r3 = 1
            goto L22
        L21:
            r3 = 0
        L22:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.hasGlyph(java.lang.CharSequence, int, int, androidx.emoji2.text.EmojiMetadata):boolean");
    }

    static final class ProcessorSm {
        private static final int STATE_DEFAULT = 1;
        private static final int STATE_WALKING = 2;
        private int mCurrentDepth;
        private MetadataRepo.Node mCurrentNode;
        private final int[] mEmojiAsDefaultStyleExceptions;
        private MetadataRepo.Node mFlushNode;
        private int mLastCodepoint;
        private final MetadataRepo.Node mRootNode;
        private int mState;
        private final boolean mUseEmojiAsDefaultStyle;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static boolean isEmojiStyle(int r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 65039(0xfe0f, float:9.1139E-41)
                if (r1 != r0) goto Lc
                r1 = 1
                goto Ld
            Lc:
                r1 = 0
            Ld:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.isEmojiStyle(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static boolean isTextStyle(int r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 65038(0xfe0e, float:9.1138E-41)
                if (r1 != r0) goto Lc
                r1 = 1
                goto Ld
            Lc:
                r1 = 0
            Ld:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.isTextStyle(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ProcessorSm(androidx.emoji2.text.MetadataRepo.Node r2, boolean r3, int[] r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 1
                r1.mState = r0
                r1.mRootNode = r2
                r1.mCurrentNode = r2
                r1.mUseEmojiAsDefaultStyle = r3
                r1.mEmojiAsDefaultStyleExceptions = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.<init>(androidx.emoji2.text.MetadataRepo$Node, boolean, int[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int check(int r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.MetadataRepo$Node r0 = r4.mCurrentNode
                androidx.emoji2.text.MetadataRepo$Node r0 = r0.get(r5)
                int r1 = r4.mState
                r2 = 1
                r3 = 2
                if (r1 == r3) goto L1f
                if (r0 != 0) goto L18
                int r3 = r4.reset()
                goto L67
            L18:
                r4.mState = r3
                r4.mCurrentNode = r0
                r4.mCurrentDepth = r2
                goto L67
            L1f:
                if (r0 == 0) goto L29
                r4.mCurrentNode = r0
                int r0 = r4.mCurrentDepth
                int r0 = r0 + r2
                r4.mCurrentDepth = r0
                goto L67
            L29:
                boolean r0 = isTextStyle(r5)
                if (r0 == 0) goto L34
                int r3 = r4.reset()
                goto L67
            L34:
                boolean r0 = isEmojiStyle(r5)
                if (r0 == 0) goto L3b
                goto L67
            L3b:
                androidx.emoji2.text.MetadataRepo$Node r0 = r4.mCurrentNode
                androidx.emoji2.text.EmojiMetadata r0 = r0.getData()
                if (r0 == 0) goto L63
                int r0 = r4.mCurrentDepth
                r3 = 3
                if (r0 != r2) goto L5b
                boolean r0 = r4.shouldUseEmojiPresentationStyleForSingleCodepoint()
                if (r0 == 0) goto L56
                androidx.emoji2.text.MetadataRepo$Node r0 = r4.mCurrentNode
                r4.mFlushNode = r0
                r4.reset()
                goto L67
            L56:
                int r3 = r4.reset()
                goto L67
            L5b:
                androidx.emoji2.text.MetadataRepo$Node r0 = r4.mCurrentNode
                r4.mFlushNode = r0
                r4.reset()
                goto L67
            L63:
                int r3 = r4.reset()
            L67:
                r4.mLastCodepoint = r5
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.check(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int reset() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r2.mState = r0
                androidx.emoji2.text.MetadataRepo$Node r1 = r2.mRootNode
                r2.mCurrentNode = r1
                r1 = 0
                r2.mCurrentDepth = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.reset():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        androidx.emoji2.text.EmojiMetadata getFlushMetadata() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.MetadataRepo$Node r0 = r1.mFlushNode
                androidx.emoji2.text.EmojiMetadata r0 = r0.getData()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.getFlushMetadata():androidx.emoji2.text.EmojiMetadata");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        androidx.emoji2.text.EmojiMetadata getCurrentMetadata() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.MetadataRepo$Node r0 = r1.mCurrentNode
                androidx.emoji2.text.EmojiMetadata r0 = r0.getData()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.getCurrentMetadata():androidx.emoji2.text.EmojiMetadata");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean isInFlushableState() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.mState
                r1 = 2
                if (r0 != r1) goto L1e
                androidx.emoji2.text.MetadataRepo$Node r0 = r2.mCurrentNode
                androidx.emoji2.text.EmojiMetadata r0 = r0.getData()
                if (r0 == 0) goto L1e
                int r0 = r2.mCurrentDepth
                r1 = 1
                if (r0 > r1) goto L1f
                boolean r0 = r2.shouldUseEmojiPresentationStyleForSingleCodepoint()
                if (r0 == 0) goto L1e
                goto L1f
            L1e:
                r1 = 0
            L1f:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.isInFlushableState():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.MetadataRepo$Node r0 = r4.mCurrentNode
                androidx.emoji2.text.EmojiMetadata r0 = r0.getData()
                boolean r0 = r0.isDefaultEmoji()
                r1 = 1
                if (r0 == 0) goto L13
                return r1
            L13:
                int r0 = r4.mLastCodepoint
                boolean r0 = isEmojiStyle(r0)
                if (r0 == 0) goto L1c
                return r1
            L1c:
                boolean r0 = r4.mUseEmojiAsDefaultStyle
                r2 = 0
                if (r0 == 0) goto L39
                int[] r0 = r4.mEmojiAsDefaultStyleExceptions
                if (r0 != 0) goto L26
                return r1
            L26:
                androidx.emoji2.text.MetadataRepo$Node r0 = r4.mCurrentNode
                androidx.emoji2.text.EmojiMetadata r0 = r0.getData()
                int r0 = r0.getCodepointAt(r2)
                int[] r3 = r4.mEmojiAsDefaultStyleExceptions
                int r0 = java.util.Arrays.binarySearch(r3, r0)
                if (r0 >= 0) goto L39
                return r1
            L39:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.shouldUseEmojiPresentationStyleForSingleCodepoint():boolean");
        }
    }

    private static final class CodepointIndexFinder {
        private static final int INVALID_INDEX = -1;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private CodepointIndexFinder() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.CodepointIndexFinder.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int findIndexBackward(java.lang.CharSequence r5, int r6, int r7) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.length()
                r1 = -1
                if (r6 < 0) goto L41
                if (r0 >= r6) goto Lf
                goto L41
            Lf:
                if (r7 >= 0) goto L12
                return r1
            L12:
                r0 = 0
            L13:
                r2 = r0
            L14:
                if (r7 != 0) goto L17
                return r6
            L17:
                int r6 = r6 + (-1)
                if (r6 >= 0) goto L1f
                if (r2 == 0) goto L1e
                return r1
            L1e:
                return r0
            L1f:
                char r3 = r5.charAt(r6)
                if (r2 == 0) goto L2f
                boolean r2 = java.lang.Character.isHighSurrogate(r3)
                if (r2 != 0) goto L2c
                return r1
            L2c:
                int r7 = r7 + (-1)
                goto L13
            L2f:
                boolean r4 = java.lang.Character.isSurrogate(r3)
                if (r4 != 0) goto L38
                int r7 = r7 + (-1)
                goto L14
            L38:
                boolean r2 = java.lang.Character.isHighSurrogate(r3)
                if (r2 == 0) goto L3f
                return r1
            L3f:
                r2 = 1
                goto L14
            L41:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.CodepointIndexFinder.findIndexBackward(java.lang.CharSequence, int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int findIndexForward(java.lang.CharSequence r6, int r7, int r8) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.length()
                r1 = -1
                if (r7 < 0) goto L45
                if (r0 >= r7) goto Lf
                goto L45
            Lf:
                if (r8 >= 0) goto L12
                return r1
            L12:
                r2 = 0
            L13:
                r3 = r2
            L14:
                if (r8 != 0) goto L17
                return r7
            L17:
                if (r7 < r0) goto L1d
                if (r3 == 0) goto L1c
                return r1
            L1c:
                return r0
            L1d:
                char r4 = r6.charAt(r7)
                if (r3 == 0) goto L2f
                boolean r3 = java.lang.Character.isLowSurrogate(r4)
                if (r3 != 0) goto L2a
                return r1
            L2a:
                int r8 = r8 + (-1)
                int r7 = r7 + 1
                goto L13
            L2f:
                boolean r5 = java.lang.Character.isSurrogate(r4)
                if (r5 != 0) goto L3a
                int r8 = r8 + (-1)
                int r7 = r7 + 1
                goto L14
            L3a:
                boolean r3 = java.lang.Character.isLowSurrogate(r4)
                if (r3 == 0) goto L41
                return r1
            L41:
                int r7 = r7 + 1
                r3 = 1
                goto L14
            L45:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.CodepointIndexFinder.findIndexForward(java.lang.CharSequence, int, int):int");
        }
    }
}
