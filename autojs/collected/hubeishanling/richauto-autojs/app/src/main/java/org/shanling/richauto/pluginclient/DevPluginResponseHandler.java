package org.shanling.richauto.pluginclient;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import org.shanling.richauto.AutoJs;
import org.shanling.richauto.execution.ScriptExecution;
import org.shanling.richauto.io.Zip;
import org.shanling.richauto.model.explorer.Explorers;
import org.shanling.richauto.model.script.Scripts;
import org.shanling.richauto.pio.PFiles;
import org.shanling.richauto.pluginbuilder.PluginBuilder;
import org.shanling.richauto.pluginbuilder.PluginConfig;
import org.shanling.richauto.project.ProjectConfig;
import org.shanling.richauto.project.ProjectLauncher;
import org.shanling.richauto.script.StringScriptSource;
import org.shanling.richauto.ui.error.ErrorDialogActivity;
import org.shanling.richauto.util.MD5Utils;
import org.shanling.richauto.util.ViewUtils;
import org.shanling.richauto.util.WorkingDirectoryUtils;
import org.shanling.richauto.R;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;

/**
 * Created by Stardust on May 11, 2017.
 */
public class DevPluginResponseHandler implements Handler {

    private final Context mContext;
    public static final String TYPE_COMMAND = DevPluginService.TYPE_COMMAND;
    public static final String TYPE_BYTES_COMMAND = DevPluginService.TYPE_BYTES_COMMAND;

    private final Router mRouter;

    private final HashMap<String, ScriptExecution> mScriptExecutions = new HashMap<>();
    private final File mCacheDir;

    @SuppressWarnings("ResultOfMethodCallIgnored")
    public DevPluginResponseHandler(Context context, File cacheDir) {
        mContext = context;
        mCacheDir = cacheDir;
        if (cacheDir.exists()) {
            if (cacheDir.isDirectory()) {
                PFiles.deleteFilesOfDir(cacheDir);
            } else {
                cacheDir.delete();
                cacheDir.mkdirs();
            }
        }
        mRouter = new Router.RootRouter("type")
                .handler(TYPE_COMMAND, new Router("command")
                        .handler("run", data -> {
                            String script = data.get("script").getAsString();
                            String name = getName(data);
                            String id = data.get("id").getAsString();
                            runScript(mContext, id, name, script);
                            return true;
                        })
                        .handler("stop", data -> {
                            String id = data.get("id").getAsString();
                            stopScript(id);
                            return true;
                        })
                        .handler("save", data -> {
                            String script = data.get("script").getAsString();
                            String name = getName(data);
                            saveFile(name, script);
                            return true;
                        })
                        .handler("stopAll", data -> {
                            AutoJs.getInstance().getScriptEngineService().stopAllAndToast();
                            return true;
                        }))
                .handler(TYPE_BYTES_COMMAND, new Router("bytes_command")
                        .handler("run_project", data -> {
                            launchProject(data.get("dir").getAsString());
                            return true;
                        })
                        .handler("save_project", data -> {
                            saveProject(data.get("name").getAsString(), data.get("dir").getAsString());
                            return true;
                        }));
    }

    @Override
    public boolean handle(JsonObject data) {
        return mRouter.handle(data);
    }

    public Observable<File> handleBytes(JsonObject data, JsonSocket.Bytes bytes) {
        String id = data.get("data").getAsJsonObject().get("id").getAsString();
        String idMd5 = MD5Utils.md5(id);
        return Observable
                .fromCallable(() -> {
                    File dir = new File(mCacheDir, idMd5);
                    byte[] byteArray = bytes.byteString.toByteArray();
                    Zip.unzip(new ByteArrayInputStream(byteArray), dir);
                    return dir;
                })
                .subscribeOn(Schedulers.io());
    }

    private void runScript(Context mContext, String viewId, String name, String script) {
        if (TextUtils.isEmpty(name)) {
            name = "[" + viewId + "]";
        } else {
            name = PFiles.getNameWithoutExtension(name);
        }
        StringScriptSource scriptSource = new StringScriptSource(name, script);

        // scriptSource.setPrefix(mContext.getString(R.string.text_remote) + "$");
        scriptSource.setPrefix("$remote/");

        mScriptExecutions.put(viewId, Scripts.run(mContext, scriptSource));
    }

