package com.conde.danikka.components.EulaPage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.conde.danikka.ui.theme.DarkText

@Composable
fun EulaReader () {
    LazyColumn (Modifier.background(color = Color.White).width(300.dp).height(350.dp), horizontalAlignment = Alignment.Start) {
        item { Text(buildAnnotatedString {
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("1. Apresentação e finalidade\n")
            }
            append("Bem-vinda à DevApps. Esta proposta de aplicativo busca apoiar a participação feminina na área de Tecnologia da Informação, aproximando usuárias de informações, iniciativas de formação e oportunidades de desenvolvimento profissional. Estes Termos explicam as regras previstas para a utilização da plataforma e os cuidados necessários para uma experiência respeitosa e segura.")
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append(" Termos de serviço e Política de privacidade.")
            }
        }
        )
        }
    }
}