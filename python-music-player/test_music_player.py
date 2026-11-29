"""Сокращённый набор тестов MusicPlayer для практической работы №4.

Набор выведен из регрессионного набора ПР №3 (без разделения на TDD/ATDD/BDD/SDD).
"""

import pytest

from music_player import MusicPlayer


def make_player():
    """Плеер с тремя треками."""
    return MusicPlayer(["Трек1", "Трек2", "Трек3"])


def test_play_starts_playback():
    player = make_player()
    assert player.status() == "Остановлено: Трек1"

    player.play()

    assert player.is_playing is True
    assert player.status() == "Играет: Трек1"


def test_pause_stops_playback():
    player = make_player()
    player.play()

    player.pause()

    assert player.is_playing is False
    assert player.status() == "Остановлено: Трек1"


def test_next_track_wraps_to_first():
    player = make_player()

    player.next_track()
    player.next_track()
    player.next_track()

    assert player.status() == "Остановлено: Трек1"


def test_previous_from_first_goes_to_last():
    player = make_player()

    player.previous_track()

    assert player.current_track() == "Трек3"


def test_current_track_returns_first():
    player = make_player()

    assert player.current_track() == "Трек1"


def test_empty_playlist_raises_value_error():
    player = MusicPlayer([])

    with pytest.raises(ValueError, match="Плейлист пуст"):
        player.play()
    with pytest.raises(ValueError, match="Плейлист пуст"):
        player.next_track()
    with pytest.raises(ValueError, match="Плейлист пуст"):
        player.previous_track()

    assert player.status() == "Плейлист пуст"
