private const val LOAD_SECONDS = 120L
private const val PLAYLIST_SIZE = 5000
private const val STEPS_PER_ROUND = 10000
private const val PAUSE_MS = 50L
private const val MS_IN_SECOND = 1000L

/**
 * Без аргументов выполняет демонстрационный запуск (как main.py в Python-версии).
 * С аргументом --load выполняет нагрузочный сценарий для VisualVM.
 */
fun main(args: Array<String>) {
    if (args.contains("--load")) {
        runLoad()
    } else {
        runDemo()
    }
}

private fun runDemo() {
    val player = MusicPlayer(listOf("Трек1", "Трек2", "Трек3"))

    println(player.status())

    player.play()
    println("play     -> " + player.status())

    player.nextTrack()
    println("next     -> " + player.status())

    player.pause()
    println("pause    -> " + player.status())

    player.previousTrack()
    println("previous -> " + player.status())

    val emptyPlayer = MusicPlayer(emptyList())
    try {
        emptyPlayer.play()
    } catch (error: IllegalArgumentException) {
        println("Пустой плейлист -> ошибка: " + error.message)
    }
}

private fun runLoad() {
    val deadline = System.currentTimeMillis() + LOAD_SECONDS * MS_IN_SECOND
    var rounds = 0L
    var failures = 0L
    while (System.currentTimeMillis() < deadline) {
        val player = MusicPlayer(List(PLAYLIST_SIZE) { "Трек$it" })
        player.play()
        repeat(STEPS_PER_ROUND) {
            player.nextTrack()
            player.previousTrack()
        }
        runCatching { player.pause() }.onFailure { failures++ }
        runCatching {
            player.previousTrack()
            player.currentTrack()
        }.onFailure { failures++ }
        runCatching { MusicPlayer(emptyList()).status() }.onFailure { failures++ }
        rounds++
        Thread.sleep(PAUSE_MS)
    }
    println("Циклов: $rounds, исключений за всё время: $failures")
}
