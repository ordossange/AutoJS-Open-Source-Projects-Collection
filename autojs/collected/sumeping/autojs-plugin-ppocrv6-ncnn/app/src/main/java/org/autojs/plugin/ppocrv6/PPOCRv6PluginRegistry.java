package org.autojs.plugin.ppocrv6;

import android.content.Context;
import android.util.Log;

import org.autojs.plugin.sdk.Plugin;
import org.autojs.plugin.sdk.PluginLoader;
import org.autojs.plugin.sdk.PluginRegistry;

/**
 * Compatibility registry name used by the working pure-v6 plugin.
 * Keeps AutoJS Pro plugin discovery/cache behavior identical while routing to ncnn/Vulkan backend.
 */
public class PPOCRv6PluginRegistry extends PluginRegistry {
    private static final String TAG = "PPOCRv6NcnnPlugin";

    static {
        Log.i(TAG, "PPOCRv6PluginRegistry static init: registering compatibility loader");
        registerDefaultPlugin(new PluginLoader() {
            @Override
            public Plugin load(Context context, Context selfContext, Object runtime, Object topLevelScope) {
                Log.i(TAG, "PPOCRv6PluginRegistry.load: creating PPOCRv6Plugin compatibility wrapper");
                return new PPOCRv6Plugin(context, selfContext, runtime, topLevelScope);
            }
        });
    }
}
