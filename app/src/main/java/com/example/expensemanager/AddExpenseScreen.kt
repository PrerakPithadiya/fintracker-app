package com.example.expensemanager

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Notes
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensemanager.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(onCancel: () -> Unit = {}) {
    var amount by remember { mutableStateOf("0.00") }
    var selectedCategory by remember { mutableStateOf("Food") }
    var note by remember { mutableStateOf("") }
    var paymentMethod by remember { mutableStateOf("Select payment method") }
    var customCategories by remember { mutableStateOf(listOf<String>()) }
    var showAddCategoryDialog by remember { mutableStateOf(false) }
    var newCategoryName by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf("2024-07-26") } // Default to a value
    var showDatePicker by remember { mutableStateOf(false) }
    var showPaymentPicker by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Add Expense", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                navigationIcon = {
                    TextButton(onClick = onCancel) {
                        Text("Cancel", color = Primary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White.copy(alpha = 0.8f),
                ),
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Button(
                    onClick = { /* Save action */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    shape = CircleShape
                ) {
                    Text("Save Expense", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        },
        containerColor = BackgroundLight
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Amount Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("$", color = Primary, fontSize = 36.sp, fontWeight = FontWeight.ExtraBold)
                    BasicTextField(
                        value = amount,
                        onValueChange = { amount = it },
                        textStyle = TextStyle(
                            fontSize = 60.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            color = TextDark
                        ),
                        cursorBrush = SolidColor(Primary),
                        modifier = Modifier.width(IntrinsicSize.Min)
                    )
                }
                Text(
                    "Enter Amount",
                    color = Gray500,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // Category Section
            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Text(
                    "Category",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                val defaultCategories = listOf(
                    CategoryItemData("Food", Icons.Default.Restaurant),
                    CategoryItemData("Transport", Icons.Default.DirectionsCar),
                    CategoryItemData("Shopping", Icons.Default.ShoppingBag),
                    CategoryItemData("Health", Icons.Default.MedicalServices),
                    CategoryItemData("Bills", Icons.Default.Payments),
                    CategoryItemData("Fun", Icons.Default.Celebration),
                    CategoryItemData("Travel", Icons.Default.Flight)
                )

                val allCategories = defaultCategories + customCategories.map {
                    CategoryItemData(it, Icons.Default.Category)
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier.height(200.dp), // Adjust height as needed
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(allCategories) {
                        CategoryIcon(
                            data = it,
                            isSelected = selectedCategory == it.name,
                            onClick = { selectedCategory = it.name }
                        )
                    }
                    item {
                        AddCategoryButton { showAddCategoryDialog = true }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Form Details Section
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Date Field
                FormField(
                    icon = Icons.Outlined.CalendarMonth,
                    label = "Date",
                    value = selectedDate,
                    trailingIcon = Icons.Default.Event,
                    onClick = { showDatePicker = true } 
                )

                // Payment Method Field
                FormField(
                    icon = Icons.Outlined.Wallet,
                    label = "Payment Method",
                    value = paymentMethod,
                    trailingIcon = Icons.Default.ChevronRight,
                    onClick = { showPaymentPicker = true }
                )

                // Notes Field
                NotesField(note = note, onNoteChange = { note = it })
            }

            Spacer(modifier = Modifier.height(120.dp))

        }
    }

    if (showAddCategoryDialog) {
        AlertDialog(
            onDismissRequest = { showAddCategoryDialog = false },
            title = { Text("Create New Category") },
            text = {
                TextField(
                    value = newCategoryName,
                    onValueChange = { newCategoryName = it },
                    placeholder = { Text("e.g., Groceries") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (newCategoryName.isNotBlank()) {
                            customCategories = customCategories + newCategoryName
                            selectedCategory = newCategoryName
                            showAddCategoryDialog = false
                            newCategoryName = ""
                        }
                    }
                ) {
                    Text("Create")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddCategoryDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showPaymentPicker) {
        PaymentPicker(
            onDismiss = { showPaymentPicker = false },
            onPaymentMethodSelected = {
                paymentMethod = it
                showPaymentPicker = false
            }
        )
    }
}

data class CategoryItemData(val name: String, val icon: ImageVector)

@Composable
fun CategoryIcon(data: CategoryItemData, isSelected: Boolean, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(if (isSelected) Primary else Color.White)
                .border(1.dp, if(isSelected) Color.Transparent else BorderGray, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = data.icon,
                contentDescription = data.name,
                tint = if (isSelected) Color.White else TextDark,
                modifier = Modifier.size(28.dp)
            )
        }
        Text(
            text = data.name,
            fontSize = 11.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Primary else TextDark.copy(alpha = 0.7f),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun AddCategoryButton(onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(2.dp, BorderGray, CircleShape), // Dashed border is not directly supported
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add new category",
                tint = Primary,
                modifier = Modifier.size(32.dp)
            )
        }
        Text(
            text = "New",
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = Primary
        )
    }
}


@Composable
fun FormField(
    icon: ImageVector,
    label: String,
    value: String,
    trailingIcon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, BorderGray, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Icon(icon, contentDescription = null, tint = Primary.copy(alpha = 0.8f))
            Column {
                Text(
                    label.uppercase(),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = Gray500
                )
                Text(value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
            }
        }
        Icon(trailingIcon, contentDescription = null, tint = Primary)
    }
}

@Composable
fun NotesField(note: String, onNoteChange: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, BorderGray, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Icon(
                Icons.AutoMirrored.Outlined.Notes, contentDescription = null,
                tint = Primary.copy(alpha = 0.8f)
            )
            Text(
                "NOTES",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = Gray500
            )
        }
        BasicTextField(
            value = note,
            onValueChange = onNoteChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
            textStyle = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium, color = TextDark),
            decorationBox = {
                if (note.isEmpty()) {
                    Text("What was this for?", color = Gray400.copy(alpha = 0.7f), fontSize = 16.sp)
                }
                it()
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentPicker(onDismiss: () -> Unit, onPaymentMethodSelected: (String) -> Unit) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Payment Method", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Close")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            val paymentMethods = listOf(
                "Credit Card" to Icons.Default.CreditCard,
                "Cash" to Icons.Default.Payments,
                "Bank Transfer" to Icons.Default.AccountBalance,
                "UPI" to Icons.Default.QrCode
            )

            LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                items(paymentMethods) { (method, icon) ->
                    PaymentMethodItem(method, icon, onPaymentMethodSelected)
                }
            }
            Text(
                "Tip: this will be saved as your preferred payment method.",
                fontSize = 12.sp,
                color = Gray500,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Composable
fun PaymentMethodItem(method: String, icon: ImageVector, onPaymentMethodSelected: (String) -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .clickable { onPaymentMethodSelected(method) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BackgroundLight),
        border = BorderStroke(1.dp, BorderGray)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = method, tint = Primary, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(method, fontWeight = FontWeight.SemiBold)
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AddExpenseScreenPreview() {
    ExpenseManagerTheme {
        AddExpenseScreen()
    }
}
