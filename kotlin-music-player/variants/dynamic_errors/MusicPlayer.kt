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
        val x = 1 / 0 // ОШИБКА 1: ArithmeticException
        isPlaying = false
    }

    fun nextTrack() {
        checkNotEmpty()
        currentIndex = (currentIndex + 1) % tracks.size
    }

    fun previousTrack() {
        checkNotEmpty()
        currentIndex = (currentIndex - 1) % tracks.size // ОШИБКА 3: нет + tracks.size
    }

    fun status(): String {
        val name = tracks.getOrNull(currentIndex)!! // ОШИБКА 2: NullPointerException на пустом списке
        return if (isPlaying) "Играет: $name" else "Остановлено: $name"
    }
}
