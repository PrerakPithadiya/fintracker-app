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
import androidx.compose.material.icons.outlined.*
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
fun ProfileScreen(
    onBack: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onAddClick: () -> Unit = {},
    onPersonalInfoClick: () -> Unit = {},
    onBankAccountsClick: () -> Unit = {},
    onSecuritySettingsClick: () -> Unit = {},
    onNotificationPreferencesClick: () -> Unit = {},
    onAppThemeClick: () -> Unit = {}
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundLight)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 100.dp)
        ) {
            // Header Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(Primary, Color(0xFF8f2bf6), Color(0xFF5e0ca8))
                        ),
                        shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
                    )
                    .padding(horizontal = 24.dp, vertical = 48.dp)
                    .shadow(elevation = 8.dp, shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.1f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        text = "Profile",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.size(40.dp))
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Profile Image and Info
                Box(contentAlignment = Alignment.BottomEnd) {
                    Box(
                        modifier = Modifier
                            .size(112.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                            .border(4.dp, Color.White.copy(alpha = 0.3f), CircleShape)
                            .padding(4.dp)
                    ) {
                        AsyncImage(
                            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuD8DUJXm0_I570EzoKxU1NSPzlaM_lJVy2-95crVN63Gnn98jRGaa5oC-_ruJ4JzYRlQhRmViy0fRwokEbbjrbGhUuc-QNgFqfFyhqX9aD5fVgPKcoptgHL-Rd7qZAZsJzRTdFd8jAzxrKRu0wyO_bLeQr0VsW1cJWwgU6Ih0KxyH7yOJ2I18ZvKhpRqeVCA4RVvxyV-hb-5ANO5kmpL1BJy9pprNa8nUtFXIW0ZsRs2evi41dj9EV8tUqHNA7KLI4M-QUwomMCk-8",
                            contentDescription = "Alex Johnson",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .border(2.dp, Color(0xFF8f2bf6), CircleShape)
                            .clickable { /* Edit */ },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit",
                            tint = Primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Text(
                    text = UserPreferencesManager.getFullName(),
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(top = 16.dp)
                )
                Text(
                    text = UserPreferencesManager.getEmail(),
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            // Profile Options
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .offset(y = (-32).dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Section 1
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column {
                        ProfileOptionItem(
                            icon = Icons.Default.Person,
                            title = "Personal Information",
                            iconColor = Primary,
                            iconBg = Color(0xFFF3E8FF),
                            onClick = onPersonalInfoClick
                        )
                        Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF3F4F6))
                        ProfileOptionItem(
                            icon = Icons.Default.AccountBalance,
                            title = "Linked Bank Accounts",
                            iconColor = Color(0xFF3B82F6),
                            iconBg = Color(0xFFEFF6FF),
                            onClick = onBankAccountsClick
                        )
                        Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF3F4F6))
                        ProfileOptionItem(
                            icon = Icons.Default.Security,
                            title = "Security Settings",
                            iconColor = Color(0xFF22C55E),
                            iconBg = Color(0xFFF0FDF4),
                            onClick = onSecuritySettingsClick
                        )
                    }
                }

                // Section 2
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column {
                        ProfileOptionItem(
                            icon = Icons.Default.Notifications,
                            title = "Notification Preferences",
                            iconColor = Color(0xFFF97316),
                            iconBg = Color(0xFFFFF7ED),
                            onClick = onNotificationPreferencesClick
                        )
                        Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF3F4F6))
                        ProfileOptionItem(
                            icon = Icons.Default.Palette,
                            title = "App Theme",
                            subtitle = "System",
                            iconColor = Color(0xFFEC4899),
                            iconBg = Color(0xFFFDF2F8),
                            onClick = onAppThemeClick
                        )
                    }
                }

                // Logout Button
                Button(
                    onClick = { /* Logout */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFEF2F2)),
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = null,
                            tint = Color(0xFFEF4444),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Log Out",
                            color = Color(0xFFEF4444),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }

        // Bottom Navigation
        ProfileBottomNavBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            activeTab = "Profile",
            onHomeClick = onHomeClick,
            onAddClick = onAddClick
        )
    }
}

@Composable
fun ProfileOptionItem(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    iconColor: Color,
    iconBg: Color,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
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
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextDark
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gray400,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Gray400,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun ProfileBottomNavBar(
    modifier: Modifier = Modifier,
    activeTab: String = "Home",
    onHomeClick: () -> Unit = {},
    onAddClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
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
            ProfileNavButton(
                icon = Icons.Default.Home,
                label = "Home",
                active = activeTab == "Home",
                onClick = onHomeClick
            )
            ProfileNavButton(
                icon = Icons.Default.PieChart,
                label = "Analytics",
                active = activeTab == "Analytics"
            )
            
            // Add Button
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

            ProfileNavButton(
                icon = Icons.Default.CreditCard,
                label = "Cards",
                active = activeTab == "Cards"
            )
            ProfileNavButton(
                icon = Icons.Default.Person,
                label = "Profile",
                active = activeTab == "Profile",
                onClick = onProfileClick
            )
        }
    }
}

@Composable
fun ProfileNavButton(icon: ImageVector, label: String, active: Boolean = false, onClick: () -> Unit = {}) {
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
fun ProfileScreenPreview() {
    ExpenseManagerTheme {
        ProfileScreen()
    }
}
