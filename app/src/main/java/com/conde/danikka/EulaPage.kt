package com.conde.danikka

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import com.conde.danikka.components.EulaPage.EulaReader
import com.conde.danikka.components.LoginPage.DanikkaLogo
import com.conde.danikka.components.LoginPage.LoginPageBG

@Composable
fun EulaPage() {
    LoginPageBG()
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        DanikkaLogo()
        EulaReader()
    }
}