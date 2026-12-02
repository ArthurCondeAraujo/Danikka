package com.conde.danikka

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.General.GeneralDivider
import com.conde.danikka.components.General.GeneralTextField
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.LoginPage.LoginPageBG
import com.conde.danikka.constants.DefaultButtonColors
import com.conde.danikka.constants.GeneralTextFieldColors
import com.conde.danikka.constants.TextFieldShape
import com.conde.danikka.ui.theme.DarkText


@Composable
fun RecoveryPage(
    onSendCode: () -> Unit,
    onReturn: () -> Unit,
) {
    LoginPageBG()
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

             Spacer(Modifier.height(100.dp))
        DanikkaLogo()
             Spacer(Modifier.height(50.dp))
        Text(text = "Recuperar Senha", color = DarkText, fontWeight = FontWeight.W700, fontSize = 25.sp)
             Spacer(Modifier.height(30.dp))
        Text(text = "Redefina sua senha em duas etapas", color = DarkText, fontSize = 18.sp)
             Spacer(Modifier.height(30.dp))

        GeneralTextField(
            TextFieldState(initialText = "", initialSelection = TextRange.Zero),
            325,
            "E-mail",
            TextFieldShape,
            GeneralTextFieldColors()
        )
             Spacer(Modifier.height(250.dp))
        GeneralButton(onClick = {onSendCode()}, 350, 45, content = {Text("Enviar chave de acesso", fontSize = 15.sp)}, colors = DefaultButtonColors)
             Spacer(Modifier.height(130.dp))
        GeneralDivider()
             Spacer(Modifier.height(20.dp))
        Text(modifier = Modifier.clickable(onClick = {onReturn()}), text = "Ja tem uma conta? Faça Login", color = DarkText)

    }
}
