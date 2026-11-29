import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class MusicPlayerTest {
    private fun makePlayer() = MusicPlayer(listOf("Трек1", "Трек2", "Трек3"))

    @Test
    fun playStartsAndPauseStopsPlayback() {
        val player = makePlayer()
        assertEquals("Остановлено: Трек1", player.status())

        player.play()
        assertEquals("Играет: Трек1", player.status())

        player.pause()
        assertEquals("Остановлено: Трек1", player.status())
    }

    @Test
    fun nextTrackWrapsToFirst() {
        val player = makePlayer()

        player.nextTrack()
        assertEquals("Трек2", player.currentTrack())

        player.nextTrack()
        player.nextTrack()
        assertEquals("Трек1", player.currentTrack())
    }

    @Test
    fun previousTrackFromFirstGoesToLast() {
        val player = makePlayer()

        player.previousTrack()

        assertEquals("Трек3", player.currentTrack())
    }

    @Test
    fun emptyPlaylistThrows() {
        val player = MusicPlayer(emptyList())

        assertFailsWith<IllegalArgumentException> { player.play() }
        assertFailsWith<IllegalArgumentException> { player.nextTrack() }
        assertEquals("Плейлист пуст", player.status())
    }
}
