package com.conde.danikka.components.MainPage
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.conde.danikka.components.General.GeneralIcon
import com.conde.danikka.constants.DarkCardColors
import com.conde.danikka.ui.theme.DarkInputBorder
import com.conde.danikka.ui.theme.DarkInputText
import com.conde.danikka.ui.theme.DarkText
import androidx.compose.ui.graphics.Color

@Composable
fun Carousel() {

    val pagerState = rememberPagerState(pageCount = { 3 })

    HorizontalPager(
        state = pagerState,
        pageSize = PageSize.Fixed(290.dp),
        pageSpacing = 10.dp
    ) { page ->
        when (page) {
            0 -> {
                Card(
                    modifier = Modifier
                        .width(290.dp)
                        .height(180.dp),
                    colors = DarkCardColors(),
                    border = BorderStroke(2.dp,DarkInputBorder),
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 15.dp, end = 15.dp)
                    ) {
                        Spacer(Modifier.height(15.dp))
                        GeneralIcon(com.conde.danikka.R.drawable.file_icon, 30, DarkInputText)
                        Text(
                            text = "dev-tools",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = "Ferramentas e recursos de desenvolvimento",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 13.sp
                        )
                    }
                    Spacer(Modifier.height(5.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 15.dp, end = 15.dp)
                    ) {
                        GeneralIcon(com.conde.danikka.R.drawable.star_like, 25, DarkInputText)
                        Spacer(Modifier.width(7.dp))
                        Text(
                            text = "2.4k",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.width(20.dp))

                        GeneralIcon(com.conde.danikka.R.drawable.share_icon, 25, DarkInputText)
                        Spacer(Modifier.width(7.dp))
                        Text(
                            text = "310",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.width(30.dp))

                        Surface(
                            Modifier.width(75.dp) .height(35.dp),
                            shape = RoundedCornerShape(50.dp),
                            color = Color(0xFF191B45)
                        ) {
                            Text(
                                text = "Python",
                                color = Color(0xFF6B9CFF),
                                fontSize = 11.sp,
                                modifier = Modifier.padding(
                                    horizontal = 11.dp,
                                    vertical = 8.dp
                                )
                            )
                        }
                    }
                }
            }
            1 -> {
                Card(
                    modifier = Modifier
                        .width(290.dp)
                        .height(180.dp),
                    colors = DarkCardColors(),
                    border = BorderStroke(2.dp,DarkInputBorder),
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 15.dp, end = 15.dp)
                    ) {
                        Spacer(Modifier.height(15.dp))
                        GeneralIcon(com.conde.danikka.R.drawable.pc_icon, 30, DarkInputText)
                        Text(
                            text = "starter-project",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = "Template de projetos para iniciantes e conceitos base",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 13.sp
                        )
                    }
                    Spacer(Modifier.height(5.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 15.dp, end = 15.dp)
                    ) {
                        GeneralIcon(com.conde.danikka.R.drawable.star_like, 25, DarkInputText)
                        Spacer(Modifier.width(7.dp))
                        Text(
                            text = "1.8k",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.width(20.dp))

                        GeneralIcon(com.conde.danikka.R.drawable.share_icon, 25, DarkInputText)
                        Spacer(Modifier.width(7.dp))
                        Text(
                            text = "243",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.width(30.dp))

                        Surface(
                            Modifier.width(75.dp) .height(35.dp),
                            shape = RoundedCornerShape(50.dp),
                            color = Color(0xFF191B45)
                        ) {
                            Text(
                                text = "TypeScript",
                                color = Color(0xFF6B9CFF),
                                fontSize = 11.sp,
                                modifier = Modifier.padding(
                                    horizontal = 11.dp,
                                    vertical = 8.dp
                                )
                            )
                        }
                    }
                }
            }
            2 -> {
                Card(
                    modifier = Modifier
                        .width(290.dp)
                        .height(180.dp),
                    colors = DarkCardColors(),
                    border = BorderStroke(2.dp,DarkInputBorder),
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 15.dp, end = 15.dp)
                    ) {
                        Spacer(Modifier.height(15.dp))
                        GeneralIcon(com.conde.danikka.R.drawable.code_file_icon, 30, DarkInputText)
                        Text(
                            text = "code-snippets",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = "Coleção de códigos úteis, exemplos práticos",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 13.sp
                        )
                    }
                    Spacer(Modifier.height(5.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 15.dp, end = 15.dp)
                    ) {
                        GeneralIcon(com.conde.danikka.R.drawable.star_like, 25, DarkInputText)
                        Spacer(Modifier.width(7.dp))
                        Text(
                            text = "1.37k",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.width(20.dp))

                        GeneralIcon(com.conde.danikka.R.drawable.share_icon, 25, DarkInputText)
                        Spacer(Modifier.width(7.dp))
                        Text(
                            text = "173",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.width(30.dp))

                        Surface(
                            Modifier.width(75.dp) .height(35.dp),
                            shape = RoundedCornerShape(50.dp),
                            color = Color(0xFF191B45)
                        ) {
                            Text(
                                text = "Java",
                                color = Color(0xFF6B9CFF),
                                fontSize = 11.sp,
                                modifier = Modifier.padding(
                                    horizontal = 11.dp,
                                    vertical = 8.dp
                                )
                            )
                        }
                    }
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
        pageSize = PageSize.Fixed(145.dp),
        pageSpacing = 10.dp
    ) { page ->
        when (page) {
            0 -> {
                Card(
                    modifier = Modifier
                        .width(145.dp)
                        .height(50.dp),
                    colors = DarkCardColors(),
                    border = BorderStroke(2.dp,DarkInputBorder)
                ) {
                    Row(
                        modifier = Modifier.fillMaxHeight() .fillMaxWidth(),

                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        GeneralIcon(com.conde.danikka.R.drawable.code_icon, 30, DarkInputText)
                        Text(
                            text = "Projetos",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                    }

                }
            }
            1 -> {
                Card(
                    modifier = Modifier
                        .width(145.dp)
                        .height(50.dp),
                    colors = DarkCardColors(),
                    border = BorderStroke(2.dp,DarkInputBorder)
                ) {
                    Row(
                        modifier = Modifier.fillMaxHeight() .fillMaxWidth(),

                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        GeneralIcon(com.conde.danikka.R.drawable.code_icon, 30, DarkInputText)
                        Text(
                            text = "Tutoriais",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                    }

                }
            }
            2 -> {
                Card(
                    modifier = Modifier
                        .width(145.dp)
                        .height(50.dp),
                    colors = DarkCardColors(),
                    border = BorderStroke(2.dp,DarkInputBorder)
                ) {
                    Row(
                        modifier = Modifier.fillMaxHeight() .fillMaxWidth(),

                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        GeneralIcon(com.conde.danikka.R.drawable.code_icon, 30, DarkInputText)
                        Text(
                            text = "Biblioteca",
                            modifier = Modifier.padding(3.dp),
                            color = DarkText,
                            fontSize = 15.sp
                        )
                    }

                }
            }
        }
    }
}