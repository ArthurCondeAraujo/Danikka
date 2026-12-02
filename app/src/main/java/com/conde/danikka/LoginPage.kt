package com.conde.danikka

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.unit.dp
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.General.GeneralDivider
import com.conde.danikka.components.General.GeneralTextField
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.LoginPage.LoginPageBG
import com.conde.danikka.components.LoginPage.PasswordChangeText
import com.conde.danikka.components.LoginPage.RegisterText
import com.conde.danikka.components.LoginPage.SecureTextField
import com.conde.danikka.components.testing.logTest
import com.conde.danikka.constants.DefaultButtonColors
import com.conde.danikka.constants.GeneralTextFieldColors
import com.conde.danikka.constants.TextFieldShape

@Composable
fun LoginPage(
    viewModel: SampleViewModel,
    onNavRegister: () -> Unit,
    onLogin: () -> Unit,
    onRecover: () -> Unit,
) {
    LoginPageBG()
    Column( horizontalAlignment = Alignment.CenterHorizontally) {
        Column() {
                Spacer(Modifier.height(100.dp))
            DanikkaLogo()
        }
        Column(modifier = Modifier.width(IntrinsicSize.Max) .onGloballyPositioned{ coordinates -> logTest("Divider", "Width ${coordinates.size.width}") }, horizontalAlignment = Alignment.CenterHorizontally ) {
                Spacer(Modifier.height(65.dp))
            GeneralTextField(
                TextFieldState(initialText = "", initialSelection = TextRange.Zero),
                width = 325,
                "Digite seu nome de usuária",
                TextFieldShape,
                GeneralTextFieldColors()
            )
            SecureTextField()
            PasswordChangeText(onRecover)
            GeneralButton(onLogin, 325, 45, content = {Text("Entrar")}, colors = DefaultButtonColors)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(300.dp))
            GeneralDivider()
                Spacer(Modifier.height(15.dp))
            RegisterText(onNavRegister)
        }
    }
}