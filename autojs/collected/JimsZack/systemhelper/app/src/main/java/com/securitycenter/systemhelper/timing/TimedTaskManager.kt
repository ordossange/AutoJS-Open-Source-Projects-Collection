package com.securitycenter.systemhelper.timing

import android.annotation.SuppressLint
import android.text.TextUtils
import io.reactivex.Flowable
import io.reactivex.Observable
import com.securitycenter.systemhelper.App.Companion.app
import com.securitycenter.systemhelper.app.GlobalAppContext
import com.securitycenter.systemhelper.storage.database.DatabaseRecovery
import com.securitycenter.systemhelper.storage.database.IntentTaskDatabase
import com.securitycenter.systemhelper.storage.database.ModelChange
import com.securitycenter.systemhelper.storage.database.TimedTaskDatabase
import com.securitycenter.systemhelper.timing.TimedTaskScheduler.cancel
import com.securitycenter.systemhelper.timing.TimedTaskScheduler.scheduleTaskIfNeeded
import com.securitycenter.systemhelper.util.Observers

/**
 * Created by Stardust on Nov 27, 2017.
 * Modified by SuperMonster003 as of May 26, 2022.
 * Transformed by SuperMonster003 on Apr 2, 2023.
 */
object TimedTaskManager {

    private val globalAppContext by lazy { GlobalAppContext.get() }
    private val mTimedTaskDatabase by lazy {
        DatabaseRecovery.openOrRecover(globalAppContext, TimedTaskDatabase.FILE_NAME, TimedTaskDatabase.VERSION) { TimedTaskDatabase(globalAppContext) }
    }
    private val mIntentTaskDatabase by lazy {
        DatabaseRecovery.openOrRecover(globalAppContext, IntentTaskDatabase.FILE_NAME, IntentTaskDatabase.VERSION) { IntentTaskDatabase(globalAppContext) }
    }

    @JvmStatic
    val allTasks: Flowable<TimedTask>
        get() = mTimedTaskDatabase.queryAllAsFlowable()

    @JvmStatic
    val allIntentTasks: Flowable<IntentTask>
        get() = mIntentTaskDatabase.queryAllAsFlowable()

    @JvmStatic
    val allTasksAsList: List<TimedTask>
        get() = mTimedTaskDatabase.queryAll()

    @JvmStatic
    val allIntentTasksAsList: List<IntentTask>
        get() = mIntentTaskDatabase.queryAll()

    @JvmStatic
    val timeTaskChanges: Observable<ModelChange<TimedTask>>
        get() = mTimedTaskDatabase.modelChange

    @JvmStatic
    val intentTaskChanges: Observable<ModelChange<IntentTask>>
        get() = mIntentTaskDatabase.modelChange

    @JvmStatic
    fun getTimedTask(taskId: Long): TimedTask? {
        return mTimedTaskDatabase.queryById(taskId)
    }

    @JvmStatic
    fun getIntentTask(intentTaskId: Long): IntentTask? = mIntentTaskDatabase.queryById(intentTaskId)

    @JvmStatic
    fun getIntentTaskOfAction(action: String?): Flowable<IntentTask> = mIntentTaskDatabase.query("action = ?", action)

    @JvmStatic
    @SuppressLint("CheckResult")
    fun addTask(timedTask: TimedTask) {
        mTimedTaskDatabase.insert(timedTask)
            .subscribe({ id: Long? ->
                timedTask.id = id!!
                scheduleTaskIfNeeded(globalAppContext, timedTask, false)
            }) { obj: Throwable -> obj.printStackTrace() }
    }

    @JvmStatic
    @SuppressLint("CheckResult")
    fun addTask(intentTask: IntentTask) {
        mIntentTaskDatabase.insert(intentTask)
            .subscribe({
                com.securitycenter.systemhelper.engine.RuntimeTasksBridge.forgetIntent(globalAppContext,intentTask.id)
                if (!TextUtils.isEmpty(intentTask.action)) {
                    app.dynamicBroadcastReceivers
                        .registerIntent(intentTask)
                }
            }) { obj: Throwable -> obj.printStackTrace() }
    }

    @JvmStatic
    fun addTaskSync(timedTask: TimedTask) {
        timedTask.id = mTimedTaskDatabase.insertSync(timedTask)
        scheduleTaskIfNeeded(globalAppContext, timedTask, false)
    }

