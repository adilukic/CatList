package com.example.project12rma.topBar

import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

@ExperimentalMaterial3Api
@Composable
fun BreedsListTopBar(
    modifier: Modifier = Modifier,
    text: String,
    navigationIcon: ImageVector? = null,
    navigationOnClick: (() -> Unit)? = null,
    actionIcon: ImageVector? = null,
    actionOnClick: (() -> Unit)? = null,
    isSearching: Boolean = false,
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},

) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(),
        navigationIcon = {
            if (navigationIcon != null) {
                AppTopBarIcon(
                    icon = navigationIcon,
                    onClick = { navigationOnClick?.invoke() },
                )
            }
        },
        title = {
            if(isSearching){
                TextField(
                    value = searchQuery,
                    onValueChange = onSearchQueryChange,
                    singleLine = true,
                    placeholder = { Text("Search...") },
                )
            }
            else{
                Text(text = text)
            }
        },
        actions = {
            if (actionIcon != null) {
                AppTopBarIcon(
                    icon = actionIcon,
                    onClick = { actionOnClick?.invoke() }
                )
            }
        },

    )
}