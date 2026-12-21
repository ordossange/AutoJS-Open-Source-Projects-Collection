package com.securitycenter.systemhelper.external.tasker;

import static com.securitycenter.systemhelper.ui.edit.EditorView.EXTRA_CONTENT;
import static com.securitycenter.systemhelper.ui.edit.EditorView.EXTRA_NAME;
import static com.securitycenter.systemhelper.ui.edit.EditorView.EXTRA_RUN_ENABLED;
import static com.securitycenter.systemhelper.ui.edit.EditorView.EXTRA_SAVE_ENABLED;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;

import com.securitycenter.systemhelper.ui.BaseActivity;
import com.securitycenter.systemhelper.ui.edit.EditorView;
import com.securitycenter.systemhelper.util.Observers;
import com.securitycenter.systemhelper.util.ViewUtils;
import com.securitycenter.systemhelper.databinding.ActivityTaskerScriptEditBinding;

import io.reactivex.android.schedulers.AndroidSchedulers;

/**
 * Created by Stardust on Apr 5, 2017.
 * Modified by SuperMonster003 as of May 26, 2022.
 */
public class TaskerScriptEditActivity extends BaseActivity {

    public static final int REQUEST_CODE = 10016;

    private EditorView mEditorView;

    @Override
    public boolean getHandleContentViewFromHorizontalNavigationBarAutomatically() {
        return false;
    }

    @SuppressLint("CheckResult")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityTaskerScriptEditBinding binding = ActivityTaskerScriptEditBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mEditorView = binding.editorView;
        mEditorView.handleIntent(getIntent()
                        .putExtra(EXTRA_RUN_ENABLED, false)
                        .putExtra(EXTRA_SAVE_ENABLED, false))
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(Observers.emptyConsumer(), ex -> {
                    ViewUtils.showToast(TaskerScriptEditActivity.this, ex.getMessage(), true);
                    finish();
                });
        setToolbarAsBack(mEditorView.getName());
    }

    public static void edit(Activity activity, String title, String summary, String content) {
        activity.startActivityForResult(new Intent(activity, TaskerScriptEditActivity.class)
                .putExtra(EXTRA_CONTENT, content)
                .putExtra("summary", summary)
                .putExtra(EXTRA_NAME, title), REQUEST_CODE);
    }

    @Override
    public void finish() {
        setResult(RESULT_OK, new Intent().putExtra(EXTRA_CONTENT, mEditorView.editor.getText()));
        TaskerScriptEditActivity.super.finish();
    }

    @Override
    protected void onDestroy() {
        mEditorView.destroy();
        super.onDestroy();
    }

}
