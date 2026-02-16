package com.example.expensemanager

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.expensemanager.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonalInformationScreen(onBack: () -> Unit = {}) {
    var fullName by remember { mutableStateOf(UserPreferencesManager.getFullName()) }
    var displayName by remember { mutableStateOf(UserPreferencesManager.getDisplayName()) }
    var email by remember { mutableStateOf(UserPreferencesManager.getEmail()) }
    var phone by remember { mutableStateOf(UserPreferencesManager.getPhone()) }
    var address by remember { mutableStateOf(UserPreferencesManager.getAddress()) }
    var selectedLanguage by remember { mutableStateOf(UserPreferencesManager.getLanguage()) }
    var showLanguageDropdown by remember { mutableStateOf(false) }

    val languages = listOf(
        "English (US)",
        "English (UK)",
        "Spanish (España)",
        "Spanish (México)",
        "French",
        "German",
        "Italian",
        "Portuguese",
        "Japanese",
        "Mandarin Chinese"
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Personal Information",
                        style = TextStyle(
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
                            tint = TextDark,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                ),
                modifier = Modifier.border(0.dp, Color(0xFFF3F4F6), RoundedCornerShape(0.dp))
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Button(
                    onClick = {
                        UserPreferencesManager.saveUserData(
                            fullName = fullName,
                            displayName = displayName,
                            email = email,
                            phone = phone,
                            address = address,
                            language = selectedLanguage
                        )
                        onBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    shape = RoundedCornerShape(999.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(20.dp))
                        Text(
                            "Save Changes",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        },
        containerColor = Color.White
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 100.dp)
        ) {
            // Profile Photo Section - Avatar Only
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(128.dp)
                        .clip(CircleShape)
                        .background(Primary.copy(alpha = 0.1f))
                        .border(4.dp, Primary.copy(alpha = 0.1f), CircleShape)
                ) {
                    AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuA_6cRBjentZkL-l4aIl1_m2o2i5ZAnNubxtVNc_e7lITJ4y5Njt3Cx2LZH-N2qzSnjO9iv-zFcEgbLDgmkLUy6JGqK6ewhGVIMRzJZDhDuYM8E1QZYhljAb6fH-EgEX8FgNlnm2Ast9gFng1zre-3TlETYL6xPY6cKgo4Xm30hko9Rri6HjflHshx13uS2A3uACuh0cVOGgZLb8xZjCtSTMVZG-r3MLcXezr8bq1gG4loInCvxPAv_MPG8K1PVwIo6B6Ri0hUrLho",
                        contentDescription = "User Profile",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            // Form Sections
            Column(
                modifier = Modifier.padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                // Identity
                InfoSection(title = "Identity") {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        CustomInputField(label = "Full Name", value = fullName, onValueChange = { fullName = it })
                        CustomInputField(label = "Display Name", value = displayName, onValueChange = { displayName = it })
                    }
                }

                // Contact Details
                InfoSection(title = "Contact Details") {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        CustomInputField(label = "Email Address", value = email, onValueChange = { email = it })
                        CustomInputField(label = "Phone Number", value = phone, onValueChange = { phone = it })
                    }
                }

                // Address - Text Input Field
                InfoSection(title = "Address") {
                    CustomInputField(label = "Address", value = address, onValueChange = { address = it })
                }

                // Language Preferences - Dropdown
                InfoSection(title = "Communication Preferences") {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                "App Language",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF374151),
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )
                            Box {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(56.dp)
                                        .background(BackgroundLight, RoundedCornerShape(999.dp))
                                        .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(999.dp))
                                        .clickable { showLanguageDropdown = !showLanguageDropdown }
                                        .padding(horizontal = 20.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(selectedLanguage, fontSize = 16.sp, color = TextDark)
                                    Icon(Icons.Default.ExpandMore, contentDescription = null, tint = Gray400)
                                }

                                DropdownMenu(
                                    expanded = showLanguageDropdown,
                                    onDismissRequest = { showLanguageDropdown = false },
                                    modifier = Modifier.fillMaxWidth(0.9f)
                                ) {
                                    languages.forEach { language ->
                                        DropdownMenuItem(
                                            text = { Text(language) },
                                            onClick = {
                                                selectedLanguage = language
                                                showLanguageDropdown = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoSection(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            title.uppercase(),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Gray500,
            letterSpacing = 1.sp
        )
        content()
    }
}

@Composable
fun CustomInputField(label: String, value: String, onValueChange: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF374151), modifier = Modifier.padding(horizontal = 4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(BackgroundLight, RoundedCornerShape(999.dp))
                .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(999.dp))
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = TextStyle(fontSize = 16.sp, color = TextDark),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PersonalInformationScreenPreview() {
    ExpenseManagerTheme {
        PersonalInformationScreen()
    }
}
