package com.conde.danikka

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.unit.dp
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.General.GeneralDivider
import com.conde.danikka.components.General.GeneralTextField
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.LoginPage.LoginPageBG
import com.conde.danikka.components.RegisterPage.EulaText
import com.conde.danikka.components.RegisterPage.LoginText
import com.conde.danikka.components.RegisterPage.SecureTextField2
import com.conde.danikka.constants.DefaultButtonColors
import com.conde.danikka.constants.GeneralTextFieldColors
import com.conde.danikka.constants.TextFieldShape
import com.conde.danikka.models.SampleViewModel

@Composable
fun RegisterPage(
    viewModel: SampleViewModel,
    onNavLogin: () -> Unit,
    onNavEula: () -> Unit,
    onRegister: () -> Unit
) {
    LoginPageBG()
    Column( horizontalAlignment = Alignment.CenterHorizontally) {
        Column() {
            Spacer(Modifier.height(135.dp))
            DanikkaLogo()
        }
        Column( horizontalAlignment = Alignment.CenterHorizontally ) {
                Spacer(Modifier.height(30.dp))
            GeneralTextField(
                TextFieldState(initialText = "", initialSelection = TextRange.Zero),
                width = 325,
                "Nome de Usuária",
                TextFieldShape,
                GeneralTextFieldColors()
            )
                Spacer(Modifier.height(20.dp))
            GeneralTextField(
                TextFieldState(initialText = "", initialSelection = TextRange.Zero),
                width = 325,
                "E-mail",
                TextFieldShape,
                GeneralTextFieldColors()
            )
                Spacer(Modifier.height(20.dp))
            SecureTextField2()
                Spacer(Modifier.height(20.dp))
            GeneralTextField(
                TextFieldState(initialText = "", initialSelection = TextRange.Zero),
                width = 325,
                "Data de Nascimento",
                TextFieldShape,
                GeneralTextFieldColors()
            )
                Spacer(Modifier.height(20.dp))
            EulaText(onNavEula)
                Spacer(Modifier.height(10.dp))
            GeneralButton(onRegister, 325, 45, content = {Text("Registrar")}, colors = DefaultButtonColors)
                Spacer(Modifier.height(110.dp))
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            GeneralDivider()
            Spacer(Modifier.height(20.dp))
            LoginText(onNavLogin)
        }
    }
}