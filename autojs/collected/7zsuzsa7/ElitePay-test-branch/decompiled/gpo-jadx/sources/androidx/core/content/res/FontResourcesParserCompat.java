package androidx.core.content.res;

import androidx.core.provider.FontRequest;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class FontResourcesParserCompat {
    private static final int DEFAULT_TIMEOUT_MILLIS = 500;
    public static final int FETCH_STRATEGY_ASYNC = 1;
    public static final int FETCH_STRATEGY_BLOCKING = 0;
    public static final int INFINITE_TIMEOUT_VALUE = -1;
    private static final int ITALIC = 1;
    private static final int NORMAL_WEIGHT = 400;

    public interface FamilyResourceEntry {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FetchStrategy {
    }

    public static final class ProviderResourceEntry implements FamilyResourceEntry {
        private final FontRequest mRequest;
        private final int mStrategy;
        private final String mSystemFontFamilyName;
        private final int mTimeoutMs;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ProviderResourceEntry(androidx.core.provider.FontRequest r2, int r3, int r4, java.lang.String r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mRequest = r2
                r1.mStrategy = r3
                r1.mTimeoutMs = r4
                r1.mSystemFontFamilyName = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry.<init>(androidx.core.provider.FontRequest, int, int, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ProviderResourceEntry(androidx.core.provider.FontRequest r2, int r3, int r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry.<init>(androidx.core.provider.FontRequest, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.provider.FontRequest getRequest() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.provider.FontRequest r0 = r1.mRequest
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry.getRequest():androidx.core.provider.FontRequest");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getFetchStrategy() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mStrategy
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry.getFetchStrategy():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getTimeout() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mTimeoutMs
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry.getTimeout():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String getSystemFontFamilyName() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.mSystemFontFamilyName
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry.getSystemFontFamilyName():java.lang.String");
        }
    }

    public static final class FontFileResourceEntry {
        private final String mFileName;
        private final boolean mItalic;
        private final int mResourceId;
        private final int mTtcIndex;
        private final String mVariationSettings;
        private final int mWeight;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public FontFileResourceEntry(java.lang.String r2, int r3, boolean r4, java.lang.String r5, int r6, int r7) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mFileName = r2
                r1.mWeight = r3
                r1.mItalic = r4
                r1.mVariationSettings = r5
                r1.mTtcIndex = r6
                r1.mResourceId = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry.<init>(java.lang.String, int, boolean, java.lang.String, int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String getFileName() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.mFileName
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry.getFileName():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getWeight() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mWeight
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry.getWeight():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isItalic() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mItalic
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry.isItalic():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String getVariationSettings() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.mVariationSettings
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry.getVariationSettings():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getTtcIndex() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mTtcIndex
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry.getTtcIndex():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getResourceId() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mResourceId
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry.getResourceId():int");
        }
    }

    public static final class FontFamilyFilesResourceEntry implements FamilyResourceEntry {
        private final FontFileResourceEntry[] mEntries;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public FontFamilyFilesResourceEntry(androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry[] r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mEntries = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry.<init>(androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry[] getEntries() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[] r0 = r1.mEntries
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry.getEntries():androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[]");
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
    public static androidx.core.content.res.FontResourcesParserCompat.FamilyResourceEntry parse(org.xmlpull.v1.XmlPullParser r3, android.content.res.Resources r4) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.next()
            r1 = 2
            if (r0 == r1) goto L10
            r2 = 1
            if (r0 == r2) goto L10
            goto L5
        L10:
            if (r0 != r1) goto L17
            androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry r3 = readFamilies(r3, r4)
            return r3
        L17:
            org.xmlpull.v1.XmlPullParserException r3 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r4 = "No start tag found"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.parse(org.xmlpull.v1.XmlPullParser, android.content.res.Resources):androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.core.content.res.FontResourcesParserCompat.FamilyResourceEntry readFamilies(org.xmlpull.v1.XmlPullParser r3, android.content.res.Resources r4) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            r1 = 0
            java.lang.String r2 = "font-family"
            r3.require(r0, r1, r2)
            java.lang.String r0 = r3.getName()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L1b
            androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry r3 = readFamily(r3, r4)
            return r3
        L1b:
            skip(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.readFamilies(org.xmlpull.v1.XmlPullParser, android.content.res.Resources):androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.core.content.res.FontResourcesParserCompat.FamilyResourceEntry readFamily(org.xmlpull.v1.XmlPullParser r9, android.content.res.Resources r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r9)
            int[] r1 = androidx.core.R.styleable.FontFamily
            android.content.res.TypedArray r0 = r10.obtainAttributes(r0, r1)
            int r1 = androidx.core.R.styleable.FontFamily_fontProviderAuthority
            java.lang.String r1 = r0.getString(r1)
            int r2 = androidx.core.R.styleable.FontFamily_fontProviderPackage
            java.lang.String r2 = r0.getString(r2)
            int r3 = androidx.core.R.styleable.FontFamily_fontProviderQuery
            java.lang.String r3 = r0.getString(r3)
            int r4 = androidx.core.R.styleable.FontFamily_fontProviderCerts
            r5 = 0
            int r4 = r0.getResourceId(r4, r5)
            int r6 = androidx.core.R.styleable.FontFamily_fontProviderFetchStrategy
            r7 = 1
            int r6 = r0.getInteger(r6, r7)
            int r7 = androidx.core.R.styleable.FontFamily_fontProviderFetchTimeout
            r8 = 500(0x1f4, float:7.0E-43)
            int r7 = r0.getInteger(r7, r8)
            int r8 = androidx.core.R.styleable.FontFamily_fontProviderSystemFontFamily
            java.lang.String r8 = r0.getString(r8)
            r0.recycle()
            r0 = 3
            if (r1 == 0) goto L60
            if (r2 == 0) goto L60
            if (r3 == 0) goto L60
        L47:
            int r5 = r9.next()
            if (r5 == r0) goto L51
            skip(r9)
            goto L47
        L51:
            java.util.List r9 = readCerts(r10, r4)
            androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry r10 = new androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry
            androidx.core.provider.FontRequest r0 = new androidx.core.provider.FontRequest
            r0.<init>(r1, r2, r3, r9)
            r10.<init>(r0, r6, r7, r8)
            return r10
        L60:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L65:
            int r2 = r9.next()
            if (r2 == r0) goto L8b
            int r2 = r9.getEventType()
            r3 = 2
            if (r2 == r3) goto L73
            goto L65
        L73:
            java.lang.String r2 = r9.getName()
            java.lang.String r3 = "font"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L87
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry r2 = readFont(r9, r10)
            r1.add(r2)
            goto L65
        L87:
            skip(r9)
            goto L65
        L8b:
            boolean r9 = r1.isEmpty()
            if (r9 == 0) goto L93
            r9 = 0
            return r9
        L93:
            androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry r9 = new androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[] r10 = new androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry[r5]
            java.lang.Object[] r10 = r1.toArray(r10)
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[] r10 = (androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry[]) r10
            r9.<init>(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.readFamily(org.xmlpull.v1.XmlPullParser, android.content.res.Resources):androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getType(android.content.res.TypedArray r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = androidx.core.content.res.FontResourcesParserCompat.Api21Impl.getType(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.getType(android.content.res.TypedArray, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.util.List<byte[]>> readCerts(android.content.res.Resources r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 != 0) goto Lc
            java.util.List r5 = java.util.Collections.emptyList()
            return r5
        Lc:
            android.content.res.TypedArray r0 = r5.obtainTypedArray(r6)
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L55
            if (r1 != 0) goto L1e
            java.util.List r5 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L55
            r0.recycle()
            return r5
        L1e:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L55
            r1.<init>()     // Catch: java.lang.Throwable -> L55
            r2 = 0
            int r3 = getType(r0, r2)     // Catch: java.lang.Throwable -> L55
            r4 = 1
            if (r3 != r4) goto L46
            r6 = r2
        L2c:
            int r3 = r0.length()     // Catch: java.lang.Throwable -> L55
            if (r6 >= r3) goto L51
            int r3 = r0.getResourceId(r6, r2)     // Catch: java.lang.Throwable -> L55
            if (r3 == 0) goto L43
            java.lang.String[] r3 = r5.getStringArray(r3)     // Catch: java.lang.Throwable -> L55
            java.util.List r3 = toByteArrayList(r3)     // Catch: java.lang.Throwable -> L55
            r1.add(r3)     // Catch: java.lang.Throwable -> L55
        L43:
            int r6 = r6 + 1
            goto L2c
        L46:
            java.lang.String[] r5 = r5.getStringArray(r6)     // Catch: java.lang.Throwable -> L55
            java.util.List r5 = toByteArrayList(r5)     // Catch: java.lang.Throwable -> L55
            r1.add(r5)     // Catch: java.lang.Throwable -> L55
        L51:
            r0.recycle()
            return r1
        L55:
            r5 = move-exception
            r0.recycle()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.readCerts(android.content.res.Resources, int):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<byte[]> toByteArrayList(java.lang.String[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r5.length
            r2 = 0
            r3 = r2
        Ld:
            if (r3 >= r1) goto L1b
            r4 = r5[r3]
            byte[] r4 = android.util.Base64.decode(r4, r2)
            r0.add(r4)
            int r3 = r3 + 1
            goto Ld
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.toByteArrayList(java.lang.String[]):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry readFont(org.xmlpull.v1.XmlPullParser r9, android.content.res.Resources r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r9)
            int[] r1 = androidx.core.R.styleable.FontFamilyFont
            android.content.res.TypedArray r10 = r10.obtainAttributes(r0, r1)
            int r0 = androidx.core.R.styleable.FontFamilyFont_fontWeight
            boolean r0 = r10.hasValue(r0)
            if (r0 == 0) goto L1a
            int r0 = androidx.core.R.styleable.FontFamilyFont_fontWeight
            goto L1c
        L1a:
            int r0 = androidx.core.R.styleable.FontFamilyFont_android_fontWeight
        L1c:
            r1 = 400(0x190, float:5.6E-43)
            int r4 = r10.getInt(r0, r1)
            int r0 = androidx.core.R.styleable.FontFamilyFont_fontStyle
            boolean r0 = r10.hasValue(r0)
            if (r0 == 0) goto L2d
            int r0 = androidx.core.R.styleable.FontFamilyFont_fontStyle
            goto L2f
        L2d:
            int r0 = androidx.core.R.styleable.FontFamilyFont_android_fontStyle
        L2f:
            r1 = 0
            int r0 = r10.getInt(r0, r1)
            r2 = 1
            if (r2 != r0) goto L39
            r5 = r2
            goto L3a
        L39:
            r5 = r1
        L3a:
            int r0 = androidx.core.R.styleable.FontFamilyFont_ttcIndex
            boolean r0 = r10.hasValue(r0)
            if (r0 == 0) goto L45
            int r0 = androidx.core.R.styleable.FontFamilyFont_ttcIndex
            goto L47
        L45:
            int r0 = androidx.core.R.styleable.FontFamilyFont_android_ttcIndex
        L47:
            int r2 = androidx.core.R.styleable.FontFamilyFont_fontVariationSettings
            boolean r2 = r10.hasValue(r2)
            if (r2 == 0) goto L52
            int r2 = androidx.core.R.styleable.FontFamilyFont_fontVariationSettings
            goto L54
        L52:
            int r2 = androidx.core.R.styleable.FontFamilyFont_android_fontVariationSettings
        L54:
            java.lang.String r6 = r10.getString(r2)
            int r7 = r10.getInt(r0, r1)
            int r0 = androidx.core.R.styleable.FontFamilyFont_font
            boolean r0 = r10.hasValue(r0)
            if (r0 == 0) goto L67
            int r0 = androidx.core.R.styleable.FontFamilyFont_font
            goto L69
        L67:
            int r0 = androidx.core.R.styleable.FontFamilyFont_android_font
        L69:
            int r8 = r10.getResourceId(r0, r1)
            java.lang.String r3 = r10.getString(r0)
            r10.recycle()
        L74:
            int r10 = r9.next()
            r0 = 3
            if (r10 == r0) goto L7f
            skip(r9)
            goto L74
        L7f:
            androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry r9 = new androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.readFont(org.xmlpull.v1.XmlPullParser, android.content.res.Resources):androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void skip(org.xmlpull.v1.XmlPullParser r3) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
        L6:
            if (r0 <= 0) goto L19
            int r1 = r3.next()
            r2 = 2
            if (r1 == r2) goto L16
            r2 = 3
            if (r1 == r2) goto L13
            goto L6
        L13:
            int r0 = r0 + (-1)
            goto L6
        L16:
            int r0 = r0 + 1
            goto L6
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.skip(org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FontResourcesParserCompat() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.<init>():void");
    }

    static class Api21Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api21Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.Api21Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static int getType(android.content.res.TypedArray r1, int r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r1 = r1.getType(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.Api21Impl.getType(android.content.res.TypedArray, int):int");
        }
    }
}
