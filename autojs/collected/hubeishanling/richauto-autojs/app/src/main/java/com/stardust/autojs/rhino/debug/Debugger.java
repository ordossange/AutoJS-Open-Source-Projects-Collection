package com.stardust.autojs.rhino.debug;

import org.shanling.richauto.engine.ScriptEngineService;
import org.mozilla.javascript.ContextFactory;

public class Debugger extends org.shanling.richauto.rhino.debug.Debugger {
    public Debugger(ScriptEngineService scriptEngineService, ContextFactory contextFactory) {
        super(scriptEngineService, contextFactory);
    }
}
