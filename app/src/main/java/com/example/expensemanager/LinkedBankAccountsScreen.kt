package com.example.expensemanager

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LinkOff
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PauseCircle
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.expensemanager.ui.theme.BackgroundLight
import com.example.expensemanager.ui.theme.ExpenseManagerTheme
import com.example.expensemanager.ui.theme.Gray400
import com.example.expensemanager.ui.theme.Gray500
import com.example.expensemanager.ui.theme.Primary
import com.example.expensemanager.ui.theme.TextDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LinkedBankAccountsScreen(onBack: () -> Unit = {}) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Linked Bank Accounts",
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
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = TextDark
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                ),
                modifier = Modifier.border(0.dp, Color(0xFFF3F4F6), RoundedCornerShape(0.dp))
            )
        },
        containerColor = BackgroundLight
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Card 1: Chase Savings
            BankCard(
                bankName = "Chase Savings (...4412)",
                logoUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuDfxTwaTsWwbZOvaKSChl_wceIdtQjnpInPCBz5dGeejdYLK0fLvweIifbvE8-kn2GGdlsrb6yEXMGsa1eabbDNxFKXf4-9IebjmXrYOVXger3d3vd_gk3GexV5FXITlsD5tNBZanH_1i4uVgrIYCC3yZrSXwvMHT3WaBMk8hhVx4ZdhuDq7L2BcsZ6ck7txSvpREXx0dHGawIqSzcPXnBG7l3jXvsLksCzP-RKzAWUd1SXpKmTz6i31syxEV6X2osu3AvDfPc43N0",
                isSynced = true
            )

            // Card 2: Apple Card
            BankCard(
                bankName = "Apple Card (...8829)",
                logoUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuBZKgP4B3_eIfThJia3SQpFiftBREqUOBW0LisFPXAJ8obTWl9HexqvaW-KT_5dif_B0gx_eqRwkHkKK5zhD_0YZwl0zk_6OaX8LjXL7NYzs6Kp38cgxf_FTLYKqKFgZdMelGt3Bb9VyyUnP8_JyFvlMG08QpdeG00hq_Ss8i_WiE54-M27PhvFxrxh7KS85THsLPt8yZEIAVqX-lcMXtLanu81o7a5YsY9jS4giNE1jCT3NWSFfjsx73GzcEgemnb9vMqA-KifAqo",
                isSynced = true
            )

            // Add New Account Button
            Button(
                onClick = { /* Add new account */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(top = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
                shape = RoundedCornerShape(999.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Text(
                        "Add New Account",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Management Section
            Column(modifier = Modifier.padding(top = 24.dp)) {
                Text(
                    "MANAGEMENT",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gray500,
                    letterSpacing = 1.5.sp,
                    modifier = Modifier.padding(start = 8.dp, bottom = 12.dp)
                )
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFF3F4F6))
                ) {
                    Column {
                        ManagementItem(
                            icon = Icons.Default.Delete,
                            title = "Unlink Chase Savings",
                            iconColor = Color(0xFFEF4444),
                            iconBg = Color(0xFFFEF2F2)
                        )
                        Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF3F4F6))
                        ManagementItem(
                            icon = Icons.Default.History,
                            title = "Connection History",
                            iconColor = TextDark,
                            iconBg = BackgroundLight
                        )
                    }
                }
            }

            // Security Disclaimer
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.graphicsLayer(alpha = 1f)
                ) {
                    Icon(
                        Icons.Default.VerifiedUser,
                        contentDescription = null,
                        tint = Primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        "Bank-Level Security",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Primary
                    )
                }
                Text(
                    "Your data is encrypted with 256-bit security. We never store your bank credentials or share your financial data without permission.",
                    fontSize = 12.sp,
                    color = Gray500,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 40.dp),
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
fun BankCard(bankName: String, logoUrl: String, isSynced: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, Color(0xFFF9FAFB))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AsyncImage(
                        model = logoUrl,
                        contentDescription = bankName,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .border(1.dp, Color(0xFFF3F4F6), CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Column {
                        Text(
                            text = bankName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                        if (isSynced) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(Primary, CircleShape)
                                )
                                Text(
                                    "SYNCED",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Primary,
                                    letterSpacing = 0.5.sp
                                )
                            }
                        }
                    }
                }
                IconButton(onClick = { /* More */ }) {
                    Icon(Icons.Default.MoreVert, contentDescription = null, tint = Gray400)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { /* Pause sync */ },
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BackgroundLight),
                    shape = RoundedCornerShape(999.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.PauseCircle, contentDescription = null, tint = TextDark, modifier = Modifier.size(18.dp))
                        Text("Pause Sync", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
                IconButton(
                    onClick = { /* Link off */ },
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color(0xFFFEF2F2), CircleShape)
                ) {
                    Icon(Icons.Default.LinkOff, contentDescription = null, tint = Color(0xFFEF4444), modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
fun ManagementItem(icon: ImageVector, title: String, iconColor: Color, iconBg: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Action */ }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(20.dp))
            }
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = TextDark)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Gray400, modifier = Modifier.size(20.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun LinkedBankAccountsScreenPreview() {
    ExpenseManagerTheme {
        LinkedBankAccountsScreen()
    }
}
