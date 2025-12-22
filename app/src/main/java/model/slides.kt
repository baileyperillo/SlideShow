package model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class slides(
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int
)
