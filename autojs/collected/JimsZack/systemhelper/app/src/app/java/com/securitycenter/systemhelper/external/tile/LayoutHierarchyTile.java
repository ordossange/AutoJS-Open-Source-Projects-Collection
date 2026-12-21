package com.securitycenter.systemhelper.external.tile;

import android.content.Context;
import com.securitycenter.systemhelper.core.accessibility.Capture;
import com.securitycenter.systemhelper.ui.floating.FullScreenFloatyWindow;
import com.securitycenter.systemhelper.ui.floating.layoutinspector.LayoutHierarchyFloatyWindow;

public class LayoutHierarchyTile extends LayoutInspectTileService {

    @Override
    protected FullScreenFloatyWindow onCreateWindow(Capture capture, Context context) {
        return new LayoutHierarchyFloatyWindow(capture, context, true) {
            @Override
            public void close() {
                super.close();
                updateTile();
            }
        };
    }
}
