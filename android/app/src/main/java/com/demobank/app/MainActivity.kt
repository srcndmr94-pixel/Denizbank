package com.demobank.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF102A43)
private val Teal = Color(0xFF1D5670)
private val Gold = Color(0xFFD8A84E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = lightColorScheme(primary = Teal, secondary = Gold)) { DemoBankHome() } }
    }
}

@Composable
private fun DemoBankHome() {
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF4F7FB)) {
        Column(modifier = Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.size(44.dp).background(Gold, RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = Navy)
                }
                Column {
                    Text("DemoBank", fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, color = Navy)
                    Text("DİJİTAL BANKACILIK", fontSize = 9.sp, letterSpacing = 1.5.sp, color = Color.Gray)
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = Navy), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.fillMaxWidth().padding(24.dp)) {
                    Text("TOPLAM DEMO BAKİYE", color = Color.LightGray, fontSize = 11.sp, letterSpacing = 1.2.sp)
                    Text("₺ —", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
                    Text("Sanal Türk Lirası · TRY-DEMO", color = Color.LightGray, fontSize = 12.sp)
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E8))) {
                Text("Bu uygulama yalnızca sanal para ile çalışan bir simülasyondur. Gerçek banka bağlantısı yoktur.", modifier = Modifier.padding(15.dp), color = Color(0xFF795B1E), fontSize = 12.sp)
            }
            Text("Hesap işlemleri", color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            ActionTile(Icons.Default.SwapHoriz, "Para transferi", "Demo hesap koduna para gönder")
            ActionTile(Icons.Default.History, "Hesap hareketleri", "Gelen ve giden demo transferler")
            Spacer(Modifier.weight(1f))
            Text("DemoBank · Gerçek bankacılık hizmeti sunmaz", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }
}

@Composable
private fun ActionTile(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(14.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = Teal, modifier = Modifier.size(26.dp))
            Column(Modifier.weight(1f).padding(start = 14.dp)) {
                Text(title, color = Navy, fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = Color.Gray, fontSize = 11.sp)
            }
            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Color.Gray)
        }
    }
}
