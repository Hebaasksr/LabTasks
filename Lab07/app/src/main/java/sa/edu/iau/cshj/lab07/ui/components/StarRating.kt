package sa.edu.iau.cshj.lab07.ui.components

import android.widget.RatingBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

// Task 2: Material 3 has no rating composable, so the old RatingBar View is wrapped once, here.
@Composable
fun StarRating(
    stars: Float,
    onStarsChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { context ->                    // runs ONCE
            RatingBar(context).apply {
                numStars = 5
                stepSize = 0.5f
                setOnRatingBarChangeListener { _, value, fromUser ->
                    if (fromUser) onStarsChange(value)
                }
            }
        },
        update = { view -> view.rating = stars }, // runs again whenever stars changes
        modifier = modifier
    )
}
