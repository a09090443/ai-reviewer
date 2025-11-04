package com.zipe.util

import java.io.File
import kotlin.collections.any
import kotlin.text.isBlank
import org.apache.commons.cli.CommandLine
import org.apache.commons.cli.CommandLineParser
import org.apache.commons.cli.DefaultParser
import org.apache.commons.cli.Option
import org.apache.commons.cli.Options
import org.apache.commons.cli.ParseException
import org.apache.commons.cli.help.HelpFormatter
import com.zipe.exception.CommandLineException
import com.zipe.vo.LLMVO

const val JAR_NAME = "ai.jar"

/**
 * @author gary.tsai
 * @created 2025/10/22
 */
class OptionUtil {
    fun convertToLLMObj(args: Array<String>): LLMVO {
        val options = getLLMOptions()
        val parser: CommandLineParser = DefaultParser()
        val cmd: CommandLine
        var apiKey: String
        var model: String
        var content: String
        var languages: String
        var framework: String
        var input: String
        var note: String
        try {
            cmd = parser.parse(options, args)
            val formatter = HelpFormatter.builder().get()
            if (cmd.hasOption("h")) {
                formatter.printHelp(JAR_NAME, null, options, null, true)
                throw CommandLineException("")
            }
            apiKey = cmd.getOptionValue("apikey", "")
            model = cmd.getOptionValue("model", "")
            content = cmd.getOptionValue("content", "")
            languages = cmd.getOptionValue("languages", "")
            framework = cmd.getOptionValue("framework", "")
            input = cmd.getOptionValue("input", "")
            if (input.isNotEmpty()) {
                val file = File(input)
                if (!file.exists() || !file.isFile) {
                    throw CommandLineException("輸入的文件路徑不存在或不是一個有效的文件: $input")
                }
                content = file.readText()
            }
            note = cmd.getOptionValue("note", "")
            val requiredParams = listOf(apiKey, model, content, languages)
            if (requiredParams.any { it.isBlank() }) {
                formatter.printHelp(JAR_NAME, null, options, null, true)
                throw kotlin.IllegalArgumentException("請確認 apikey, model, content, languages 參數是否有輸入值")
            }
        } catch (e: ParseException) {
            throw kotlin.RuntimeException("解析命令行參數失敗: ${e.message}")
        }

        return LLMVO(
            model = model,
            apiKey = apiKey,
            content = content,
            languages = languages,
            framework = framework,
            note = note
        )
    }

    companion object {
        private fun getLLMOptions(): Options {
            val options = Options()
            options.addOption("h", "help", false, "顯示幫助信息")
            options.addOption(Option("k", "apikey", true, "API 金鑰"))
            options.addOption(Option("m", "model", true, "模型名稱"))
            options.addOption(Option("c", "content", true, "提示詞內容"))
            options.addOption(Option("l", "languages", true, "程式語言,多種語言以逗號分隔"))
            options.addOption(Option("f", "framework", true, "Framework 框架"))
            options.addOption(Option("i", "input", true, "輸入提示詞文件,優先於 -c 參數"))
            options.addOption(Option("n", "note", true, "備註內容"))
            return options
        }
    }
}
