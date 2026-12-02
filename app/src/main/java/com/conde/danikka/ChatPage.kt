
package com.conde.danikka


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import com.conde.danikka.components.General.GeneralIcon
import com.conde.danikka.components.General.GeneralIconButton
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.conde.danikka.components.General.GeneralButton
import com.conde.danikka.ui.theme.DarkText
import com.conde.danikka.ui.theme.DecorativeIcons

// Paleta de cores
private val Background = Color(0xFF200D27)
private val HeaderColor = Color(0xFF450D2D)
private val PrimaryPink = Color(0xFFC90049)
private val TextWhite = Color(0xFFFFFFFF)
private val SecondaryText = Color(0xFFE6DCE9)
private val DividerColor = Color(0xFF43203F)

// Dados de exemplo
data class Post(
    val id: Int,
    val username: String,
    val description: String,
    val imageRes: Int,
    val likes: String = "170k",
    val comments: String = "1k",
    val shares: String = "2k"
)

@Composable
fun DmScreen() {

    val posts = listOf(
        Post(
            id = 1,
            username = "Beatriz da Rocha Araki",
            description = "O se liga no meu chavão cabeçudãum KKKKKKKK",
            imageRes = R.drawable.danikka_dark
        ),
        Post(
            id = 2,
            username = "Beatriz da Rocha Araki",
            description = "Bla bla bla bla chavão bla bla bla bla chavão bla",
            imageRes = R.drawable.danikka_dark
        ),
        Post(
            id = 3,
            username = "Beatriz da Rocha Araki",
            description = "Bla bla bla bla chavão bla bla chavão bla",
            imageRes = R.drawable.danikka_dark
        )
    )

    Scaffold(
        containerColor = Background,
        topBar = {
            DmTopBar()
        },
        bottomBar = {
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 8.dp)
        ) {
            items(posts, key = { it.id }) { post ->

                PostItem(post = post)

                HorizontalDivider(
                    color = DividerColor,
                    thickness = 1.dp
                )
            }
        }
    }
}

// Cabeçalho
@Composable
fun DmTopBar() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(HeaderColor)
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.danikka_dark),
            contentDescription = ("Logoéprase"),
            tint = PrimaryPink,
            modifier = Modifier.size(38.dp)
        )
    }
}

// Publicação
@Composable
fun PostItem(post: Post) {

    var liked by remember(post.id) {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 23.dp,
                end = 23.dp,
                top = 12.dp,
                bottom = 10.dp
            )
    ) {

        // Informações do usuário
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(33.dp)
                    .clip(CircleShape)
                    .background(PrimaryPink),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.user_icon_default),
                    contentDescription = ("Foto de perfil"),
                    tint = TextWhite,
                    modifier = Modifier.size(25.dp)
                )
            }

            Spacer(modifier = Modifier.width(11.dp))

            Column {
                Text(
                    text = post.username,
                    color = TextWhite,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = post.description,
                    color = SecondaryText,
                    fontSize = 12.sp,
                    lineHeight = 15.sp
                )
            }
        }

        // Imagem da publicação
        Image(
            painter = painterResource(id = post.imageRes),
            contentDescription = "Imagem da publicação",
            modifier = Modifier
                .padding(start = 60.dp, top = 8.dp)
                .fillMaxWidth()
                .height(152.dp)
                .clip(RoundedCornerShape(8.dp))
        )

        // Interações
        Row(
            modifier = Modifier
                .padding(start = 60.dp, top = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Curtidagfgffggffg
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                    GeneralIcon(R.drawable.like, size = 20, tintColor = DecorativeIcons)

            }

            Spacer(modifier = Modifier.width(17.dp))

            // comentarios
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {
                    // nd por enquanto
                }
            ) {
                    GeneralIcon(R.drawable.chatbubllep,20, tintColor = DarkText)


                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = post.comments,
                    color = SecondaryText,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.width(17.dp))

            // Compartilhamentos
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {
                    // Implementaremos o compartilhamento depois
                }
            ) {
                GeneralIcon(R.drawable.compartilhaar, size = 20, tintColor = DarkText)

                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = post.shares,
                    color = SecondaryText,
                    fontSize = 13.sp
                )
            }
        }
    }
}



