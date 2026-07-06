package com.example.foodieapp


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CategoryRow() {

    val categories = listOf(
        "Foods",
        "Drinks",
        "Snacks",
        "Sauce"
    )

    var selectedIndex by remember {
        mutableStateOf(0)
    }

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(30.dp)
    ) {

        itemsIndexed(categories) { index, category ->

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable {
                    selectedIndex = index
                }
            ) {

                Text(
                    text = category,
                    fontFamily = FontFamily.SansSerif,
                    color = if (selectedIndex == index)
                        Color(0xFFFA4A0C)
                    else
                        Color.Gray,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(6.dp))

                if (selectedIndex == index) {

                    HorizontalDivider(
                        modifier = Modifier.width(35.dp),
                        thickness = 3.dp,
                        color = Color(0xFFFA4A0C)
                    )

                }

            }

        }

    }

}

@Preview(showBackground = true)
@Composable
fun CategoryRowPreview() {
    CategoryRow()
}