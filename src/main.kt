fun main() {
    val song1 = Song("Track One", "Artist A", 3.5)
    val song2 = Song("Track Two", "Artist B", 4.1)
    val song3 = Song("Track Three", "Artist A", 2.9)
    val song4 = Song("B-Side Jam", "Artist B", 3.2)

    val single = Single("7-Inch Single", song1, song4)
    val album = Album("12-Inch Album", listOf(song1, song2, song3))

    // Task 1: Filter songs by artist on Album
    val artistASongs = album.filterByArtist("Artist A")
    println("=== Filtered by Artist A ===")
    artistASongs.forEach { println(" - ${it.title} (${it.playingTime})") }

    // Task 3: Polymorphism over List<Music>
    val items: List<Music> = listOf(single, album)
    println("\n=== Polymorphic List<Music> ===")
    items.forEach { item ->
        println("Playing time: ${item.getPlayingTime()}, Songs count: ${item.getAllSongs().size}")
    }

    // Task 4: Play via RecordPlayer
    val player = RecordPlayer()
    println("\n=== RecordPlayer: Single ===")
    player.play(single)
    println("\n=== RecordPlayer: Album ===")
    player.play(album)
}