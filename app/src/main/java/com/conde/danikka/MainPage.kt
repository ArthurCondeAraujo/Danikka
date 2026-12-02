package com.conde.danikka

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.General.GeneralIcon
import com.conde.danikka.components.General.GeneralIconButton
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.MainPage.Carousel
import com.conde.danikka.components.MainPage.Carousel2
import com.conde.danikka.components.MainPage.CompSearchBar
import com.conde.danikka.components.MainPage.HomePage_BG
import com.conde.danikka.components.MainPage.MainNavBar
import com.conde.danikka.components.MainPage.SeeAllText
import com.conde.danikka.constants.DarkButtonColors
import com.conde.danikka.constants.DarkCardColors
import com.conde.danikka.constants.DefaultButtonColors
import com.conde.danikka.ui.theme.DarkBackground
import com.conde.danikka.ui.theme.DarkInputBorder
import com.conde.danikka.ui.theme.DarkText
import com.conde.danikka.ui.theme.DecorativeIcons

@Composable

fun MainPage(
    onLogout: () -> Unit,
    NavHostController: NavHostController
){
    Scaffold(
        bottomBar = {
            MainNavBar(NavHostController)
        }
    ) { innerPadding ->
        Box(Modifier.background(DarkBackground).padding(innerPadding)) {
            HomePage_BG()
            Column {
                Spacer(Modifier.height(20.dp))
                Row(modifier = Modifier.fillMaxWidth() ,horizontalArrangement = Arrangement.End){

                    GeneralIconButton(R.drawable.spell_notification, 35, DarkText, {}, 45)
                    Spacer(Modifier.width(20.dp))

                    GeneralIconButton(R.drawable.user_icon_default, 45, DecorativeIcons, {onLogout()}, 45)
                    Spacer(Modifier.width(20.dp))
                }

                Row(modifier = Modifier.fillMaxWidth()) {
                    Spacer(Modifier.width(15.dp))
                    DanikkaLogo()
                }

                Spacer(Modifier.height(15.dp))
                Row() {
                    Spacer(Modifier.width(15.dp))
                    CompSearchBar(width = 310, height = 45)

                    Spacer(Modifier.width(20.dp))

                    OutlinedButton(
                        onClick = {},
                        modifier = Modifier.size(45.dp),
                        content = {
                            GeneralIcon(R.drawable.filter_icon, 30, DarkText)
                        },
                        colors = DarkButtonColors,
                        contentPadding = PaddingValues(0.dp),
                        border = BorderStroke(2.dp, DarkInputBorder)
                    )
                }
                Spacer(Modifier.height(25.dp))
                Row(
                    modifier = Modifier.fillMaxWidth() , horizontalArrangement = Arrangement.Center
                ) {

                    OutlinedCard(
                        modifier = Modifier.height(175.dp) .width(375.dp),
                        colors = DarkCardColors(),
                        border = BorderStroke(2.dp,DarkInputBorder)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Image(
                                painter = painterResource(id = R.drawable.bg_wave),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.matchParentSize()
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Start
                            ) {
                                Spacer(Modifier.width(20.dp))
                                Column() {

                                    Spacer(Modifier.height(20.dp))
                                    Text("Bem-Vinda ao Danikka", color = DarkText, fontSize = 20.sp)
                                    Text("Uma comunidade para", color = DarkText, fontSize = 15.sp)
                                    Text("mulheres que amam programar", color = DarkText, fontSize = 15.sp)
                                    Spacer(Modifier.height(20.dp))
                                    GeneralButton({}, 175, 45, {Text("Explorar mais")}, DefaultButtonColors)
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(15.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(Modifier.width(15.dp))
                    GeneralIcon(R.drawable.star, 30, DecorativeIcons)
                    Spacer(Modifier.width(10.dp))

                    Text("Repositórios em destaque", color = DarkText, fontSize = 15.sp)

                    Spacer(Modifier.width(25.dp))

                    SeeAllText {  }
                }

                Spacer(Modifier.height(15.dp))

                Row() {
                    Spacer(Modifier.width(15.dp))
                    Column() {
                        Row() {
                            Carousel()
                        }
                        Spacer(Modifier.height(5.dp))
                        Row() {
                            Text("Explorar por categoria", color = DarkText, fontSize = 15.sp)
                        }
                        Spacer(Modifier.height(10.dp))
                        Row() {
                            Carousel2()
                        }
                        Spacer(Modifier.height(5.dp))
                    }
                }
            }
        }
    }
}