package com.conde.danikka.components.MainPage
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.R
import com.conde.danikka.components.General.GeneralIcon
import com.conde.danikka.constants.DarkCardColors
import com.conde.danikka.ui.theme.DarkInputBorder
import com.conde.danikka.ui.theme.DarkInputText
import com.conde.danikka.ui.theme.DarkText
import com.conde.danikka.ui.theme.DecorativeIcons

@Composable
fun Carousel() {

    val pagerState = rememberPagerState(pageCount = { 3 })

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 15.dp),
        pageSpacing = 16.dp
    ) { page ->
        when (page) {
            0 -> {
                Card(
                    modifier = Modifier.width(200.dp).height(150.dp),
                    colors = DarkCardColors(),
                    border = BorderStroke(2.dp,DarkInputBorder),
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Spacer(Modifier.width(30.dp))
                        GeneralIcon(com.conde.danikka.R.drawable.file_icon, 30, DarkInputText)
                        Text(
                            text = "dev-tools",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 13.sp
                        )
                        Text(
                            text = "Ferramentas e recursos de desenvolvimento",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 10.sp
                        )
                        GeneralIcon(com.conde.danikka.R.drawable.star_like, 30, DarkInputText)
                        Text(
                            text = "2.4k",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 10.sp
                        )
                    }
                    Row() {
                        GeneralIcon(com.conde.danikka.R.drawable.star_like, 20, DarkInputText)
                        Spacer(Modifier.width(30.dp))
                        Text(
                            text = "2.4k",
                            modifier = Modifier.padding(3.dp),
                            fontSize = 10.sp
                        )
                        Spacer(Modifier.width(20.dp))

                        GeneralIcon(com.conde.danikka.R.drawable.share_icon, 30, DarkInputText)
                        Text(
                            text = "310",
                            modifier = Modifier.padding(3.dp),
                            fontSize = 10.sp
                        )
                        Spacer(Modifier.width(30.dp))

                    }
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

@Composable
fun Carousel2() {

    val pagerState = rememberPagerState(pageCount = { 3 })

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 32.dp),
        pageSpacing = 16.dp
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