package com.example.testingthewater.ui.compose

import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.testingthewater.PhotoPickerScreen

@Composable
fun MainScreen(
    convertPDF: (List<Uri>) -> Unit
) {
    val imagesList = remember { mutableStateListOf<Uri>() }
    Scaffold(
        bottomBar = {
            BottomAppBar(

            ) { }
        }
    ) { paddingValues ->

        PhotoPickerScreen(
            modifier = Modifier.padding(paddingValues),
            imagesList = imagesList,

        )
    }
}