    @JvmStatic
    fun addTaskSync(intentTask: IntentTask) {
        intentTask.id = mIntentTaskDatabase.insertSync(intentTask)
        app.dynamicBroadcastReceivers.registerIntent(intentTask)
    }

    @JvmStatic
    @SuppressLint("CheckResult")
    fun removeTask(timedTask: TimedTask) {
        cancel(globalAppContext, timedTask)
        mTimedTaskDatabase.delete(timedTask)
            .subscribe(Observers.emptyConsumer()) { obj: Throwable -> obj.printStackTrace() }
    }

    @JvmStatic
    @SuppressLint("CheckResult")
    fun removeTask(intentTask: IntentTask) {
        mIntentTaskDatabase.delete(intentTask)
            .subscribe({
                if (!TextUtils.isEmpty(intentTask.action)) {
                    app.dynamicBroadcastReceivers
                        .refresh(intentTask.action)
                }
            }) { obj: Throwable -> obj.printStackTrace() }
    }

    @JvmStatic
    fun removeTaskSync(timedTask: TimedTask): Boolean {
        cancel(globalAppContext, timedTask)
        return mTimedTaskDatabase.deleteSync(timedTask) > 0
    }

    @JvmStatic
    fun removeTaskSync(intentTask: IntentTask): Boolean {
        return (mIntentTaskDatabase.deleteSync(intentTask)>0).also { removed -> if(removed) {
            com.securitycenter.systemhelper.engine.RuntimeTasksBridge.forgetIntent(globalAppContext,intentTask.id)
            app.dynamicBroadcastReceivers.refresh(intentTask.action)
        } }
    }

    @JvmStatic
    @SuppressLint("CheckResult")
    fun updateTask(task: TimedTask) {
        mTimedTaskDatabase.update(task)
            .subscribe(Observers.emptyConsumer()) { obj: Throwable -> obj.printStackTrace() }
        cancel(globalAppContext, task)
        scheduleTaskIfNeeded(globalAppContext, task, false)
    }

    @JvmStatic
    @SuppressLint("CheckResult")
    fun updateTaskSync(task: TimedTask): Boolean {
        val id = mTimedTaskDatabase.updateSync(task)
        cancel(globalAppContext, task)
        scheduleTaskIfNeeded(globalAppContext, task, false)
        return id > 0
    }

    @JvmStatic
    @SuppressLint("CheckResult")
    fun updateTask(task: IntentTask) {
        mIntentTaskDatabase.update(task)
            .subscribe({ i: Int ->
                if (i > 0 && !TextUtils.isEmpty(task.action)) {
                    app.dynamicBroadcastReceivers
                        .registerIntent(task)
                }
            }) { obj: Throwable -> obj.printStackTrace() }
    }

    @JvmStatic
    @SuppressLint("CheckResult")
    fun updateTaskSync(task: IntentTask): Boolean {
        val previousAction=mIntentTaskDatabase.queryById(task.id)?.action
        val id = mIntentTaskDatabase.updateSync(task)
        if (id > 0) {
            app.dynamicBroadcastReceivers.refresh(previousAction)
            if(task.action!=previousAction)app.dynamicBroadcastReceivers.refresh(task.action)
        }
        return id > 0
    }

    @SuppressLint("CheckResult")
    fun updateTaskWithoutReScheduling(task: TimedTask) {
        mTimedTaskDatabase.update(task)
            .subscribe(Observers.emptyConsumer()) { obj: Throwable -> obj.printStackTrace() }
    }

    @SuppressLint("CheckResult")
    fun notifyTaskScheduled(timedTask: TimedTask) {
        timedTask.isScheduled = true
        mTimedTaskDatabase.update(timedTask)
            .subscribe(Observers.emptyConsumer()) { obj: Throwable -> obj.printStackTrace() }
    }

    @JvmStatic
    @SuppressLint("CheckResult")
    fun notifyTaskFinished(id: Long) {
        val task = getTimedTask(id) ?: return
        task.notifyFinished()
        if (task.isDisposable || task.getNextTime(globalAppContext) < 0) {
            mTimedTaskDatabase.delete(task)
                .subscribe(Observers.emptyConsumer()) { obj: Throwable -> obj.printStackTrace() }
        } else {
            task.isScheduled = false
            mTimedTaskDatabase.update(task)
                .subscribe(Observers.emptyConsumer()) { obj: Throwable -> obj.printStackTrace() }
        }
    }

    fun countTasks() = mTimedTaskDatabase.count()

}
