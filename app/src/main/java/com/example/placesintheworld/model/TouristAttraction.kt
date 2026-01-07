package com.example.placesintheworld.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class TouristAttraction(
    @StringRes val name: Int,
    @DrawableRes val image: Int
)
