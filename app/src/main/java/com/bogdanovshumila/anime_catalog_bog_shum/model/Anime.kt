package com.bogdanovshumila.anime_catalog_bog_shum.model


import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Anime (
    @StringRes val tittleResourseId: Int,
    @StringRes val descriptionResourseId:Int,
    @DrawableRes val imageResourseId: Int

)
