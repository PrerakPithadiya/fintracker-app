package com.example.expensemanager

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensemanager.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecuritySettingsScreen(onBack: () -> Unit = {}) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Security & Privacy",
                        style = androidx.compose.ui.text.TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Back",
                            tint = Primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = BackgroundLight.copy(alpha = 0.8f)
                )
            )
        },
        containerColor = BackgroundLight
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // AUTHENTICATION SECTION
            SecuritySectionHeader(title = "Authentication")
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column {
                    SecurityToggleItem(
                        icon = Icons.Default.Face,
                        title = "Face ID Login",
                        initialValue = true
                    )
                    Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF9FAFB))
                    SecurityToggleItem(
                        icon = Icons.Default.Dialpad,
                        title = "App-level PIN",
                        initialValue = true
                    )
                    Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF9FAFB))
                    SecurityToggleItem(
                        icon = Icons.Default.Security,
                        title = "2FA Authentication",
                        initialValue = false
                    )
                    Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF9FAFB))
                    SecurityClickableItem(
                        icon = Icons.Default.Password,
                        title = "Change Password"
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // PRIVACY SECTION
            SecuritySectionHeader(title = "Privacy")
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                SecurityToggleItem(
                    icon = Icons.Default.VisibilityOff,
                    title = "Hide Balances",
                    subtitle = "On screenshots & app switcher",
                    initialValue = true
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ACTIVE SESSIONS
            SecuritySectionHeader(title = "Active Sessions")
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column {
                    SessionItem(
                        icon = Icons.Default.Smartphone,
                        deviceName = "iPhone 15 Pro",
                        location = "San Francisco, USA • Active now",
                        isCurrent = true
                    )
                    Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF9FAFB))
                    SessionItem(
                        icon = Icons.Default.LaptopMac,
                        deviceName = "MacBook Pro 14\"",
                        location = "London, UK • 2 hours ago",
                        isCurrent = false
                    )
                    Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF9FAFB))
                    TextButton(
                        onClick = { /* Logout others */ },
                        modifier = Modifier.fillMaxWidth().height(56.dp)
                    ) {
                        Text("Logout all other sessions", color = Primary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ADVANCED SECTION
            Button(
                onClick = { /* Clear data */ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color(0xFFF3F4F6)),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = null, tint = Color(0xFFEF4444))
                    Text("Clear Local Data", color = Color(0xFFEF4444), fontWeight = FontWeight.Bold)
                }
            }
            Text(
                "Clearing local data will remove all cached transactions and personal preferences from this device.",
                fontSize = 12.sp,
                color = Gray400,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.padding(top = 16.dp, bottom = 32.dp).padding(horizontal = 24.dp),
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun SecuritySectionHeader(title: String) {
    Text(
        title.uppercase(),
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = TextDark.copy(alpha = 0.6f),
        letterSpacing = 1.5.sp,
        modifier = Modifier.padding(start = 4.dp, bottom = 12.dp)
    )
}

@Composable
fun SecurityToggleItem(icon: ImageVector, title: String, subtitle: String? = null, initialValue: Boolean) {
    var checked by remember { mutableStateOf(initialValue) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(
                modifier = Modifier.size(40.dp).background(Primary.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Primary, modifier = Modifier.size(22.dp))
            }
            Column {
                Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = TextDark)
                if (subtitle != null) {
                    Text(subtitle, fontSize = 12.sp, color = Gray500)
                }
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = { checked = it },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Primary,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFFE5E7EB),
                uncheckedBorderColor = Color.Transparent
            )
        )
    }
}

@Composable
fun SecurityClickableItem(icon: ImageVector, title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Action */ }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(
                modifier = Modifier.size(40.dp).background(Primary.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Primary, modifier = Modifier.size(22.dp))
            }
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = TextDark)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Gray400, modifier = Modifier.size(20.dp))
    }
}

@Composable
fun SessionItem(icon: ImageVector, deviceName: String, location: String, isCurrent: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(icon, contentDescription = null, tint = Gray400, modifier = Modifier.size(32.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(deviceName, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                if (isCurrent) {
                    Surface(
                        color = Color(0xFFDCFCE7),
                        shape = RoundedCornerShape(99.dp)
                    ) {
                        Text(
                            "CURRENT",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF15803D),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Text(location, fontSize = 12.sp, color = Gray500)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SecuritySettingsScreenPreview() {
    ExpenseManagerTheme {
        SecuritySettingsScreen()
    }
}
