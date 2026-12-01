package com.conde.danikka

import android.media.Image
import androidx.annotation.ColorLong
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.General.GeneralCard
import com.conde.danikka.components.General.GeneralIcon
import com.conde.danikka.components.General.GeneralIconButton
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.MainPage.Carousel
import com.conde.danikka.components.MainPage.CompSearchBar
import com.conde.danikka.components.MainPage.HomePage_BG
import com.conde.danikka.constants.DarkCardColors
import com.conde.danikka.constants.DefaultButtonColors
import com.conde.danikka.ui.theme.DarkBackground
import com.conde.danikka.ui.theme.DarkInputBorder
import com.conde.danikka.ui.theme.DarkText
import com.conde.danikka.ui.theme.DarkWineLight
import com.conde.danikka.ui.theme.DecorativeIcons

@Composable

fun MainPage(){
    Box(Modifier.background(DarkBackground)) {
        HomePage_BG()
        Column {
                Spacer(Modifier.height(45.dp))
            Row(modifier = Modifier.fillMaxWidth() ,horizontalArrangement = Arrangement.End){

                GeneralIconButton(R.drawable.spell_notification, 35, DarkText, {}, 45)
                    Spacer(Modifier.width(20.dp))

                GeneralIconButton(R.drawable.user_icon_default, 45, DarkText, {}, 45)
                    Spacer(Modifier.width(20.dp))
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                Spacer(Modifier.width(15.dp))
                DanikkaLogo()
            }

                Spacer(Modifier.height(15.dp))
            Row() {
                    Spacer(Modifier.width(15.dp))
                CompSearchBar(width = 270, height = 45)

                    Spacer(Modifier.width(20.dp))
                GeneralButton(
                    onClick = {},
                    content = {
                        GeneralIcon(R.drawable.filter_icon, 40, DarkText)
                    },
                    width = 45,
                    colors = DefaultButtonColors
                    )
                    Spacer(Modifier.width(15.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth() , horizontalArrangement = Arrangement.Center
            ) {
                Spacer(Modifier.height(15.dp))
                GeneralCard(
                    DarkCardColors(),
                    4,
                    DarkInputBorder,


                    ) {
                    Image(painter = painterResource(id = R.drawable.bg_wave), contentDescription = "", modifier = Modifier.width(355.dp) .height(215.dp))
                    Column() {
                        GeneralButton({}, 175, content = { Text("Explore agora -->") }, colors = DefaultButtonColors)
                    }
                }
            }
            Spacer(Modifier.height(15.dp))

            Row(

            ) {
                GeneralIcon(R.drawable.star, 50, DecorativeIcons)
                Text("Repositórios em destaque", color = DarkText, fontSize = 5.sp)


                GeneralButton(
                    {},
                    150,
                    content = { Text("Ver tudo")},
                    colors =  DefaultButtonColors
                )
            }

            Row() {
                Carousel()
            }
        }
    }
}