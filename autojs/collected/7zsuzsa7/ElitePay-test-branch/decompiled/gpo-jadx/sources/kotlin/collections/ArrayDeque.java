package kotlin.collections;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b%\b\u0007\u0018\u0000 Y*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001YB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B\u0017\b\u0016\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\r\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u0011J%\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0012\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0007J\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010\u0006J$\u0010%\u001a\u00020\f2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0#H\u0082\b¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00028\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b)\u0010(J\u0018\u0010*\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b,\u0010 J\u0017\u0010-\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b-\u0010.J\u0018\u0010/\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0003H\u0083\b¢\u0006\u0004\b/\u0010+J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0083\b¢\u0006\u0004\b\u001a\u0010 JO\u00109\u001a\u00020\u00102>\u00106\u001a:\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010504¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u001000H\u0000¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u00020\fH\u0016¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00028\u0000¢\u0006\u0004\b<\u0010(J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b=\u0010.J\u000f\u0010>\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b>\u0010(J\u0017\u0010?\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b?\u0010 J\u0017\u0010@\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b@\u0010 J\u0017\u0010A\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\bA\u0010\u000eJ\u001d\u0010B\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\bB\u0010\u0014J\u0017\u0010C\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\bC\u0010+J\r\u0010D\u001a\u00028\u0000¢\u0006\u0004\bD\u0010(J\u000f\u0010E\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bE\u0010(J\r\u0010F\u001a\u00028\u0000¢\u0006\u0004\bF\u0010(J\u000f\u0010G\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bG\u0010(J\u001d\u0010H\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\bH\u0010\u0014J \u0010I\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010504H\u0000¢\u0006\u0004\bK\u0010LJ)\u0010M\u001a\b\u0012\u0004\u0012\u00028\u000104\"\u0004\b\u0001\u0010N2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u000104H\u0000¢\u0006\u0004\bK\u0010PJ\u0017\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010504H\u0016¢\u0006\u0004\bQ\u0010LJ)\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u000104\"\u0004\b\u0001\u0010N2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u000104H\u0016¢\u0006\u0004\bQ\u0010PR\u001e\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u00103\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010TR$\u0010V\u001a\u00020\u00032\u0006\u0010U\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bV\u0010T\u001a\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lkotlin/collections/ArrayDeque;", "E", "Lkotlin/collections/AbstractMutableList;", "", "initialCapacity", "<init>", "(I)V", "()V", "", "elements", "(Ljava/util/Collection;)V", "element", "", "add", "(Ljava/lang/Object;)Z", FirebaseAnalytics.Param.INDEX, "", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "addFirst", "(Ljava/lang/Object;)V", "addLast", "clear", "contains", "internalIndex", "copyCollectionElements", "(ILjava/util/Collection;)V", "newCapacity", "copyElements", "decremented", "(I)I", "minCapacity", "ensureCapacity", "Lkotlin/Function1;", "predicate", "filterInPlace", "(Lkotlin/jvm/functions/Function1;)Z", "first", "()Ljava/lang/Object;", "firstOrNull", "get", "(I)Ljava/lang/Object;", "incremented", "indexOf", "(Ljava/lang/Object;)I", "internalGet", "Lkotlin/Function2;", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "head", "", "", "structure", "internalStructure$kotlin_stdlib", "(Lkotlin/jvm/functions/Function2;)V", "internalStructure", "isEmpty", "()Z", "last", "lastIndexOf", "lastOrNull", "negativeMod", "positiveMod", "remove", "removeAll", "removeAt", "removeFirst", "removeFirstOrNull", "removeLast", "removeLastOrNull", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "testToArray$kotlin_stdlib", "()[Ljava/lang/Object;", "testToArray", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "toArray", "elementData", "[Ljava/lang/Object;", "I", "<set-?>", "size", "getSize", "()I", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final int defaultMinCapacity = 10;
    private static final Object[] emptyElementData;
    private static final int maxArraySize = 2147483639;
    private Object[] elementData;
    private int head;
    private int size;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // kotlin.collections.AbstractMutableList
    public int getSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.size
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.getSize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArrayDeque(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            if (r4 != 0) goto Ld
            java.lang.Object[] r4 = kotlin.collections.ArrayDeque.emptyElementData
            goto L11
        Ld:
            if (r4 <= 0) goto L14
            java.lang.Object[] r4 = new java.lang.Object[r4]
        L11:
            r3.elementData = r4
            return
        L14:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal Capacity: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArrayDeque() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.Object[] r0 = kotlin.collections.ArrayDeque.emptyElementData
            r1.elementData = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ArrayDeque(java.util.Collection<? extends E> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object[] r2 = r2.toArray(r0)
            r1.elementData = r2
            int r0 = r2.length
            r1.size = r0
            int r2 = r2.length
            if (r2 != 0) goto L20
            java.lang.Object[] r2 = kotlin.collections.ArrayDeque.emptyElementData
            r1.elementData = r2
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.<init>(java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void ensureCapacity(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 < 0) goto L27
            java.lang.Object[] r0 = r2.elementData
            int r1 = r0.length
            if (r3 > r1) goto Ld
            return
        Ld:
            java.lang.Object[] r1 = kotlin.collections.ArrayDeque.emptyElementData
            if (r0 != r1) goto L1c
            r0 = 10
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r0)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r2.elementData = r3
            return
        L1c:
            kotlin.collections.ArrayDeque$Companion r1 = kotlin.collections.ArrayDeque.INSTANCE
            int r0 = r0.length
            int r3 = r1.newCapacity$kotlin_stdlib(r0, r3)
            r2.copyElements(r3)
            return
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Deque is too big."
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.ensureCapacity(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void copyElements(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.Object[] r0 = r4.elementData
            int r1 = r4.head
            int r2 = r0.length
            r3 = 0
            kotlin.collections.ArraysKt.copyInto(r0, r5, r3, r1, r2)
            java.lang.Object[] r0 = r4.elementData
            int r1 = r0.length
            int r2 = r4.head
            int r1 = r1 - r2
            kotlin.collections.ArraysKt.copyInto(r0, r5, r1, r3, r2)
            r4.head = r3
            r4.elementData = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.copyElements(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final E internalGet(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r1.elementData
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.internalGet(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int positiveMod(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r2.elementData
            int r1 = r0.length
            if (r3 < r1) goto Lc
            int r0 = r0.length
            int r3 = r3 - r0
        Lc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.positiveMod(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int negativeMod(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 >= 0) goto Lb
            java.lang.Object[] r0 = r1.elementData
            int r0 = r0.length
            int r2 = r2 + r0
        Lb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.negativeMod(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int internalIndex(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.head
            int r0 = r0 + r2
            int r2 = r1.positiveMod(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.internalIndex(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int incremented(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r1.elementData
            int r0 = kotlin.collections.ArraysKt.getLastIndex(r0)
            if (r2 != r0) goto Lf
            r2 = 0
            goto L11
        Lf:
            int r2 = r2 + 1
        L11:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.incremented(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int decremented(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Le
            java.lang.Object[] r2 = r1.elementData
            int r2 = kotlin.collections.ArraysKt.getLastIndex(r2)
            goto L10
        Le:
            int r2 = r2 + (-1)
        L10:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.decremented(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.size()
            if (r0 != 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final E first() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L12
            java.lang.Object[] r0 = r2.elementData
            int r1 = r2.head
            r0 = r0[r1]
            return r0
        L12:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ArrayDeque is empty."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.first():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final E firstOrNull() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Ld
            r0 = 0
            goto L13
        Ld:
            java.lang.Object[] r0 = r2.elementData
            int r1 = r2.head
            r0 = r0[r1]
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.firstOrNull():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final E last() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1e
            java.lang.Object[] r0 = r3.elementData
            int r1 = r3.head
            r2 = r3
            java.util.List r2 = (java.util.List) r2
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            int r1 = r1 + r2
            int r1 = r3.positiveMod(r1)
            r0 = r0[r1]
            return r0
        L1e:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ArrayDeque is empty."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.last():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final E lastOrNull() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto Ld
            r0 = 0
            goto L1f
        Ld:
            java.lang.Object[] r0 = r3.elementData
            int r1 = r3.head
            r2 = r3
            java.util.List r2 = (java.util.List) r2
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            int r1 = r1 + r2
            int r1 = r3.positiveMod(r1)
            r0 = r0[r1]
        L1f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.lastOrNull():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void addFirst(E r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size()
            int r0 = r0 + 1
            r2.ensureCapacity(r0)
            int r0 = r2.head
            int r0 = r2.decremented(r0)
            r2.head = r0
            java.lang.Object[] r1 = r2.elementData
            r1[r0] = r3
            int r3 = r2.size()
            int r3 = r3 + 1
            r2.size = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.addFirst(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void addLast(E r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.size()
            int r0 = r0 + 1
            r3.ensureCapacity(r0)
            java.lang.Object[] r0 = r3.elementData
            int r1 = r3.head
            int r2 = r3.size()
            int r1 = r1 + r2
            int r1 = r3.positiveMod(r1)
            r0[r1] = r4
            int r4 = r3.size()
            int r4 = r4 + 1
            r3.size = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.addLast(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final E removeFirst() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L23
            java.lang.Object[] r0 = r4.elementData
            int r1 = r4.head
            r2 = r0[r1]
            r3 = 0
            r0[r1] = r3
            int r0 = r4.incremented(r1)
            r4.head = r0
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r4.size = r0
            return r2
        L23:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ArrayDeque is empty."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.removeFirst():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final E removeFirstOrNull() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Ld
            r0 = 0
            goto L11
        Ld:
            java.lang.Object r0 = r1.removeFirst()
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.removeFirstOrNull():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final E removeLast() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L29
            int r0 = r4.head
            r1 = r4
            java.util.List r1 = (java.util.List) r1
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            int r0 = r0 + r1
            int r0 = r4.positiveMod(r0)
            java.lang.Object[] r1 = r4.elementData
            r2 = r1[r0]
            r3 = 0
            r1[r0] = r3
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r4.size = r0
            return r2
        L29:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ArrayDeque is empty."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.removeLast():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final E removeLastOrNull() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Ld
            r0 = 0
            goto L11
        Ld:
            java.lang.Object r0 = r1.removeLast()
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.removeLastOrNull():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.addLast(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.add(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public void add(int r8, E r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.INSTANCE
            int r1 = r7.size()
            r0.checkPositionIndex$kotlin_stdlib(r8, r1)
            int r0 = r7.size()
            if (r8 != r0) goto L18
            r7.addLast(r9)
            return
        L18:
            if (r8 != 0) goto L1e
            r7.addFirst(r9)
            return
        L1e:
            int r0 = r7.size()
            r1 = 1
            int r0 = r0 + r1
            r7.ensureCapacity(r0)
            int r0 = r7.head
            int r0 = r0 + r8
            int r0 = r7.positiveMod(r0)
            int r2 = r7.size()
            int r2 = r2 + r1
            int r2 = r2 >> r1
            r3 = 0
            if (r8 >= r2) goto L6f
            int r8 = r7.decremented(r0)
            int r0 = r7.head
            int r0 = r7.decremented(r0)
            int r2 = r7.head
            if (r8 < r2) goto L53
            java.lang.Object[] r3 = r7.elementData
            r4 = r3[r2]
            r3[r0] = r4
            int r4 = r2 + 1
            int r5 = r8 + 1
            kotlin.collections.ArraysKt.copyInto(r3, r3, r2, r4, r5)
            goto L68
        L53:
            java.lang.Object[] r4 = r7.elementData
            int r5 = r2 + (-1)
            int r6 = r4.length
            kotlin.collections.ArraysKt.copyInto(r4, r4, r5, r2, r6)
            java.lang.Object[] r2 = r7.elementData
            int r4 = r2.length
            int r4 = r4 - r1
            r5 = r2[r3]
            r2[r4] = r5
            int r4 = r8 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r2, r3, r1, r4)
        L68:
            java.lang.Object[] r2 = r7.elementData
            r2[r8] = r9
            r7.head = r0
            goto L9c
        L6f:
            int r8 = r7.head
            int r2 = r7.size()
            int r8 = r8 + r2
            int r8 = r7.positiveMod(r8)
            if (r0 >= r8) goto L84
            java.lang.Object[] r2 = r7.elementData
            int r3 = r0 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r2, r3, r0, r8)
            goto L98
        L84:
            java.lang.Object[] r2 = r7.elementData
            kotlin.collections.ArraysKt.copyInto(r2, r2, r1, r3, r8)
            java.lang.Object[] r8 = r7.elementData
            int r2 = r8.length
            int r2 = r2 - r1
            r2 = r8[r2]
            r8[r3] = r2
            int r2 = r0 + 1
            int r3 = r8.length
            int r3 = r3 - r1
            kotlin.collections.ArraysKt.copyInto(r8, r8, r2, r0, r3)
        L98:
            java.lang.Object[] r8 = r7.elementData
            r8[r0] = r9
        L9c:
            int r8 = r7.size()
            int r8 = r8 + r1
            r7.size = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.add(int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void copyCollectionElements(int r5, java.util.Collection<? extends E> r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r0 = r6.iterator()
            java.lang.Object[] r1 = r4.elementData
            int r1 = r1.length
        Lc:
            if (r5 >= r1) goto L1f
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1f
            java.lang.Object[] r2 = r4.elementData
            java.lang.Object r3 = r0.next()
            r2[r5] = r3
            int r5 = r5 + 1
            goto Lc
        L1f:
            int r5 = r4.head
            r1 = 0
        L22:
            if (r1 >= r5) goto L35
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object[] r2 = r4.elementData
            java.lang.Object r3 = r0.next()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L22
        L35:
            int r5 = r4.size()
            int r6 = r6.size()
            int r5 = r5 + r6
            r4.size = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.copyCollectionElements(int, java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection<? extends E> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L12
            r3 = 0
            return r3
        L12:
            int r0 = r2.size()
            int r1 = r3.size()
            int r0 = r0 + r1
            r2.ensureCapacity(r0)
            int r0 = r2.head
            int r1 = r2.size()
            int r0 = r0 + r1
            int r0 = r2.positiveMod(r0)
            r2.copyCollectionElements(r0, r3)
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.addAll(java.util.Collection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r9, java.util.Collection<? extends E> r10) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.addAll(int, java.util.Collection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractList, java.util.List
    public E get(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.INSTANCE
            int r1 = r2.size()
            r0.checkElementIndex$kotlin_stdlib(r3, r1)
            java.lang.Object[] r0 = r2.elementData
            int r1 = r2.head
            int r1 = r1 + r3
            int r3 = r2.positiveMod(r1)
            r3 = r0[r3]
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.get(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public E set(int r3, E r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.INSTANCE
            int r1 = r2.size()
            r0.checkElementIndex$kotlin_stdlib(r3, r1)
            int r0 = r2.head
            int r0 = r0 + r3
            int r3 = r2.positiveMod(r0)
            java.lang.Object[] r0 = r2.elementData
            r1 = r0[r3]
            r0[r3] = r4
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.set(int, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 == r0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.contains(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.head
            int r1 = r4.size()
            int r0 = r0 + r1
            int r0 = r4.positiveMod(r0)
            int r1 = r4.head
            if (r1 >= r0) goto L27
        L14:
            if (r1 >= r0) goto L55
            java.lang.Object[] r2 = r4.elementData
            r2 = r2[r1]
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r2 == 0) goto L24
            int r5 = r4.head
        L22:
            int r1 = r1 - r5
            return r1
        L24:
            int r1 = r1 + 1
            goto L14
        L27:
            if (r1 < r0) goto L55
            java.lang.Object[] r2 = r4.elementData
            int r2 = r2.length
        L2c:
            if (r1 >= r2) goto L3e
            java.lang.Object[] r3 = r4.elementData
            r3 = r3[r1]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L3b
            int r5 = r4.head
            goto L22
        L3b:
            int r1 = r1 + 1
            goto L2c
        L3e:
            r1 = 0
        L3f:
            if (r1 >= r0) goto L55
            java.lang.Object[] r2 = r4.elementData
            r2 = r2[r1]
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r2 == 0) goto L52
            java.lang.Object[] r5 = r4.elementData
            int r5 = r5.length
            int r1 = r1 + r5
            int r5 = r4.head
            goto L22
        L52:
            int r1 = r1 + 1
            goto L3f
        L55:
            r5 = -1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.indexOf(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.head
            int r1 = r4.size()
            int r0 = r0 + r1
            int r0 = r4.positiveMod(r0)
            int r1 = r4.head
            r2 = -1
            if (r1 >= r0) goto L2c
            int r0 = r0 + (-1)
            if (r1 > r0) goto L62
        L19:
            java.lang.Object[] r3 = r4.elementData
            r3 = r3[r0]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L27
            int r5 = r4.head
        L25:
            int r0 = r0 - r5
            return r0
        L27:
            if (r0 == r1) goto L62
            int r0 = r0 + (-1)
            goto L19
        L2c:
            if (r1 <= r0) goto L62
            int r0 = r0 + (-1)
        L30:
            if (r2 >= r0) goto L46
            java.lang.Object[] r1 = r4.elementData
            r1 = r1[r0]
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L43
            java.lang.Object[] r5 = r4.elementData
            int r5 = r5.length
            int r0 = r0 + r5
            int r5 = r4.head
            goto L25
        L43:
            int r0 = r0 + (-1)
            goto L30
        L46:
            java.lang.Object[] r0 = r4.elementData
            int r0 = kotlin.collections.ArraysKt.getLastIndex(r0)
            int r1 = r4.head
            if (r1 > r0) goto L62
        L50:
            java.lang.Object[] r3 = r4.elementData
            r3 = r3[r0]
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 == 0) goto L5d
            int r5 = r4.head
            goto L25
        L5d:
            if (r0 == r1) goto L62
            int r0 = r0 + (-1)
            goto L50
        L62:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.lastIndexOf(java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 != r0) goto Le
            r2 = 0
            return r2
        Le:
            r1.remove(r2)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.remove(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // kotlin.collections.AbstractMutableList
    public E removeAt(int r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.INSTANCE
            int r1 = r8.size()
            r0.checkElementIndex$kotlin_stdlib(r9, r1)
            r0 = r8
            java.util.List r0 = (java.util.List) r0
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            if (r9 != r1) goto L1c
            java.lang.Object r9 = r8.removeLast()
            return r9
        L1c:
            if (r9 != 0) goto L23
            java.lang.Object r9 = r8.removeFirst()
            return r9
        L23:
            int r1 = r8.head
            int r1 = r1 + r9
            int r1 = r8.positiveMod(r1)
            java.lang.Object[] r2 = r8.elementData
            r2 = r2[r1]
            int r3 = r8.size()
            r4 = 1
            int r3 = r3 >> r4
            r5 = 0
            r6 = 0
            if (r9 >= r3) goto L67
            int r9 = r8.head
            if (r1 < r9) goto L44
            java.lang.Object[] r0 = r8.elementData
            int r3 = r9 + 1
            kotlin.collections.ArraysKt.copyInto(r0, r0, r3, r9, r1)
            goto L5a
        L44:
            java.lang.Object[] r9 = r8.elementData
            kotlin.collections.ArraysKt.copyInto(r9, r9, r4, r6, r1)
            java.lang.Object[] r9 = r8.elementData
            int r0 = r9.length
            int r0 = r0 - r4
            r0 = r9[r0]
            r9[r6] = r0
            int r0 = r8.head
            int r1 = r0 + 1
            int r3 = r9.length
            int r3 = r3 - r4
            kotlin.collections.ArraysKt.copyInto(r9, r9, r1, r0, r3)
        L5a:
            java.lang.Object[] r9 = r8.elementData
            int r0 = r8.head
            r9[r0] = r5
            int r9 = r8.incremented(r0)
            r8.head = r9
            goto L97
        L67:
            int r9 = r8.head
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            int r9 = r9 + r0
            int r9 = r8.positiveMod(r9)
            if (r1 > r9) goto L7e
            java.lang.Object[] r0 = r8.elementData
            int r3 = r1 + 1
            int r6 = r9 + 1
            kotlin.collections.ArraysKt.copyInto(r0, r0, r1, r3, r6)
            goto L93
        L7e:
            java.lang.Object[] r0 = r8.elementData
            int r3 = r1 + 1
            int r7 = r0.length
            kotlin.collections.ArraysKt.copyInto(r0, r0, r1, r3, r7)
            java.lang.Object[] r0 = r8.elementData
            int r1 = r0.length
            int r1 = r1 - r4
            r3 = r0[r6]
            r0[r1] = r3
            int r1 = r9 + 1
            kotlin.collections.ArraysKt.copyInto(r0, r0, r6, r4, r1)
        L93:
            java.lang.Object[] r0 = r8.elementData
            r0[r9] = r5
        L97:
            int r9 = r8.size()
            int r9 = r9 - r4
            r8.size = r9
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.removeAt(int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final boolean filterInPlace(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r12) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto La0
            java.lang.Object[] r0 = r11.elementData
            int r0 = r0.length
            if (r0 != 0) goto L13
            goto La0
        L13:
            int r0 = r11.head
            int r2 = r11.size()
            int r0 = r0 + r2
            int r0 = r11.positiveMod(r0)
            int r2 = r11.head
            r3 = 0
            r4 = 1
            if (r2 >= r0) goto L49
            r5 = r2
        L25:
            if (r2 >= r0) goto L43
            java.lang.Object[] r6 = r11.elementData
            r6 = r6[r2]
            java.lang.Object r7 = r12.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L3f
            java.lang.Object[] r7 = r11.elementData
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L40
        L3f:
            r1 = r4
        L40:
            int r2 = r2 + 1
            goto L25
        L43:
            java.lang.Object[] r12 = r11.elementData
            kotlin.collections.ArraysKt.fill(r12, r3, r5, r0)
            goto L95
        L49:
            java.lang.Object[] r5 = r11.elementData
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L4e:
            if (r2 >= r5) goto L6e
            java.lang.Object[] r8 = r11.elementData
            r9 = r8[r2]
            r8[r2] = r3
            java.lang.Object r8 = r12.invoke(r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L6a
            java.lang.Object[] r8 = r11.elementData
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L6b
        L6a:
            r7 = r4
        L6b:
            int r2 = r2 + 1
            goto L4e
        L6e:
            int r2 = r11.positiveMod(r6)
            r5 = r2
        L73:
            if (r1 >= r0) goto L94
            java.lang.Object[] r2 = r11.elementData
            r6 = r2[r1]
            r2[r1] = r3
            java.lang.Object r2 = r12.invoke(r6)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L90
            java.lang.Object[] r2 = r11.elementData
            r2[r5] = r6
            int r5 = r11.incremented(r5)
            goto L91
        L90:
            r7 = r4
        L91:
            int r1 = r1 + 1
            goto L73
        L94:
            r1 = r7
        L95:
            if (r1 == 0) goto La0
            int r12 = r11.head
            int r5 = r5 - r12
            int r12 = r11.negativeMod(r5)
            r11.size = r12
        La0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.filterInPlace(kotlin.jvm.functions.Function1):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.head
            int r1 = r6.size()
            int r0 = r0 + r1
            int r0 = r6.positiveMod(r0)
            int r1 = r6.head
            r2 = 0
            r3 = 0
            if (r1 >= r0) goto L1c
            java.lang.Object[] r4 = r6.elementData
            kotlin.collections.ArraysKt.fill(r4, r3, r1, r0)
            goto L32
        L1c:
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L32
            java.lang.Object[] r1 = r6.elementData
            int r4 = r6.head
            int r5 = r1.length
            kotlin.collections.ArraysKt.fill(r1, r3, r4, r5)
            java.lang.Object[] r1 = r6.elementData
            kotlin.collections.ArraysKt.fill(r1, r3, r2, r0)
        L32:
            r6.head = r2
            r6.size = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "array"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.length
            int r1 = r7.size()
            if (r0 < r1) goto L12
            goto L1a
        L12:
            int r0 = r7.size()
            java.lang.Object[] r8 = kotlin.collections.ArraysKt.arrayOfNulls(r8, r0)
        L1a:
            int r0 = r7.head
            int r1 = r7.size()
            int r0 = r0 + r1
            int r4 = r7.positiveMod(r0)
            int r3 = r7.head
            if (r3 >= r4) goto L33
            java.lang.Object[] r0 = r7.elementData
            r5 = 2
            r6 = 0
            r2 = 0
            r1 = r8
            kotlin.collections.ArraysKt.copyInto$default(r0, r1, r2, r3, r4, r5, r6)
            goto L4e
        L33:
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4e
            java.lang.Object[] r0 = r7.elementData
            int r1 = r7.head
            int r2 = r0.length
            r3 = 0
            kotlin.collections.ArraysKt.copyInto(r0, r8, r3, r1, r2)
            java.lang.Object[] r0 = r7.elementData
            int r1 = r0.length
            int r2 = r7.head
            int r1 = r1 - r2
            kotlin.collections.ArraysKt.copyInto(r0, r8, r1, r3, r4)
        L4e:
            int r0 = r8.length
            int r1 = r7.size()
            if (r0 <= r1) goto L5c
            int r0 = r7.size()
            r1 = 0
            r8[r0] = r1
        L5c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.toArray(java.lang.Object[]):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public java.lang.Object[] toArray() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.size()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object[] r0 = r1.toArray(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.toArray():java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final <T> T[] testToArray$kotlin_stdlib(T[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "array"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Object[] r2 = r1.toArray(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.testToArray$kotlin_stdlib(java.lang.Object[]):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.Object[] testToArray$kotlin_stdlib() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = r1.toArray()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.testToArray$kotlin_stdlib():java.lang.Object[]");
    }

    /* JADX INFO: compiled from: ArrayDeque.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lkotlin/collections/ArrayDeque$Companion;", "", "<init>", "()V", "", "oldCapacity", "minCapacity", "newCapacity$kotlin_stdlib", "(II)I", "newCapacity", "defaultMinCapacity", "I", "", "emptyElementData", "[Ljava/lang/Object;", "maxArraySize", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.Companion.<init>(kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public final int newCapacity$kotlin_stdlib(int r3, int r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3 >> 1
                int r3 = r3 + r0
                int r0 = r3 - r4
                if (r0 >= 0) goto Ld
                r3 = r4
            Ld:
                r0 = 2147483639(0x7ffffff7, float:NaN)
                int r1 = r3 - r0
                if (r1 <= 0) goto L1b
                if (r4 <= r0) goto L1a
                r3 = 2147483647(0x7fffffff, float:NaN)
                goto L1b
            L1a:
                r3 = r0
            L1b:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.Companion.newCapacity$kotlin_stdlib(int, int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Companion() {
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.Companion.<init>():void");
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
    public final void internalStructure$kotlin_stdlib(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Object[], kotlin.Unit> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "structure"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r2.head
            int r1 = r2.size()
            int r0 = r0 + r1
            int r0 = r2.positiveMod(r0)
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L25
            int r1 = r2.head
            if (r1 >= r0) goto L20
            goto L25
        L20:
            java.lang.Object[] r0 = r2.elementData
            int r0 = r0.length
            int r1 = r1 - r0
            goto L27
        L25:
            int r1 = r2.head
        L27:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = r2.toArray()
            r3.invoke(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.internalStructure$kotlin_stdlib(kotlin.jvm.functions.Function2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r12) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L93
            java.lang.Object[] r0 = r11.elementData
            int r0 = r0.length
            if (r0 != 0) goto L18
            goto L93
        L18:
            int r0 = r11.head
            int r2 = r11.size()
            int r0 = r0 + r2
            int r0 = r11.positiveMod(r0)
            int r2 = r11.head
            r3 = 0
            r4 = 1
            if (r2 >= r0) goto L48
            r5 = r2
        L2a:
            if (r2 >= r0) goto L42
            java.lang.Object[] r6 = r11.elementData
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 != 0) goto L3e
            java.lang.Object[] r7 = r11.elementData
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L3f
        L3e:
            r1 = r4
        L3f:
            int r2 = r2 + 1
            goto L2a
        L42:
            java.lang.Object[] r12 = r11.elementData
            kotlin.collections.ArraysKt.fill(r12, r3, r5, r0)
            goto L88
        L48:
            java.lang.Object[] r5 = r11.elementData
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L4d:
            if (r2 >= r5) goto L67
            java.lang.Object[] r8 = r11.elementData
            r9 = r8[r2]
            r8[r2] = r3
            boolean r8 = r12.contains(r9)
            if (r8 != 0) goto L63
            java.lang.Object[] r8 = r11.elementData
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L64
        L63:
            r7 = r4
        L64:
            int r2 = r2 + 1
            goto L4d
        L67:
            int r2 = r11.positiveMod(r6)
            r5 = r2
        L6c:
            if (r1 >= r0) goto L87
            java.lang.Object[] r2 = r11.elementData
            r6 = r2[r1]
            r2[r1] = r3
            boolean r2 = r12.contains(r6)
            if (r2 != 0) goto L83
            java.lang.Object[] r2 = r11.elementData
            r2[r5] = r6
            int r5 = r11.incremented(r5)
            goto L84
        L83:
            r7 = r4
        L84:
            int r1 = r1 + 1
            goto L6c
        L87:
            r1 = r7
        L88:
            if (r1 == 0) goto L93
            int r12 = r11.head
            int r5 = r5 - r12
            int r12 = r11.negativeMod(r5)
            r11.size = r12
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.removeAll(java.util.Collection):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r12) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L93
            java.lang.Object[] r0 = r11.elementData
            int r0 = r0.length
            if (r0 != 0) goto L18
            goto L93
        L18:
            int r0 = r11.head
            int r2 = r11.size()
            int r0 = r0 + r2
            int r0 = r11.positiveMod(r0)
            int r2 = r11.head
            r3 = 0
            r4 = 1
            if (r2 >= r0) goto L48
            r5 = r2
        L2a:
            if (r2 >= r0) goto L42
            java.lang.Object[] r6 = r11.elementData
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 == 0) goto L3e
            java.lang.Object[] r7 = r11.elementData
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L3f
        L3e:
            r1 = r4
        L3f:
            int r2 = r2 + 1
            goto L2a
        L42:
            java.lang.Object[] r12 = r11.elementData
            kotlin.collections.ArraysKt.fill(r12, r3, r5, r0)
            goto L88
        L48:
            java.lang.Object[] r5 = r11.elementData
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L4d:
            if (r2 >= r5) goto L67
            java.lang.Object[] r8 = r11.elementData
            r9 = r8[r2]
            r8[r2] = r3
            boolean r8 = r12.contains(r9)
            if (r8 == 0) goto L63
            java.lang.Object[] r8 = r11.elementData
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L64
        L63:
            r7 = r4
        L64:
            int r2 = r2 + 1
            goto L4d
        L67:
            int r2 = r11.positiveMod(r6)
            r5 = r2
        L6c:
            if (r1 >= r0) goto L87
            java.lang.Object[] r2 = r11.elementData
            r6 = r2[r1]
            r2[r1] = r3
            boolean r2 = r12.contains(r6)
            if (r2 == 0) goto L83
            java.lang.Object[] r2 = r11.elementData
            r2[r5] = r6
            int r5 = r11.incremented(r5)
            goto L84
        L83:
            r7 = r4
        L84:
            int r1 = r1 + 1
            goto L6c
        L87:
            r1 = r7
        L88:
            if (r1 == 0) goto L93
            int r12 = r11.head
            int r5 = r5 - r12
            int r12 = r11.negativeMod(r5)
            r11.size = r12
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.retainAll(java.util.Collection):boolean");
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
            kotlin.collections.ArrayDeque$Companion r0 = new kotlin.collections.ArrayDeque$Companion
            r1 = 0
            r0.<init>(r1)
            kotlin.collections.ArrayDeque.INSTANCE = r0
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            kotlin.collections.ArrayDeque.emptyElementData = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.ArrayDeque.<clinit>():void");
    }
}
