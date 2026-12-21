package org.shanling.richauto.ui.floating;

import org.shanling.richauto.ui.enhancedfloaty.FloatyService;

public interface CircularMenuFloaty {

    CircularActionView inflateActionView(FloatyService service, CircularMenuWindow window);

    CircularActionMenu inflateMenuItems(FloatyService service, CircularMenuWindow window);

}
