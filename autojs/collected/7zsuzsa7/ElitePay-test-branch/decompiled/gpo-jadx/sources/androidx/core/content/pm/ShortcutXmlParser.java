package androidx.core.content.pm;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ShortcutXmlParser {
    private static final String ATTR_SHORTCUT_ID = "shortcutId";
    private static final Object GET_INSTANCE_LOCK;
    private static final String META_DATA_APP_SHORTCUTS = "android.app.shortcuts";
    private static final String TAG = "ShortcutXmlParser";
    private static final String TAG_SHORTCUT = "shortcut";
    private static volatile ArrayList<String> sShortcutIds;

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
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.core.content.pm.ShortcutXmlParser.GET_INSTANCE_LOCK = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutXmlParser.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.lang.String> getShortcutIds(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.String> r0 = androidx.core.content.pm.ShortcutXmlParser.sShortcutIds
            if (r0 != 0) goto L25
            java.lang.Object r0 = androidx.core.content.pm.ShortcutXmlParser.GET_INSTANCE_LOCK
            monitor-enter(r0)
            java.util.ArrayList<java.lang.String> r1 = androidx.core.content.pm.ShortcutXmlParser.sShortcutIds     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L20
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L22
            r1.<init>()     // Catch: java.lang.Throwable -> L22
            androidx.core.content.pm.ShortcutXmlParser.sShortcutIds = r1     // Catch: java.lang.Throwable -> L22
            java.util.ArrayList<java.lang.String> r1 = androidx.core.content.pm.ShortcutXmlParser.sShortcutIds     // Catch: java.lang.Throwable -> L22
            java.util.Set r2 = parseShortcutIds(r2)     // Catch: java.lang.Throwable -> L22
            r1.addAll(r2)     // Catch: java.lang.Throwable -> L22
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            goto L25
        L22:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            throw r2
        L25:
            java.util.ArrayList<java.lang.String> r2 = androidx.core.content.pm.ShortcutXmlParser.sShortcutIds
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutXmlParser.getShortcutIds(android.content.Context):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ShortcutXmlParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutXmlParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Set<java.lang.String> parseShortcutIds(android.content.Context r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.MAIN"
            r1.<init>(r2)
            java.lang.String r2 = "android.intent.category.LAUNCHER"
            r1.addCategory(r2)
            java.lang.String r2 = r5.getPackageName()
            r1.setPackage(r2)
            android.content.pm.PackageManager r2 = r5.getPackageManager()
            r3 = 128(0x80, float:1.8E-43)
            java.util.List r1 = r2.queryIntentActivities(r1, r3)
            if (r1 == 0) goto L73
            int r2 = r1.size()
            if (r2 != 0) goto L30
            goto L73
        L30:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L6b
        L34:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> L6b
            if (r2 == 0) goto L73
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> L6b
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2     // Catch: java.lang.Exception -> L6b
            android.content.pm.ActivityInfo r2 = r2.activityInfo     // Catch: java.lang.Exception -> L6b
            android.os.Bundle r3 = r2.metaData     // Catch: java.lang.Exception -> L6b
            if (r3 == 0) goto L34
            java.lang.String r4 = "android.app.shortcuts"
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Exception -> L6b
            if (r3 == 0) goto L34
            android.content.res.XmlResourceParser r2 = getXmlResourceParser(r5, r2)     // Catch: java.lang.Exception -> L6b
            java.util.List r3 = parseShortcutIds(r2)     // Catch: java.lang.Throwable -> L5f
            r0.addAll(r3)     // Catch: java.lang.Throwable -> L5f
            if (r2 == 0) goto L34
            r2.close()     // Catch: java.lang.Exception -> L6b
            goto L34
        L5f:
            r5 = move-exception
            if (r2 == 0) goto L6a
            r2.close()     // Catch: java.lang.Throwable -> L66
            goto L6a
        L66:
            r1 = move-exception
            r5.addSuppressed(r1)     // Catch: java.lang.Exception -> L6b
        L6a:
            throw r5     // Catch: java.lang.Exception -> L6b
        L6b:
            r5 = move-exception
            java.lang.String r1 = "ShortcutXmlParser"
            java.lang.String r2 = "Failed to parse the Xml resource: "
            android.util.Log.e(r1, r2, r5)
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutXmlParser.parseShortcutIds(android.content.Context):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.content.res.XmlResourceParser getXmlResourceParser(android.content.Context r2, android.content.pm.ActivityInfo r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "android.app.shortcuts"
            android.content.res.XmlResourceParser r2 = r3.loadXmlMetaData(r2, r0)
            if (r2 == 0) goto L12
            return r2
        L12:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to open android.app.shortcuts meta-data resource of "
            r0.<init>(r1)
            java.lang.String r3 = r3.name
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutXmlParser.getXmlResourceParser(android.content.Context, android.content.pm.ActivityInfo):android.content.res.XmlResourceParser");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.List<java.lang.String> parseShortcutIds(org.xmlpull.v1.XmlPullParser r6) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 1
            r0.<init>(r1)
        Lb:
            int r2 = r6.next()
            if (r2 == r1) goto L3c
            r3 = 3
            if (r2 != r3) goto L1a
            int r3 = r6.getDepth()
            if (r3 <= 0) goto L3c
        L1a:
            int r3 = r6.getDepth()
            java.lang.String r4 = r6.getName()
            r5 = 2
            if (r2 != r5) goto Lb
            if (r3 != r5) goto Lb
            java.lang.String r2 = "shortcut"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto Lb
            java.lang.String r2 = "shortcutId"
            java.lang.String r2 = getAttributeValue(r6, r2)
            if (r2 != 0) goto L38
            goto Lb
        L38:
            r0.add(r2)
            goto Lb
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutXmlParser.parseShortcutIds(org.xmlpull.v1.XmlPullParser):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String getAttributeValue(org.xmlpull.v1.XmlPullParser r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "http://schemas.android.com/apk/res/android"
            java.lang.String r0 = r1.getAttributeValue(r0, r2)
            if (r0 != 0) goto L12
            r0 = 0
            java.lang.String r0 = r1.getAttributeValue(r0, r2)
        L12:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutXmlParser.getAttributeValue(org.xmlpull.v1.XmlPullParser, java.lang.String):java.lang.String");
    }
}
