/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

internal object AssistantRules {
    private val appAliases = mapOf(
        "抖音" to "com.ss.android.ugc.aweme",
        "douyin" to "com.ss.android.ugc.aweme",
        "qq" to "com.tencent.mobileqq",
        "微信" to "com.tencent.mm",
        "wechat" to "com.tencent.mm",
        "tiktok" to "com.zhiliaoapp.musically"
    )
    fun app(command: String, installed: List<Pair<String, String>>): Pair<String, String>? {
        val alias = appAliases.entries.sortedByDescending { it.key.length }.firstOrNull {
            command.contains(it.key, ignoreCase = true) && installed.any { a -> a.second == it.value }
        }
        return if (alias != null) installed.first { it.second == alias.value }
        else installed.filter { it.first.length >= 2 && command.contains(it.first, true) }
            .sortedByDescending { it.first.length }.firstOrNull()
    }
    fun matchesAppName(name: String, app: Pair<String, String>): Boolean =
        name.equals(app.first, true) || name == app.second ||
            appAliases.any { (alias, pkg) -> name.equals(alias, true) && pkg == app.second }
    fun mentionedApps(command: String, installed: List<Pair<String,String>>): Set<String> =
        installed.filter { app ->
            (app.first.length >= 2 && command.contains(app.first, true)) ||
                appAliases.any { (alias, pkg) -> pkg == app.second && command.contains(alias, true) }
        }.map { it.second }.toSet()
    // Resolve a leading application name before looking at command content or quoted message text.
    fun commandApp(command: String, installed: List<Pair<String, String>>): Pair<String, String>? {
        val normalized = DeviceIntent.normalize(command)
        val prefix = Regex("""^(?:打开|启动|进入|切换到|切换至|转到|回到|返回到|返回|发送到|发到|分享到|转发到|到|在|用|open\s+|launch\s+)\s*""", RegexOption.IGNORE_CASE)
        if (!prefix.containsMatchIn(normalized)) return null
        val rest = normalized.replaceFirst(prefix, "").trim()
        val candidates = installed.flatMap { app ->
            (listOf(app.first, app.second) + appAliases.filterValues { it == app.second }.keys)
                .map { it to app }
        }.sortedByDescending { it.first.length }
        return candidates.firstOrNull { (name, _) ->
            rest.startsWith(name, true) && (name.any { it.code > 127 } ||
                rest.drop(name.length).let { it.isBlank() || !it.first().isLetterOrDigit() || it.first().code > 127 })
        }?.second
    }
    fun canonicalCommand(command: String, app: Pair<String,String>?): String {
        val s = DeviceIntent.normalize(command)
        if (app == null) return s
        val prefix = Regex("""^(?:打开|启动|进入|切换到|切换至|转到|回到|返回到|返回|发送到|发到|分享到|转发到|到|在|用|open\s+|launch\s+)\s*""", RegexOption.IGNORE_CASE)
        val rest = s.replaceFirst(prefix, "").trim()
        val name = (listOf(app.first, app.second) + appAliases.filterValues { it == app.second }.keys)
            .sortedByDescending { it.length }.firstOrNull { rest.startsWith(it, true) } ?: return s
        val tail = rest.drop(name.length).trimStart(' ', '，', ',', '；', ';', '里', '中').let { if (it in setOf("。", ".", "！", "!")) "" else it }
        return "打开" + app.first + if (tail.isBlank()) "" else "，" + tail
    }
    // Resolve only explicit application transitions; quoted message/search content is data.
    // Preserve repeated visits (A -> B -> A); the executor separately deduplicates its app scope.
    fun dynamicRoute(command: String, installed: List<Pair<String, String>>, initial: Pair<String, String>): List<Pair<String, String>>? {
        // An unquoted message payload after a send colon is literal, not another command.
        val masked = Regex("“[^”]*”|「[^」]*」|\"[^\"]*\"").replace(command) { " ".repeat(it.value.length) }
        val boundary = Regex("""(?:发送(?:消息|信息)?|发(?:一条|条|个|一则)?(?:消息|信息)|send)\s*[:：]""", RegexOption.IGNORE_CASE).find(masked)
        val literalTail = boundary?.let { command.substring(it.range.last+1).trimStart() }
        val routeText = if (boundary != null && literalTail?.firstOrNull() !in listOf('“','「','"'))
            command.substring(0,boundary.range.first) else command
        val clauses = DeviceIntent.clauses(routeText)
        if (clauses.isEmpty()) return null
        val result = mutableListOf(initial)
        val prefix = Regex("""^(?:打开|启动|进入|切换到|切换至|转到|回到|返回到|返回|发送到|发到|分享到|转发到|到|在|用|open\s+|launch\s+)""", RegexOption.IGNORE_CASE)
        for (raw in clauses.drop(1)) {
            val clause = raw.trim().removePrefix("再").trim()
            if (!prefix.containsMatchIn(clause)) continue
            val target = commandApp(clause, installed)
            if (target == null) {
                if (listOf("在","用","到","返回").any { clause.startsWith(it) }) continue
                if (clause.contains("应用") || clause.contains("app",true) ||
                    clause.startsWith("切换") || clause.startsWith("启动")) return null
                continue // "打开收藏" is often a screen inside the current app, not another app.
            }
            if (result.last().second != target.second) result.add(target)
        }
        return result
    }
    fun dynamicScope(command: String, installed: List<Pair<String, String>>, initial: Pair<String, String>): List<Pair<String, String>>? =
        dynamicRoute(command,installed,initial)?.distinctBy { it.second }
    fun recipient(command: String): String? {
        val zh = Regex("""(?:给|向)\s*([^，。！？,\n]{1,40}?)\s*(?:打个招呼|打招呼|发(?:一条|条|个|一则)?消息|发(?:一条|条|个|一则)?信息|发送|回复)""")
            .find(command)?.groupValues?.get(1)
        val en = Regex("""(?:say hi to|message|reply to)\s+([^,.\n!?]{1,40})""", RegexOption.IGNORE_CASE)
            .find(command)?.groupValues?.get(1)
        return (zh ?: en)?.trim()?.takeIf { it.isNotBlank() }
    }
    fun hasMessageIntent(command: String): Boolean =
        Regex("""(?:打个招呼|打招呼|发(?:一条|条|个|一则)?(?:消息|信息)|发送|回复|\bmessage\b|\breply\b|\bsay hi\b)""",
            RegexOption.IGNORE_CASE).containsMatchIn(command)

