package com.dana.notess

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import coil3.compose.AsyncImage


data class PersonModel(
    val id: Int,
    val name: String,
    val image: String,
)


val personList = listOf(
    PersonModel(id = 0, name = "Durdana", image = "https://picsum.photos/id/324/100/100"),
    PersonModel(id = 1, name = "Gulbanu", image = "https://picsum.photos/id/32/100/100"),
    PersonModel(id = 2, name = "Bagdat", image = "https://picsum.photos/id/43/100/100"),
    PersonModel(id = 3, name = "Gulnura", image = "https://picsum.photos/id/23/100/100"),
    PersonModel(id = 3, name = "Bibinaz", image = "https://picsum.photos/id/63/100/100"),
    PersonModel(id = 3, name = "Gulparshin", image = "https://picsum.photos/id/13/100/100"),
    PersonModel(id = 3, name = "Tumaris", image = "https://picsum.photos/id/4523/100/100"),
    PersonModel(id = 3, name = "Shaxsanem", image = "https://picsum.photos/id/7623/100/100"),
    PersonModel(id = 3, name = "Hurliman", image = "https://picsum.photos/id/2833/100/100"),
    PersonModel(id = 3, name = "Guldana", image = "https://picsum.photos/id/2453/100/100"),
    PersonModel(id = 3, name = "Gulshira", image = "https://picsum.photos/id/2253/100/100"),
    PersonModel(id = 3, name = "Indira", image = "https://picsum.photos/id/6423/100/100"),
    PersonModel(id = 3, name = "Aynura", image = "https://picsum.photos/id/1823/100/100"),
    PersonModel(id = 3, name = "Nurbol", image = "https://picsum.photos/id/2293/100/100"),
)