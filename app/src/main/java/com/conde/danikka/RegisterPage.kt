package com.conde.danikka

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.dp
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.components.General.GeneralDivider
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.LoginPage.LoginPageBG
import com.conde.danikka.components.RegisterPage.BirthdayField
import com.conde.danikka.components.RegisterPage.EmailField
import com.conde.danikka.components.RegisterPage.EulaText
import com.conde.danikka.components.RegisterPage.LoginText
import com.conde.danikka.components.RegisterPage.NameCreationField
import com.conde.danikka.components.RegisterPage.SecureTextField2
import com.conde.danikka.components.testing.logTest
import com.conde.danikka.constants.DefaultButtonColors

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
        Column(modifier = Modifier.width(IntrinsicSize.Max) .onGloballyPositioned{ coordinates -> logTest("Divider", "Width ${coordinates.size.width}") }, horizontalAlignment = Alignment.CenterHorizontally ) {
            NameCreationField()
            EmailField()
            SecureTextField2()
            BirthdayField()
            EulaText(onNavEula)
            GeneralButton(onRegister, 325, 45, content = {Text("Registrar")}, colors = DefaultButtonColors)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            GeneralDivider()
            LoginText(onNavLogin)
        }
    }
}