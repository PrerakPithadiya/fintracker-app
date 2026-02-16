package com.example.expensemanager

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.expensemanager.ui.theme.*

@Composable
fun FinancialDashboardScreen(
    onAddClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {}
) {
    val scrollState = rememberScrollState()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundLight)
                .verticalScroll(scrollState)
                .padding(bottom = 100.dp) // Space for bottom nav
        ) {
            // Header Section with Purple Gradient
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Primary, Color(0xFF8f2bf6), Color(0xFF5e0ca8))
                        ),
                        shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
                    )
                    .padding(horizontal = 24.dp, vertical = 48.dp)
                    .shadow(elevation = 8.dp, shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top App Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 32.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Avatar
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                            .border(2.dp, Color.White.copy(alpha = 0.3f), CircleShape)
                            .clickable { onProfileClick() },
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncImage(
                            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuCfxF1G7g_atbTHeKBTMkuce3uNpXfYxz26vuG_4531jMEyunMtE3btRGumJbKOxX3ujKqJ3xhasHpZ0Xalz-s_sOGMt8Imvfc5Y2xn4exLrB1Q6MuZZHMD05cCCkaKI0ZYcng_DvesDgg91uaKcI02C2YIEaLzBi_SCntqDgMqLIjzKJCgiVeb6oJN09FPzd6fl03hHKT3PhzbCYDPKxTDBlTGaWvHgk8Ld880QQQnuydkUZHzdpRrRuedNZPuo0hJM68JBzFcz4o",
                            contentDescription = "User profile avatar",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }

                    // Date Selector
                    Row(
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(9999.dp))
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "November 2025",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.02.sp
                        )
                        Icon(
                            imageVector = Icons.Default.ExpandMore,
                            contentDescription = "Expand More",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Bell Icon
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.1f))
                            .wrapContentSize(Alignment.Center)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = (-10).dp, y = 8.dp)
                                .size(8.dp)
                                .background(Color.Red, CircleShape)
                                .border(1.dp, Primary, CircleShape)
                        )
                    }
                }

                // Balance Display
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Total Balance",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 0.02.sp
                    )
                    Text(
                        text = "$87,457.85",
                        color = Color.White,
                        fontSize = 40.sp,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = 40.sp,
                        letterSpacing = (-0.015).sp
                    )
                    // Trend Indicator
                    Row(
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(9999.dp))
                            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(9999.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                            contentDescription = "Trending Up",
                            tint = IncomeGreen,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "+$784",
                            color = IncomeGreen,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.02.sp
                        )
                        Text(
                            text = "than last week",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Main Content (Overlapping Cards)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-40).dp)
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Stats: Your Money
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Your Money",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        SummaryCard(
                            modifier = Modifier.weight(1f),
                            icon = Icons.Default.Savings,
                            title = "Income",
                            amount = "$4,875.12",
                            iconBgColor = Color(0xFFDBEAFE),
                            iconColor = Color(0xFF2563EB)
                        )
                        SummaryCard(
                            modifier = Modifier.weight(1f),
                            icon = Icons.Default.AccountBalanceWallet,
                            title = "Expenses",
                            amount = "$8,145.78",
                            iconBgColor = Color(0xFFFEE2E2),
                            iconColor = Color(0xFFEF4444)
                        )
                    }
                }

                // Promotional Banner
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF141118), RoundedCornerShape(9999.dp))
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "✨", fontSize = 18.sp)
                        Text(
                            text = "Your insight is ready",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(9999.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text(
                            text = "Get Pro >",
                            color = TextDark,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Transactions Section
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Transactions",
                            color = TextDark,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "See All",
                            color = Primary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        TransactionItem(
                            icon = Icons.Default.Payments,
                            title = "Cash, EUR",
                            date = "Today, 10:42 AM",
                            amount = "-354.25$",
                            iconBgColor = Color(0xFFFFEDD5),
                            iconColor = Color(0xFFF97316)
                        )
                        TransactionItem(
                            icon = Icons.Default.LocalCafe,
                            title = "Cafes",
                            date = "Yesterday, 4:20 PM",
                            amount = "-12.49$",
                            iconBgColor = Color(0xFFF3E8FF),
                            iconColor = Primary
                        )
                    }
                }
            }
        }

        // Bottom Navigation (Fixed)
        DashboardBottomNavBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            onAddClick = onAddClick,
            onProfileClick = onProfileClick,
            onAnalyticsClick = onAnalyticsClick
        )
    }
}

@Composable
fun SummaryCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    title: String,
    amount: String,
    iconBgColor: Color,
    iconColor: Color
) {
    Column(
        modifier = modifier
            .background(Color.White, RoundedCornerShape(24.dp))
            .border(1.dp, Color.White.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(iconBgColor)
                .wrapContentSize(Alignment.Center)
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = iconColor)
        }
        Column {
            Text(
                text = title.uppercase(),
                color = Gray500,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.1.sp
            )
            Text(
                text = amount,
                color = TextDark,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TransactionItem(icon: ImageVector, title: String, date: String, amount: String, iconBgColor: Color, iconColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(iconBgColor)
                    .wrapContentSize(Alignment.Center)
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconColor)
            }
            Column {
                Text(
                    text = title,
                    color = TextDark,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = date,
                    color = Gray400,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
        Text(
            text = amount,
            color = Color(0xFFEF4444),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun DashboardBottomNavBar(
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onAnalyticsClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp))
            .padding(bottom = 24.dp, top = 12.dp, start = 24.dp, end = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            DashboardNavButton(icon = Icons.Default.Home, label = "Home", active = true)
            DashboardNavButton(icon = Icons.Default.PieChart, label = "Analytics", onClick = onAnalyticsClick)

            // Add Button (Floating-like)
            Box(
                modifier = Modifier
                    .offset(y = (-20).dp)
                    .size(56.dp)
                    .shadow(elevation = 8.dp, shape = CircleShape)
                    .clip(CircleShape)
                    .background(Primary)
                    .clickable(onClick = onAddClick)
                    .wrapContentSize(Alignment.Center)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(32.dp))
            }

            DashboardNavButton(icon = Icons.Default.CreditCard, label = "Cards")
            DashboardNavButton(icon = Icons.Default.Person, label = "Profile", onClick = onProfileClick)
        }
    }
}

@Composable
fun DashboardNavButton(icon: ImageVector, label: String, active: Boolean = false, onClick: () -> Unit = {}) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .padding(bottom = 4.dp)
            .clickable(onClick = onClick)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (active) Primary else Gray400,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            color = if (active) Primary else Gray400,
            fontSize = 10.sp,
            fontWeight = if (active) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FinancialDashboardScreenPreview() {
    ExpenseManagerTheme {
        FinancialDashboardScreen()
    }
}
