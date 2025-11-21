package com.example.foro.ui.screens.create

import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.foro.ui.components.BaseScaffold
import com.example.foro.ui.nav.Routes
import com.example.foro.viewmodel.CreatePostViewModel
import java.io.InputStream

@Composable
fun CreatePostScreen(
    navController: NavHostController,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onProfileClick: () -> Unit,
    viewModel: CreatePostViewModel,
    authorId: Int
) {
    var title by remember { mutableStateOf("") }
    var topic by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var imageBytes by remember { mutableStateOf<ByteArray?>(null) }

    val context = LocalContext.current

    //imagen desde galería
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            val inputStream: InputStream? = context.contentResolver.openInputStream(it)
            imageBytes = inputStream?.readBytes()
        }
    }

    BaseScaffold(
        navController = navController,
        currentRoute = Routes.CREATE,
        isDarkMode = isDarkMode,
        onToggleDarkMode = onToggleDarkMode,
        onCreateClick = {  },
        onProfileClick = onProfileClick
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "✍ Crear publicación",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Campo: Título
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Campo: Temática
            OutlinedTextField(
                value = topic,
                onValueChange = { topic = it },
                label = { Text("Temática") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Imagen opcional
            Button(onClick = { imagePickerLauncher.launch("image/*") }) {
                Text("Seleccionar imagen (opcional)")
            }

            imageBytes?.let {
                val bitmap = BitmapFactory.decodeByteArray(it, 0, it.size)
                Image(
                    bitmap = bitmap.asImageBitmap(),
                    contentDescription = "Imagen seleccionada",
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .size(200.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Campo: Contenido
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Contenido") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Botón: Publicar
            Button(
                onClick = {
                    if (title.isNotBlank() && topic.isNotBlank() && content.isNotBlank()) {
                        viewModel.createPost(
                            title = title,
                            topic = topic,
                            content = content,
                            image = imageBytes,
                            authorId = authorId
                        )
                        navController.popBackStack() // vuelve al Home
                    }
                }
            ) {
                Text("Publicar")
            }
        }
    }
}
