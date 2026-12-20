package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.ActionWorkflow
import com.example.data.model.CodeFile
import com.example.data.model.ExecutionLog
import com.example.data.model.Project
import com.example.data.model.ProjectTask
import com.example.data.model.TaskStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface ProjectDao {
    // Projects
    @Query("SELECT * FROM projects ORDER BY createdAt DESC")
    fun getAllProjects(): Flow<List<Project>>

    @Query("SELECT * FROM projects WHERE id = :id")
    suspend fun getProjectById(id: String): Project?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(project: Project)

    @Update
    suspend fun updateProject(project: Project)

    @Delete
    suspend fun deleteProject(project: Project)

    // Tasks
    @Query("SELECT * FROM project_tasks WHERE projectId = :projectId ORDER BY createdAt DESC")
    fun getTasksForProject(projectId: String): Flow<List<ProjectTask>>

    @Query("SELECT * FROM project_tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<ProjectTask>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: ProjectTask)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<ProjectTask>)

    @Update
    suspend fun updateTask(task: ProjectTask)

    @Query("UPDATE project_tasks SET status = :newStatus WHERE id = :taskId")
    suspend fun updateTaskStatus(taskId: String, newStatus: TaskStatus)

    @Delete
    suspend fun deleteTask(task: ProjectTask)

    // Code Files
    @Query("SELECT * FROM code_files WHERE projectId = :projectId ORDER BY lastModified DESC")
    fun getCodeFilesForProject(projectId: String): Flow<List<CodeFile>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCodeFile(file: CodeFile)

    @Update
    suspend fun updateCodeFile(file: CodeFile)

    @Delete
    suspend fun deleteCodeFile(file: CodeFile)

    // Workflows
    @Query("SELECT * FROM action_workflows ORDER BY lastRunTime DESC, runCount DESC")
    fun getAllWorkflows(): Flow<List<ActionWorkflow>>

    @Query("SELECT * FROM action_workflows WHERE projectId = :projectId")
    fun getWorkflowsForProject(projectId: String): Flow<List<ActionWorkflow>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkflow(workflow: ActionWorkflow)

    @Update
    suspend fun updateWorkflow(workflow: ActionWorkflow)

    @Delete
    suspend fun deleteWorkflow(workflow: ActionWorkflow)

    // Execution Logs
    @Query("SELECT * FROM execution_logs ORDER BY timestamp DESC LIMIT 100")
    fun getRecentLogs(): Flow<List<ExecutionLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: ExecutionLog)

    @Query("DELETE FROM execution_logs")
    suspend fun clearLogs()
}
