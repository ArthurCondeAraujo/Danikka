package com.conde.danikka.components.EulaPage

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.conde.danikka.ui.theme.DarkText

@Composable
fun EulaText() {
    Text(
        buildAnnotatedString {
            append("Ao apertar em Registrar, você está concordando com os nossos")
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append(" Termos de serviço e Política de privacidade.")
            }
        }
    )
}