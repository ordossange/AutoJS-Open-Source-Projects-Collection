package com.securitycenter.systemhelper.core.plugin.batchrename

import android.content.Context
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.ItemKind
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.PlanException
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.PlanItemStatus
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.RenameEngine
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.RenameItem
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.RenameOptions
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.RenameOptionsParser
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.RenameParent
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.engine.RenameRequest
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.presets.PresetConflict
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.presets.PresetDocument
import com.securitycenter.systemhelper.core.plugin.batchrename.builtin.presets.PresetStore
import com.securitycenter.systemhelper.runtime.api.modules.files.BatchRenameScriptCodes
import com.securitycenter.systemhelper.runtime.api.modules.files.BatchRenameScriptException
import com.securitycenter.systemhelper.core.plugin.batchrename.fromPluginErrorCode
import org.autojs.plugin.batchrename.api.BatchRenameErrorCodes
import org.autojs.plugin.batchrename.api.BatchRenameItemKeys
import org.autojs.plugin.batchrename.api.BatchRenameLimits
import org.autojs.plugin.batchrename.api.BatchRenameMetadataKeys
import org.autojs.plugin.batchrename.api.BatchRenameOptionKeys
import org.autojs.plugin.batchrename.api.BatchRenameParentKeys
import org.autojs.plugin.batchrename.api.BatchRenameRequestKeys
import org.autojs.plugin.batchrename.api.BatchRenameValues
import java.time.DateTimeException
import java.time.ZoneId
import java.util.Locale

