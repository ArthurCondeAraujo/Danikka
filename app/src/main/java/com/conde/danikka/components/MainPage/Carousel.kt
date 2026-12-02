package com.conde.danikka.components.MainPage
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Carousel() {


    // 1. Guarda o estado e a quantidade de páginas
    val pagerState = rememberPagerState(pageCount = { 3 })

    // 2. Renderiza o carrossel direto na tela
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 32.dp), // Mostra um pedaço dos itens vizinhos
        pageSpacing = 16.dp // Espaço entre os itens
    ) { page ->
        when (page) {
            0 -> {
                Card(
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                ) {
                    Text(
                        text = "A",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            1 -> {
                Card(
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                ) {
                    Text(
                        text = "B",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            2 -> {
                Card(
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                ) {
                    Text(
                        text = "C",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}
