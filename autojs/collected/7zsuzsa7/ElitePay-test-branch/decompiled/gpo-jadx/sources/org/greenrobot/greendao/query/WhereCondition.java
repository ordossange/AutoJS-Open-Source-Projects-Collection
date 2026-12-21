package org.greenrobot.greendao.query;

import java.util.List;
import org.greenrobot.greendao.Property;

/* JADX INFO: loaded from: classes2.dex */
public interface WhereCondition {
    void appendTo(StringBuilder sb, String str);

    void appendValuesTo(List<Object> list);

    public static abstract class AbstractCondition implements WhereCondition {
        protected final boolean hasSingleValue;
        protected final Object value;
        protected final Object[] values;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public AbstractCondition() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 0
                r1.hasSingleValue = r0
                r0 = 0
                r1.value = r0
                r1.values = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.AbstractCondition.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public AbstractCondition(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.value = r2
                r2 = 1
                r1.hasSingleValue = r2
                r2 = 0
                r1.values = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.AbstractCondition.<init>(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public AbstractCondition(java.lang.Object[] r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 0
                r1.value = r0
                r0 = 0
                r1.hasSingleValue = r0
                r1.values = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.AbstractCondition.<init>(java.lang.Object[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.greenrobot.greendao.query.WhereCondition
        public void appendValuesTo(java.util.List<java.lang.Object> r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r4.hasSingleValue
                if (r0 == 0) goto Lf
                java.lang.Object r0 = r4.value
                r5.add(r0)
                goto L1f
            Lf:
                java.lang.Object[] r0 = r4.values
                if (r0 == 0) goto L1f
                int r1 = r0.length
                r2 = 0
            L15:
                if (r2 >= r1) goto L1f
                r3 = r0[r2]
                r5.add(r3)
                int r2 = r2 + 1
                goto L15
            L1f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.AbstractCondition.appendValuesTo(java.util.List):void");
        }
    }

    public static class PropertyCondition extends AbstractCondition {
        public final String op;
        public final Property property;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static java.lang.Object checkValueForType(org.greenrobot.greendao.Property r2, java.lang.Object r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r3 == 0) goto L1a
                java.lang.Class r0 = r3.getClass()
                boolean r0 = r0.isArray()
                if (r0 != 0) goto L12
                goto L1a
            L12:
                org.greenrobot.greendao.DaoException r2 = new org.greenrobot.greendao.DaoException
                java.lang.String r3 = "Illegal value: found array, but simple object required"
                r2.<init>(r3)
                throw r2
            L1a:
                java.lang.Class<?> r0 = r2.type
                java.lang.Class<java.util.Date> r1 = java.util.Date.class
                if (r0 != r1) goto L49
                boolean r2 = r3 instanceof java.util.Date
                if (r2 == 0) goto L2f
                java.util.Date r3 = (java.util.Date) r3
                long r2 = r3.getTime()
                java.lang.Long r2 = java.lang.Long.valueOf(r2)
                return r2
            L2f:
                boolean r2 = r3 instanceof java.lang.Long
                if (r2 == 0) goto L34
                return r3
            L34:
                org.greenrobot.greendao.DaoException r2 = new org.greenrobot.greendao.DaoException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Illegal date value: expected java.util.Date or Long for value "
                r0.<init>(r1)
                java.lang.StringBuilder r3 = r0.append(r3)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            L49:
                java.lang.Class<?> r0 = r2.type
                java.lang.Class r1 = java.lang.Boolean.TYPE
                if (r0 == r1) goto L55
                java.lang.Class<?> r2 = r2.type
                java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
                if (r2 != r0) goto Lc1
            L55:
                boolean r2 = r3 instanceof java.lang.Boolean
                if (r2 == 0) goto L64
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r2 = r3.booleanValue()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                return r2
            L64:
                boolean r2 = r3 instanceof java.lang.Number
                r0 = 1
                if (r2 == 0) goto L8a
                r2 = r3
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                if (r2 == 0) goto Lc1
                if (r2 != r0) goto L75
                goto Lc1
            L75:
                org.greenrobot.greendao.DaoException r2 = new org.greenrobot.greendao.DaoException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Illegal boolean value: numbers must be 0 or 1, but was "
                r0.<init>(r1)
                java.lang.StringBuilder r3 = r0.append(r3)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            L8a:
                boolean r2 = r3 instanceof java.lang.String
                if (r2 == 0) goto Lc1
                r2 = r3
                java.lang.String r2 = (java.lang.String) r2
                java.lang.String r1 = "TRUE"
                boolean r1 = r1.equalsIgnoreCase(r2)
                if (r1 == 0) goto L9e
                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                return r2
            L9e:
                java.lang.String r0 = "FALSE"
                boolean r2 = r0.equalsIgnoreCase(r2)
                if (r2 == 0) goto Lac
                r2 = 0
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                return r2
            Lac:
                org.greenrobot.greendao.DaoException r2 = new org.greenrobot.greendao.DaoException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was "
                r0.<init>(r1)
                java.lang.StringBuilder r3 = r0.append(r3)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            Lc1:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.PropertyCondition.checkValueForType(org.greenrobot.greendao.Property, java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static java.lang.Object[] checkValuesForType(org.greenrobot.greendao.Property r2, java.lang.Object[] r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
            L6:
                int r1 = r3.length
                if (r0 >= r1) goto L14
                r1 = r3[r0]
                java.lang.Object r1 = checkValueForType(r2, r1)
                r3[r0] = r1
                int r0 = r0 + 1
                goto L6
            L14:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.PropertyCondition.checkValuesForType(org.greenrobot.greendao.Property, java.lang.Object[]):java.lang.Object[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public PropertyCondition(org.greenrobot.greendao.Property r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.property = r2
                r1.op = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.PropertyCondition.<init>(org.greenrobot.greendao.Property, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public PropertyCondition(org.greenrobot.greendao.Property r2, java.lang.String r3, java.lang.Object r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r4 = checkValueForType(r2, r4)
                r1.<init>(r4)
                r1.property = r2
                r1.op = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.PropertyCondition.<init>(org.greenrobot.greendao.Property, java.lang.String, java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public PropertyCondition(org.greenrobot.greendao.Property r2, java.lang.String r3, java.lang.Object[] r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object[] r4 = checkValuesForType(r2, r4)
                r1.<init>(r4)
                r1.property = r2
                r1.op = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.PropertyCondition.<init>(org.greenrobot.greendao.Property, java.lang.String, java.lang.Object[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.greenrobot.greendao.query.WhereCondition
        public void appendTo(java.lang.StringBuilder r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.greenrobot.greendao.Property r0 = r1.property
                java.lang.StringBuilder r2 = org.greenrobot.greendao.internal.SqlUtils.appendProperty(r2, r3, r0)
                java.lang.String r3 = r1.op
                r2.append(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.PropertyCondition.appendTo(java.lang.StringBuilder, java.lang.String):void");
        }
    }

    public static class StringCondition extends AbstractCondition {
        protected final String string;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public StringCondition(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.string = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.StringCondition.<init>(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public StringCondition(java.lang.String r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r3)
                r1.string = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.StringCondition.<init>(java.lang.String, java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public StringCondition(java.lang.String r2, java.lang.Object... r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r3)
                r1.string = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.StringCondition.<init>(java.lang.String, java.lang.Object[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.greenrobot.greendao.query.WhereCondition
        public void appendTo(java.lang.StringBuilder r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r3 = r1.string
                r2.append(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCondition.StringCondition.appendTo(java.lang.StringBuilder, java.lang.String):void");
        }
    }
}
