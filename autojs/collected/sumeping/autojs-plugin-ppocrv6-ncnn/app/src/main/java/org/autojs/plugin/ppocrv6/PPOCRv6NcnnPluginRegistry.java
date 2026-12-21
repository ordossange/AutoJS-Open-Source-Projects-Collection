package org.autojs.plugin.ppocrv6;

import android.content.Context;
import android.util.Log;

import org.autojs.plugin.sdk.Plugin;
import org.autojs.plugin.sdk.PluginLoader;
import org.autojs.plugin.sdk.PluginRegistry;

/** Registers the PP-OCRv6 ncnn/Vulkan plugin with AutoJS Pro. */
public class PPOCRv6NcnnPluginRegistry extends PluginRegistry {
    static {
        Log.i("PPOCRv6NcnnPlugin", "PPOCRv6NcnnPluginRegistry static init");
        registerDefaultPlugin(new PluginLoader() {
            @Override
            public Plugin load(Context context, Context selfContext, Object runtime, Object topLevelScope) {
                Log.i("PPOCRv6NcnnPlugin", "PPOCRv6NcnnPluginRegistry.load called"); return new PPOCRv6NcnnPlugin(context, selfContext, runtime, topLevelScope);
            }
        });
    }
}
