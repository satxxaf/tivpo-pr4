"""Измерение использования памяти MusicPlayer с помощью tracemalloc.

Запуск: python memory_profile.py
Скрипт не меняет музыкальный плеер: он выполняет нагрузочный сценарий,
затем отдельно вызывает pause(), полный круг next_track() и current_track().
Исключения перехватываются и сохраняются, чтобы показать их вклад в память.
"""

import tracemalloc

from music_player import MusicPlayer

PLAYLIST_SIZE = 1000
ROUNDS = 20000
KIB = 1024


def report(label):
    """Печатает текущее и пиковое потребление памяти."""
    current, peak = tracemalloc.get_traced_memory()
    print(f"{label}: текущее {current / KIB:.1f} КиБ, пик {peak / KIB:.1f} КиБ")


def run_checked(label, action, errors):
    """Выполняет действие; исключение сохраняет в errors и печатает его тип."""
    try:
        action()
        print(f"{label}: без исключений")
    except (ZeroDivisionError, IndexError, RecursionError) as error:
        errors.append(error)
        print(f"{label}: {type(error).__name__}")
    report(label)


def main():
    tracemalloc.start()
    errors = []

    player = MusicPlayer([f"Трек{i}" for i in range(PLAYLIST_SIZE)])
    report("создание плеера")

    player.play()
    for _ in range(ROUNDS):
        player.next_track()
        player.previous_track()
        player.status()
    report("нагрузочный сценарий")

    run_checked("pause()", player.pause, errors)

    def full_circle():
        for _ in range(PLAYLIST_SIZE):
            player.next_track()
        player.status()

    run_checked("полный круг next_track()", full_circle, errors)
    run_checked("current_track()", player.current_track, errors)

    print("Наибольшие источники выделения памяти:")
    for stat in tracemalloc.take_snapshot().statistics("lineno")[:3]:
        print(" ", stat)
    print("Сохранено исключений:", len(errors))


if __name__ == "__main__":
    main()
