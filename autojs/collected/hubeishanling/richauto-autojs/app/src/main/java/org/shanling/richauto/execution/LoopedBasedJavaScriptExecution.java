package org.shanling.richauto.execution;

import org.shanling.richauto.AbstractAutoJs;
import org.shanling.richauto.core.looper.Loopers;
import org.shanling.richauto.engine.LoopBasedJavaScriptEngine;
import org.shanling.richauto.engine.ScriptEngine;
import org.shanling.richauto.engine.ScriptEngineManager;
import org.shanling.richauto.inrt.autojs.LoopBasedJavaScriptEngineWithDecryption;
import org.shanling.richauto.script.JavaScriptSource;
import org.shanling.richauto.script.ScriptSource;

/**
 * Created by Stardust on Oct 27, 2017.
 */
public class LoopedBasedJavaScriptExecution extends RunnableScriptExecution {

    public LoopedBasedJavaScriptExecution(ScriptEngineManager manager, ScriptExecutionTask task) {
        super(manager, task);
    }

    protected Object doExecution(ScriptEngine<? extends ScriptSource> engine) {
        engine.setTag(ScriptEngine.TAG_SOURCE, getSource());
        getListener().onStart(this);
        long delay = getConfig().getDelay();
        sleep(delay);
        long interval = getConfig().getInterval();

        var javaScriptEngine = AbstractAutoJs.isInrt()
                ? (LoopBasedJavaScriptEngineWithDecryption) engine
                : (LoopBasedJavaScriptEngine) engine;
        javaScriptEngine.getRuntime().loopers.setMainLooperQuitHandler(new Loopers.LooperQuitHandler() {
            long times = getConfig().getLoopTimes() == 0 ? Integer.MAX_VALUE : getConfig().getLoopTimes();

            @Override
            public boolean shouldQuit() {
                times--;
                if (times > 0) {
                    sleep(interval);
                    javaScriptEngine.execute(getSource());
                    return false;
                }
                javaScriptEngine.getRuntime().loopers.setMainLooperQuitHandler(null);
                return true;
            }
        });
        javaScriptEngine.execute(getSource());

        return null;
    }

    @Override
    public JavaScriptSource getSource() {
        return (JavaScriptSource) super.getSource();
    }

}
