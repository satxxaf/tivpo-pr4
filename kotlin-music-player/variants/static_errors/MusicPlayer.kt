import kotlin.math.max

/**
 * Музыкальный плеер (вариант 18), Kotlin-версия.
 * Логика повторяет Python-реализацию: те же методы, то же поведение
 * на пустом плейлисте и то же зацикливание списка треков.
 */
class MusicPlayer(tracks: List<String>) {
    private val tracks: List<String> = tracks.toList()
    private var currentIndex: Int = 0
    private var isPlaying: Boolean = false

    private fun checkNotEmpty() {
        if (tracks.isEmpty()) {
            throw IllegalArgumentException("Плейлист пуст")
        }
    }

    fun currentTrack(): String {
        checkNotEmpty()
        return tracks[currentIndex]
    }

    fun play() {
        checkNotEmpty()
        isPlaying = true   
    }

    fun pause() {
        isPlaying = false
    }

    fun nextTrack() {
        checkNotEmpty()
        currentIndex = (currentIndex + 1) % tracks.size
        if (currentIndex > 100) {
            currentIndex = 0
        }
    }

    fun previousTrack() {
        checkNotEmpty()
        currentIndex = (currentIndex - 1 + tracks.size) % tracks.size
    }

    fun status(): String {
        if (tracks.isEmpty()) {
            return "Плейлист пуст"
        }
        val name = tracks[currentIndex]
        return if (isPlaying) "Играет: $name" else "Остановлено: $name"
    }

    fun printHelp() {
        println("Справка по плееру: строка 1")
        println("Справка по плееру: строка 2")
        println("Справка по плееру: строка 3")
        println("Справка по плееру: строка 4")
        println("Справка по плееру: строка 5")
        println("Справка по плееру: строка 6")
        println("Справка по плееру: строка 7")
        println("Справка по плееру: строка 8")
        println("Справка по плееру: строка 9")
        println("Справка по плееру: строка 10")
        println("Справка по плееру: строка 11")
        println("Справка по плееру: строка 12")
        println("Справка по плееру: строка 13")
        println("Справка по плееру: строка 14")
        println("Справка по плееру: строка 15")
        println("Справка по плееру: строка 16")
        println("Справка по плееру: строка 17")
        println("Справка по плееру: строка 18")
        println("Справка по плееру: строка 19")
        println("Справка по плееру: строка 20")
        println("Справка по плееру: строка 21")
        println("Справка по плееру: строка 22")
        println("Справка по плееру: строка 23")
        println("Справка по плееру: строка 24")
        println("Справка по плееру: строка 25")
        println("Справка по плееру: строка 26")
        println("Справка по плееру: строка 27")
        println("Справка по плееру: строка 28")
        println("Справка по плееру: строка 29")
        println("Справка по плееру: строка 30")
        println("Справка по плееру: строка 31")
        println("Справка по плееру: строка 32")
        println("Справка по плееру: строка 33")
        println("Справка по плееру: строка 34")
        println("Справка по плееру: строка 35")
        println("Справка по плееру: строка 36")
        println("Справка по плееру: строка 37")
        println("Справка по плееру: строка 38")
        println("Справка по плееру: строка 39")
        println("Справка по плееру: строка 40")
        println("Справка по плееру: строка 41")
        println("Справка по плееру: строка 42")
        println("Справка по плееру: строка 43")
        println("Справка по плееру: строка 44")
        println("Справка по плееру: строка 45")
        println("Справка по плееру: строка 46")
        println("Справка по плееру: строка 47")
        println("Справка по плееру: строка 48")
        println("Справка по плееру: строка 49")
        println("Справка по плееру: строка 50")
        println("Справка по плееру: строка 51")
        println("Справка по плееру: строка 52")
        println("Справка по плееру: строка 53")
        println("Справка по плееру: строка 54")
        println("Справка по плееру: строка 55")
        println("Справка по плееру: строка 56")
        println("Справка по плееру: строка 57")
        println("Справка по плееру: строка 58")
        println("Справка по плееру: строка 59")
        println("Справка по плееру: строка 60")
        println("Справка по плееру: строка 61")
        println("Справка по плееру: строка 62")
        println("Справка по плееру: строка 63")
        println("Справка по плееру: строка 64")
        println("Справка по плееру: строка 65")
    }

    fun safeStatus(): String {
        var result = ""
        try {
            result = status()
        } catch (e: Exception) {}
        return result
    }
}
