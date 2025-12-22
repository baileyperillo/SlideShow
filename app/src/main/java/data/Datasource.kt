package data

import com.example.slideshow.R
import model.slides

class Datasource {
    fun loadTeams(): List<slides> {
        return listOf<slides>(
            slides(R.string.slide1, R.drawable.image1),
            slides(R.string.slide2, R.drawable.image2),
            slides(R.string.slide3, R.drawable.image3),
            slides(R.string.slide4, R.drawable.image4),
            slides(R.string.slide5, R.drawable.image5),
            slides(R.string.slide6, R.drawable.image6),
            slides(R.string.slide7, R.drawable.image7),
            slides(R.string.slide8, R.drawable.image8),
            slides(R.string.slide9, R.drawable.image9),
            slides(R.string.slide10, R.drawable.image10),
            slides(R.string.slide11, R.drawable.image11),
            slides(R.string.slide12, R.drawable.image12),
            slides(R.string.slide13, R.drawable.image13),
            slides(R.string.slide14, R.drawable.image14),

        )


    }
}