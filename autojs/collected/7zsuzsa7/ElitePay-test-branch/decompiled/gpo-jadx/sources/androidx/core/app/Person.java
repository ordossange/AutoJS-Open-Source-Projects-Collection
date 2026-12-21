package androidx.core.app;

import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class Person {
    private static final String ICON_KEY = "icon";
    private static final String IS_BOT_KEY = "isBot";
    private static final String IS_IMPORTANT_KEY = "isImportant";
    private static final String KEY_KEY = "key";
    private static final String NAME_KEY = "name";
    private static final String URI_KEY = "uri";
    IconCompat mIcon;
    boolean mIsBot;
    boolean mIsImportant;
    String mKey;
    CharSequence mName;
    String mUri;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.app.Person fromBundle(android.os.Bundle r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "icon"
            android.os.Bundle r0 = r3.getBundle(r0)
            androidx.core.app.Person$Builder r1 = new androidx.core.app.Person$Builder
            r1.<init>()
            java.lang.String r2 = "name"
            java.lang.CharSequence r2 = r3.getCharSequence(r2)
            androidx.core.app.Person$Builder r1 = r1.setName(r2)
            if (r0 == 0) goto L21
            androidx.core.graphics.drawable.IconCompat r0 = androidx.core.graphics.drawable.IconCompat.createFromBundle(r0)
            goto L22
        L21:
            r0 = 0
        L22:
            androidx.core.app.Person$Builder r0 = r1.setIcon(r0)
            java.lang.String r1 = "uri"
            java.lang.String r1 = r3.getString(r1)
            androidx.core.app.Person$Builder r0 = r0.setUri(r1)
            java.lang.String r1 = "key"
            java.lang.String r1 = r3.getString(r1)
            androidx.core.app.Person$Builder r0 = r0.setKey(r1)
            java.lang.String r1 = "isBot"
            boolean r1 = r3.getBoolean(r1)
            androidx.core.app.Person$Builder r0 = r0.setBot(r1)
            java.lang.String r1 = "isImportant"
            boolean r3 = r3.getBoolean(r1)
            androidx.core.app.Person$Builder r3 = r0.setImportant(r3)
            androidx.core.app.Person r3 = r3.build()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.fromBundle(android.os.Bundle):androidx.core.app.Person");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.app.Person fromPersistableBundle(android.os.PersistableBundle r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.app.Person r1 = androidx.core.app.Person.Api22Impl.fromPersistableBundle(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.fromPersistableBundle(android.os.PersistableBundle):androidx.core.app.Person");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.app.Person fromAndroidPerson(android.app.Person r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.app.Person r1 = androidx.core.app.Person.Api28Impl.fromAndroidPerson(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.fromAndroidPerson(android.app.Person):androidx.core.app.Person");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Person(androidx.core.app.Person.Builder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.CharSequence r0 = r2.mName
            r1.mName = r0
            androidx.core.graphics.drawable.IconCompat r0 = r2.mIcon
            r1.mIcon = r0
            java.lang.String r0 = r2.mUri
            r1.mUri = r0
            java.lang.String r0 = r2.mKey
            r1.mKey = r0
            boolean r0 = r2.mIsBot
            r1.mIsBot = r0
            boolean r2 = r2.mIsImportant
            r1.mIsImportant = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.<init>(androidx.core.app.Person$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.os.Bundle toBundle() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "name"
            java.lang.CharSequence r2 = r3.mName
            r0.putCharSequence(r1, r2)
            androidx.core.graphics.drawable.IconCompat r1 = r3.mIcon
            if (r1 == 0) goto L1a
            android.os.Bundle r1 = r1.toBundle()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            java.lang.String r2 = "icon"
            r0.putBundle(r2, r1)
            java.lang.String r1 = "uri"
            java.lang.String r2 = r3.mUri
            r0.putString(r1, r2)
            java.lang.String r1 = "key"
            java.lang.String r2 = r3.mKey
            r0.putString(r1, r2)
            java.lang.String r1 = "isBot"
            boolean r2 = r3.mIsBot
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "isImportant"
            boolean r2 = r3.mIsImportant
            r0.putBoolean(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.toBundle():android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.os.PersistableBundle toPersistableBundle() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.PersistableBundle r0 = androidx.core.app.Person.Api22Impl.toPersistableBundle(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.toPersistableBundle():android.os.PersistableBundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.core.app.Person.Builder toBuilder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.app.Person$Builder r0 = new androidx.core.app.Person$Builder
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.toBuilder():androidx.core.app.Person$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.app.Person toAndroidPerson() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Person r0 = androidx.core.app.Person.Api28Impl.toAndroidPerson(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.toAndroidPerson():android.app.Person");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.CharSequence getName() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.CharSequence r0 = r1.mName
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.getName():java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.core.graphics.drawable.IconCompat getIcon() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.graphics.drawable.IconCompat r0 = r1.mIcon
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.getIcon():androidx.core.graphics.drawable.IconCompat");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getUri() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.mUri
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.getUri():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getKey() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.mKey
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.getKey():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isBot() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIsBot
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.isBot():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isImportant() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIsImportant
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.isImportant():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String resolveToLegacyUri() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.mUri
            if (r0 == 0) goto La
            return r0
        La:
            java.lang.CharSequence r0 = r2.mName
            if (r0 == 0) goto L20
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "name:"
            r0.<init>(r1)
            java.lang.CharSequence r1 = r2.mName
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L20:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.resolveToLegacyUri():java.lang.String");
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
            r0 = 0
            if (r4 != 0) goto L9
            return r0
        L9:
            boolean r1 = r4 instanceof androidx.core.app.Person
            if (r1 != 0) goto Le
            return r0
        Le:
            androidx.core.app.Person r4 = (androidx.core.app.Person) r4
            java.lang.String r1 = r3.getKey()
            java.lang.String r2 = r4.getKey()
            if (r1 != 0) goto L6f
            if (r2 == 0) goto L1d
            goto L6f
        L1d:
            java.lang.CharSequence r1 = r3.getName()
            java.lang.String r1 = java.util.Objects.toString(r1)
            java.lang.CharSequence r2 = r4.getName()
            java.lang.String r2 = java.util.Objects.toString(r2)
            boolean r1 = java.util.Objects.equals(r1, r2)
            if (r1 == 0) goto L6e
            java.lang.String r1 = r3.getUri()
            java.lang.String r2 = r4.getUri()
            boolean r1 = java.util.Objects.equals(r1, r2)
            if (r1 == 0) goto L6e
            boolean r1 = r3.isBot()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r2 = r4.isBot()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r1 = java.util.Objects.equals(r1, r2)
            if (r1 == 0) goto L6e
            boolean r1 = r3.isImportant()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r4 = r4.isImportant()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r4 = java.util.Objects.equals(r1, r4)
            if (r4 == 0) goto L6e
            r0 = 1
        L6e:
            return r0
        L6f:
            boolean r4 = java.util.Objects.equals(r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.equals(java.lang.Object):boolean");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.getKey()
            if (r0 == 0) goto L10
            int r0 = r0.hashCode()
            return r0
        L10:
            java.lang.CharSequence r0 = r4.getName()
            java.lang.String r1 = r4.getUri()
            boolean r2 = r4.isBot()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r3 = r4.isImportant()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3}
            int r0 = java.util.Objects.hash(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.hashCode():int");
    }

    public static class Builder {
        IconCompat mIcon;
        boolean mIsBot;
        boolean mIsImportant;
        String mKey;
        CharSequence mName;
        String mUri;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Builder(androidx.core.app.Person r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.CharSequence r0 = r2.mName
                r1.mName = r0
                androidx.core.graphics.drawable.IconCompat r0 = r2.mIcon
                r1.mIcon = r0
                java.lang.String r0 = r2.mUri
                r1.mUri = r0
                java.lang.String r0 = r2.mKey
                r1.mKey = r0
                boolean r0 = r2.mIsBot
                r1.mIsBot = r0
                boolean r2 = r2.mIsImportant
                r1.mIsImportant = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.<init>(androidx.core.app.Person):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.app.Person.Builder setName(java.lang.CharSequence r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mName = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.setName(java.lang.CharSequence):androidx.core.app.Person$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.app.Person.Builder setIcon(androidx.core.graphics.drawable.IconCompat r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mIcon = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.setIcon(androidx.core.graphics.drawable.IconCompat):androidx.core.app.Person$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.app.Person.Builder setUri(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mUri = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.setUri(java.lang.String):androidx.core.app.Person$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.app.Person.Builder setKey(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mKey = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.setKey(java.lang.String):androidx.core.app.Person$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.app.Person.Builder setBot(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mIsBot = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.setBot(boolean):androidx.core.app.Person$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.app.Person.Builder setImportant(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mIsImportant = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.setImportant(boolean):androidx.core.app.Person$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.app.Person build() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.app.Person r0 = new androidx.core.app.Person
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Builder.build():androidx.core.app.Person");
        }
    }

    static class Api22Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api22Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Api22Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static androidx.core.app.Person fromPersistableBundle(android.os.PersistableBundle r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.app.Person$Builder r0 = new androidx.core.app.Person$Builder
                r0.<init>()
                java.lang.String r1 = "name"
                java.lang.String r1 = r2.getString(r1)
                androidx.core.app.Person$Builder r0 = r0.setName(r1)
                java.lang.String r1 = "uri"
                java.lang.String r1 = r2.getString(r1)
                androidx.core.app.Person$Builder r0 = r0.setUri(r1)
                java.lang.String r1 = "key"
                java.lang.String r1 = r2.getString(r1)
                androidx.core.app.Person$Builder r0 = r0.setKey(r1)
                java.lang.String r1 = "isBot"
                boolean r1 = r2.getBoolean(r1)
                androidx.core.app.Person$Builder r0 = r0.setBot(r1)
                java.lang.String r1 = "isImportant"
                boolean r2 = r2.getBoolean(r1)
                androidx.core.app.Person$Builder r2 = r0.setImportant(r2)
                androidx.core.app.Person r2 = r2.build()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Api22Impl.fromPersistableBundle(android.os.PersistableBundle):androidx.core.app.Person");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static android.os.PersistableBundle toPersistableBundle(androidx.core.app.Person r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.os.PersistableBundle r0 = new android.os.PersistableBundle
                r0.<init>()
                java.lang.CharSequence r1 = r3.mName
                if (r1 == 0) goto L15
                java.lang.CharSequence r1 = r3.mName
                java.lang.String r1 = r1.toString()
                goto L16
            L15:
                r1 = 0
            L16:
                java.lang.String r2 = "name"
                r0.putString(r2, r1)
                java.lang.String r1 = "uri"
                java.lang.String r2 = r3.mUri
                r0.putString(r1, r2)
                java.lang.String r1 = "key"
                java.lang.String r2 = r3.mKey
                r0.putString(r1, r2)
                java.lang.String r1 = "isBot"
                boolean r2 = r3.mIsBot
                r0.putBoolean(r1, r2)
                java.lang.String r1 = "isImportant"
                boolean r3 = r3.mIsImportant
                r0.putBoolean(r1, r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Api22Impl.toPersistableBundle(androidx.core.app.Person):android.os.PersistableBundle");
        }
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Api28Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static androidx.core.app.Person fromAndroidPerson(android.app.Person r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.core.app.Person$Builder r0 = new androidx.core.app.Person$Builder
                r0.<init>()
                java.lang.CharSequence r1 = r2.getName()
                androidx.core.app.Person$Builder r0 = r0.setName(r1)
                android.graphics.drawable.Icon r1 = r2.getIcon()
                if (r1 == 0) goto L21
                android.graphics.drawable.Icon r1 = r2.getIcon()
                androidx.core.graphics.drawable.IconCompat r1 = androidx.core.graphics.drawable.IconCompat.createFromIcon(r1)
                goto L22
            L21:
                r1 = 0
            L22:
                androidx.core.app.Person$Builder r0 = r0.setIcon(r1)
                java.lang.String r1 = r2.getUri()
                androidx.core.app.Person$Builder r0 = r0.setUri(r1)
                java.lang.String r1 = r2.getKey()
                androidx.core.app.Person$Builder r0 = r0.setKey(r1)
                boolean r1 = r2.isBot()
                androidx.core.app.Person$Builder r0 = r0.setBot(r1)
                boolean r2 = r2.isImportant()
                androidx.core.app.Person$Builder r2 = r0.setImportant(r2)
                androidx.core.app.Person r2 = r2.build()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Api28Impl.fromAndroidPerson(android.app.Person):androidx.core.app.Person");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static android.app.Person toAndroidPerson(androidx.core.app.Person r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.app.Person$Builder r0 = new android.app.Person$Builder
                r0.<init>()
                java.lang.CharSequence r1 = r2.getName()
                android.app.Person$Builder r0 = r0.setName(r1)
                androidx.core.graphics.drawable.IconCompat r1 = r2.getIcon()
                if (r1 == 0) goto L21
                androidx.core.graphics.drawable.IconCompat r1 = r2.getIcon()
                android.graphics.drawable.Icon r1 = r1.toIcon()
                goto L22
            L21:
                r1 = 0
            L22:
                android.app.Person$Builder r0 = r0.setIcon(r1)
                java.lang.String r1 = r2.getUri()
                android.app.Person$Builder r0 = r0.setUri(r1)
                java.lang.String r1 = r2.getKey()
                android.app.Person$Builder r0 = r0.setKey(r1)
                boolean r1 = r2.isBot()
                android.app.Person$Builder r0 = r0.setBot(r1)
                boolean r2 = r2.isImportant()
                android.app.Person$Builder r2 = r0.setImportant(r2)
                android.app.Person r2 = r2.build()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.Person.Api28Impl.toAndroidPerson(androidx.core.app.Person):android.app.Person");
        }
    }
}
