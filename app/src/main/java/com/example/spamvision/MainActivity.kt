package com.example.spamvision

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spamvision.data.SpamResponse
import com.example.spamvision.network.MessageRequest
import com.example.spamvision.network.RetrofitClient
import com.example.spamvision.ui.theme.*
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpamVisionTheme {
                SpamDetectionScreen()
            }
        }
    }
}

@Composable
fun SpamDetectionScreen() {
    var messageText by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    var spamResponse by remember { mutableStateOf<SpamResponse?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val scope = rememberCoroutineScope()

    // Gradiente morado de fondo para seguridad
    val purpleGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1A0E2E),  // Morado oscuro
            Color(0xFF2D1B4E),  // Morado medio
            Purple40,
            Purple80.copy(alpha = 0.3f)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(purpleGradient)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo/Título con shield emoji
            Text(
                text = "🛡️ SpamVision",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Protección Inteligente SMS",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.padding(bottom = 48.dp)
            )

            // Card con el formulario
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.95f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Analizar Mensaje",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Purple40,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Campo de texto
                    OutlinedTextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        label = { Text("Mensaje SMS") },
                        placeholder = { Text("Escribe o pega el mensaje aquí...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        maxLines = 7,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Purple40,
                            focusedLabelColor = Purple40,
                            cursorColor = Purple40
                        )
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Botón Enviar con gradiente
                    Button(
                        onClick = {
                            if (messageText.isNotBlank()) {
                                isLoading = true
                                errorMessage = null
                                scope.launch {
                                    try {
                                        val response = RetrofitClient.apiService.analyzeMessage(
                                            MessageRequest(messageText)  // ← Ahora usa "mensaje"
                                        )
                                        spamResponse = response
                                        showDialog = true
                                    } catch (e: Exception) {
                                        errorMessage = "Error: ${e.localizedMessage}"
                                    } finally {
                                        isLoading = false
                                    }
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        enabled = messageText.isNotBlank() && !isLoading,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple40,
                            disabledContainerColor = PurpleGrey40.copy(alpha = 0.5f)
                        )
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = Color.White,
                                strokeWidth = 3.dp
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Send,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Analizar",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Mensaje de error
                    errorMessage?.let {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = it,
                            color = Color(0xFFD32F2F),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Indicador de seguridad
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.alpha(0.7f)
            ) {
                Text(
                    text = "🔒 Conexión Segura",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }

    // Diálogo de resultados elegante
    if (showDialog && spamResponse != null) {
        SpamResultDialog(
            spamResponse = spamResponse!!,
            onDismiss = {
                showDialog = false
                messageText = ""
            }
        )
    }
}

@Composable
fun SpamResultDialog(
    spamResponse: SpamResponse,
    onDismiss: () -> Unit
) {
    // scoring ahora es probabilidad de SPAM (0.0 - 1.0)
    val spamPercentage = (spamResponse.scoring * 100).toInt()
    val isSpam = spamResponse.tipo.equals("Spam", ignoreCase = true)

    // Determinar emoji y color según probabilidad de SPAM
    val (emoji, statusText, statusColor) = when {
        spamPercentage < 30 -> Triple("😊", "Mensaje Seguro", Color(0xFF4CAF50))
        spamPercentage < 70 -> Triple("😟", "Sospechoso", Color(0xFFFF9800))
        else -> Triple("🚨", "¡Spam Detectado!", Color(0xFFD32F2F))
    }

    // Animaciones
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = statusColor),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Entendido", fontWeight = FontWeight.Bold)
            }
        },
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = emoji,
                    fontSize = 72.sp,
                    modifier = Modifier.scale(scale)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = statusText,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = statusColor,
                    textAlign = TextAlign.Center
                )
            }
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Título más claro
                Text(
                    text = "Probabilidad de Spam",  // ← Más claro
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Progreso circular
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(140.dp).padding(8.dp)
                ) {
                    CircularProgressIndicator(
                        progress = { 1f },
                        modifier = Modifier.fillMaxSize(),
                        color = Color.LightGray.copy(alpha = 0.3f),
                        strokeWidth = 14.dp,
                    )
                    CircularProgressIndicator(
                        progress = { spamResponse.scoring.toFloat() },
                        modifier = Modifier.fillMaxSize(),
                        color = statusColor,
                        strokeWidth = 14.dp,
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$spamPercentage%",
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusColor
                        )
                        Text(
                            text = "de Spam",  // ← Aclaración
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Indicadores de nivel
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    LevelIndicator("😊", "Seguro", spamPercentage < 30)
                    LevelIndicator("😟", "Medio", spamPercentage in 30..69)
                    LevelIndicator("🚨", "Peligro", spamPercentage >= 70)
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Detalles del análisis
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF5F5F5)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "📊 Detalles del Análisis",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Purple40,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        // AFD
                        DetailRow(
                            icon = "🤖",
                            label = "Filtro AFD",
                            value = spamResponse.afdResultado
                        )

                        // BETO con texto más claro
                        val betoLabel = if (spamResponse.betoPrediccion == "spam") "SPAM" else "SEGURO"
                        DetailRow(
                            icon = "🧠",
                            label = "Modelo BETO",
                            value = "${(spamResponse.betoConfianza * 100).toInt()}% $betoLabel"
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Probabilidades detalladas (invertir orden si es ham)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            ProbabilityChip(
                                label = "Spam",
                                percentage = (spamResponse.betoProbSpam * 100).toInt(),
                                color = Color(0xFFD32F2F)
                            )
                            ProbabilityChip(
                                label = "Seguro",
                                percentage = (spamResponse.betoProbHam * 100).toInt(),
                                color = Color(0xFF4CAF50)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ID del mensaje
                Surface(
                    color = Purple40.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "ID: ${spamResponse.id}",
                        fontSize = 12.sp,
                        color = Purple40,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        },
        shape = RoundedCornerShape(28.dp),
        containerColor = Color.White,
        tonalElevation = 12.dp
    )
}


// ✨ NUEVO: Componente para mostrar detalles
@Composable
fun DetailRow(icon: String, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = icon, fontSize = 16.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                fontSize = 13.sp,
                color = Color.Gray
            )
        }
        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}

// ✨ NUEVO: Chip de probabilidades
@Composable
fun ProbabilityChip(label: String, percentage: Int, color: Color) {
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(color, CircleShape)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "$label: $percentage%",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = color
            )
        }
    }
}

@Composable
fun LevelIndicator(emoji: String, label: String, isActive: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.alpha(if (isActive) 1f else 0.3f)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(if (isActive) 48.dp else 40.dp)
                .background(
                    color = if (isActive) Purple40.copy(alpha = 0.2f) else Color.Transparent,
                    shape = CircleShape
                )
        ) {
            Text(
                text = emoji,
                fontSize = if (isActive) 28.sp else 24.sp
            )
        }
        Text(
            text = label,
            fontSize = 11.sp,
            color = if (isActive) Purple40 else Color.Gray,
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
