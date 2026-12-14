
package com.tvcontrolx.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF070B14)
private val Panel = Color(0xFF111A2B)
private val Blue = Color(0xFF2685FF)
private val White = Color(0xFFF4F7FF)
private val Muted = Color(0xFF8998B2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TVControlApp()
        }
    }
}

@Composable
fun TVControlApp() {
    var connected by remember { mutableStateOf(false) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(25.dp))

            Text(
                "TV CONTROL X",
                color = White,
                fontSize = 29.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "UNIVERSAL SMART TV REMOTE",
                color = Blue,
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(35.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Panel, RoundedCornerShape(22.dp))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("CONEXIÓN", color = Muted, fontSize = 12.sp)

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    if (connected) "TV CONECTADA" else "NINGÚN TELEVISOR",
                    color = if (connected) Blue else White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = { connected = !connected },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Blue
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (connected) "DESCONECTAR" else "BUSCAR TELEVISOR",
                        color = White
                    )
                }

                Text(
                    "Conecta tu celular y tu TV a la misma red Wi-Fi.",
                    color = Muted,
                    fontSize = 11.sp
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                "CONTROL REMOTO",
                color = White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            RemoteButton("⏻", "ENCENDIDO")

            Spacer(modifier = Modifier.height(20.dp))

            Text("NAVEGACIÓN", color = Muted, fontSize = 11.sp)

            Spacer(modifier = Modifier.height(10.dp))

            RemoteButton("▲", "ARRIBA")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RemoteButton("◀", "IZQUIERDA")
                RemoteButton("OK", "ACEPTAR")
                RemoteButton("▶", "DERECHA")
            }
            RemoteButton("▼", "ABAJO")

            Spacer(modifier = Modifier.height(22.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                RemoteButton("−", "VOLUMEN")
                RemoteButton("+", "VOLUMEN")
                RemoteButton("⌂", "HOME")
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                "TV CONTROL X • PREMIUM",
                color = Muted,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun RemoteButton(symbol: String, description: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = Panel
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.size(65.dp),
            contentPadding = PaddingValues(4.dp)
        ) {
            Text(
                symbol,
                color = Blue,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            description,
            color = Muted,
            fontSize = 8.sp
        )
    }
}
