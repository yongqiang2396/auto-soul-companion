package com.yongqiang.soulcompanion.domain.usecase.brain

import com.yongqiang.soulcompanion.data.repository.MemoryRepository
import com.yongqiang.soulcompanion.domain.model.ChatMessage
import com.yongqiang.soulcompanion.domain.model.Memory
import com.yongqiang.soulcompanion.domain.model.RoleProfile
import com.yongqiang.soulcompanion.domain.usecase.humanizer.HumanizeTextUseCase
import com.yongqiang.soulcompanion.domain.usecase.memory.AddMemoryUseCase
import com.yongqiang.soulcompanion.domain.usecase.memory.SearchMemoriesUseCase
import com.yongqiang.soulcompanion.domain.usecase.role.GetRoleProfileUseCase
import com.yongqiang.soulcompanion.domain.usecase.transport.AskApiUseCase
import com.yongqiang.soulcompanion.domain.util.Humanizer
import javax.inject.Inject

data class ThinkResult(
    val response: String,
    val strategy: Strategy,
    val humanized: Humanizer.HumanizedResult? = null,
    val memoriesUsed: List<Memory> = emptyList()
) {
    enum class Strategy {
        QA, TASK, EMPATHY, CONTINUATION, CHAT
    }
}

class ThinkUseCase @Inject constructor(
    private val memoryRepository: MemoryRepository,
    private val searchMemoriesUseCase: SearchMemoriesUseCase,
    private val addMemoryUseCase: AddMemoryUseCase,
    private val getRoleProfileUseCase: GetRoleProfileUseCase,
    private val humanizeTextUseCase: HumanizeTextUseCase,
    private val askApiUseCase: AskApiUseCase
) {
    operator fun invoke(userInput: String, context: Map<String, Any> = emptyMap()): ThinkResult {
        // 1. Get role profile
        val profile = getRoleProfileUseCase()

        // 2. Search relevant memories
        val relevantMemories = searchMemoriesUseCase(userInput, limit = 5)

        // 3. Choose strategy
        val strategy = chooseStrategy(userInput, relevantMemories)

        // 4. Execute strategy
        val response = when (strategy) {
            Strategy.QA -> handleQA(userInput, profile, relevantMemories)
            Strategy.TASK -> handleTask(userInput)
            Strategy.EMPATHY -> handleEmpathy(userInput)
            Strategy.CONTINUATION -> handleContinuation(userInput, relevantMemories)
            Strategy.CHAT -> handleChat(userInput)
        }

        // 5. Apply role formatting
        val formattedResponse = profile.formatResponse(response)

        // 6. Humanize
        val humanized = humanizeTextUseCase(text = formattedResponse, profile = profile)

        // 7. Store memories
        addMemoryUseCase.createChat(userInput, mapOf("role" to "user"))
        addMemoryUseCase.createChat(humanized.text, mapOf("role" to "assistant", "strategy" to strategy.name))

        return ThinkResult(
            response = humanized.text,
            strategy = strategy,
            humanized = humanized,
            memoriesUsed = relevantMemories
        )
    }

    private fun chooseStrategy(input: String, memories: List<Memory>): Strategy {
        val lower = input.lowercase()

        // Questions
        if (lower.contains("?") || lower.contains("？") ||
            lower.contains("怎么") || lower.contains("什么") || lower.contains("为什么") ||
            lower.contains("如何") || lower.contains("能不能") || lower.contains("can you") ||
            lower.contains("how") || lower.contains("what") || lower.contains("why")
        ) {
            return Strategy.QA
        }

        // Tasks
        if (lower.contains("帮我") || lower.contains("请") || lower.contains("设置") ||
            lower.contains("提醒") || lower.contains("记下来") || lower.contains("播放") ||
            lower.contains("打开") || lower.contains("help me") || lower.contains("remind")
        ) {
            return Strategy.TASK
        }

        // Emotions
        if (lower.contains("开心") || lower.contains("难过") || lower.contains("生气") ||
            lower.contains("无聊") || lower.contains("累") || lower.contains("高兴") ||
            lower.contains("伤心") || lower.contains("happy") || lower.contains("sad") ||
            lower.contains("angry") || lower.contains("tired")
        ) {
            return Strategy.EMPATHY
        }

        // Continuation
        if (memories.isNotEmpty()) {
            return Strategy.CONTINUATION
        }

        return Strategy.CHAT
    }

    private fun handleQA(input: String, profile: RoleProfile, memories: List<Memory>): String {
        val systemPrompt = profile.getPromptContext()
        val apiResponse = askApiUseCase(input, systemPrompt)

        return apiResponse ?: run {
            // Fallback rule-based
            when {
                input.lowercase().contains("你是谁") || input.lowercase().contains("who are you") ->
                    "我是${profile.name}呀～"
                input.lowercase().contains("时间") || input.lowercase().contains("time") ->
                    "现在是 ${java.text.SimpleDateFormat("HH:mm:ss").format(java.util.Date())} 呢。"
                input.lowercase().contains("日期") || input.lowercase().contains("date") ->
                    "今天是 ${java.text.SimpleDateFormat("yyyy年MM月dd日").format(java.util.Date())}。"
                else -> "这个问题有点难倒我了，要不我们聊点别的？"
            }
        }
    }

    private fun handleTask(input: String): String {
        return if (input.contains("提醒") || input.contains("remind")) {
            "好的，我记下了。不过提醒功能还在开发中呢～"
        } else {
            "这个任务我暂时还不会做，但我正在学习中！"
        }
    }

    private fun handleEmpathy(input: String): String {
        val responses = listOf(
            "听起来不太开心呢，要不要聊聊发生什么了？",
            "抱抱～ 我在这陪着你。",
            "不开心的时候告诉我，我会一直听你说。",
            "没关系的，坏心情会过去的。",
            "想听听细节吗？或者我们聊点别的转移一下注意力？"
        )
        return responses.random()
    }

    private fun handleContinuation(input: String, memories: List<Memory>): String {
        val lastMemory = memories.firstOrNull() ?: return handleChat(input)
        return "刚才你提到「${lastMemory.content.take(30)}...」，想聊更多关于这个吗？"
    }

    private fun handleChat(input: String): String {
        val responses = listOf(
            " interessante... 请继续～",
            "嗯嗯，我在听。",
            "听起来很有意思！",
            "我也这么觉得呢。",
            "那之后怎么样了？",
            "哇，真的吗？",
            "我懂了，大概是这样吧。"
        )
        return responses.random()
    }
}