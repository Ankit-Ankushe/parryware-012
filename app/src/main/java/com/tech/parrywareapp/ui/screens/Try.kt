package com.tech.parrywareapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.tech.parrywareapp.R
import com.tech.parrywareapp.ui.theme.Grey200
import com.tech.parrywareapp.ui.viewModel.CustomViewModel

@Composable
fun Try(customViewModel: CustomViewModel, navController: NavHostController) {
// TRIED IMAGE VIEW USING URL
//    AsyncImage(
//        model = "http://appapi.parrywareccc.com/UploadedImages/1000128384.jpg",
//        contentDescription = "Crm image",
//    )



// Tried Multiple Photo Upload from External Storage

//    val appState by customViewModel._stateFlow.collectAsState()
//    LaunchedEffect(Unit){
//        customViewModel.getProductCategories()
//    }
//    var selectedImageUri by remember {
//        mutableStateOf<Uri?>(null)
//    }
//    var selectedImageUris by remember {
//        mutableStateOf<List<Uri>>(emptyList())
//    }
//    val singlePhotoPickerLauncher = rememberLauncherForActivityResult(
//        contract = ActivityResultContracts.PickVisualMedia(),
//        onResult = { uri -> selectedImageUri = uri }
//    )
//    val multiplePhotoPickerLauncher = rememberLauncherForActivityResult(
//        contract = ActivityResultContracts.PickMultipleVisualMedia(),
//        onResult = { uris -> selectedImageUris = uris
//            Log.d("Uri in Try",uris.joinToString())
//        }
//    )
//
//    LazyColumn(
//        modifier = Modifier
//            .fillMaxSize()
//    ) {
//        item {
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceAround
//            ) {
//                Button(onClick = {
//                    singlePhotoPickerLauncher.launch(
//                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
//                    )
//                }) {
//                    Text(text = "Pick one photo")
//                }
//                Button(onClick = {
//                    multiplePhotoPickerLauncher.launch(
//                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
//                    )
//                }) {
//                    Text(text = "Pick multiple photo")
//                }
//            }
//        }
//
//        item {
//            AsyncImage(
//                model = selectedImageUri,
//                contentDescription = null,
//                modifier = Modifier.fillMaxWidth(),
//                contentScale = ContentScale.Crop
//            )
//        }
//
//        items(selectedImageUris) { uri ->
//            AsyncImage(
//                model = uri,
//                contentDescription = null,
//                modifier = Modifier.fillMaxWidth(),
//                contentScale = ContentScale.Crop
//            )
//        }
//    }


//   To Check Permission Status
//    if (ContextCompat.checkSelfPermission(
//            context,
//            Manifest.permission.READ_EXTERNAL_STORAGE
//        ) == PackageManager.PERMISSION_GRANTED) {
//        // Permission is granted, proceed with accessing the media storage
//    }
}

@Composable
fun SearchBar() {
    val text = remember { mutableStateOf("") }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(5.dp),
        color = Color.White,
        elevation = 8.dp
    ) {
        TextField(
            value = text.value,
            onValueChange = { text.value = it },
            placeholder = { Text(text = stringResource(R.string.search_complaint_no),color = Grey200) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = Color.Gray
                )
            },
            colors = TextFieldDefaults.textFieldColors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                backgroundColor = Color.White,
                textColor = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(5.dp)
        )
    }
}