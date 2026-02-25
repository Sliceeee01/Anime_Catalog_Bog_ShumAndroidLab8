package com.bogdanovshumila.anime_catalog_bog_shum.data
import com.bogdanovshumila.anime_catalog_bog_shum.R
import com.bogdanovshumila.anime_catalog_bog_shum.model.Anime
class Datasourse {
    fun loadAnimeList(): List<Anime> {
        return listOf(
            Anime(
                tittleResourseId = R.string.anime1,
                descriptionResourseId = R.string.anime1_description,
                imageResourseId = R.drawable.anime1
            ),
            Anime(
                tittleResourseId = R.string.anime2,
                descriptionResourseId = R.string.anime2_description,
                imageResourseId = R.drawable.anime2
            ),
            Anime(
                tittleResourseId = R.string.anime3,
                descriptionResourseId = R.string.anime3_description,
                imageResourseId = R.drawable.anime3
            ),
            Anime(
                tittleResourseId = R.string.anime4,
                descriptionResourseId = R.string.anime4_description,
                imageResourseId = R.drawable.anime4
            ),
            Anime(
                tittleResourseId = R.string.anime5,
                descriptionResourseId = R.string.anime5_description,
                imageResourseId = R.drawable.anime5
            ),
            Anime(
                tittleResourseId = R.string.anime6,
                descriptionResourseId = R.string.anime6_description,
                imageResourseId = R.drawable.anime6
            ),
            Anime(
                tittleResourseId = R.string.anime7,
                descriptionResourseId = R.string.anime7_description,
                imageResourseId = R.drawable.anime7
            ),
            Anime(
                tittleResourseId = R.string.anime8,
                descriptionResourseId = R.string.anime8_description,
                imageResourseId = R.drawable.anime8
            ),
            Anime(
                tittleResourseId = R.string.anime9,
                descriptionResourseId = R.string.anime9_description,
                imageResourseId = R.drawable.anime9
            ),
            Anime(
                tittleResourseId = R.string.anime10,
                descriptionResourseId = R.string.anime10_description,
                imageResourseId = R.drawable.anime10
            ),


            )
    }
}
