package com.conde.danikka


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.conde.danikka.components.EulaPage.EulaReader
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.General.GeneralCard
import com.conde.danikka.components.General.GeneralDivider
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.LoginPage.LoginPageBG
import com.conde.danikka.constants.DarkCardColors
import com.conde.danikka.constants.DefaultButtonColors
import com.conde.danikka.ui.theme.DarkInputBorder
import com.conde.danikka.ui.theme.DarkText

@Composable
fun EulaPage(
    onReturn: () -> Unit
) {
    LoginPageBG()
    Column(horizontalAlignment = Alignment.CenterHorizontally ) {

            Spacer(Modifier.height(100.dp))
        DanikkaLogo()
            Spacer(Modifier.height(50.dp))
        Text(text = "Termos De Uso e Serviço", fontWeight = FontWeight.W900, fontSize = 28.sp, color = DarkText)
            Spacer(Modifier.height(85.dp))

        GeneralCard(DarkCardColors(),2, DarkInputBorder){
                Spacer(Modifier.height(10.dp))
            Row() {
                    Spacer(Modifier.width(10.dp))
                EulaReader()
                    Spacer(Modifier.width(10.dp))
            }
        }
            Spacer(Modifier.height(60.dp))

        GeneralButton(onClick = {onReturn()}, 270, 45, content = {Text("Retornar")}, colors = DefaultButtonColors)
            Spacer(Modifier.height(110.dp))


        GeneralDivider()
    }

}