    // A vague request to "send a message" does not specify what to send.
    fun needsMessageContent(command: String): Boolean =
        recipient(command) != null && explicitMessage(command) == null &&
            Regex("""(?:发(?:一条|条|个|一则)?(?:消息|信息)|发送(?:消息|信息)?)\s*[。.!！]?$""").containsMatchIn(command.trim())

    fun explicitMessage(command: String): String? {
        val match = Regex("""(?:发(?:一条|条|个|一则)?(?:消息|信息)|发送(?:消息|信息)?|回复|message|send|reply)\s*[:：]?\s*([“"「][^”"」\n]{1,500}[”"」])\s*[。.!！]?$""",
            RegexOption.IGNORE_CASE).find(command)
        match?.groupValues?.get(1)?.let { DeviceIntent.literal(it)?.let { literal -> return literal } }
        return Regex("""(?:发(?:一条|条|个|一则)?(?:消息|信息)|发送(?:消息|信息)?|回复|send|reply)\s*[:：]\s*([^\n]{1,500})$""", RegexOption.IGNORE_CASE)
            .find(command)?.groupValues?.get(1)?.trim()?.takeIf { it.isNotEmpty() }
    }
    fun localMessage(command: String): String? {
        if (recipient(command) == null || listOf("不要发送", "不要回复", "不要打招呼", "don’t send", "do not send", "don't send").any {
                command.contains(it, true) }) return null
        explicitMessage(command)?.let { return it }
        val zhGreeting = Regex("""(?:给|向)\s*[^，。！？,\n]{1,40}?\s*(?:打个招呼|打招呼)[。！!]?\s*$""").containsMatchIn(command)
        val enGreeting = Regex("""say hi to\s+[^,.!?\n]{1,40}[.!]?\s*$""", RegexOption.IGNORE_CASE).containsMatchIn(command)
        if (zhGreeting || enGreeting) return if (enGreeting) "Hi!" else "你好！"
        return null
    }
    fun isSendLabel(label: String): Boolean =
        label.trim().lowercase() in setOf("发送", "send", "發送", "发送消息", "send message")
    fun looksSensitive(text: String): Boolean {
        val terms = listOf("验证码", "支付密码", "银行卡", "身份证", "otp", "verification code", "password",
            "credit card", "bank account", "payment", "转账", "付款")
        return terms.any { text.contains(it, true) }
    }
    // Only use progress explicitly labelled as video playback, not arbitrary loading indicators.
    fun playbackFraction(label: String, current: Float, min: Float, max: Float): Float? {
        val semantic = listOf("播放进度", "视频进度", "playback progress", "video progress", "playback position")
        if (semantic.none { label.contains(it, true) } || !current.isFinite() || !min.isFinite() ||
            !max.isFinite() || max <= min || current !in min..max) return null
        return (current - min) / (max - min)
    }
}
