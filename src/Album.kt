class Album(
    val title: String,
    val songs: List<Song>
) : Music {

    // Filters album tracks to only those matching the given artist name
    fun filterByArtist(artist: String): List<Song> {
        // Predicate checks each song's artist against the target artist
        return songs.filter { song -> song.artist == artist }
    }

    override fun getPlayingTime(): Double {
        return songs.sumOf { it.playingTime }
    }

    override fun getAllSongs(): List<Song> {
        return songs
    }
}