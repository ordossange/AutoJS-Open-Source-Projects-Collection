package vUK9P3.vj.teUXU7.ui.ehi0B9;

import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.vj.teUXU7.nrbxh9.uVtpm0;
import vUK9P3.vj.teUXU7.uGmoy8.vRxXZ1;

/* JADX INFO: loaded from: classes2.dex */
public class t4Zzp7 extends AppCompatActivity {
    private uVtpm0 adapter;
    private List<vRxXZ1> list;
    private RecyclerView rcv;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public t4Zzp7() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.list = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.ehi0B9.t4Zzp7.<init>():void");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zWJ8xt1 = jcUT21.wJ8xt1(motionEvent);
        return !zWJ8xt1 ? super.dispatchTouchEvent(motionEvent) : zWJ8xt1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.opRe27(r4, r5)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onCreate(r5)
            r5 = 2131492937(0x7f0c0049, float:1.860934E38)
            r4.setContentView(r5)
            r5 = 2131297287(0x7f090407, float:1.8212515E38)
            android.view.View r5 = r4.findViewById(r5)
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            r4.rcv = r5
            r5 = 0
        L1d:
            r0 = 20
            if (r5 >= r0) goto L41
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vRxXZ1> r0 = r4.list
            vUK9P3.vj.teUXU7.uGmoy8.vRxXZ1 r1 = new vUK9P3.vj.teUXU7.uGmoy8.vRxXZ1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "DDI7"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            r0.add(r1)
            int r5 = r5 + 1
            goto L1d
        L41:
            vUK9P3.vj.teUXU7.nrbxh9.uVtpm0 r5 = new vUK9P3.vj.teUXU7.nrbxh9.uVtpm0
            r0 = 2131493135(0x7f0c010f, float:1.8609742E38)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vRxXZ1> r1 = r4.list
            r5.<init>(r0, r1)
            r4.adapter = r5
            androidx.recyclerview.widget.LinearLayoutManager r5 = new androidx.recyclerview.widget.LinearLayoutManager
            r5.<init>(r4)
            androidx.recyclerview.widget.RecyclerView r0 = r4.rcv
            r0.setLayoutManager(r5)
            androidx.recyclerview.widget.RecyclerView r5 = r4.rcv
            vUK9P3.vj.teUXU7.nrbxh9.uVtpm0 r0 = r4.adapter
            r5.setAdapter(r0)
            androidx.recyclerview.widget.RecyclerView r5 = r4.rcv
            vUK9P3.vj.teUXU7.ui.ehi0B9.t4Zzp7$1 r0 = new vUK9P3.vj.teUXU7.ui.ehi0B9.t4Zzp7$1
            r0.<init>(r4)
            r5.addOnItemTouchListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.ehi0B9.t4Zzp7.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, InterruptedException, NoSuchMethodException, InstantiationException, ClassNotFoundException, IOException, CloneNotSupportedException, InvocationTargetException {
        yUUEw2.bOR6l3(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        yUUEw2.sOWpc8(this);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        yUUEw2.cCriL3(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zDBRgU4 = jcUT21.dBRgU4(motionEvent);
        return !zDBRgU4 ? super.onTouchEvent(motionEvent) : zDBRgU4;
    }
}
