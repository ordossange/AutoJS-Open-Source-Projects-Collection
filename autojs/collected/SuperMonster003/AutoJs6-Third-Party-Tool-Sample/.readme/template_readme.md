<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="{{ repo_url }}/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="{{ repo_url }}/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>{{ text_synopsis }}</p>

  <p>
    <a href="{{ license_url }}"><img alt="License" src="https://img.shields.io/github/license/{{ repo_slug }}?color=534BAE&label=License"/></a>
  </p>
</div>

******

### {{ h3_languages }}

******

{{ p_languages }}:

{{ placeholder_languages }}

******

### {{ h3_introduction }}

******

{{ p_intro_what }}

{{ p_intro_modules }}

{{ p_intro_signing }}

******

### {{ h3_requirements }}

******

{{ requirements }}

******

### {{ h3_tools }}

******

| {{ th_tool }} | {{ th_risk }} | {{ th_does }} |
|---|---|---|
| `hash` | `readonly` | {{ tool_hash_does }} |
| `thumbnail` | `write` | {{ tool_thumbnail_does }} |
| `split` | `write` | {{ tool_split_does }} |

{{ p_tool_names }}

******

### {{ h3_quick_start }}

******

{{ quick_steps }}

{{ p_script_example }}

```js
// {{ code_comment_list }}
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// {{ code_comment_hash }}
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// {{ code_comment_thumbnail }}
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// {{ code_comment_split }}
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// {{ code_comment_providers }}
console.log(plugins.tools.providers());
```

{{ p_mcp }}

******

### {{ h3_guide }}

******

{{ p_guide_intro }}

#### {{ h4_dependency }}

{{ p_dependency }}

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

{{ p_dependency_staging }}

#### {{ h4_manifest }}

{{ p_manifest }}

```xml
<service
    android:name=".SampleToolProviderService"
    android:exported="true"
    android:permission="org.autojs.permission.PLUGIN">
    <intent-filter>
        <action android:name="org.autojs.plugin.TOOL_PROVIDER" />
    </intent-filter>
</service>
```

{{ p_wake }}

#### {{ h4_catalog }}

{{ p_catalog }}

```json
{
  "shortName": "ktsample",
  "tools": [
    {
      "name": "hash",
      "title": "Hash a file (Kotlin sample)",
      "description": "Computes the MD5, SHA-1 and SHA-256 digests of a file and its size in bytes.",
      "inputSchema": {
        "type": "object",
        "properties": {
          "file": {"type": "string", "x-autojs6-type": "file", "description": "The file to hash."},
          "algorithms": {"type": "array", "items": {"type": "string", "enum": ["md5", "sha1", "sha256"]}, "minItems": 1, "maxItems": 3}
        },
        "required": ["file"],
        "additionalProperties": false
      },
      "risk": "readonly",
      "timeoutMs": 120000
    }
  ]
}
```

{{ catalog_rules }}

#### {{ h4_provider }}

{{ p_provider }}

```kotlin
class SampleToolProviderService : PluginToolProviderService() {

    private val catalog by lazy { assets.open("catalog.json").use { it.readBytes().decodeToString() } }

    override fun createPluginInfo() = PluginInfo().apply {
        name = "Tool Sample (Kotlin)"
        author = "Your Name"
        versionName = BuildConfig.VERSION_NAME
        versionCode = BuildConfig.VERSION_CODE.toLong()
    }

    override fun createCatalogJson(): String = catalog

    override fun onCall(call: PluginToolCall): PluginToolResult = when (call.tool) {
        "hash" -> HashTool.run(call)
        else -> throw PluginToolException(PluginToolErrorCodes.UNKNOWN_TOOL, "no tool ${call.tool}")
    }
}
```

{{ p_provider_java }}

```java
public class SampleToolProviderService extends PluginToolProviderService {

    @Override
    protected PluginToolResult onCall(PluginToolCall call) throws Exception {
        PluginToolInput input = call.requireInput("file");
        // ... read input.openStream(), check call.throwIfCancelled() now and then ...
        return new PluginToolResult(new JSONObject().put("bytes", 42)).withText("42 bytes");
    }

    // createPluginInfo() and createCatalogJson() as in Kotlin
}
```

#### {{ h4_io }}

{{ io_rules }}

#### {{ h4_errors }}

{{ error_rules }}

#### {{ h4_trust }}

{{ trust_rules }}

#### {{ h4_limits }}

{{ limits }}

#### {{ h4_testing }}

{{ testing_rules }}

******

### {{ h3_build }}

******

{{ p_build }}

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

{{ p_build_sign }}

******

### {{ h3_changelog }}

******

{{ placeholder_changelog }}

******

### {{ h3_links }}

******

{{ links }}

******

### {{ h3_license }}

******

{{ p_license }}
