package androidx.annotation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;

/* JADX INFO: compiled from: InspectableProperty.kt */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0011R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0006¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0014R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0015R\u0011\u0010\t\u001a\u00020\b8\u0006¢\u0006\u0006\u001a\u0004\b\t\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/annotation/InspectableProperty;", "", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "attributeId", "", "hasAttributeId", "Landroidx/annotation/InspectableProperty$ValueType;", "valueType", "", "Landroidx/annotation/InspectableProperty$EnumEntry;", "enumMapping", "Landroidx/annotation/InspectableProperty$FlagEntry;", "flagMapping", "<init>", "(Ljava/lang/String;IZLandroidx/annotation/InspectableProperty$ValueType;Lkotlin/Array;Lkotlin/Array;)V", "()I", "()[Landroidx/annotation/InspectableProperty$EnumEntry;", "()[Landroidx/annotation/InspectableProperty$FlagEntry;", "()Z", "()Ljava/lang/String;", "()Landroidx/annotation/InspectableProperty$ValueType;", "EnumEntry", "FlagEntry", "ValueType", "annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(message = "Replaced by the {@code androidx.resourceinpsection} package.")
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface InspectableProperty {

    /* JADX INFO: compiled from: InspectableProperty.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\bR\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Landroidx/annotation/InspectableProperty$EnumEntry;", "", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "value", "<init>", "(Ljava/lang/String;I)V", "()Ljava/lang/String;", "()I", "annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface EnumEntry {
        String name();

        int value();
    }

    /* JADX INFO: compiled from: InspectableProperty.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\nR\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\u001a\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/annotation/InspectableProperty$FlagEntry;", "", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", TypedValues.AttributesType.S_TARGET, "mask", "<init>", "(Ljava/lang/String;II)V", "()I", "()Ljava/lang/String;", "annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface FlagEntry {
        int mask() default 0;

        String name();

        int target();
    }

    int attributeId() default 0;

    EnumEntry[] enumMapping() default {};

    FlagEntry[] flagMapping() default {};

    boolean hasAttributeId() default true;

    String name() default "";

    ValueType valueType() default ValueType.INFERRED;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: InspectableProperty.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Landroidx/annotation/InspectableProperty$ValueType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "INFERRED", "INT_ENUM", "INT_FLAG", "COLOR", "GRAVITY", "RESOURCE_ID", "annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ValueType {
        private static final /* synthetic */ ValueType[] $VALUES;
        public static final ValueType COLOR;
        public static final ValueType GRAVITY;
        public static final ValueType INFERRED;
        public static final ValueType INT_ENUM;
        public static final ValueType INT_FLAG;
        public static final ValueType NONE;
        public static final ValueType RESOURCE_ID;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static final /* synthetic */ androidx.annotation.InspectableProperty.ValueType[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.annotation.InspectableProperty$ValueType r0 = androidx.annotation.InspectableProperty.ValueType.NONE
                androidx.annotation.InspectableProperty$ValueType r1 = androidx.annotation.InspectableProperty.ValueType.INFERRED
                androidx.annotation.InspectableProperty$ValueType r2 = androidx.annotation.InspectableProperty.ValueType.INT_ENUM
                androidx.annotation.InspectableProperty$ValueType r3 = androidx.annotation.InspectableProperty.ValueType.INT_FLAG
                androidx.annotation.InspectableProperty$ValueType r4 = androidx.annotation.InspectableProperty.ValueType.COLOR
                androidx.annotation.InspectableProperty$ValueType r5 = androidx.annotation.InspectableProperty.ValueType.GRAVITY
                androidx.annotation.InspectableProperty$ValueType r6 = androidx.annotation.InspectableProperty.ValueType.RESOURCE_ID
                androidx.annotation.InspectableProperty$ValueType[] r0 = new androidx.annotation.InspectableProperty.ValueType[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.InspectableProperty.ValueType.$values():androidx.annotation.InspectableProperty$ValueType[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.annotation.InspectableProperty.ValueType valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<androidx.annotation.InspectableProperty$ValueType> r0 = androidx.annotation.InspectableProperty.ValueType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.annotation.InspectableProperty$ValueType r1 = (androidx.annotation.InspectableProperty.ValueType) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.InspectableProperty.ValueType.valueOf(java.lang.String):androidx.annotation.InspectableProperty$ValueType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.annotation.InspectableProperty.ValueType[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.annotation.InspectableProperty$ValueType[] r0 = androidx.annotation.InspectableProperty.ValueType.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.annotation.InspectableProperty$ValueType[] r0 = (androidx.annotation.InspectableProperty.ValueType[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.InspectableProperty.ValueType.values():androidx.annotation.InspectableProperty$ValueType[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ValueType(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.InspectableProperty.ValueType.<init>(java.lang.String, int):void");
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
                androidx.annotation.InspectableProperty$ValueType r0 = new androidx.annotation.InspectableProperty$ValueType
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.annotation.InspectableProperty.ValueType.NONE = r0
                androidx.annotation.InspectableProperty$ValueType r0 = new androidx.annotation.InspectableProperty$ValueType
                java.lang.String r1 = "INFERRED"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.annotation.InspectableProperty.ValueType.INFERRED = r0
                androidx.annotation.InspectableProperty$ValueType r0 = new androidx.annotation.InspectableProperty$ValueType
                java.lang.String r1 = "INT_ENUM"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.annotation.InspectableProperty.ValueType.INT_ENUM = r0
                androidx.annotation.InspectableProperty$ValueType r0 = new androidx.annotation.InspectableProperty$ValueType
                java.lang.String r1 = "INT_FLAG"
                r2 = 3
                r0.<init>(r1, r2)
                androidx.annotation.InspectableProperty.ValueType.INT_FLAG = r0
                androidx.annotation.InspectableProperty$ValueType r0 = new androidx.annotation.InspectableProperty$ValueType
                java.lang.String r1 = "COLOR"
                r2 = 4
                r0.<init>(r1, r2)
                androidx.annotation.InspectableProperty.ValueType.COLOR = r0
                androidx.annotation.InspectableProperty$ValueType r0 = new androidx.annotation.InspectableProperty$ValueType
                java.lang.String r1 = "GRAVITY"
                r2 = 5
                r0.<init>(r1, r2)
                androidx.annotation.InspectableProperty.ValueType.GRAVITY = r0
                androidx.annotation.InspectableProperty$ValueType r0 = new androidx.annotation.InspectableProperty$ValueType
                java.lang.String r1 = "RESOURCE_ID"
                r2 = 6
                r0.<init>(r1, r2)
                androidx.annotation.InspectableProperty.ValueType.RESOURCE_ID = r0
                androidx.annotation.InspectableProperty$ValueType[] r0 = $values()
                androidx.annotation.InspectableProperty.ValueType.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.annotation.InspectableProperty.ValueType.<clinit>():void");
        }
    }
}
