package org.apache.commons.lang3.arch;

/* JADX INFO: loaded from: classes2.dex */
public class Processor {
    private final Arch arch;
    private final Type type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Arch {
        private static final /* synthetic */ Arch[] $VALUES;
        public static final Arch BIT_32;
        public static final Arch BIT_64;
        public static final Arch UNKNOWN;
        private final String label;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static org.apache.commons.lang3.arch.Processor.Arch valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<org.apache.commons.lang3.arch.Processor$Arch> r0 = org.apache.commons.lang3.arch.Processor.Arch.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                org.apache.commons.lang3.arch.Processor$Arch r1 = (org.apache.commons.lang3.arch.Processor.Arch) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Arch.valueOf(java.lang.String):org.apache.commons.lang3.arch.Processor$Arch");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static org.apache.commons.lang3.arch.Processor.Arch[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.apache.commons.lang3.arch.Processor$Arch[] r0 = org.apache.commons.lang3.arch.Processor.Arch.$VALUES
                java.lang.Object r0 = r0.clone()
                org.apache.commons.lang3.arch.Processor$Arch[] r0 = (org.apache.commons.lang3.arch.Processor.Arch[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Arch.values():org.apache.commons.lang3.arch.Processor$Arch[]");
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
                org.apache.commons.lang3.arch.Processor$Arch r0 = new org.apache.commons.lang3.arch.Processor$Arch
                r1 = 0
                java.lang.String r2 = "32-bit"
                java.lang.String r3 = "BIT_32"
                r0.<init>(r3, r1, r2)
                org.apache.commons.lang3.arch.Processor.Arch.BIT_32 = r0
                org.apache.commons.lang3.arch.Processor$Arch r1 = new org.apache.commons.lang3.arch.Processor$Arch
                r2 = 1
                java.lang.String r3 = "64-bit"
                java.lang.String r4 = "BIT_64"
                r1.<init>(r4, r2, r3)
                org.apache.commons.lang3.arch.Processor.Arch.BIT_64 = r1
                org.apache.commons.lang3.arch.Processor$Arch r2 = new org.apache.commons.lang3.arch.Processor$Arch
                r3 = 2
                java.lang.String r4 = "Unknown"
                java.lang.String r5 = "UNKNOWN"
                r2.<init>(r5, r3, r4)
                org.apache.commons.lang3.arch.Processor.Arch.UNKNOWN = r2
                org.apache.commons.lang3.arch.Processor$Arch[] r0 = new org.apache.commons.lang3.arch.Processor.Arch[]{r0, r1, r2}
                org.apache.commons.lang3.arch.Processor.Arch.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Arch.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Arch(java.lang.String r2, int r3, java.lang.String r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                r1.label = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Arch.<init>(java.lang.String, int, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String getLabel() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.label
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Arch.getLabel():java.lang.String");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Type {
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type IA_64;
        public static final Type PPC;
        public static final Type UNKNOWN;
        public static final Type X86;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Type(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Type.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static org.apache.commons.lang3.arch.Processor.Type valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<org.apache.commons.lang3.arch.Processor$Type> r0 = org.apache.commons.lang3.arch.Processor.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                org.apache.commons.lang3.arch.Processor$Type r1 = (org.apache.commons.lang3.arch.Processor.Type) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Type.valueOf(java.lang.String):org.apache.commons.lang3.arch.Processor$Type");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static org.apache.commons.lang3.arch.Processor.Type[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.apache.commons.lang3.arch.Processor$Type[] r0 = org.apache.commons.lang3.arch.Processor.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                org.apache.commons.lang3.arch.Processor$Type[] r0 = (org.apache.commons.lang3.arch.Processor.Type[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Type.values():org.apache.commons.lang3.arch.Processor$Type[]");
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
                org.apache.commons.lang3.arch.Processor$Type r0 = new org.apache.commons.lang3.arch.Processor$Type
                java.lang.String r1 = "X86"
                r2 = 0
                r0.<init>(r1, r2)
                org.apache.commons.lang3.arch.Processor.Type.X86 = r0
                org.apache.commons.lang3.arch.Processor$Type r1 = new org.apache.commons.lang3.arch.Processor$Type
                java.lang.String r2 = "IA_64"
                r3 = 1
                r1.<init>(r2, r3)
                org.apache.commons.lang3.arch.Processor.Type.IA_64 = r1
                org.apache.commons.lang3.arch.Processor$Type r2 = new org.apache.commons.lang3.arch.Processor$Type
                java.lang.String r3 = "PPC"
                r4 = 2
                r2.<init>(r3, r4)
                org.apache.commons.lang3.arch.Processor.Type.PPC = r2
                org.apache.commons.lang3.arch.Processor$Type r3 = new org.apache.commons.lang3.arch.Processor$Type
                java.lang.String r4 = "UNKNOWN"
                r5 = 3
                r3.<init>(r4, r5)
                org.apache.commons.lang3.arch.Processor.Type.UNKNOWN = r3
                org.apache.commons.lang3.arch.Processor$Type[] r0 = new org.apache.commons.lang3.arch.Processor.Type[]{r0, r1, r2, r3}
                org.apache.commons.lang3.arch.Processor.Type.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.Type.<clinit>():void");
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
    public Processor(org.apache.commons.lang3.arch.Processor.Arch r2, org.apache.commons.lang3.arch.Processor.Type r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.arch = r2
            r1.type = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.<init>(org.apache.commons.lang3.arch.Processor$Arch, org.apache.commons.lang3.arch.Processor$Type):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.arch.Processor.Arch getArch() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.arch.Processor$Arch r0 = r1.arch
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.getArch():org.apache.commons.lang3.arch.Processor$Arch");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.apache.commons.lang3.arch.Processor.Type getType() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.arch.Processor$Type r0 = r1.type
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.getType():org.apache.commons.lang3.arch.Processor$Type");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean is32Bit() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.arch.Processor$Arch r0 = org.apache.commons.lang3.arch.Processor.Arch.BIT_32
            org.apache.commons.lang3.arch.Processor$Arch r1 = r2.arch
            boolean r0 = r0.equals(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.is32Bit():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean is64Bit() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.arch.Processor$Arch r0 = org.apache.commons.lang3.arch.Processor.Arch.BIT_64
            org.apache.commons.lang3.arch.Processor$Arch r1 = r2.arch
            boolean r0 = r0.equals(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.is64Bit():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isX86() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.arch.Processor$Type r0 = org.apache.commons.lang3.arch.Processor.Type.X86
            org.apache.commons.lang3.arch.Processor$Type r1 = r2.type
            boolean r0 = r0.equals(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.isX86():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isIA64() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.arch.Processor$Type r0 = org.apache.commons.lang3.arch.Processor.Type.IA_64
            org.apache.commons.lang3.arch.Processor$Type r1 = r2.type
            boolean r0 = r0.equals(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.isIA64():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isPPC() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.arch.Processor$Type r0 = org.apache.commons.lang3.arch.Processor.Type.PPC
            org.apache.commons.lang3.arch.Processor$Type r1 = r2.type
            boolean r0 = r0.equals(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.arch.Processor.isPPC():boolean");
    }
}
