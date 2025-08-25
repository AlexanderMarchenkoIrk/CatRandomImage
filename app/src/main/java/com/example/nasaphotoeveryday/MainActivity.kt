package com.example.nasaphotoeveryday

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.marsphoto.R
import com.example.nasaphotoeveryday.data.model.KatData
import com.example.nasaphotoeveryday.data.remote.KatApiService
import com.example.nasaphotoeveryday.presntation.CatViewModel
import com.example.nasaphotoeveryday.ui.theme.NasaPhotoEveryDayTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: CatViewModel by viewModels()


    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val catState by viewModel.catState
        setContent {

            NasaPhotoEveryDayTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    ) {
                    Column(modifier = Modifier,
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        val firstImageUrl = catState.firstOrNull()?.url
                        if (firstImageUrl != null) {
                            AsyncImage(
                                model = firstImageUrl,
                                contentDescription = "",
                                modifier = Modifier.fillMaxHeight(0.7f).padding(5.dp).clip(shape= RoundedCornerShape(30.dp)).shadow(3.dp), contentScale = ContentScale.Crop
                            )

                        } else {
                            // Здесь можно отобразить сообщение или placeholder, если список пуст
                            Text("No image available")
                        }

                        Button(onClick = { viewModel.loadCatImage() }) {
                            Text("Load CAT Image")


                        }
                    }
                }

            }
        }
    }
}
