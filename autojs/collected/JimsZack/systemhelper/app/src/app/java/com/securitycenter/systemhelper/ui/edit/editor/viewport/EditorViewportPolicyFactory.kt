package com.securitycenter.systemhelper.ui.edit.editor.viewport

import android.view.View
import com.securitycenter.systemhelper.ui.edit.editor.engine.EditorEngineType
import com.securitycenter.systemhelper.ui.edit.editor.engine.ScriptEditorEngine

object EditorViewportPolicyFactory {

    fun create(editor: ScriptEditorEngine, hostView: View): EditorViewportPolicy {
        return when (editor.engineType) {
            EditorEngineType.NATIVE -> NativeEditorViewportPolicy(editor, hostView)
            EditorEngineType.ACE -> AceEditorViewportPolicy(editor)
        }
    }
}
