package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.Navy

@Composable
fun LabScreenHeader(title: String, subtitle: String) {
    Column(
        modifier = Modifier.fillMaxWidth().background(Navy).padding(18.dp)
    ) {
        Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 21.sp)
        Spacer(Modifier.height(4.dp))
        Text(subtitle, color = Color.LightGray, fontSize = 13.sp)
    }
    Spacer(Modifier.fillMaxWidth().height(3.dp).background(AndroidGreen))
}

@Composable
fun LabChip(label: String, green: Boolean = true) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (green) AndroidGreen.copy(alpha = 0.20f) else Color.LightGray.copy(alpha = 0.45f)
    ) {
        Text(label, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Navy)
    }
}
