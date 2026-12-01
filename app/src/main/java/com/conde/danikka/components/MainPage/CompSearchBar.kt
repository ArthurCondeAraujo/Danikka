
package com.conde.danikka.components.MainPage

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import org.w3c.dom.Text

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompSearchBar(
    items: List<String> = emptyList(),
    onSearch: (String) -> Unit = {},
    width: Int,
    height: Int
) {
    var query by remember { mutableStateOf("") }
    var isFocused by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current

    val fillteredItems = items.filter {
        it.contains(query, ignoreCase = true)
    }

    Column(
        modifier = Modifier.width(width.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height.dp)
                .background(
                    color = Color(0xFF24173D),
                    shape = RoundedCornerShape(50.dp)
                )
                .border(
                    width = 2.dp,
                    color = Color(0xFF543477),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(horizontal = 16.dp),

            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
//                Icon(
//                    painter = painterResource(id = R.drawable.),
//                    contentDescription = "Pesquisar",
//                    modifier = Modifier.size(32.dp)
//                )

                BasicTextField(
                    value = query,

                    onValueChange = {
                        query = it
                    },

                    Modifier
                        .weight(1f) .onFocusChanged {
                            isFocused = it.isFocused
                        },
                    singleLine = true,

                    textStyle = TextStyle(
                        color = Color(0xFF9B6BEA),
                        fontSize = 14.sp
                    ),

                    cursorBrush = SolidColor(
                        Color(0xFF9B6BEA)
                    ),

                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Search
                    ),

                    keyboardActions = KeyboardActions(
                        onSearch = {
                            onSearch(query)
                            focusManager.clearFocus()
                        }
                    ),

                    decorationBox = {innerTextField ->
                        Box(
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (query.isEmpty()) {
                                Text(
                                    text = "Busca repositórios, usuárias",
                                    color = Color(0xFF9B6BEA),
                                    fontSize = 14.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            innerTextField()
                        }
                    }
                )
            }
        }
    }
}


