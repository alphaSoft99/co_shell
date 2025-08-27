package com.example.myapplication.android.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Shapes
import androidx.compose.material.Typography
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontSynthesis
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.R

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        darkColors(
            primary = Color(0xFFBB86FC),
            primaryVariant = Color(0xFF3700B3),
            secondary = Color(0xFF03DAC5)
        )
    } else {
        lightColors(
            primary = Color(0xFF6200EE),
            primaryVariant = Color(0xFF3700B3),
            secondary = Color(0xFF03DAC5)
        )
    }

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
        h1 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Medium,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 34.sp
        ),
        h2 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Medium,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 20.sp,
            color = maybeBlack
        ),
        h3 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.Normal,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 14.sp,
        ),
        h4 = TextStyle(
            fontFamily = rubik,
            fontWeight = FontWeight.SemiBold,
            fontSynthesis = FontSynthesis.Weight,
            fontSize = 20.sp,
            color = maybeBlack
        ),
        h5 = TextStyle(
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
