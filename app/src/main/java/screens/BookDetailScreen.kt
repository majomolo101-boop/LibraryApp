package com.pjasoft.libraryapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pjasoft.libraryapp.R
import com.pjasoft.libraryapp.models.books

@Composable
fun BookDetailScreen(id: Int) {
    // 1. Buscamos el libro en la base de datos local (models.books) usando el ID recibido
    val book = books.firstOrNull { it.id == id }

    // 2. Contenedor principal: Ocupa toda la pantalla con el color crema de fondo
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F5EF))
    ) {
        // 3. SECCIÓN DEL HEADER (Área Verde)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.55f)
                .clip(RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp))
                .background(Color(0xFF7A9386)) // Color verde musgo de la captura
                .padding(bottom = 70.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center // Centra la portada y textos en el área verde
        ) {

            // 4. PORTADA DEL LIBRO
            // Usamos un Card para generar el efecto de sombra (elevation) y bordes redondeados
            Card(
                modifier = Modifier
                    .width(165.dp)
                    .height(250.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 15.dp)
            ) {
                // 'Image' con 'painterResource' para cargar la foto local desde res/drawable
                Image(
                    painter = painterResource(id = R.drawable.donquijote),
                    contentDescription = "Portada del libro",
                    modifier = Modifier.fillMaxSize(),
                    // ContentScale.Crop asegura que la imagen llene la Card sin deformarse
                    contentScale = ContentScale.Crop
                )
            }

            // Espaciador para separar la imagen del título
            Spacer(modifier = Modifier.height(25.dp))

            // 5. TÍTULO
            Text(
                text = book?.title ?: "1984",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )

            // 6. AUTOR
            Text(
                text = book?.author ?: "George Orwell",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }






    }
}


@Preview(
    showBackground = true,
    showSystemUi = true
)

@Composable
fun BookDetailPreview() {
    BookDetailScreen(id = 1)
}