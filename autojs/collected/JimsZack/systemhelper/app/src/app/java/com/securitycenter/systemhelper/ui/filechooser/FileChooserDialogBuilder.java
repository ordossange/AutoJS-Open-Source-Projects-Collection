package com.securitycenter.systemhelper.ui.filechooser;

import android.content.Context;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.afollestad.materialdialogs.MaterialDialog;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import com.securitycenter.systemhelper.util.DialogUtils;
import com.securitycenter.systemhelper.model.explorer.Explorer;
import com.securitycenter.systemhelper.model.explorer.ExplorerDirPage;
import com.securitycenter.systemhelper.model.explorer.ExplorerFileProvider;
import com.securitycenter.systemhelper.model.explorer.Explorers;
import com.securitycenter.systemhelper.model.explorer.ExplorerPage;
import com.securitycenter.systemhelper.model.explorer.PrivilegedAccessMode;
import com.securitycenter.systemhelper.model.script.Scripts;
import com.securitycenter.systemhelper.pio.PFile;
import com.securitycenter.systemhelper.theme.ThemeColorHelper;
import com.securitycenter.systemhelper.R;

import java.io.File;
import java.io.FileFilter;
import java.util.Collections;
import java.util.List;

/**
 * Created by Stardust on Oct 19, 2017.
 */
public class FileChooserDialogBuilder extends MaterialDialog.Builder {

    public interface SingleChoiceCallback {

        void onSelected(PFile file);
    }

    public interface MultiChoiceCallback {

        void onSelected(List<PFile> files);
    }

    private final FileChooseListView mFileChooseListView;

    private MultiChoiceCallback mCallback;
    private FileFilter mFileFilter;
    private String mRootDir;
    private String mInitialDir;
    private boolean mSelectCurrentDirectoryWhenEmpty = true;
    private boolean mDirectoriesOnly;
    private PrivilegedAccessMode mPrivilegedAccessMode;

    public FileChooserDialogBuilder(@NonNull Context context) {
        super(context);
        mFileChooseListView = new FileChooseListView(context);
        mFileChooseListView.isProjectRecognitionEnabled = false;
        if (mFileChooseListView.findViewById(R.id.checkbox) instanceof CheckBox checkbox) {
            ThemeColorHelper.setThemeColorPrimary(checkbox, backgroundColor);
        }
        customView(mFileChooseListView, false);
        negativeText(R.string.dialog_button_cancel);
        negativeColorRes(R.color.dialog_button_default);
        positiveText(R.string.dialog_button_confirm);
        positiveColorRes(R.color.dialog_button_attraction);
        onPositive((dialog, which) -> {
            boolean accepted = notifySelected();
            if (!mSelectCurrentDirectoryWhenEmpty && accepted) {
                dialog.dismiss();
            }
        });
        cancelable(false);
    }

    private boolean notifySelected() {
        if (mCallback == null)
            return false;
        List<PFile> selectedFiles = mFileChooseListView.getSelectedFilesList();
        if (selectedFiles.isEmpty() && mSelectCurrentDirectoryWhenEmpty) {
            mCallback.onSelected(Collections.singletonList(mFileChooseListView.getCurrentDirectory()));
        } else {
            mCallback.onSelected(selectedFiles);
        }
        return !selectedFiles.isEmpty() || mSelectCurrentDirectoryWhenEmpty;
    }

    @Override
    public MaterialDialog show() {
        MaterialDialog dialog = DialogUtils.showAdaptive(this);
        return mFileChooseListView.adaptDialog(dialog);
    }

    public FileChooserDialogBuilder dir(String rootDir, String initialDir) {
        mRootDir = rootDir;
        mInitialDir = initialDir;
        return this;
    }

    public FileChooserDialogBuilder dir(String dir) {
        mRootDir = dir;
        return this;
    }

    public FileChooserDialogBuilder justScriptFile() {
        mDirectoriesOnly = false;
        mFileFilter = Scripts.FILE_FILTER;
        return this;
    }

    public FileChooserDialogBuilder chooseDir() {
        mDirectoriesOnly = true;
        mFileFilter = File::isDirectory;
        mFileChooseListView.setCanChooseDir(true);
        return this;
    }

    public FileChooserDialogBuilder privilegedAccess(PrivilegedAccessMode mode) {
        mPrivilegedAccessMode = mode;
        return this;
    }

    public PrivilegedAccessMode getPrivilegedAccessMode() {
        return mFileChooseListView.getPrivilegedAccessMode();
    }

    /** Allows one explicit multi-selection to contain both regular files and directories. */
    public FileChooserDialogBuilder chooseFilesAndDirectories() {
        mDirectoriesOnly = false;
        mFileFilter = null;
        mFileChooseListView.setCanChooseDir(true);
        return this;
    }

    /** Prevents an empty multi-selection from implicitly selecting the current directory. */
    public FileChooserDialogBuilder requireExplicitSelection() {
        mSelectCurrentDirectoryWhenEmpty = false;
        autoDismiss(false);
        return this;
    }

    public FileChooserDialogBuilder setProjectRecognition(boolean b) {
        mFileChooseListView.isProjectRecognitionEnabled = b;
        return this;
    }

    public FileChooserDialogBuilder singleChoice(SingleChoiceCallback callback) {
        mFileChooseListView.setMaxChoice(1);
        mCallback = files -> callback.onSelected(files.get(0));
        return this;
    }

    public FileChooserDialogBuilder multiChoice(MultiChoiceCallback callback) {
        return multiChoice(Integer.MAX_VALUE, callback);
    }

    public FileChooserDialogBuilder multiChoice(int maxChoices, MultiChoiceCallback callback) {
        mFileChooseListView.setMaxChoice(maxChoices);
        mCallback = callback;
        return this;
    }

    public Observable<PFile> singleChoice() {
        PublishSubject<PFile> result = PublishSubject.create();
        singleChoice(file -> {
            result.onNext(file);
            result.onComplete();
        });
        onNegative((dialog, which) -> result.onComplete());
        show();
        return result;
    }

    @Override
    public FileChooserDialogBuilder title(@NonNull CharSequence title) {
        super.title(title);
        return this;
    }

    @Override
    public FileChooserDialogBuilder title(@StringRes int titleRes) {
        super.title(titleRes);
        return this;
    }

    @Override
    public MaterialDialog build() {
        ExplorerDirPage root = ExplorerDirPage.createRoot(mRootDir);
        Explorer explorer = mFileFilter == null
                ? Explorers.external()
                : new Explorer(new ExplorerFileProvider(mFileFilter), 0);
        if (mInitialDir == null) {
            mFileChooseListView.setExplorer(explorer, root);
        } else {
            mFileChooseListView.setExplorer(explorer, root, new ExplorerDirPage(mInitialDir, root));
        }
        if (mDirectoriesOnly) mFileChooseListView.setFilter(item -> item instanceof ExplorerPage);
        if (mPrivilegedAccessMode != null) mFileChooseListView.configurePrivilegedAccess(mPrivilegedAccessMode);
        return super.build();
    }
}
