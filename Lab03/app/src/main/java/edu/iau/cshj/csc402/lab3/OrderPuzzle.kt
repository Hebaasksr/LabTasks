package edu.iau.cshj.csc402.lab3

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab3.ui.theme.CSC402Lab3Theme

private const val TAG = "Lab03"
private val PuzzleGreen = Color(0xFF3DDC84)

// Task 4: modifiers are applied from the outside in, so their order changes the picture.

/** Colour first, padding second: the colour covers the padded area too (Result 2). */
@Composable
fun ChainA(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .background(PuzzleGreen)
            .padding(24.dp)
    )
}

/** Padding first, colour second: the gap stays clear around the colour (Result 1). */
@Composable
fun ChainB(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .padding(24.dp)
            .background(PuzzleGreen)
    )
}

/** Clip first, so the colour is drawn inside a rounded shape (Result 3). */
@Composable
fun ChainC(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(PuzzleGreen)
    )
}

/** clickable outside padding: the padded area also responds to taps. */
@Composable
fun LargeTapTarget(modifier: Modifier = Modifier) {
    Text(
        "clickable, then padding",
        modifier = modifier
            .clickable { Log.d(TAG, "tap: clickable then padding") }
            .padding(16.dp)
    )
}

/** padding outside clickable: only the text itself responds to taps. */
@Composable
fun SmallTapTarget(modifier: Modifier = Modifier) {
    Text(
        "padding, then clickable",
        modifier = modifier
            .padding(16.dp)
            .clickable { Log.d(TAG, "tap: padding then clickable") }
    )
}

@Composable
fun OrderPuzzle(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ChainA()
        ChainB()
        ChainC()
        LargeTapTarget()
        SmallTapTarget()
    }
}

@Preview(showBackground = true)
@Composable
private fun OrderPuzzlePreview() {
    CSC402Lab3Theme {
        OrderPuzzle()
    }
}
