package com.example.mergeapp

data class Movie (
    val id: Int,
    val movieName: String,
    val description: String,
    val quote: String,
    val posterRes: Int,
    val releaseYear: String,
    val dayMonth: String,
    val genre: String,
    val rating: Double
)

object MovieRepository {
    val movieSettings = listOf(
        Movie(
            id = 1,
            movieName = "Avatar: The Way of Water",
            description = "Set more than a decade after the events of the first film, learn the story of the Sully family (Jake, Neytiri, and their kids), the trouble that follows them, the lengths they go to keep each other safe, the battles they fight to stay alive, and the tragedies they endure.",
            quote = "Return to Pandora.",
            posterRes = R.drawable.avatar_poster,
            releaseYear = "2022",
            dayMonth = "14 Dec",
            genre = "Science Fiction",
            rating = 7.7
        ),
        Movie(
            id = 2,
            movieName = "Chupa",
            description = "While visiting family in Mexico, a lonely boy befriends a mythical creature hiding on his grandfather's ranch and embarks on the adventure of a lifetime.",
            quote = "Discover the legend.",
            posterRes = R.drawable.chupa_poster,
            releaseYear = "2023",
            dayMonth = "07 Apr",
            genre = "Adventure",
            rating = 6.7
        ),
        Movie(
            id = 3,
            movieName = "The Super Mario Bros. Movie",
            description = "While working underground to fix a water main, Brooklyn plumbers—and brothers—Mario and Luigi are transported down a mysterious pipe and wander into a magical new world. But when the brothers are separated, Mario embarks on an epic quest to find Luigi.",
            quote = "Not all heroes wear capes. Some wear overalls.",
            posterRes = R.drawable.mario_poster,
            releaseYear = "2023",
            dayMonth = "05 Apr",
            genre = "Comedy",
            rating = 7.6
        ),
        Movie(
            id = 4,
            movieName = "Iron Lung",
            description = "The stars are gone. The planets have disappeared. Only individuals aboard space stations or starships were left to give the end a name -- The Quiet Rapture. After decades of decay and crumbling infrastructure, the Consolidation of Iron has made a discovery on a barren moon designated AT-5. An ocean of blood. Hoping to discover desperately needed resources they immediately launch an expedition. A submarine is crafted and a convict is welded inside. Due to the pressure and depth of the ocean the forward viewport has been encased in metal. If successful, they will earn their freedom. If not, another will follow. This will be the 13th expedition.",
            quote = "They will get their execution... I will get my freedom.",
            posterRes = R.drawable.ironlung_poster,
            releaseYear = "2026",
            dayMonth = "30 Jan",
            genre = "Horror",
            rating = 7.2
        ),
    )
}