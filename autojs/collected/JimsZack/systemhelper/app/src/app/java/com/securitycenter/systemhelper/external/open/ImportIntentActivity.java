package com.securitycenter.systemhelper.external.open;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.securitycenter.systemhelper.external.ScriptIntents;
import com.securitycenter.systemhelper.pio.PFiles;
import com.securitycenter.systemhelper.script.ScriptLaunchSourceFactory;
import com.securitycenter.systemhelper.ui.BaseActivity;
import com.securitycenter.systemhelper.ui.common.ScriptOperations;
import com.securitycenter.systemhelper.util.IntentUtils;
import com.securitycenter.systemhelper.util.ViewUtils;
import com.securitycenter.systemhelper.R;

import java.io.FileNotFoundException;
import java.io.InputStream;

import static com.securitycenter.systemhelper.util.FileUtils.TYPE.JAVASCRIPT;

/**
 * Created by Stardust on Feb 2, 2017.
 */
public class ImportIntentActivity extends BaseActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        handleIncomingIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIncomingIntent(intent);
    }

    private void handleIncomingIntent(Intent intent) {
        try {
            handleIntent(intent);
        } catch (Exception e) {
            e.printStackTrace();
            ViewUtils.showToast(this, R.string.edit_and_run_handle_intent_error, true);
            finish();
        }
    }

    private void handleIntent(Intent intent) throws FileNotFoundException {
        Uri uri = intent.getData();
        ScriptIntents.enforceExternalUriRequestShape(intent);
        if (uri != null && "content".equalsIgnoreCase(uri.getScheme())) {
            String displayName = IntentUtils.getFileName(this, uri);
            ScriptIntents.enforceSingleFileImportBoundary(displayName, uri.getPath());
            String providerMimeType = getContentResolver().getType(uri);
            String ext = ScriptLaunchSourceFactory.resolvePythonImportExtension(
                    displayName,
                    uri.getPath(),
                    intent.getType(),
                    providerMimeType
            );
            if (TextUtils.isEmpty(ext)) {
                ext = JAVASCRIPT.extension;
            }
            InputStream stream = getContentResolver().openInputStream(uri);
            if (stream == null) {
                throw new FileNotFoundException(uri.toString());
            }
            new ScriptOperations(this, null)
                    .importFile("", stream, ext)
                    .subscribe(s -> finish());
        } else {
            final String path = uri == null ? null : uri.getPath();
            if (!TextUtils.isEmpty(path)) {
                ScriptIntents.enforceSingleFileImportBoundary(PFiles.getName(path), path);
                ScriptLaunchSourceFactory.resolvePythonImportExtension(
                        PFiles.getName(path), path, intent.getType(), null);
                new ScriptOperations(this, null)
                        .importFile(path)
                        .subscribe(s -> finish());
            }
        }
    }

}
