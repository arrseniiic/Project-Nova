package app.nova.manager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val NovaNavy = Color(0xFF10152B)
private val NovaPanel = Color(0xFF1A2140)
private val NovaPurple = Color(0xFF8B6CFF)
private val NovaLavender = Color(0xFFD9C8FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaTheme { NovaHome() } }
    }
}

@Composable
private fun NovaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = NovaPurple,
            secondary = NovaLavender,
            background = NovaNavy,
            surface = NovaPanel,
            onPrimary = Color.White,
            onBackground = Color.White,
            onSurface = Color.White
        ),
        content = content
    )
}

@Composable
private fun NovaHome() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = NovaNavy
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(
                text = "NOVA",
                color = NovaLavender,
                fontSize = 32.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 5.sp
            )
            Text(
                text = "PROJECT NOVA",
                color = NovaPurple,
                fontSize = 12.sp,
                letterSpacing = 3.sp
            )
            Text(
                text = "Your video and music experience, configured your way.",
                color = Color(0xFFCAD0E8),
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(4.dp))
            ProductCard(
                title = "Nova Video",
                description = "YouTube customization module",
                status = "Foundation planned"
            )
            ProductCard(
                title = "Nova Music",
                description = "YouTube Music customization module",
                status = "Foundation planned"
            )
            ProductCard(
                title = "Compatibility",
                description = "Check supported app versions before setup.",
                status = "Not connected"
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = "Unofficial open-source project · v0.1.0",
                color = Color(0xFF858EAF),
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
private fun ProductCard(title: String, description: String, status: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = NovaPanel)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(description, color = Color(0xFFCAD0E8), style = MaterialTheme.typography.bodyMedium)
            Text(status, color = NovaLavender, style = MaterialTheme.typography.labelMedium)
        }
    }
}
