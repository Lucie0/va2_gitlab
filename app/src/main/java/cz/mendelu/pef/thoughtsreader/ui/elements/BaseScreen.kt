@file:OptIn(ExperimentalMaterial3Api::class)

package cz.mendelu.pef.thoughtsreader.ui.elements

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin
import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
import cz.mendelu.pef.thoughtsreader.ui.theme.getBackgroundColor
import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor
import cz.mendelu.pef.thoughtsreader.ui.theme.noneMargin

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun BaseScreen(
    topBarText: String?,
    bottomBar: @Composable () -> Unit = {},
    onBackClick: (() -> Unit)? = null,
    showSidePadding: Boolean = true,
    drawFullScreenContent: Boolean = false,
    placeholderScreenContent: PlaceholderScreenContent? = null,
    showLoading: Boolean = false,
    floatingActionButton: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable (paddingValues: PaddingValues) -> Unit
) {

    Scaffold(
        contentColor = basicTextColor(),
        containerColor = getBackgroundColor(),
        floatingActionButton = floatingActionButton,
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier
//                            .fillMaxWidth()
                                .wrapContentWidth(align = Alignment.CenterHorizontally)
                            .clip(shape = RoundedCornerShape(15.dp)), // todo TOPAPPBAR proc neni zaobleny?
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        if (topBarText != null) {
                            Text(
                                text = topBarText,
                                style = MaterialTheme.typography.titleLarge,
                                color = basicTextColor(),
                                modifier = Modifier
                                    .padding(start = 0.dp)
//                                    .weight(1.5f),
                            )
                        }
                    }
                },
                actions = actions,
                navigationIcon = {
                    if (onBackClick != null) {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = basicTextColor()
                            )
                        }
                    }
                },
                colors = topAppBarColors(
                    containerColor = getTintColor(),
                )
            )
        },
        bottomBar = bottomBar
    ) {
        if (placeholderScreenContent != null) {
            PlaceHolderScreen(
                modifier = Modifier.padding(it),
                content = placeholderScreenContent
            )
        } else if (showLoading) {
            LoadingScreen(modifier = Modifier.padding(it))
        } else {
            if (!drawFullScreenContent) {
                LazyColumn(modifier = Modifier.padding(it)) {
                    item {
                        Column(
                            verticalArrangement = Arrangement.Top,
                            modifier = Modifier
                                .padding(if (!showSidePadding) basicMargin() else noneMargin())
                        ) {
                            content(it)
                        }
                    }
                }
            } else {
                content(it)
            }
        }
    }

}
