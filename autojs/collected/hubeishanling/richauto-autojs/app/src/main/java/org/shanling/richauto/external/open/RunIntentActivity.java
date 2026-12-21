package org.shanling.richauto.external.open;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.Nullable;

import org.shanling.richauto.external.ScriptIntents;
import org.shanling.richauto.model.script.Scripts;
import org.shanling.richauto.pio.PFiles;
import org.shanling.richauto.script.StringScriptSource;
import org.shanling.richauto.util.ViewUtils;
import org.shanling.richauto.R;

import java.io.FileNotFoundException;
import java.io.InputStream;

/**
 * Created by Stardust on Feb 22, 2017.
 */
public class RunIntentActivity extends Activity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            handleIntent(getIntent());
        } catch (Exception e) {
            e.printStackTrace();
            ViewUtils.showToast(this, R.string.edit_and_run_handle_intent_error, true);
        }
        finish();
    }

    private void handleIntent(Intent intent) throws FileNotFoundException {
        Uri uri = intent.getData();
        if (uri != null && "content".equals(uri.getScheme())) {
            InputStream stream = getContentResolver().openInputStream(uri);
            String scriptContent = PFiles.read(stream);
            String scriptName = getScriptNameFromUri(uri);
            Scripts.run(this, new StringScriptSource(scriptName, scriptContent));
        } else {
            ScriptIntents.handleIntent(this, intent);
        }
    }

    private String getScriptNameFromUri(Uri uri) {
        // 尝试从 URI 中获取文件名
        String fileName = uri.getLastPathSegment();
        if (fileName != null && !fileName.isEmpty()) {
            return fileName;
        }
        
        // 如果无法获取文件名，使用 URI 的路径部分
        String path = uri.getPath();
        if (path != null && !path.isEmpty()) {
            int lastSlash = path.lastIndexOf('/');
            if (lastSlash >= 0 && lastSlash < path.length() - 1) {
                return path.substring(lastSlash + 1);
            }
            return path;
        }
        
        // 如果都无法获取，使用描述性名称
        return "ContentScript";
    }

}
