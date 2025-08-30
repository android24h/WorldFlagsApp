package com.example.projectwithoutdependency.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.projectwithoutdependency.data.models.CountriesItemItem
import com.example.projectwithoutdependency.viewModel.CountryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
fun ScreenUi(myViewModel: CountryViewModel = hiltViewModel()) {
    val countries by myViewModel.countries.collectAsState()


    Scaffold(
        topBar = {
            TopAppBar(title = { Text(text = "My Application") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White.copy(0.6f)))
        },
        containerColor = Color.Transparent
    ) { contentPadding ->
        LazyColumn(modifier = Modifier.padding(contentPadding)) {
            items(countries) { itemCountries ->

                CrateItemUi(itemCountries = itemCountries)


            }

        }

    }

}

@Composable
fun CrateItemUi(itemCountries: CountriesItemItem) {
    Card(
        modifier = Modifier.padding(8.dp),
        elevation = CardDefaults.cardElevation(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AsyncImage(model = itemCountries.flags.png, contentDescription = "CountriesFlag")

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(text = itemCountries.name)
                Text(text = "${itemCountries.region}")
                Text(text = "${itemCountries.capital}")

            }

        }

    }

}
