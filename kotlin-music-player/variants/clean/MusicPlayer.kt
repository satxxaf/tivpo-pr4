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
}
