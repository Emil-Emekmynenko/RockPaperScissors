package com.emil.TestExercise

import java.awt.Desktop
import java.io.File
import java.net.URI
import java.net.URL
import java.nio.file.Files
import java.nio.file.Paths

/*
Desktop.isDesktopSupported()
Это сочетание проверяет чтобы код не упал:
- на сервере
- в Docker
- в headless-среде

---------------------

Desktop.getDesktop()
Это объект, который умеет:
- открывать браузер
- открывать файлы
- открывать почту

_____________________

browse(URI(url)
- задаём сайт который нужно открыть

 */
class OpenBrowser{
    fun openUrl(url: String){
        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().browse(URI(url))
        } else {
            println("Открытие браузера не поддерживается на этой системе")
        }
    }

    fun downloadFile(urlFile: String, fileName: String) {
        val inputStream = URL(urlFile).openStream()
        Files.copy(inputStream, Paths.get(fileName))
        inputStream.close()
    }
}

class FileReader(private val filePath: String) {
    fun readLines(): List<String> {
        val file = File(filePath)
        if (!file.exists()) throw IllegalArgumentException("Фаила не нашлось по пути: $filePath")
        return file.readLines()
    }

}

class LogFilter {
    fun filter(line: List<String>, wordFilter: String): List<String> {
        return line.filter { it.contains(wordFilter) }
    }
}

class SaveLog(private val saveFilePath: String) {
    fun save(text: List<String>) {
        val file = File(saveFilePath)
        file.writeText(text.joinToString("\n"))
    }
}

class FilterManagement(
    private val reader: FileReader,
    private val filter: LogFilter,
    private val saveLog: SaveLog
){
    fun extract(wordFilter: String) {
        val line = reader.readLines()
        val filterAll = filter.filter(line, wordFilter)
        saveLog.save(filterAll)
    }

}

fun main() {
    val fileReader = FileReader("/Users/eemelyanenko/RockPaperScissors/src/main/kotlin/TestExercise/logcat.txt")
    val logFilter = LogFilter()
    val saveLog = SaveLog("/Users/eemelyanenko/RockPaperScissors/src/main/kotlin/TestExercise/Newlogcat.txt")

    val filterManagement = FilterManagement(fileReader,logFilter,saveLog).extract("_impression")
}