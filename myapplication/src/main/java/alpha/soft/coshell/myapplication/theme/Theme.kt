package alpha.soft.coshell.myapplication.theme

import alpha.soft.coshell.myapplication.R
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontSynthesis
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.MaterialTheme.colors
import androidx.wear.compose.material.Shapes
import androidx.wear.compose.material.Typography

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val rubik = FontFamily(
        Font(R.font.rubik_black, weight = FontWeight.Black),
        Font(R.font.rubik_bold, weight = FontWeight.Bold),
        Font(R.font.rubik_light, weight = FontWeight.Light),
        Font(R.font.rubik_medium, weight = FontWeight.Medium),
        Font(R.font.rubik_regular, weight = FontWeight.Normal),
        Font(R.font.rubik_extra_bold, weight = FontWeight.ExtraBold),
        Font(R.font.rubik_semi_bold, weight = FontWeight.SemiBold),
    )

    val typography = Typography(
        title1 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Medium,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 14.sp,
            color = Color.White
        ),
        title2 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Medium,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 20.sp,
            color = maybeBlack
        ),
        title3 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Normal,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 12.sp,
            color = onlyGreen
        ),
        body1 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.SemiBold,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 20.sp,
            color = maybeBlack
        ),
        body2 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Bold,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 64.sp,
            color = maybeBlack
        ),
    )
    val shapes = Shapes(
        small = RoundedCornerShape(4.dp),
        medium = RoundedCornerShape(4.dp),
        large = RoundedCornerShape(0.dp)
    )

    MaterialTheme(
        colors = colors,
        typography = typography,
        shapes = shapes,
        content = content
    )
}
