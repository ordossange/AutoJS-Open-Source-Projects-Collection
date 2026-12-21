package org.shanling.richauto.external.tile;

import android.content.Context;
import org.shanling.richauto.core.accessibility.Capture;
import org.shanling.richauto.ui.floating.FullScreenFloatyWindow;
import org.shanling.richauto.ui.floating.layoutinspector.LayoutHierarchyFloatyWindow;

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
