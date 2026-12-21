package vUK9P3.rXk2j6.r1OjN7;

import android.app.Activity;
import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: INotchScreen.java */
/* JADX INFO: loaded from: classes2.dex */
public interface scmFl8 {

    /* JADX INFO: compiled from: INotchScreen.java */
    public interface dKHgG3 {
        void onResult(vHHVj5 vhhvj5);
    }

    /* JADX INFO: compiled from: INotchScreen.java */
    public interface oUW3v1 {
        void onResult(boolean z);
    }

    /* JADX INFO: compiled from: INotchScreen.java */
    public interface vzJrc4 {
        void onResult(List<Rect> list);
    }

    void getNotchRect(Activity activity, vzJrc4 vzjrc4);

    boolean hasNotch(Activity activity);

    void setDisplayInNotch(Activity activity);

    /* JADX INFO: compiled from: INotchScreen.java */
    public static class vHHVj5 {
        public boolean hasNotch;
        public List<Rect> notchRects;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public vHHVj5() {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.scmFl8.vHHVj5.<init>():void");
        }
    }
}
