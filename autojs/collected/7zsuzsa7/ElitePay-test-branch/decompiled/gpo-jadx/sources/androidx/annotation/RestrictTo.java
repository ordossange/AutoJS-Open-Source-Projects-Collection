package androidx.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.MustBeDocumented;

/* JADX INFO: compiled from: RestrictTo.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS, AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER, AnnotationTarget.CONSTRUCTOR, AnnotationTarget.FIELD, AnnotationTarget.FILE})
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
@MustBeDocumented
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/annotation/RestrictTo;", "", "", "Landroidx/annotation/RestrictTo$Scope;", "value", "<init>", "(Lkotlin/Array;)V", "()[Landroidx/annotation/RestrictTo$Scope;", "Scope", "annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Documented
public @interface RestrictTo {
    Scope[] value();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: RestrictTo.jvm.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/annotation/RestrictTo$Scope;", "", "<init>", "(Ljava/lang/String;I)V", "LIBRARY", "LIBRARY_GROUP", "LIBRARY_GROUP_PREFIX", "GROUP_ID", "TESTS", "SUBCLASSES", "annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Scope {
        private static final /* synthetic */ Scope[] $VALUES;

        @Deprecated(message = "Use LIBRARY_GROUP_PREFIX instead.")
        public static final Scope GROUP_ID;
        public static final Scope LIBRARY;
        public static final Scope LIBRARY_GROUP;
        public static final Scope LIBRARY_GROUP_PREFIX;
        public static final Scope SUBCLASSES;
        public static final Scope TESTS;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static final /* synthetic */ androidx.annotation.RestrictTo.Scope[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.annotation.RestrictTo$Scope r0 = androidx.annotation.RestrictTo.Scope.LIBRARY
                androidx.annotation.RestrictTo$Scope r1 = androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP
                androidx.annotation.RestrictTo$Scope r2 = androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX
                androidx.annotation.RestrictTo$Scope r3 = androidx.annotation.RestrictTo.Scope.GROUP_ID
                androidx.annotation.RestrictTo$Scope r4 = androidx.annotation.RestrictTo.Scope.TESTS
                androidx.annotation.RestrictTo$Scope r5 = androidx.annotation.RestrictTo.Scope.SUBCLASSES
                androidx.annotation.RestrictTo$Scope[] r0 = new androidx.annotation.RestrictTo.Scope[]{r0, r1, r2, r3, r4, r5}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.RestrictTo.Scope.$values():androidx.annotation.RestrictTo$Scope[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.annotation.RestrictTo.Scope valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<androidx.annotation.RestrictTo$Scope> r0 = androidx.annotation.RestrictTo.Scope.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.annotation.RestrictTo$Scope r1 = (androidx.annotation.RestrictTo.Scope) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.RestrictTo.Scope.valueOf(java.lang.String):androidx.annotation.RestrictTo$Scope");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.annotation.RestrictTo.Scope[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.annotation.RestrictTo$Scope[] r0 = androidx.annotation.RestrictTo.Scope.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.annotation.RestrictTo$Scope[] r0 = (androidx.annotation.RestrictTo.Scope[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.RestrictTo.Scope.values():androidx.annotation.RestrictTo$Scope[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Scope(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.RestrictTo.Scope.<init>(java.lang.String, int):void");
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
                androidx.annotation.RestrictTo$Scope r0 = new androidx.annotation.RestrictTo$Scope
                java.lang.String r1 = "LIBRARY"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.annotation.RestrictTo.Scope.LIBRARY = r0
                androidx.annotation.RestrictTo$Scope r0 = new androidx.annotation.RestrictTo$Scope
                java.lang.String r1 = "LIBRARY_GROUP"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP = r0
                androidx.annotation.RestrictTo$Scope r0 = new androidx.annotation.RestrictTo$Scope
                java.lang.String r1 = "LIBRARY_GROUP_PREFIX"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX = r0
                androidx.annotation.RestrictTo$Scope r0 = new androidx.annotation.RestrictTo$Scope
                java.lang.String r1 = "GROUP_ID"
                r2 = 3
                r0.<init>(r1, r2)
                androidx.annotation.RestrictTo.Scope.GROUP_ID = r0
                androidx.annotation.RestrictTo$Scope r0 = new androidx.annotation.RestrictTo$Scope
                java.lang.String r1 = "TESTS"
                r2 = 4
                r0.<init>(r1, r2)
                androidx.annotation.RestrictTo.Scope.TESTS = r0
                androidx.annotation.RestrictTo$Scope r0 = new androidx.annotation.RestrictTo$Scope
                java.lang.String r1 = "SUBCLASSES"
                r2 = 5
                r0.<init>(r1, r2)
                androidx.annotation.RestrictTo.Scope.SUBCLASSES = r0
                androidx.annotation.RestrictTo$Scope[] r0 = $values()
                androidx.annotation.RestrictTo.Scope.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.RestrictTo.Scope.<clinit>():void");
        }
    }
}