    /**
     * 插件构建结果
     */
    private static class PluginBuildResult {
        final File apkFile;
        final String mainScript;
        
        PluginBuildResult(File apkFile, String mainScript) {
            this.apkFile = apkFile;
            this.mainScript = mainScript;
        }
    }
    
    private void launchProject(String dir) {
        android.util.Log.d("DevPluginHandler", "开始运行项目（插件模式）: " + dir);
        
        // 在后台线程执行打包和加载
        Observable
                .fromCallable(() -> {
                    // 1. 构建插件配置
                    PluginConfig config = buildPluginConfig(dir);
                    
                    // 2. 打包成临时插件APK
                    File tempApk = buildTempPluginApk(config);
                    
                    // 3. 返回APK路径和主脚本名称
                    return new PluginBuildResult(tempApk, config.getMainScript());
                })
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        result -> {
                            // 4. 加载并执行插件，根据主脚本决定是否启用UI模式
                            executePlugin(result.apkFile, result.mainScript);
                        },
                        error -> {
                            error.printStackTrace();
                            String message = error.getMessage();
                            if (message == null) {
                                ViewUtils.showToast(mContext, R.string.text_invalid_project, true);
                            } else {
                                ErrorDialogActivity.showErrorDialog(
                                        mContext.getApplicationContext(),
                                        R.string.text_invalid_project,
                                        message,
                                        R.string.dialog_button_dismiss
                                );
                            }
                        }
                );
    }
    
    /**
     * 构建插件配置
     */
    private PluginConfig buildPluginConfig(String projectDir) {
        ProjectConfig projectConfig = ProjectConfig.fromProjectDir(projectDir);
        
        // 生成临时插件名称
        String pluginName = "DevPlugin_" + System.currentTimeMillis();
        String packageName = "com.dev.plugin." + MD5Utils.md5(projectDir).substring(0, 8);
        
        // 读取主脚本名称
        String mainScript = projectConfig != null 
                ? projectConfig.getMainScriptFileName() 
                : ProjectConfig.DEFAULT_MAIN_SCRIPT_FILE_NAME;
        
        android.util.Log.d("DevPluginHandler", "插件配置: name=" + pluginName + ", package=" + packageName + ", main=" + mainScript);
        
        PluginConfig config = new PluginConfig(
                pluginName,
                packageName,
                "1.0.0",
                1,
                "DevPlugin",
                "Development Plugin",
                projectDir,
                mainScript
        );
        
        // 保存项目配置以便后续检测执行模式
        // config.setTag(projectConfig);
        
        return config;
    }
    
    /**
     * 打包临时插件APK
     */
    private File buildTempPluginApk(PluginConfig config) throws Exception {
        // 使用缓存目录
        String idMd5 = MD5Utils.md5(config.getSourcePath());
        File buildDir = new File(mCacheDir, "plugin-build-" + idMd5);
        File tempApk = new File(mCacheDir, "plugin-" + idMd5 + ".apk");
        
        android.util.Log.d("DevPluginHandler", "开始打包插件: " + tempApk.getAbsolutePath());
        
        // 如果APK已存在，先删除
        if (tempApk.exists()) {
            tempApk.delete();
        }
        
        // 构建插件
        PluginBuilder builder = new PluginBuilder(config, tempApk, buildDir.getAbsolutePath());
        builder
                .prepare()
                .addScripts()
                .createPluginRegistry()
                .build()
                .sign()
                .cleanWorkspace();
        
        android.util.Log.d("DevPluginHandler", "插件打包完成: " + tempApk.length() + " bytes");
        
        return tempApk;
    }
    
    /**
     * 加载并执行插件
     * 通过执行一个小脚本来加载插件（因为 plugins.load 需要 ScriptRuntime）
     * @param apkFile 插件APK文件
     * @param mainScript 主脚本名称，如果是 "ui.js" 则启用UI模式
     */
    private void executePlugin(File apkFile, String mainScript) {
        try {
            android.util.Log.d("DevPluginHandler", "开始加载插件: " + apkFile.getAbsolutePath() + ", 主脚本: " + mainScript);
            
            // 构造一个JS脚本来加载插件
            // 如果主脚本是 ui.js，则启用 UI 和 Auto 模式
            // 否则只启用 Auto 模式
            boolean enableUiMode = "ui.js".equals(mainScript);
            String loadScript;
            if (enableUiMode) {
                loadScript = String.format(
                        "\"ui\";\n\"auto\";\nplugins.load('%s');",
                        apkFile.getAbsolutePath().replace("\\", "\\\\")
                );
                android.util.Log.d("DevPluginHandler", "执行加载脚本 (ui+auto): " + loadScript);
            } else {
                loadScript = String.format(
                        "\"auto\";\nplugins.load('%s');",
                        apkFile.getAbsolutePath().replace("\\", "\\\\")
                );
                android.util.Log.d("DevPluginHandler", "执行加载脚本 (auto): " + loadScript);
            }
            
            // 执行脚本
            StringScriptSource scriptSource = new StringScriptSource(
                    "[DevPlugin]",
                    loadScript
            );
            scriptSource.setPrefix("$dev/");
            
            Scripts.run(mContext, scriptSource);
            
            android.util.Log.d("DevPluginHandler", "插件加载并执行成功");
            ViewUtils.showToast(mContext, "项目运行成功（插件模式）", true);
            
        } catch (Exception e) {
            android.util.Log.e("DevPluginHandler", "插件执行失败", e);
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            ErrorDialogActivity.showErrorDialog(
                    mContext.getApplicationContext(),
                    R.string.text_invalid_project,
                    "插件执行失败: " + message,
                    R.string.dialog_button_dismiss
            );
        }
    }

    private void stopScript(String viewId) {
        ScriptExecution execution = mScriptExecutions.get(viewId);
        if (execution != null) {
            execution.getEngine().forceStop();
            mScriptExecutions.remove(viewId);
        }
    }

    private String getName(JsonObject data) {
        JsonElement element = data.get("name");
        if (element instanceof JsonNull) {
            return null;
        }
        return element.getAsString();
    }

    private void saveFile(String name, String content) {
        if (TextUtils.isEmpty(name)) {
            name = getUntitledTitle();
        }
        name = PFiles.getName(name);

        // @Comment by SuperMonster003 on Jun 1, 2022.
        //  ! Keep the original extension name of source file.
        //  ! zh-CN: 源文件保留其原始扩展名.
        //  # name = PFiles.getNameWithoutExtension(name);
        //  # if (!name.endsWith(".js")) {
        //  #     name = name + ".js";
        //  # }

        File file = new File(WorkingDirectoryUtils.getPath(), name);
        PFiles.ensureDir(file.getPath());
        PFiles.write(file, content);
        ViewUtils.showToast(mContext, R.string.text_remote_file_saved_to_local_storage_successfully, true);
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    @SuppressLint("CheckResult")
    private void saveProject(String name, String dir) {
        if (TextUtils.isEmpty(name)) {
            name = getUntitledTitle();
        }
        name = PFiles.getName(name);

        File toDir = new File(WorkingDirectoryUtils.getPath(), name);

        Observable
                .fromCallable(() -> {
                    copyDir(new File(dir), toDir);
                    return toDir.getPath();
                })
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        dest -> {
                            ViewUtils.showToast(mContext, mContext.getString(R.string.text_remote_project_saved_to_local_storage_successfully), true);
                            Explorers.workspace().refreshAll();
                        },
                        err -> {
                            var msg = mContext.getString(R.string.text_failed_to_save_remote_project_to_local_storage);
                            var e = err.getMessage();
                            if (e != null) msg += "\n" + e;

                            ErrorDialogActivity.showErrorDialog(
                                    mContext.getApplicationContext(),
                                    R.string.text_failed,
                                    msg,
                                    R.string.dialog_button_confirm
                            );
                        }
                );
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    private void copyDir(File fromDir, File toDir) throws FileNotFoundException {
        toDir.mkdirs();
        File[] files = fromDir.listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (file.isDirectory()) {
                copyDir(file, new File(toDir, file.getName()));
            } else {
                FileOutputStream fos = new FileOutputStream(new File(toDir, file.getName()));
                PFiles.write(new FileInputStream(file), fos, true);
            }
        }
    }

    private String getUntitledTitle() {
        return "untitled" + "-" + System.currentTimeMillis();
    }

}
