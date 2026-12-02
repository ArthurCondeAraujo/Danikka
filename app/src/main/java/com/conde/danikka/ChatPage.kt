
package com.conde.danikka


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.conde.danikka.components.General.GeneralIcon
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.conde.danikka.components.MainPage.MainNavBar
import com.conde.danikka.ui.theme.DarkBackground
import com.conde.danikka.ui.theme.DarkText
import com.conde.danikka.ui.theme.DarkWineBackground
import com.conde.danikka.ui.theme.DarkWineLight
import com.conde.danikka.ui.theme.DecorativeIcons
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
fun ChatPage(
    NavHostController: NavHostController
) {
    val posts = listOf(
        Post(
            id = 1,
            username = "Beatriz Rocha",
            description = "Lorem ipsum dolor sit amet",
            imageRes = R.drawable.placeholder_image
        ),
        Post(
            id = 2,
            username = "Beatriz Rocha",
            description = "Lorem ipsum dolor sit amet",
            imageRes = R.drawable.placeholder_image
        ),
        Post(
            id = 3,
            username = "Beatriz Rocha",
            description = "Lorem ipsum dolor sit amet",
            imageRes = R.drawable.placeholder_image
        )
    )

    Scaffold(
        containerColor = DarkBackground,
        topBar = {
            DmTopBar()
        },
        bottomBar = {
            MainNavBar(NavHostController)
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBackground)
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 8.dp)
        ) {
            items(posts, key = { it.id }) { post ->

                PostItem(post = post)

                HorizontalDivider(
                    color = DarkWineBackground,
                    thickness = 1.dp
                )
            }
        }
    }
}

@Composable
fun DmTopBar() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(DarkWineLight)
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        GeneralIcon(R.drawable.danikka_dark, 38, DecorativeIcons)
    }
}

@Composable
fun PostItem(post: Post) {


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

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            GeneralIcon(R.drawable.user_icon_default,30,DecorativeIcons)

            Spacer(modifier = Modifier.width(11.dp))

            Column {
                Text(
                    text = post.username,
                    color = DarkText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = post.description,
                    color = DarkText,
                    fontSize = 12.sp,
                    lineHeight = 15.sp
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.Start, modifier = Modifier.width(200.dp)) {
            Spacer(Modifier.width(35.dp))
            Card() {
                Image(
                    painter = painterResource(id = post.imageRes),
                    contentDescription = "Imagem da publicação",
                    modifier = Modifier.fillMaxSize(    )
                )
            }
        }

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
                    GeneralIcon(R.drawable.like, size = 20, tintColor = DarkText)

            }

            Spacer(modifier = Modifier.width(17.dp))

            // comentarios
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {
                    // nd por enquanto
                }
            ) {
                    GeneralIcon(R.drawable.chat_bubble,20, tintColor = DarkText)


                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = post.comments,
                    color = DarkText,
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
                GeneralIcon(R.drawable.share, size = 20, tintColor = DarkText)

                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = post.shares,
                    color = DarkText,
                    fontSize = 13.sp
                )
            }
        }
    }
}



