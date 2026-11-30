package com.conde.danikka

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.MainPage.CompSearchBar
import com.conde.danikka.components.MainPage.HomePage_BG
import com.conde.danikka.constants.DefaultButtonColors
import com.conde.danikka.ui.theme.DarkBackground

@Composable

fun MainPage(){
    Box(Modifier.background(DarkBackground)) {
        HomePage_BG()
        Column {
            Spacer(Modifier.height(45.dp))
            Row(modifier = Modifier.fillMaxWidth() ,horizontalArrangement = Arrangement.End){

                IconButton(
                    onClick = {},
                    modifier = Modifier.size(45.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.spell_notification),
                        contentDescription = (null),
                        modifier = Modifier.size(35.dp)
                    )
                }
                Spacer(Modifier.width(20.dp))


                IconButton(
                    onClick = {},
                    modifier = Modifier.size(45.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.user_icon_default),
                        contentDescription = (null),
                        modifier = Modifier.size(45.dp)
                    )
                }
                Spacer(Modifier.width(20.dp))
            }

            Row() {
                DanikkaLogo()
            }

            Spacer(Modifier.height(15.dp))
            Row() {
                Spacer(Modifier.width(15.dp))
                CompSearchBar(width = 230, height = 45)

                Spacer(Modifier.width(20.dp))
                GeneralButton(
                    onClick = {},
                    content = {
                        Icon(
                            painter = painterResource(id = R.drawable.filter_icon),
                            contentDescription = (null),
                            modifier = Modifier.size(45.dp)
                        )
                    },
                    width = 60,
                    colors = DefaultButtonColors
                    )
                Spacer(Modifier.width(15.dp))
            }
        }
    }
}