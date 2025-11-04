package com.zipe

import dev.langchain4j.model.chat.request.ResponseFormat
import dev.langchain4j.model.openai.OpenAiChatModel
import dev.langchain4j.service.AiServices
import java.time.Duration
import kotlin.jvm.java
import com.zipe.assistant.SoftwareEngineerAssistant
import com.zipe.exception.CommandLineException
import com.zipe.util.OptionUtil

/**
 * @author gary.tsai
 * @created 2025/10/21
 */
fun main(args: Array<String>) {

    try {
        val llmVO = OptionUtil().convertToLLMObj(args)

        val model = OpenAiChatModel.builder()
            .apiKey(llmVO.apiKey)
            .responseFormat(ResponseFormat.TEXT)
            .modelName(llmVO.model)
            .temperature(0.0)
            .timeout(Duration.ofMinutes(10))
            .build()

        val assistant: SoftwareEngineerAssistant = AiServices.create(SoftwareEngineerAssistant::class.java, model)
        val response = assistant.codeReviewer(
            llmVO.languages, llmVO.framework, llmVO.content, llmVO.note, ".gitea"
        )
        println(response)

    } catch (e: CommandLineException) {
    } catch (ex: RuntimeException) {
        System.err.println(ex.message)
    }

}
