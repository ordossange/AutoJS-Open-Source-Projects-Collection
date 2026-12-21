package org.autojs.plugin.ppocrv6;

import android.content.Context;
import android.util.Log;

/**
 * Compatibility plugin class name used by the working pure-v6 plugin.
 * Implementation is inherited from PPOCRv6NcnnPlugin.
 */
public class PPOCRv6Plugin extends PPOCRv6NcnnPlugin {
    private static final String TAG = "PPOCRv6NcnnPlugin";

    public PPOCRv6Plugin(Context context, Context selfContext, Object runtime, Object topLevelScope) {
        super(context, selfContext, runtime, topLevelScope);
        Log.i(TAG, "PPOCRv6Plugin compatibility wrapper constructed");
    }

    @Override
    public String getAssetsScriptDir() {
        // Use the old pure-v6 asset directory name to avoid AutoJS cache/loader mismatch.
        return "plugin-ppocrv6";
    }
}
