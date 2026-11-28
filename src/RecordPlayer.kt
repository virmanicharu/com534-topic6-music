class RecordPlayer {

    fun play(music: Music) {
        val totalTime = music.getPlayingTime()
        val tracks = music.getAllSongs()

        println("Total playing time: $totalTime")
        tracks.forEach { song ->
            println(" - ${song.title} by ${song.artist}")
        }
    }
}