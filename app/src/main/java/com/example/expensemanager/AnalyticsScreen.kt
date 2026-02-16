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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import com.example.expensemanager.ui.theme.*
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AnalyticsScreen(
    onBack: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onAddClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("expense") }
    val scrollState = rememberScrollState()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundLight)
                .verticalScroll(scrollState)
                .padding(bottom = 100.dp)
        ) {
            // Status Bar Spacer
            Spacer(modifier = Modifier.height(48.dp))

            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .shadow(elevation = 4.dp, shape = CircleShape),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    ),
                    shape = CircleShape
                ) {
                    Icon(
                        imageVector = Icons.Default.ChevronLeft,
                        contentDescription = "Back",
                        tint = Gray600,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Analytics",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "October 2023",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Gray500
                    )
                }

                Button(
                    onClick = {},
                    modifier = Modifier
                        .size(40.dp)
                        .shadow(elevation = 4.dp, shape = CircleShape),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    ),
                    shape = CircleShape
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Calendar",
                        tint = Gray600,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // Segmented Control (Expense/Income)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
                    .background(Color(0xFFE2E8F0), RoundedCornerShape(50.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                SegmentButton(
                    label = "Expense",
                    isSelected = selectedTab == "expense",
                    onClick = { selectedTab = "expense" },
                    modifier = Modifier.weight(1f)
                )
                SegmentButton(
                    label = "Income",
                    isSelected = selectedTab == "income",
                    onClick = { selectedTab = "income" },
                    modifier = Modifier.weight(1f)
                )
            }

            // Chart Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    DonutChart(
                        modifier = Modifier
                            .size(200.dp),
                        segments = listOf(
                            DonutSegment(0.35f, Color(0xFFF97316)), // Food - Orange
                            DonutSegment(0.25f, Color(0xFF22C55E)), // Shopping - Green
                            DonutSegment(0.20f, Color(0xFF3B82F6)), // Transport - Blue
                            DonutSegment(0.20f, Primary)             // Others - Purple
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Spent",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Gray400,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "₹45,280",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.Black
                    )
                }
            }

            // Categories Section
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Categories",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "View All",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Primary,
                        modifier = Modifier.clickable {}
                    )
                }

                // Food & Drinks
                CategoryItem(
                    icon = Icons.Default.Restaurant,
                    iconBgColor = Color(0xFFFFE5E0),
                    iconTint = Color(0xFFF97316),
                    title = "Food & Drinks",
                    subtitle = "35% of total expenses",
                    amount = "₹15,848",
                    percentage = 0.35f,
                    barColor = Color(0xFFF97316)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Shopping
                CategoryItem(
                    icon = Icons.Default.ShoppingBag,
                    iconBgColor = Color(0xFFDFF1E6),
                    iconTint = Color(0xFF22C55E),
                    title = "Shopping",
                    subtitle = "25% of total expenses",
                    amount = "₹11,320",
                    percentage = 0.25f,
                    barColor = Color(0xFF22C55E)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Transport
                CategoryItem(
                    icon = Icons.Default.DirectionsCar,
                    iconBgColor = Color(0xFFDEF1FF),
                    iconTint = Color(0xFF3B82F6),
                    title = "Transport",
                    subtitle = "20% of total expenses",
                    amount = "₹9,056",
                    percentage = 0.20f,
                    barColor = Color(0xFF3B82F6)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Others
                CategoryItem(
                    icon = Icons.Default.MoreHoriz,
                    iconBgColor = Color(0xFFF3E8FF),
                    iconTint = Primary,
                    title = "Others",
                    subtitle = "20% of total expenses",
                    amount = "₹9,056",
                    percentage = 0.20f,
                    barColor = Primary
                )
            }
        }

        // Bottom Navigation Bar
        AnalyticsBottomNavBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            onHomeClick = onHomeClick,
            onAddClick = onAddClick,
            onProfileClick = onProfileClick
        )
    }
}

@Composable
private fun SegmentButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .padding(4.dp)
            .height(40.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Primary else Color.Transparent
        ),
        shape = RoundedCornerShape(50.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else Gray500
        )
    }
}

@Composable
private fun CategoryItem(
    icon: ImageVector,
    iconBgColor: Color,
    iconTint: Color,
    title: String,
    subtitle: String,
    amount: String,
    percentage: Float,
    barColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(iconBgColor, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = iconTint,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column {
                    Text(
                        text = title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Gray500
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = amount,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Box(
                    modifier = Modifier
                        .width(64.dp)
                        .height(6.dp)
                        .background(Color(0xFFF3F4F6), RoundedCornerShape(3.dp))
                        .clip(RoundedCornerShape(3.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(percentage)
                            .background(barColor)
                    )
                }
            }
        }
    }
}

@Composable
private fun DonutChart(
    modifier: Modifier = Modifier,
    segments: List<DonutSegment>
) {
    Canvas(modifier = modifier) {
        val radius = size.minDimension / 2
        val cx = size.width / 2
        val cy = size.height / 2
        val strokeWidth = 48f

        var startAngle = -90f

        for (segment in segments) {
            val sweepAngle = segment.percentage * 360f

            drawArc(
                color = segment.color,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = false,
                topLeft = Offset(
                    cx - radius,
                    cy - radius
                ),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            startAngle += sweepAngle
        }
    }
}

data class DonutSegment(val percentage: Float, val color: Color)

@Composable
private fun AnalyticsBottomNavBar(
    modifier: Modifier = Modifier,
    onHomeClick: () -> Unit = {},
    onAddClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Color.White.copy(alpha = 0.8f)
            )
            .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp))
            .padding(bottom = 32.dp, top = 12.dp, start = 32.dp, end = 32.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            AnalyticsNavButton(
                icon = Icons.Default.Home,
                label = "Home",
                active = false,
                onClick = onHomeClick
            )
            AnalyticsNavButton(
                icon = Icons.Default.PieChart,
                label = "Analytics",
                active = true
            )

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
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }

            AnalyticsNavButton(
                icon = Icons.Default.CreditCard,
                label = "Cards",
                active = false
            )
            AnalyticsNavButton(
                icon = Icons.Default.Person,
                label = "Profile",
                active = false,
                onClick = onProfileClick
            )
        }
    }

    // iOS Home Indicator
    Box(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .padding(bottom = 6.dp)
            .width(128.dp)
            .height(4.dp)
            .background(Color(0xFFD1D5DB), RoundedCornerShape(2.dp))
    )
}

@Composable
private fun AnalyticsNavButton(
    icon: ImageVector,
    label: String,
    active: Boolean = false,
    onClick: () -> Unit = {}
) {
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








