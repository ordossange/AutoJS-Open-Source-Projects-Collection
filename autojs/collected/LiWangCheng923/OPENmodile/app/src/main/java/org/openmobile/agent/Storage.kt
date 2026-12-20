/*
 * 免责声明：仅供个人学习、技术研究及合法用途；完整声明见 README。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.room.*
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow
import org.json.JSONArray
import org.json.JSONObject
import java.security.KeyStore
import java.util.UUID
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

data class Profile(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "我的模型",
    val base: String = "",
    val model: String = "",
    val api: String = "responses",
    val effort: String = "",
    val maxOutput: Int = 4096,
    val inputRate: Double? = null,
    val outputRate: Double? = null,
    val dailyBudget: Double? = null,
    val streamUsage: Boolean = false,
    val streamEnabled: Boolean = true,
    val legacyMaxTokens: Boolean = false,
    val availableModels: List<String> = emptyList()
)

class LocalSettings(ctx: Context) {
    private val p = ctx.getSharedPreferences("settings", Context.MODE_PRIVATE)
    var accepted: Boolean
        get() = p.getInt("accepted_version", 0) == Policy.VERSION
        set(v) { p.edit().putInt("accepted_version", if (v) Policy.VERSION else 0).apply() }
    var active: String
        get() = p.getString("active", "") ?: ""
        set(v) { p.edit().putString("active", v).apply() }
    var activeConversation: String
        get() = p.getString("conversation", "") ?: ""
        set(v) { p.edit().putString("conversation", v).apply() }
    var folder: String
        get() = p.getString("folder", "") ?: ""
        set(v) { p.edit().putString("folder", v).apply() }

    fun profiles(): List<Profile> = runCatching {
        val a = JSONArray(p.getString("profiles", "[]"))
        (0 until a.length()).map { i ->
            val j = a.getJSONObject(i)
            Profile(j.getString("id"), j.getString("name"), j.getString("base"),
                j.getString("model"), j.optString("api", "responses"), j.optString("effort"),
                j.optInt("maxOutput", 4096), j.optDouble("inputRate").takeIf { it.isFinite() && it >= 0 },
                j.optDouble("outputRate").takeIf { it.isFinite() && it >= 0 },
                j.optDouble("dailyBudget").takeIf { it.isFinite() && it > 0 }, j.optBoolean("streamUsage", false), j.optBoolean("streamEnabled", true), j.optBoolean("legacyMaxTokens", false),
                j.optJSONArray("availableModels")?.let { models -> (0 until minOf(models.length(), 500)).map { models.optString(it) }.filter { it.isNotBlank() } }.orEmpty())
        }
    }.getOrDefault(emptyList())
    fun saveProfiles(items: List<Profile>) {
        val a = JSONArray()
        items.forEach { a.put(JSONObject().put("id", it.id).put("name", it.name)
            .put("base", it.base).put("model", it.model).put("api", it.api)
            .put("effort", it.effort).put("maxOutput", it.maxOutput)
            .put("inputRate", it.inputRate ?: JSONObject.NULL).put("outputRate", it.outputRate ?: JSONObject.NULL)
            .put("dailyBudget", it.dailyBudget ?: JSONObject.NULL).put("streamUsage", it.streamUsage).put("streamEnabled", it.streamEnabled)
            .put("legacyMaxTokens", it.legacyMaxTokens).put("availableModels", JSONArray(it.availableModels))) }
        p.edit().putString("profiles", a.toString()).apply()
    }
}

// AES-GCM encrypts credentials; the key material remains in Android Keystore.
class KeyVault(ctx: Context) {
    private val p = ctx.getSharedPreferences("vault", Context.MODE_PRIVATE)
    private val alias = "openmobile_credentials_v1"
    @Synchronized private fun secret(): SecretKey {
        val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (ks.getKey(alias, null) as? SecretKey)?.let { return it }
        return KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore").run {
            init(KeyGenParameterSpec.Builder(alias, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build())
            generateKey()
        }
    }
    fun set(id: String, key: String) {
        if (key.isBlank()) { remove(id); return }
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.ENCRYPT_MODE, secret()); c.updateAAD(id.toByteArray(Charsets.UTF_8))
        val blob = Base64.encodeToString(c.iv, Base64.NO_WRAP) + ":" +
            Base64.encodeToString(c.doFinal(key.toByteArray(Charsets.UTF_8)), Base64.NO_WRAP)
        check(p.edit().putString(id, blob).commit()) { "密钥保存失败" }
    }
    fun get(id: String): String {
        val blob = p.getString(id, null) ?: return ""
        val (iv, data) = blob.split(":")
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.DECRYPT_MODE, secret(), GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP)))
        c.updateAAD(id.toByteArray(Charsets.UTF_8))
        return String(c.doFinal(Base64.decode(data, Base64.NO_WRAP)), Charsets.UTF_8)
    }
    fun exists(id: String) = p.contains(id)
    fun remove(id: String) { p.edit().remove(id).apply() }
}

@Entity(tableName = "messages", indices = [Index(value = ["conversationId"])])
data class Message(@PrimaryKey(autoGenerate = true) val id: Long = 0, val role: String,
                   val text: String, val profileId: String, val created: Long = System.currentTimeMillis(),
                   @ColumnInfo(defaultValue = "''") val conversationId: String = "")
@Entity(tableName = "audit")
data class Audit(@PrimaryKey(autoGenerate = true) val id: Long = 0, val kind: String,
                 val status: String, val created: Long = System.currentTimeMillis())
@Entity(tableName = "conversations")
data class Conversation(@PrimaryKey val id: String = UUID.randomUUID().toString(),
                        val profileId: String, val title: String,
                        val created: Long = System.currentTimeMillis(),
                        val updated: Long = System.currentTimeMillis())
@Entity(tableName = "library_entries")
data class LibraryEntry(@PrimaryKey val id: String = UUID.randomUUID().toString(),
                        val kind: String, val title: String, val content: String,
                        val updated: Long = System.currentTimeMillis())
@Entity(tableName = "usage_records", indices = [Index(value = ["profileId", "created"])])
data class UsageRecord(@PrimaryKey(autoGenerate = true) val id: Long = 0,
                       val profileId: String, val model: String, val kind: String,
                       val input: Int, val output: Int, val reported: Boolean,
                       val estimatedUsd: Double?, val created: Long = System.currentTimeMillis())

@Dao abstract class LocalDao {
    @Query("SELECT * FROM conversations ORDER BY updated DESC") abstract fun conversations(): Flow<List<Conversation>>
    @Query("SELECT * FROM conversations WHERE id = :id LIMIT 1") abstract suspend fun conversation(id: String): Conversation?
    @Insert abstract suspend fun createConversation(conversation: Conversation)
    @Query("UPDATE conversations SET title = :title, updated = :now WHERE id = :id")
    abstract suspend fun renameConversation(id: String, title: String, now: Long)
    @Query("UPDATE conversations SET updated = :now WHERE id = :id") abstract suspend fun touchConversation(id: String, now: Long)
    @Query("SELECT * FROM messages WHERE conversationId = :id ORDER BY id ASC") abstract fun messages(id: String): Flow<List<Message>>
    @Query("SELECT * FROM messages WHERE conversationId = :id ORDER BY id ASC") abstract suspend fun exportMessages(id: String): List<Message>
    @Query("SELECT * FROM messages WHERE conversationId = :id ORDER BY id DESC LIMIT 12") abstract suspend fun recent(id: String): List<Message>
    @Insert abstract suspend fun message(message: Message)
    @Query("DELETE FROM messages WHERE conversationId = :id") abstract suspend fun deleteMessages(id: String)
    @Query("DELETE FROM conversations WHERE id = :id") abstract suspend fun deleteConversationRow(id: String)
    @Transaction open suspend fun deleteConversation(id: String) { deleteMessages(id); deleteConversationRow(id) }
    @Query("DELETE FROM messages") abstract suspend fun clearMessages()
    @Query("DELETE FROM conversations") abstract suspend fun clearConversationRows()
    @Transaction open suspend fun clearConversations() { clearMessages(); clearConversationRows() }
    @Query("SELECT * FROM audit ORDER BY id DESC LIMIT 150") abstract fun audit(): Flow<List<Audit>>
    @Insert abstract suspend fun audit(event: Audit)
    @Query("DELETE FROM audit") abstract suspend fun clearAudit()
    @Query("SELECT * FROM library_entries ORDER BY updated DESC") abstract fun entries(): Flow<List<LibraryEntry>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) abstract suspend fun saveEntry(entry: LibraryEntry)
    @Query("DELETE FROM library_entries WHERE id = :id") abstract suspend fun deleteEntry(id: String)
    @Query("SELECT * FROM usage_records ORDER BY id DESC LIMIT 1000") abstract fun usageRecords(): Flow<List<UsageRecord>>
    @Insert abstract suspend fun usage(record: UsageRecord)
    @Query("SELECT COALESCE(SUM(estimatedUsd), 0.0) FROM usage_records WHERE profileId = :id AND created >= :since")
    abstract suspend fun estimatedSince(id: String, since: Long): Double
    @Query("DELETE FROM usage_records") abstract suspend fun clearUsage()
}

@Database(entities = [Message::class, Audit::class, Conversation::class, LibraryEntry::class, UsageRecord::class],
    version = 2, exportSchema = false)
abstract class LocalDb : RoomDatabase() {
    abstract fun dao(): LocalDao
    companion object {
        @Volatile private var instance: LocalDb? = null
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE messages ADD COLUMN conversationId TEXT NOT NULL DEFAULT ''")
                db.execSQL("CREATE TABLE IF NOT EXISTS conversations (id TEXT NOT NULL PRIMARY KEY, profileId TEXT NOT NULL, title TEXT NOT NULL, created INTEGER NOT NULL, updated INTEGER NOT NULL)")
                db.execSQL("INSERT INTO conversations (id,profileId,title,created,updated) SELECT 'legacy:' || profileId, profileId, '旧版对话', MIN(created), MAX(created) FROM messages GROUP BY profileId")
                db.execSQL("UPDATE messages SET conversationId = 'legacy:' || profileId")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_messages_conversationId ON messages(conversationId)")
                db.execSQL("CREATE TABLE IF NOT EXISTS library_entries (id TEXT NOT NULL PRIMARY KEY, kind TEXT NOT NULL, title TEXT NOT NULL, content TEXT NOT NULL, updated INTEGER NOT NULL)")
                db.execSQL("CREATE TABLE IF NOT EXISTS usage_records (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, profileId TEXT NOT NULL, model TEXT NOT NULL, kind TEXT NOT NULL, input INTEGER NOT NULL, output INTEGER NOT NULL, reported INTEGER NOT NULL, estimatedUsd REAL, created INTEGER NOT NULL)")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_usage_records_profileId_created ON usage_records(profileId, created)")
            }
        }
        fun get(ctx: Context): LocalDb = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(ctx.applicationContext, LocalDb::class.java, "openmobile.db")
                .addMigrations(MIGRATION_1_2).build().also { instance = it }
        }
    }
}
