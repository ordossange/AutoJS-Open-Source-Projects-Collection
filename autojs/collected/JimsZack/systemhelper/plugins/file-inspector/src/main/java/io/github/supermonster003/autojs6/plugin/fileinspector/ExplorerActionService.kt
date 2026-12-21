package io.github.supermonster003.autojs6.plugin.fileinspector

import android.app.Service
import android.content.Intent
import android.os.Bundle
import android.os.IBinder
import android.os.ParcelFileDescriptor
import org.autojs.plugin.explorer.api.IExplorerArchiveSession
import org.autojs.plugin.explorer.api.IExplorerActionPlugin

class ExplorerActionService : Service() {

    private val binder = object : IExplorerActionPlugin.Stub() {
        override fun getInfo() = fileInspectorPluginInfo().apply { supportedAbis = emptyArray() }

        override fun getActionCatalog() = fileInspectorActionCatalog()

        override fun openArchive(source: ParcelFileDescriptor, request: Bundle): IExplorerArchiveSession =
            throw UnsupportedOperationException("File Inspector does not support archive actions")

        override fun openArchiveV11(source: ParcelFileDescriptor, request: Bundle): Bundle =
            throw UnsupportedOperationException("File Inspector does not support archive actions")

        override fun getHostFileInfo(source: ParcelFileDescriptor, request: Bundle): Bundle =
            throw UnsupportedOperationException("File Inspector does not provide host file information")
    }

    override fun onBind(intent: Intent?): IBinder = binder
}
