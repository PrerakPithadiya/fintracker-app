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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensemanager.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppThemeScreen(onBack: () -> Unit = {}) {
    var selectedTheme by remember { mutableStateOf("System Default") }
    var highContrast by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "App Theme",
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
                    containerColor = Color.Transparent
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
                .padding(bottom = 32.dp)
        ) {
            Text(
                "Theme Selection",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
            )

            Column(
                modifier = Modifier.padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ThemeOptionCard(
                    title = "System Default",
                    description = "Matches your device settings automatically.",
                    icon = Icons.Default.SettingsBrightness,
                    isSelected = selectedTheme == "System Default",
                    onClick = { selectedTheme = "System Default" }
                )
                ThemeOptionCard(
                    title = "Light",
                    description = "Classic bright look for daytime usage.",
                    icon = Icons.Default.LightMode,
                    isSelected = selectedTheme == "Light",
                    onClick = { selectedTheme = "Light" }
                )
                ThemeOptionCard(
                    title = "Dark",
                    description = "Easy on the eyes in low-light environments.",
                    icon = Icons.Default.DarkMode,
                    isSelected = selectedTheme == "Dark",
                    onClick = { selectedTheme = "Dark" }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // High Contrast Toggle
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE0DBE6))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("High Contrast Mode", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
                        Text("Enhance legibility and colors", fontSize = 12.sp, color = Gray500)
                    }
                    Switch(
                        checked = highContrast,
                        onCheckedChange = { highContrast = it },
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

            Text(
                "Live Preview",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
            )

            // Live Preview Mockup
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFF3F4F6)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Preview Header
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .background(Color(0xFFF9FAFB))
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Box(modifier = Modifier.size(32.dp).background(Color(0xFFE5E7EB), CircleShape))
                        Box(modifier = Modifier.width(96.dp).height(16.dp).background(Color(0xFFE5E7EB), RoundedCornerShape(99.dp)))
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = Gray400, modifier = Modifier.size(20.dp))
                    }

                    // Balance Card Mockup
                    Box(modifier = Modifier.padding(16.dp)) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(2f)
                                .background(
                                    brush = Brush.linearGradient(
                                        colors = listOf(Primary, Color(0xFF9B4DFF), Color(0xFF4E00B3))
                                    ),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Text("Current Balance".uppercase(), fontSize = 10.sp, color = Color.White.copy(alpha = 0.7f), letterSpacing = 1.sp)
                                    Text("$12,450.00", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                }
                                Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = Color.White.copy(alpha = 0.8f))
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("**** 4290", fontSize = 10.sp, color = Color.White.copy(alpha = 0.6f))
                                Text("Updated 2 mins ago", fontSize = 10.sp, color = Color.White.copy(alpha = 0.6f))
                            }
                        }
                    }

                    // Transaction Mockup
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        PreviewTransactionItem(icon = Icons.Default.ShoppingBag, title = "Groceries", date = "Today, 10:24 AM", amount = "-$64.20")
                        PreviewTransactionItem(icon = Icons.Default.Coffee, title = "Coffee Shop", date = "Yesterday, 4:15 PM", amount = "-$5.50")
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            Button(
                onClick = { /* Apply */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
                shape = RoundedCornerShape(999.dp)
            ) {
                Text("Apply Theme", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun ThemeOptionCard(title: String, description: String, icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(
            width = if (isSelected) 3.dp else 2.dp,
            color = if (isSelected) Primary else Color(0xFFE0DBE6)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Icon(icon, contentDescription = null, tint = Primary)
                    Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
                }
                Text(description, fontSize = 14.sp, color = Gray500, modifier = Modifier.padding(top = 4.dp))
            }
            RadioButton(
                selected = isSelected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(selectedColor = Primary, unselectedColor = Color(0xFFE0DBE6))
            )
        }
    }
}

@Composable
fun PreviewTransactionItem(icon: ImageVector, title: String, date: String, amount: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(modifier = Modifier.size(36.dp).background(Color(0xFFF3F4F6), CircleShape), contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = Primary, modifier = Modifier.size(16.dp))
            }
            Column {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                Text(date, fontSize = 10.sp, color = Gray400)
            }
        }
        Text(amount, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFEF4444))
    }
}

@Preview(showBackground = true)
@Composable
fun AppThemeScreenPreview() {
    ExpenseManagerTheme {
        AppThemeScreen()
    }
}
