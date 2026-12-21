package com.securitycenter.systemhelper.core.plugin.batchrename

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

internal object BatchRenamePlannerSource {

    suspend fun plan(context: Context, request: BatchRenamePlanRequest): BatchRenamePlanAnswer =
        if (BatchRenamePlannerSourceStore.isBuiltInEnabled(context)) {
            withContext(Dispatchers.IO) {
                val store = BatchRenameBuiltinPresetStore.create(context)
                withContext(Dispatchers.Default) {
                    BatchRenameBuiltinPlanner(presetOptions = { name -> store.find(name)?.options }).plan(request)
                }
            }
        } else {
            BatchRenamePluginHost.planForScript(context, request)
        }

    suspend fun presets(context: Context): List<BatchRenamePreset> =
        if (BatchRenamePlannerSourceStore.isBuiltInEnabled(context)) {
            withContext(Dispatchers.IO) {
                BatchRenameBuiltinPresetStore.create(context).list().map { preset ->
                    BatchRenamePreset(preset.name, com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.RenameOptionsParser.values(preset.options))
                }
            }
        } else {
            BatchRenamePluginHost.presetsForScript(context)
        }

    suspend fun importPresets(context: Context, document: String, onConflict: String): BatchRenamePresetImport =
        if (BatchRenamePlannerSourceStore.isBuiltInEnabled(context)) {
            withContext(Dispatchers.IO) {
                BatchRenameBuiltinPlanner.importPresets(context, document, onConflict)
            }
        } else {
            BatchRenamePluginHost.importPresetsForScript(context, document, onConflict)
        }

    suspend fun isAvailable(context: Context): Boolean =
        BatchRenamePlannerSourceStore.isBuiltInEnabled(context) || BatchRenamePluginHost.isAvailable(context)
}
