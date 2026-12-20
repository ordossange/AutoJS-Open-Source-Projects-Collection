package io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport

import android.app.Service
import android.content.Intent
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.Process
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.autojs.plugin.debug.adapter.api.IDebugHostBroker
import org.autojs.plugin.debug.adapter.api.IDebugHostCallback
import org.autojs.plugin.debug.adapter.api.IDebugHostEventSink

/**
 * A minimal host broker in the debug-only process `:fake_host`: it answers `getBrokerInfo` with contract version 1 and
 * no methods, and the extra transaction [TRANSACTION_DIE] ends its process, which the runtime observes as a real host
 * death. Instrumented tests only; not exported, absent from release builds.
 * zh-CN: 运行在仅 debug 构建才有的 `:fake_host` 进程里的最小宿主代理: `getBrokerInfo` 返回契约版本 1 且不含任何方法, 额外的事务
 * [TRANSACTION_DIE] 会结束其进程, 运行时把它看作真实的宿主死亡. 仅供仪器测试; 不导出, release 构建中不存在.
 */
class FakeHostBrokerService : Service() {

    private val binder = object : IDebugHostBroker.Stub() {

        override fun getBrokerInfo(): Bundle = Bundle().apply {
            putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.CONTRACT_VERSION)
            putString(DebugAdapterContract.KEY_BROKER_ID, "fake-host-${Process.myPid()}")
            putLong(DebugAdapterContract.KEY_BROKER_HOST_VERSION_CODE, HOST_VERSION_CODE)
        }

        override fun dispatch(request: Bundle?, callback: IDebugHostCallback?) = Unit

        override fun subscribe(sink: IDebugHostEventSink?) = Unit

        override fun destroy(reason: Bundle?) = Unit

        override fun onTransact(code: Int, data: Parcel, reply: Parcel?, flags: Int): Boolean {
            if (code == TRANSACTION_DIE) {
                Process.killProcess(Process.myPid())
                return true
            }
            return super.onTransact(code, data, reply, flags)
        }

    }

    override fun onBind(intent: Intent?): IBinder = binder

    companion object {

        /**
         * A one-way transaction outside the AIDL range that ends the fake host process.
         * zh-CN: AIDL 范围之外的单向事务, 用于结束假宿主进程.
         */
        const val TRANSACTION_DIE = IBinder.LAST_CALL_TRANSACTION

        const val HOST_VERSION_CODE = 6641L

    }

}
