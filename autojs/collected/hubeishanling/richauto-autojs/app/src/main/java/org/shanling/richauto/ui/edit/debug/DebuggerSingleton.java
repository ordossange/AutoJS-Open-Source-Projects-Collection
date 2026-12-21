package org.shanling.richauto.ui.edit.debug;

import org.shanling.richauto.AutoJs;
import org.shanling.richauto.rhino.debug.Debugger;
import org.mozilla.javascript.ContextFactory;

public class DebuggerSingleton {

    private static final Debugger sDebugger = new Debugger(AutoJs.getInstance().getScriptEngineService(), ContextFactory.getGlobal());

    public static Debugger get(){
        return sDebugger;
    }

}
