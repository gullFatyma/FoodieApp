package com.example.foodieapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {

    TopAppBar(

        title = { },

        navigationIcon = {

            IconButton(onClick = { }) {

                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = null
                )

            }

        },

        actions = {

            IconButton(onClick = { }) {

                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = null
                )

            }

        },

        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )

    )

}
@Preview(showBackground = true)
@Composable
fun TopAppBarPreview() {

    TopBar()

}