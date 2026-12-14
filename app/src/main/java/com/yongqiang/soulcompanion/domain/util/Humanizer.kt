package com.yongqiang.soulcompanion.domain.util

import java.util.Random

object Humanizer {
    private val random = Random()

    private val FILLERS = mapOf(
        "zh-CN" to listOf("嗯", "那个", "就是", "然后", "其实", "说实话", "怎么说呢"),
        "en-US" to listOf("um", "uh", "well", "you know", "like", "actually", "I mean")
    )

    private val EMOTIONS = mapOf(
        "happy" to listOf("😊", "😄", "✨", "🌟", "☺️"),
        "thinking" to listOf("🤔", "💭", "🧐", "🤨"),
        "excited" to listOf("🎉", "✨", "🌈", "💫", "🔥"),
        "sad" to listOf("😔", "😢", "💧", "🍂"),
        "neutral" to listOf("😐", "🙂", "👀")
    )

    data class HumanizedResult(
        val text: String,
        val typingDelayMs: Long,
        val chunks: List<String>
    )

    fun humanize(
        text: String,
        language: String = "zh-CN",
        emotion: String = "neutral",
        typingSpeedCpm: Int = 50, // characters per minute
        addFiller: Boolean = true,
        maxChunkSize: Int = 50
    ): HumanizedResult {
        var processed = text

        // Add filler words
        if (addFiller && random.nextFloat() < 0.15f && processed.length > 5) {
            val fillers = FILLERS[language] ?: FILLERS["zh-CN"]!!
            val filler = fillers.random()
            val pos = random.nextInt(processed.length + 1)
            val separator = if (language == "zh-CN") "，" else ", "
            processed = processed.substring(0, pos) + filler + separator + processed.substring(pos)
        }

        // Add emotion emoji
        if (random.nextFloat() < 0.3f) {
            val emojis = EMOTIONS[emotion] ?: EMOTIONS["neutral"]!!
            processed += " " + emojis.random()
        }

        // Calculate typing delay
        val cps = typingSpeedCpm / 60.0
        val baseDelay = if (cps > 0) (processed.length / cps * 1000).toLong() else 100L
        val jitter = (baseDelay * 0.3 * (random.nextFloat() * 2 - 1)).toLong()
        val typingDelay = maxOf(100, baseDelay + jitter)

        // Split into chunks
        val chunks = splitIntoChunks(processed, maxChunkSize)

        return HumanizedResult(
            text = processed,
            typingDelayMs = typingDelay,
            chunks = chunks
        )
    }

    private fun splitIntoChunks(text: String, maxChunk: Int): List<String> {
        if (text.length <= maxChunk) return listOf(text)

        val chunks = mutableListOf<String>()
        var current = ""

        // Split by sentence boundaries
        val delimiters = if (text.contains("。") || text.contains("！") || text.contains("？")) {
            listOf("。", "！", "？", ". ", "! ", "? ")
        } else {
            listOf(". ", "! ", "? ", " ", "\n")
        }

        var remaining = text
        while (remaining.isNotEmpty()) {
            var splitPos = -1
            var splitLen = 0
            for (delim in delimiters) {
                val idx = remaining.indexOf(delim)
                if (idx >= 0 && (splitPos == -1 || idx < splitPos)) {
                    splitPos = idx
                    splitLen = delim.length
                }
            }

            val sentence = if (splitPos >= 0) {
                remaining.substring(0, splitPos + splitLen)
            } else {
                remaining
            }

            if (current.length + sentence.length <= maxChunk) {
                current += sentence
            } else {
                if (current.isNotEmpty()) {
                    chunks.add(current)
                }
                current = sentence
            }

            remaining = remaining.substring(sentence.length)
        }

        if (current.isNotEmpty()) {
            chunks.add(current)
        }

        return if (chunks.isEmpty()) listOf(text) else chunks
    }

    fun getTypingIndicatorDuration(text: String, typingSpeedCpm: Int = 50): Long {
        val cps = typingSpeedCpm / 60.0
        val baseDelay = if (cps > 0) (text.length / cps * 1000).toLong() else 100L
        return (baseDelay * 0.8).toLong()
    }
}