package com.conde.danikka.components.RegisterPage

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.conde.danikka.ui.theme.DarkText

@Composable
fun EulaText(onEula: () -> Unit) {
    Column(modifier = Modifier.width(325.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row() {
            Spacer(modifier = Modifier.width(15.dp))
            Text(
                buildAnnotatedString {
                    withStyle(style = SpanStyle(fontSize = 10.sp)) {
                        append("Ao apertar em Registrar, você está concordando com os nossos")
                    }
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, fontSize = 10.sp)) {
                        append(" Termos de serviço e Política de privacidade.")
                    }
                },
                Modifier.clickable { onEula() },
                color = DarkText
            )
        }
    }
}