package com.example.firstapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EncoderDecoderApp() {

    var encodeInput by remember { mutableStateOf("") }
    var encodeOutput by remember { mutableStateOf("") }

    var decodeInput by remember { mutableStateOf("") }
    var decodeOutput by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        // Background Image
        Image(
            painter = painterResource(id = R.drawable.bg),
            contentDescription = "Background Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.4f)
        )

        // Dark Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xBB000000))
        )

        // Main Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Secret Message App Project",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = "Encode or decode your secret messages",
                fontSize = 14.sp,
                color = Color(0xFFAAAAAA),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Encode Section
            OutlinedTextField(
                value = encodeInput,
                onValueChange = { encodeInput = it },
                label = { Text("Enter text to encode") },
                textStyle = TextStyle(color = Color.White),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color(0xFF00FFAA),
                    unfocusedTextColor = Color.White,
                    cursorColor = Color(0xFF00FFAA),
                    focusedBorderColor = Color(0xFF9C27B0),
                    unfocusedBorderColor = Color.Gray,
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.LightGray
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Button(onClick = { encodeOutput = encode(encodeInput) }) {
                Text("Start Encoding")
            }

            Text(
                text = encodeOutput,
                fontSize = 15.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(50.dp))

            // Decode Section
            OutlinedTextField(
                value = decodeInput,
                onValueChange = { decodeInput = it },
                label = { Text("Enter text to decode") },
                textStyle = TextStyle(color = Color.White),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.Cyan,
                    focusedBorderColor = Color(0xFF9C27B0),
                    unfocusedBorderColor = Color.Gray,
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.LightGray
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Button(onClick = { decodeOutput = decode(decodeInput) }) {
                Text("Start Decoding")
            }

            Text(
                text = decodeOutput,
                fontSize = 15.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// -------------------- LOGIC --------------------

fun encode(input: String, shift: Int = 2): String {
    return input.map { char ->
        when {
            char in 'a'..'z' ->
                ((char - 'a' + shift) % 26 + 'a'.code).toChar()

            char in 'A'..'Z' ->
                ((char - 'A' + shift) % 26 + 'A'.code).toChar()

            else -> char
        }
    }.joinToString("")
}

fun decode(input: String, shift: Int = 2): String {
    return input.map { char ->
        when {
            char in 'a'..'z' ->
                ((char - 'a' - shift + 26) % 26 + 'a'.code).toChar()

            char in 'A'..'Z' ->
                ((char - 'A' - shift + 26) % 26 + 'A'.code).toChar()

            else -> char
        }
    }.joinToString("")
}