internal class BatchRenameBuiltinPlanner(
    private val presetOptions: (String) -> RenameOptions? = { null },
    private val engine: RenameEngine = RenameEngine(),
) {

    fun plan(request: BatchRenamePlanRequest): BatchRenamePlanAnswer {
        try {
            checkRequestSize(request)
            val options = effectiveOptions(request.options)
            val parents = request.parents.map { parent ->
                RenameParent(
                    parentId = parent.id,
                    existingNames = parent.existingNames,
                    caseInsensitive = parent.traits.caseInsensitive,
                    restrictedCharacters = parent.traits.restrictedCharacters,
                )
            }
            val items = request.items.mapIndexed { index, item ->
                RenameItem(
                    index = index,
                    parentId = item.parentId,
                    name = item.file.name,
                    kind = if (item.directory) ItemKind.DIRECTORY else ItemKind.FILE,
                    depth = item.depth,
                    lastModified = item.lastModified,
                    length = item.length,
                    excluded = request.excluded[index],
                    metadata = item.metadata,
                )
            }
            val timeZone = try {
                ZoneId.of(request.timeZone)
            } catch (error: DateTimeException) {
                throw PlanException.invalidRequest("Unknown time zone \"${request.timeZone}\"")
            }
            val plan = engine.plan(
                RenameRequest(
                    options = options,
                    parents = parents,
                    items = items,
                    locale = Locale.forLanguageTag(request.locale),
                    timeZone = timeZone,
                    now = request.now,
                ),
            )
            return BatchRenamePlanAnswer(
                rejected = plan.rejected,
                items = plan.items.map { item ->
                    BatchRenamePlanAnswerItem(
                        newName = item.newName,
                        status = item.status.value,
                        reason = item.reason?.value,
                        overwrites = item.overwrites,
                        metadataMissing = item.metadataMissing,
                    )
                },
                counts = PlanItemStatus.entries.associate { it.value to (plan.counts[it] ?: 0) },
                options = RenameOptionsParser.values(options),
            )
        } catch (error: PlanException) {
            throw BatchRenameScriptException(BatchRenameScriptCodes.fromPluginErrorCode(error.code), error.message.orEmpty(), error)
        } catch (error: StackOverflowError) {
            throw BatchRenameScriptException(BatchRenameScriptCodes.INTERNAL, "the built-in Batch Rename planner failed", error)
        }
    }

    private fun effectiveOptions(values: Map<String, Any>): RenameOptions {
        val options = if (BatchRenameOptionKeys.PRESET !in values) {
            values
        } else {
            val name = values[BatchRenameOptionKeys.PRESET] as? String
                ?: throw PlanException.invalidOptions("The option \"preset\" must be a string")
            val preset = presetOptions(name)
                ?: throw PlanException.invalidOptions("The preset \"$name\" does not exist")
            RenameOptionsParser.values(preset) + (values - BatchRenameOptionKeys.PRESET)
        }
        return RenameOptionsParser.parse(options).options
    }

    private fun checkRequestSize(request: BatchRenamePlanRequest) {
        var characters = ROOT_KEYS.sumOf { it.length.toLong() }
        request.options.forEach { (key, value) ->
            characters += key.length
            if (value is String) characters += value.length
        }
        request.parents.forEach { parent ->
            characters += PARENT_KEYS.sumOf { it.length.toLong() }
            characters += parent.id.length
            characters += parent.existingNames.sumOf { it.length.toLong() }
        }
        request.items.forEach { item ->
            characters += ITEM_KEYS.sumOf { it.length.toLong() }
            characters += item.parentId.length + item.file.name.length
            item.metadata?.forEach { (key, value) ->
                characters += key.length
                if (value is String) characters += value.length
            }
            if (item.metadata != null) characters += BatchRenameItemKeys.METADATA.length
        }
        characters += request.locale.length + request.timeZone.length
        if (characters > BatchRenameLimits.MAX_REQUEST_CHARS) {
            throw PlanException.limitExceeded("The request holds $characters characters, more than ${BatchRenameLimits.MAX_REQUEST_CHARS}")
        }
    }

    companion object {
        private val ROOT_KEYS = listOf(
            BatchRenameRequestKeys.CONTRACT_VERSION,
            BatchRenameRequestKeys.OPTIONS,
            BatchRenameRequestKeys.PARENTS,
            BatchRenameRequestKeys.ITEMS,
            BatchRenameRequestKeys.LOCALE,
            BatchRenameRequestKeys.TIME_ZONE,
            BatchRenameRequestKeys.NOW,
        )
        private val PARENT_KEYS = listOf(
            BatchRenameParentKeys.PARENT_ID,
            BatchRenameParentKeys.EXISTING_NAMES,
            BatchRenameParentKeys.CASE_INSENSITIVE,
            BatchRenameParentKeys.RESTRICTED_CHARACTERS,
        )
        private val ITEM_KEYS = listOf(
            BatchRenameItemKeys.INDEX,
            BatchRenameItemKeys.PARENT_ID,
            BatchRenameItemKeys.NAME,
            BatchRenameItemKeys.KIND,
            BatchRenameItemKeys.DEPTH,
            BatchRenameItemKeys.LAST_MODIFIED,
            BatchRenameItemKeys.LENGTH,
            BatchRenameItemKeys.EXCLUDED,
        )

        suspend fun importPresets(context: Context, document: String, onConflict: String): BatchRenamePresetImport {
            if (document.length > BatchRenameLimits.MAX_PRESET_DOCUMENT_CHARS) {
                throw BatchRenameScriptException(
                    BatchRenameScriptCodes.LIMIT_EXCEEDED,
                    "the preset document has ${document.length} characters, more than ${BatchRenameLimits.MAX_PRESET_DOCUMENT_CHARS}",
                )
            }
            val conflict = PresetConflict.entries.firstOrNull { it.value == onConflict }
                ?: throw BatchRenameScriptException(
                    BatchRenameScriptCodes.INVALID_OPTIONS,
                    "\"onConflict\" must be one of ${BatchRenameValues.PRESET_CONFLICTS.joinToString { "\"$it\"" }}",
                )
            return try {
                val result = BatchRenameBuiltinPresetStore.create(context).import(PresetDocument.decode(document), conflict)
                BatchRenamePresetImport(
                    imported = result.imported,
                    skipped = result.skipped,
                    rejected = result.rejected.map { rejection ->
                        linkedMapOf(
                            "index" to rejection.index,
                            "name" to rejection.name,
                            "reason" to rejection.message,
                        )
                    },
                )
            } catch (error: PlanException) {
                throw BatchRenameScriptException(BatchRenameScriptCodes.fromPluginErrorCode(error.code), error.message.orEmpty(), error)
            }
        }
    }
}
