package io.github.supermonster003.autojs6.toolsample.javasample;

import org.autojs.plugin.common.api.PluginInfo;
import org.autojs.plugin.tool.api.PluginToolCall;
import org.autojs.plugin.tool.api.PluginToolErrorCodes;
import org.autojs.plugin.tool.api.PluginToolException;
import org.autojs.plugin.tool.api.PluginToolProviderService;
import org.autojs.plugin.tool.api.PluginToolResult;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * The plugin tool provider of this sample. PluginToolProviderService answers the Binder calls of AutoJs6 (version checks,
 * worker threads, cancel, limits); this class only says who the plugin is, which tools it has and how they run.
 */
public class SampleToolProviderService extends PluginToolProviderService {

    private volatile String catalog;

    @Override
    protected PluginInfo createPluginInfo() {
        PluginInfo info = new PluginInfo();
        info.setName("Tool Sample (Java)");
        info.setDescription(getString(R.string.plugin_description));
        info.setInstruction("plugins.tools.call(\"javasample_hash\", {file: \"a.txt\"})");
        info.setAuthor("SuperMonster003");
        info.setVersionName(BuildConfig.VERSION_NAME);
        info.setVersionCode(BuildConfig.VERSION_CODE);
        info.setId("toolsample-java");
        info.setEngine("toolsample");
        info.setVariant("java");
        info.setSupportedAbis(new String[]{"noarch"});
        return info;
    }

    @Override
    protected String createCatalogJson() {
        String text = catalog;
        if (text == null) {
            try (InputStream stream = getAssets().open("catalog.json")) {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                byte[] buffer = new byte[8192];
                int read;
                while ((read = stream.read(buffer)) >= 0) out.write(buffer, 0, read);
                text = new String(out.toByteArray(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                throw new PluginToolException(PluginToolErrorCodes.FAILED, "the catalog could not be read", e);
            }
            catalog = text;
        }
        return text;
    }

    @Override
    protected PluginToolResult onCall(PluginToolCall call) throws Exception {
        switch (call.getTool()) {
            case "hash":
                return HashTool.run(call);
            case "thumbnail":
                return ThumbnailTool.run(call);
            case "split":
                return SplitTool.run(call);
            default:
                throw new PluginToolException(PluginToolErrorCodes.UNKNOWN_TOOL, "no tool " + call.getTool());
        }
    }
}
