package com.example.placesintheworld.data

import com.example.placesintheworld.R
import com.example.placesintheworld.model.TouristAttraction

object DataSource {

    val places = listOf(
        TouristAttraction(R.string.pyramidOfGiza, R.drawable.pyramid_giza),
        TouristAttraction(R.string.greatWallChina, R.drawable.wall_of_china)
    )
}