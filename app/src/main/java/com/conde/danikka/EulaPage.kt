package com.conde.danikka


import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.conde.danikka.components.EulaPage.EulaReader
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.LoginPage.LoginPageBG
import com.conde.danikka.constants.DefaultButtonColors
import com.conde.danikka.ui.theme.DarkBackground
import com.conde.danikka.ui.theme.DarkRegisterButton
import com.conde.danikka.ui.theme.DarkText

@Composable
fun EulaPage() {
    LoginPageBG()
    Column(horizontalAlignment = Alignment.CenterHorizontally ) {

            Spacer(Modifier.height(100.dp))
        DanikkaLogo()
            Spacer(Modifier.height(50.dp))
        Text(text = "Termos De Uso e Serviço", fontWeight = FontWeight.W900, fontSize = 28.sp, color = DarkText)
            Spacer(Modifier.height(85.dp))
        EulaReader()
            Spacer(Modifier.height(60.dp))

        GeneralButton(onClick = {}, 270, content = {Text("Retornar")}, colors = DefaultButtonColors)
            Spacer(Modifier.height(110.dp))

        HorizontalDivider (
            thickness = 3.dp,
            color = DarkBackground

        )
    }

}