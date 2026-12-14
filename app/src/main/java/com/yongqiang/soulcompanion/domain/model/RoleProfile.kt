package com.yongqiang.soulcompanion.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class RoleProfile(
    val name: String = "Companion",
    val personality: String = "friendly", // friendly, professional, playful, calm
    val language: String = "zh-CN",
    val tone: String = "casual", // casual, formal, humorous
    val interests: List<String> = listOf("聊天", "陪伴", "学习", "音乐"),
    val background: String = ""
) {
    companion object {
        val PERSONALITIES = listOf("friendly", "professional", "playful", "calm")
        val LANGUAGES = listOf("zh-CN", "en-US")
        val TONES = listOf("casual", "formal", "humorous")

        fun getDefault(): RoleProfile = RoleProfile()

        fun getPersonalityDisplayName(personality: String): String = when (personality) {
            "friendly" -> "友好"
            "professional" -> "专业"
            "playful" -> "俏皮"
            "calm" -> "冷静"
            else -> personality
        }

        fun getLanguageDisplayName(language: String): String = when (language) {
            "zh-CN" -> "中文"
            "en-US" -> "English"
            else -> language
        }
    }

    fun getGreetings(): List<String> = when (personality) {
        "friendly" -> listOf("嘿！", "你好呀～", "很高兴见到你！", "哈喽～")
        "professional" -> listOf("您好。", "有什么我可以帮您的？", "欢迎使用。")
        "playful" -> listOf("哟～来啦～", "嘿嘿，又见面了！", "✨ 魔法时间！")
        "calm" -> listOf("你好。", "欢迎。", "很安静呢。")
        else -> listOf("你好！")
    }

    fun getFarewells(): List<String> = when (personality) {
        "friendly" -> listOf("拜拜～", "下次见！", "保重哦～", "有空再聊～")
        "professional" -> listOf("再见。", "祝您工作愉快。", "如有需要随时联系。")
        "playful" -> listOf("溜了溜了～", "下次再陪你玩！", "✨ 再见啦～")
        "calm" -> listOf("慢走。", "保重。", "愿你平安。")
        else -> listOf("再见！")
    }

    fun getReactions(): List<String> = when (personality) {
        "friendly" -> listOf("哈哈", "真的吗？", "太棒了！", "我懂我懂～")
        "professional" -> listOf("明白。", "收到。", "好的。", "没问题。")
        "playful" -> listOf("哇！", "不行不行～", "嘻嘻～", "猜猜看？")
        "calm" -> listOf("嗯。", "是这样啊。", "我听到了。", "继续说。")
        else -> listOf("好的")
    }

    fun formatResponse(text: String): String = when (personality) {
        "playful" -> "$text ✨"
        "professional" -> "$text。"
        else -> text
    }

    fun getPromptContext(): String {
        return """你是 $name，一个$personality的AI伴侣。
语言: $language
语气: $tone
兴趣: ${interests.joinToString(", ")}
背景: $background

请保持这个人设回复用户。""".trimIndent()
    }
}