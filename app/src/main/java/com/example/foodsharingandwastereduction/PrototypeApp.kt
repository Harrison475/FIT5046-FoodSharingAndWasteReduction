@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.foodsharingandwastereduction

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private enum class PrototypeScreen(
    val title: String,
    val showBottomBar: Boolean = false,
    val shortLabel: String = "",
    val navLabel: String = ""
) {
    Splash("Welcome"),
    Login("Sign In"),
    SignUp("Create Account"),
    ProfileSetup("Profile Setup"),
    Home("Home Dashboard", true, "H", "Home"),
    Inventory("Inventory", true, "I", "Inventory"),
    AddFood("Add or Edit Food"),
    FoodDetail("Food Detail"),
    Share("Share Food", true, "S", "Share"),
    Map("Donation Map", true, "M", "Map"),
    Reminders("Reminder Centre"),
    Profile("Profile", true, "P", "Profile")
}

private data class FoodItem(
    val id: Int,
    val name: String,
    val category: String,
    val storage: String,
    val expiry: String,
    val risk: String,
    val freshness: Float,
    val shareReady: Boolean,
    val note: String
)

private data class ReminderItem(
    val title: String,
    val timeText: String,
    val severity: String,
    val actionText: String
)

private data class DonationSpot(
    val name: String,
    val distance: String,
    val accepts: String
)

private val mockFoodItems = listOf(
    FoodItem(
        id = 1,
        name = "Vegetable Curry",
        category = "Cooked Meal",
        storage = "Fridge",
        expiry = "24 Apr 2026",
        risk = "High Risk",
        freshness = 0.88f,
        shareReady = true,
        note = "Opened yesterday and should be shared tonight."
    ),
    FoodItem(
        id = 2,
        name = "Greek Yogurt",
        category = "Dairy",
        storage = "Fridge",
        expiry = "25 Apr 2026",
        risk = "Medium Risk",
        freshness = 0.62f,
        shareReady = false,
        note = "Good for breakfast but close to expiry."
    ),
    FoodItem(
        id = 3,
        name = "Brown Rice",
        category = "Grain",
        storage = "Pantry",
        expiry = "02 May 2026",
        risk = "Low Risk",
        freshness = 0.24f,
        shareReady = false,
        note = "Stable pantry item with plenty of time left."
    ),
    FoodItem(
        id = 4,
        name = "Fresh Spinach",
        category = "Vegetable",
        storage = "Fridge",
        expiry = "24 Apr 2026",
        risk = "High Risk",
        freshness = 0.79f,
        shareReady = true,
        note = "Donate or cook within the next 24 hours."
    )
)

private val mockReminders = listOf(
    ReminderItem(
        title = "Vegetable Curry expires tonight",
        timeText = "Today, 7:00 PM",
        severity = "Urgent",
        actionText = "Share or consume"
    ),
    ReminderItem(
        title = "Spinach freshness dropping",
        timeText = "Today, 5:30 PM",
        severity = "High",
        actionText = "Cook soon"
    ),
    ReminderItem(
        title = "Donation trip reminder",
        timeText = "Tomorrow, 10:00 AM",
        severity = "Normal",
        actionText = "Visit nearby pantry"
    )
)

private val mockDonationSpots = listOf(
    DonationSpot("Clayton Community Pantry", "1.2 km", "Meals, vegetables, dairy"),
    DonationSpot("Monash Student Food Hub", "2.6 km", "Packaged food, fruit"),
    DonationSpot("Oakleigh Neighbourhood Kitchen", "4.0 km", "Cooked meals, bread")
)

@Composable
fun FoodWastePrototypeApp() {
    val bottomTabs = listOf(
        PrototypeScreen.Home,
        PrototypeScreen.Inventory,
        PrototypeScreen.Share,
        PrototypeScreen.Map,
        PrototypeScreen.Profile
    )
    val rootScreens = setOf(
        PrototypeScreen.Splash,
        PrototypeScreen.Login,
        PrototypeScreen.Home,
        PrototypeScreen.Inventory,
        PrototypeScreen.Share,
        PrototypeScreen.Map,
        PrototypeScreen.Profile
    )

    var currentScreen by rememberSaveable { mutableStateOf(PrototypeScreen.Splash) }
    val history = remember { mutableStateListOf<PrototypeScreen>() }
    var selectedFoodId by rememberSaveable { mutableIntStateOf(mockFoodItems.first().id) }
    val selectedFood = mockFoodItems.firstOrNull { it.id == selectedFoodId } ?: mockFoodItems.first()

    fun openScreen(screen: PrototypeScreen, addToHistory: Boolean = true) {
        if (screen == currentScreen) return
        if (addToHistory) history.add(currentScreen)
        currentScreen = screen
    }

    fun openTab(screen: PrototypeScreen) {
        history.clear()
        currentScreen = screen
    }

    fun openFoodDetail(item: FoodItem) {
        selectedFoodId = item.id
        openScreen(PrototypeScreen.FoodDetail)
    }

    fun logout() {
        history.clear()
        currentScreen = PrototypeScreen.Login
    }

    fun goBack() {
        currentScreen = if (history.isNotEmpty()) {
            history.removeAt(history.lastIndex)
        } else {
            PrototypeScreen.Login
        }
    }

    Scaffold(
        topBar = {
            if (currentScreen != PrototypeScreen.Splash) {
                PrototypeTopBar(
                    screen = currentScreen,
                    showBack = currentScreen !in rootScreens,
                    onBack = ::goBack,
                    onOpenReminders = { openScreen(PrototypeScreen.Reminders) },
                    onEditProfile = { openScreen(PrototypeScreen.ProfileSetup) }
                )
            }
        },
        bottomBar = {
            if (currentScreen.showBottomBar) {
                PrototypeBottomBar(
                    currentScreen = currentScreen,
                    tabs = bottomTabs,
                    onSelect = ::openTab
                )
            }
        },
        floatingActionButton = {
            if (currentScreen == PrototypeScreen.Inventory) {
                ExtendedFloatingActionButton(
                    onClick = { openScreen(PrototypeScreen.AddFood) }
                ) {
                    Text("Add Item")
                }
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            when (currentScreen) {
                PrototypeScreen.Splash -> SplashScreen(
                    onStart = { openScreen(PrototypeScreen.Login, addToHistory = false) }
                )
                PrototypeScreen.Login -> LoginScreen(
                    onLogin = { openScreen(PrototypeScreen.Home, addToHistory = false) },
                    onCreateAccount = { openScreen(PrototypeScreen.SignUp) }
                )
                PrototypeScreen.SignUp -> SignUpScreen(
                    onContinue = { openScreen(PrototypeScreen.ProfileSetup) }
                )
                PrototypeScreen.ProfileSetup -> ProfileSetupScreen(
                    onComplete = { openScreen(PrototypeScreen.Home, addToHistory = false) }
                )
                PrototypeScreen.Home -> HomeDashboardScreen(
                    onOpenInventory = { openScreen(PrototypeScreen.Inventory, addToHistory = false) },
                    onOpenShare = { openScreen(PrototypeScreen.Share, addToHistory = false) },
                    onOpenMap = { openScreen(PrototypeScreen.Map, addToHistory = false) },
                    onOpenReminders = { openScreen(PrototypeScreen.Reminders) },
                    onOpenFoodDetail = { openFoodDetail(it) }
                )
                PrototypeScreen.Inventory -> InventoryScreen(
                    items = mockFoodItems,
                    onOpenFood = ::openFoodDetail,
                    onEditItem = { openScreen(PrototypeScreen.AddFood) },
                    onShareItem = { openScreen(PrototypeScreen.Share, addToHistory = false) }
                )
                PrototypeScreen.AddFood -> AddEditFoodScreen(
                    onSave = { openScreen(PrototypeScreen.Inventory, addToHistory = false) }
                )
                PrototypeScreen.FoodDetail -> FoodDetailScreen(
                    item = selectedFood,
                    onEdit = { openScreen(PrototypeScreen.AddFood) },
                    onShare = { openScreen(PrototypeScreen.Share, addToHistory = false) },
                    onOpenMap = { openScreen(PrototypeScreen.Map, addToHistory = false) }
                )
                PrototypeScreen.Share -> ShareFoodScreen(
                    onPublish = { openScreen(PrototypeScreen.Home, addToHistory = false) }
                )
                PrototypeScreen.Map -> DonationMapScreen(
                    spots = mockDonationSpots,
                    onOpenShare = { openScreen(PrototypeScreen.Share, addToHistory = false) }
                )
                PrototypeScreen.Reminders -> ReminderCentreScreen(
                    reminders = mockReminders,
                    onOpenFood = { openFoodDetail(selectedFood) }
                )
                PrototypeScreen.Profile -> ProfileScreen(
                    onOpenSetup = { openScreen(PrototypeScreen.ProfileSetup) },
                    onLogout = ::logout
                )
            }
        }
    }
}

@Composable
private fun PrototypeTopBar(
    screen: PrototypeScreen,
    showBack: Boolean,
    onBack: () -> Unit,
    onOpenReminders: () -> Unit,
    onEditProfile: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = screen.title,
                fontWeight = FontWeight.SemiBold
            )
        },
        navigationIcon = {
            if (showBack) {
                TextButton(onClick = onBack) {
                    Text("Back")
                }
            }
        },
        actions = {
            when (screen) {
                PrototypeScreen.Home,
                PrototypeScreen.Inventory,
                PrototypeScreen.Share,
                PrototypeScreen.Map -> {
                    TextButton(onClick = onOpenReminders) {
                        Text("Alerts")
                    }
                }
                PrototypeScreen.Profile -> {
                    TextButton(onClick = onEditProfile) {
                        Text("Edit")
                    }
                }
                else -> Unit
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}

@Composable
private fun PrototypeBottomBar(
    currentScreen: PrototypeScreen,
    tabs: List<PrototypeScreen>,
    onSelect: (PrototypeScreen) -> Unit
) {
    NavigationBar {
        tabs.forEach { screen ->
            NavigationBarItem(
                selected = currentScreen == screen,
                onClick = { onSelect(screen) },
                icon = {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(
                                if (currentScreen == screen) {
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                                } else {
                                    Color.Transparent
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = screen.shortLabel,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                label = { Text(screen.navLabel) }
            )
        }
    }
}

@Composable
private fun SplashScreen(onStart: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFF3FAF3),
                        Color(0xFFE5F2E2),
                        Color(0xFFFDF6E4)
                    )
                )
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        ElevatedCard(
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PillText("SDG 2 Prototype")
                Text(
                    text = "Food Sharing and Waste Reduction",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Track food freshness, share surplus meals, and find nearby donation spots with a clean Compose prototype.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
                LinearProgressIndicator(
                    progress = 0.82f,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FilledTonalButton(
                        onClick = onStart,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Start Prototype")
                    }
                    OutlinedButton(
                        onClick = onStart,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("View Screens")
                    }
                }
                Text(
                    text = "Prototype only: layout and navigation flow are ready, functional features come next.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun LoginScreen(
    onLogin: () -> Unit,
    onCreateAccount: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("alex@student.monash.edu") }
    var password by rememberSaveable { mutableStateOf("GreenFood2026") }

    ScreenList {
        item {
            SectionCard(
                title = "Welcome Back",
                subtitle = "Sign in to review expiring items, donation suggestions, and freshness alerts."
            ) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation()
                )
                PasswordGuidelineCard()
                Button(
                    onClick = onLogin,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Sign In")
                }
                TextButton(
                    onClick = onCreateAccount,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Create a new account")
                }
            }
        }
        item {
            PrototypeNoteCard(
                text = "This login screen demonstrates password guidance, labeled inputs, and a clear primary action for your report screenshots."
            )
        }
    }
}

@Composable
private fun SignUpScreen(onContinue: () -> Unit) {
    var fullName by rememberSaveable { mutableStateOf("Alex Chen") }
    var email by rememberSaveable { mutableStateOf("alex@student.monash.edu") }
    var password by rememberSaveable { mutableStateOf("GreenFood2026") }
    var confirmPassword by rememberSaveable { mutableStateOf("GreenFood2026") }
    var acceptedTerms by rememberSaveable { mutableStateOf(true) }

    ScreenList {
        item {
            SectionCard(
                title = "Create Account",
                subtitle = "A simple sign-up flow for new users joining the food sharing community."
            ) {
                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Full name") }
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation()
                )
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Confirm password") },
                    visualTransformation = PasswordVisualTransformation()
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Checkbox(
                        checked = acceptedTerms,
                        onCheckedChange = { acceptedTerms = it }
                    )
                    Text(
                        text = "I agree to share only safe and clearly labelled food.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                PasswordGuidelineCard()
                Button(
                    onClick = onContinue,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Continue to profile setup")
                }
            }
        }
    }
}

@Composable
private fun ProfileSetupScreen(onComplete: () -> Unit) {
    var suburb by rememberSaveable { mutableStateOf("Clayton") }
    var donationRadius by rememberSaveable { mutableStateOf("5 km") }
    var reminderTiming by rememberSaveable { mutableStateOf("Same day alert") }
    var storageHabit by rememberSaveable { mutableStateOf("Mostly refrigerate cooked food") }
    var smartReminders by rememberSaveable { mutableStateOf(true) }
    var highRiskAlerts by rememberSaveable { mutableStateOf(true) }
    var locationAwareSuggestions by rememberSaveable { mutableStateOf(true) }
    var vegetarianPreference by rememberSaveable { mutableStateOf(false) }

    ScreenList {
        item {
            SectionCard(
                title = "Set Up Preferences",
                subtitle = "This form groups related settings into clear sections and uses helper text for easier completion."
            ) {
                Text(
                    text = "Setup completion",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
                LinearProgressIndicator(
                    progress = 0.68f,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = suburb,
                    onValueChange = { suburb = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Home suburb") },
                    supportingText = {
                        Text("Used later for nearby donation map suggestions.")
                    }
                )
                PrototypeDropdownField(
                    label = "Donation radius",
                    options = listOf("3 km", "5 km", "10 km"),
                    selectedOption = donationRadius,
                    onOptionSelected = { donationRadius = it }
                )
                PrototypeDropdownField(
                    label = "Reminder timing",
                    options = listOf("Same day alert", "1 day before", "2 days before"),
                    selectedOption = reminderTiming,
                    onOptionSelected = { reminderTiming = it }
                )
                PrototypeDropdownField(
                    label = "Storage habit",
                    options = listOf(
                        "Mostly refrigerate cooked food",
                        "Use pantry for dry food",
                        "Freeze leftovers often"
                    ),
                    selectedOption = storageHabit,
                    onOptionSelected = { storageHabit = it }
                )
            }
        }
        item {
            SectionCard(
                title = "Smart Preferences",
                subtitle = "Switches and checkboxes make the settings easy to scan and change."
            ) {
                ToggleRow(
                    title = "Smart reminders",
                    subtitle = "Enable freshness reminders based on context data.",
                    checked = smartReminders,
                    onCheckedChange = { smartReminders = it }
                )
                ToggleRow(
                    title = "High-risk alerts",
                    subtitle = "Highlight food items that need action soon.",
                    checked = highRiskAlerts,
                    onCheckedChange = { highRiskAlerts = it }
                )
                ToggleRow(
                    title = "Location-aware suggestions",
                    subtitle = "Show nearby donation points when surplus exists.",
                    checked = locationAwareSuggestions,
                    onCheckedChange = { locationAwareSuggestions = it }
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Checkbox(
                        checked = vegetarianPreference,
                        onCheckedChange = { vegetarianPreference = it }
                    )
                    Text("Prefer vegetarian sharing recommendations")
                }
                Button(
                    onClick = onComplete,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Finish setup")
                }
            }
        }
    }
}

@Composable
private fun HomeDashboardScreen(
    onOpenInventory: () -> Unit,
    onOpenShare: () -> Unit,
    onOpenMap: () -> Unit,
    onOpenReminders: () -> Unit,
    onOpenFoodDetail: (FoodItem) -> Unit
) {
    ScreenList {
        item {
            SectionCard(
                title = "Freshness Overview",
                subtitle = "Prototype dashboard summarising urgency, expiring items, and donation opportunities."
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DashboardStatCard(
                        modifier = Modifier.weight(1f),
                        title = "High-risk",
                        value = "2 items"
                    )
                    DashboardStatCard(
                        modifier = Modifier.weight(1f),
                        title = "Share-ready",
                        value = "2 listings"
                    )
                }
                ElevatedCard(
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        CircularProgressIndicator(progress = 0.74f)
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Freshness urgency",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text("74% of tracked food needs action within the next 2 days.")
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilledTonalButton(
                        onClick = onOpenInventory,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Open inventory")
                    }
                    FilledTonalButton(
                        onClick = onOpenReminders,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("View alerts")
                    }
                }
            }
        }
        item {
            SectionCard(
                title = "High Priority Items",
                subtitle = "Cards below can lead to the item detail screen."
            ) {
                mockFoodItems.take(2).forEach { item ->
                    FoodSummaryCard(
                        item = item,
                        onOpen = { onOpenFoodDetail(item) }
                    )
                }
            }
        }
        item {
            SectionCard(
                title = "Quick Actions",
                subtitle = "Match the main app goals: track, share, donate."
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilledTonalButton(
                        onClick = onOpenShare,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Share food")
                    }
                    OutlinedButton(
                        onClick = onOpenMap,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Donation map")
                    }
                }
            }
        }
    }
}

@Composable
private fun InventoryScreen(
    items: List<FoodItem>,
    onOpenFood: (FoodItem) -> Unit,
    onEditItem: () -> Unit,
    onShareItem: () -> Unit
) {
    var searchQuery by rememberSaveable { mutableStateOf("fridge food") }
    var categoryFilter by rememberSaveable { mutableStateOf("All categories") }

    ScreenList {
        item {
            SectionCard(
                title = "Search Inventory",
                subtitle = "This screen uses LazyColumn for the inventory list and an expanded dropdown for filtering."
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Search food items") }
                )
                PrototypeDropdownField(
                    label = "Category filter",
                    options = listOf("All categories", "Cooked Meal", "Dairy", "Vegetable", "Grain"),
                    selectedOption = categoryFilter,
                    onOptionSelected = { categoryFilter = it }
                )
                Text(
                    text = "Room database placeholder: later this list can load real stored items.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        items(items, key = { it.id }) { item ->
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenFood(item) },
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = item.name,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text("${item.category} • ${item.storage}")
                        }
                        PillText(item.risk)
                    }
                    Text(item.note)
                    LinearProgressIndicator(
                        progress = item.freshness,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text("Expiry date: ${item.expiry}")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        FilledTonalButton(
                            onClick = { onOpenFood(item) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Details")
                        }
                        OutlinedButton(
                            onClick = onEditItem,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Edit")
                        }
                        OutlinedButton(
                            onClick = onShareItem,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Share")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AddEditFoodScreen(onSave: () -> Unit) {
    var itemName by rememberSaveable { mutableStateOf("Vegetable Curry") }
    var category by rememberSaveable { mutableStateOf("Cooked Meal") }
    var storageMethod by rememberSaveable { mutableStateOf("Fridge") }
    var purchaseDate by rememberSaveable { mutableStateOf("22 Apr 2026") }
    var openedDate by rememberSaveable { mutableStateOf("23 Apr 2026") }
    var expiryDate by rememberSaveable { mutableStateOf("24 Apr 2026") }
    var opened by rememberSaveable { mutableStateOf(true) }
    var readyToShare by rememberSaveable { mutableStateOf(true) }
    var smartAlert by rememberSaveable { mutableStateOf(true) }
    var selectedAction by rememberSaveable { mutableStateOf("Share") }

    ScreenList {
        item {
            SectionCard(
                title = "Food Item Form",
                subtitle = "A reusable Add/Edit screen that demonstrates DatePicker, dropdown menus, checkboxes, switches, and radio buttons."
            ) {
                OutlinedTextField(
                    value = itemName,
                    onValueChange = { itemName = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Food item name") },
                    supportingText = {
                        Text("Use a clear item label such as Vegetable Curry or Greek Yogurt.")
                    }
                )
                PrototypeDropdownField(
                    label = "Food category",
                    options = listOf("Cooked Meal", "Vegetable", "Fruit", "Dairy", "Grain"),
                    selectedOption = category,
                    onOptionSelected = { category = it }
                )
                PrototypeDropdownField(
                    label = "Storage method",
                    options = listOf("Fridge", "Freezer", "Pantry"),
                    selectedOption = storageMethod,
                    onOptionSelected = { storageMethod = it }
                )
                PrototypeDateField(
                    label = "Purchase date",
                    dateText = purchaseDate,
                    onDateSelected = { purchaseDate = it }
                )
                PrototypeDateField(
                    label = "Opened date",
                    dateText = openedDate,
                    onDateSelected = { openedDate = it }
                )
                PrototypeDateField(
                    label = "Expiry date",
                    dateText = expiryDate,
                    onDateSelected = { expiryDate = it }
                )
            }
        }
        item {
            SectionCard(
                title = "Status and Suggested Action",
                subtitle = "These controls can later drive context-aware reminders and sharing logic."
            ) {
                CheckboxRow(
                    text = "Item has already been opened",
                    checked = opened,
                    onCheckedChange = { opened = it }
                )
                CheckboxRow(
                    text = "Ready to share with others",
                    checked = readyToShare,
                    onCheckedChange = { readyToShare = it }
                )
                ToggleRow(
                    title = "Enable smart freshness alert",
                    subtitle = "Later powered by context data and reminder scheduling.",
                    checked = smartAlert,
                    onCheckedChange = { smartAlert = it }
                )
                HorizontalDivider()
                Text(
                    text = "Suggested next action",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                RadioSelectionRow(
                    option = "Keep",
                    selectedOption = selectedAction,
                    onSelect = { selectedAction = "Keep" }
                )
                RadioSelectionRow(
                    option = "Share",
                    selectedOption = selectedAction,
                    onSelect = { selectedAction = "Share" }
                )
                RadioSelectionRow(
                    option = "Donate",
                    selectedOption = selectedAction,
                    onSelect = { selectedAction = "Donate" }
                )
                Button(
                    onClick = onSave,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save prototype item")
                }
            }
        }
    }
}

@Composable
private fun FoodDetailScreen(
    item: FoodItem,
    onEdit: () -> Unit,
    onShare: () -> Unit,
    onOpenMap: () -> Unit
) {
    ScreenList {
        item {
            SectionCard(
                title = item.name,
                subtitle = "${item.category} • ${item.storage}"
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item.risk,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    PillText(if (item.shareReady) "Share-ready" else "Keep")
                }
                LinearProgressIndicator(
                    progress = item.freshness,
                    modifier = Modifier.fillMaxWidth()
                )
                DetailValueRow("Expiry date", item.expiry)
                DetailValueRow("Storage", item.storage)
                DetailValueRow("Freshness note", item.note)
                Text(
                    text = "Prototype suggestion: ${if (item.shareReady) "Share or donate today" else "Use soon"}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilledTonalButton(
                        onClick = onEdit,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Edit item")
                    }
                    FilledTonalButton(
                        onClick = onShare,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Share surplus")
                    }
                }
                OutlinedButton(
                    onClick = onOpenMap,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Find nearby donation points")
                }
            }
        }
    }
}

@Composable
private fun ShareFoodScreen(onPublish: () -> Unit) {
    var listingTitle by rememberSaveable { mutableStateOf("Vegetable Curry - 2 portions") }
    var shareType by rememberSaveable { mutableStateOf("Cooked meal") }
    var availabilityDate by rememberSaveable { mutableStateOf("24 Apr 2026") }
    var vegetarian by rememberSaveable { mutableStateOf(true) }
    var notifyNearbyUsers by rememberSaveable { mutableStateOf(true) }
    var pickupOption by rememberSaveable { mutableStateOf("Pick up") }

    ScreenList {
        item {
            SectionCard(
                title = "Publish a Sharing Listing",
                subtitle = "This screen represents the surplus food sharing feature required by your proposal."
            ) {
                OutlinedTextField(
                    value = listingTitle,
                    onValueChange = { listingTitle = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Listing title") }
                )
                PrototypeDropdownField(
                    label = "Share type",
                    options = listOf("Cooked meal", "Unopened food", "Ingredients"),
                    selectedOption = shareType,
                    onOptionSelected = { shareType = it }
                )
                PrototypeDateField(
                    label = "Available until",
                    dateText = availabilityDate,
                    onDateSelected = { availabilityDate = it }
                )
                CheckboxRow(
                    text = "Vegetarian friendly",
                    checked = vegetarian,
                    onCheckedChange = { vegetarian = it }
                )
                ToggleRow(
                    title = "Notify nearby users",
                    subtitle = "Later this can be powered by Firebase and location context.",
                    checked = notifyNearbyUsers,
                    onCheckedChange = { notifyNearbyUsers = it }
                )
                Text(
                    text = "Pickup option",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                RadioSelectionRow(
                    option = "Pick up",
                    selectedOption = pickupOption,
                    onSelect = { pickupOption = "Pick up" }
                )
                RadioSelectionRow(
                    option = "Meet nearby",
                    selectedOption = pickupOption,
                    onSelect = { pickupOption = "Meet nearby" }
                )
                Button(
                    onClick = onPublish,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Publish prototype listing")
                }
            }
        }
    }
}

@Composable
private fun DonationMapScreen(
    spots: List<DonationSpot>,
    onOpenShare: () -> Unit
) {
    var suburbQuery by rememberSaveable { mutableStateOf("Clayton") }
    var locationAware by rememberSaveable { mutableStateOf(true) }

    ScreenList {
        item {
            SectionCard(
                title = "Nearby Donation Points",
                subtitle = "Map integration is represented with a visual placeholder and a searchable list of donation spots."
            ) {
                OutlinedTextField(
                    value = suburbQuery,
                    onValueChange = { suburbQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Search suburb or postcode") }
                )
                ToggleRow(
                    title = "Use location-aware suggestions",
                    subtitle = "Show donation points close to the user's current context.",
                    checked = locationAware,
                    onCheckedChange = { locationAware = it }
                )
                MockMapCard(spots = spots)
                FilledTonalButton(
                    onClick = onOpenShare,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Create sharing post instead")
                }
            }
        }
        items(spots, key = { it.name }) { spot ->
            DonationSpotCard(spot = spot)
        }
    }
}

@Composable
private fun ReminderCentreScreen(
    reminders: List<ReminderItem>,
    onOpenFood: () -> Unit
) {
    var smartReminders by rememberSaveable { mutableStateOf(true) }
    var highRiskAlerts by rememberSaveable { mutableStateOf(true) }

    ScreenList {
        item {
            SectionCard(
                title = "Reminder Settings",
                subtitle = "A central place for expiring food alerts and high-risk reminders."
            ) {
                ToggleRow(
                    title = "Smart reminders",
                    subtitle = "Enable tailored reminders for soon-to-expire items.",
                    checked = smartReminders,
                    onCheckedChange = { smartReminders = it }
                )
                ToggleRow(
                    title = "High-risk alerts",
                    subtitle = "Surface items that need urgent action.",
                    checked = highRiskAlerts,
                    onCheckedChange = { highRiskAlerts = it }
                )
            }
        }
        items(reminders, key = { it.title }) { reminder ->
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = reminder.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        PillText(reminder.severity)
                    }
                    Text(reminder.timeText)
                    Text("Suggested action: ${reminder.actionText}")
                    FilledTonalButton(
                        onClick = onOpenFood,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Open related item")
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileScreen(
    onOpenSetup: () -> Unit,
    onLogout: () -> Unit
) {
    var remindersEnabled by rememberSaveable { mutableStateOf(true) }
    var donationSuggestionsEnabled by rememberSaveable { mutableStateOf(true) }

    ScreenList {
        item {
            SectionCard(
                title = "Alex Chen",
                subtitle = "Student household • Clayton • Prototype profile and settings screen"
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "AC",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Preferences completed",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        LinearProgressIndicator(
                            progress = 1f,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                DetailValueRow("Donation radius", "5 km")
                DetailValueRow("Reminder timing", "Same day alert")
                DetailValueRow("Storage habit", "Mostly refrigerate cooked food")
                ToggleRow(
                    title = "Reminders enabled",
                    subtitle = "Keep alert cards visible on the dashboard.",
                    checked = remindersEnabled,
                    onCheckedChange = { remindersEnabled = it }
                )
                ToggleRow(
                    title = "Donation suggestions enabled",
                    subtitle = "Show nearby donation spots when food is surplus.",
                    checked = donationSuggestionsEnabled,
                    onCheckedChange = { donationSuggestionsEnabled = it }
                )
                Button(
                    onClick = onOpenSetup,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Edit preferences")
                }
                OutlinedButton(
                    onClick = onLogout,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Log out")
                }
            }
        }
    }
}

@Composable
private fun ScreenList(content: LazyListScope.() -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        content = content
    )
}

@Composable
private fun SectionCard(
    title: String,
    subtitle: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            content()
        }
    }
}

@Composable
private fun PasswordGuidelineCard() {
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Password guidelines",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text("1. Use at least 8 characters.")
            Text("2. Include uppercase, lowercase, and a number.")
        }
    }
}

@Composable
private fun PrototypeNoteCard(text: String) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
        )
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun DashboardStatCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String
) {
    ElevatedCard(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun FoodSummaryCard(
    item: FoodItem,
    onOpen: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                PillText(item.risk)
            }
            Text(item.note)
            LinearProgressIndicator(
                progress = item.freshness,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun DonationSpotCard(spot: DonationSpot) {
    var collected by rememberSaveable(spot.name) { mutableStateOf(false) }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = spot.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(spot.distance)
                }
                PillText("Nearby")
            }
            Text("Accepts: ${spot.accepts}")
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Checkbox(
                    checked = collected,
                    onCheckedChange = { collected = it }
                )
                Text("Already collected by community member")
            }
        }
    }
}

@Composable
private fun MockMapCard(spots: List<DonationSpot>) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFDCEBD4),
                        Color(0xFFC9E2D0),
                        Color(0xFFE8E1C8)
                    )
                )
            )
            .padding(16.dp)
    ) {
        Text(
            text = "Clayton area map placeholder",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold
        )
        spots.forEachIndexed { index, spot ->
            MapPin(
                label = spot.name,
                modifier = when (index) {
                    0 -> Modifier.align(Alignment.CenterStart)
                    1 -> Modifier.align(Alignment.Center)
                    else -> Modifier.align(Alignment.BottomEnd)
                }
            )
        }
        Text(
            text = "Retrofit + Maps placeholder for later integration",
            modifier = Modifier.align(Alignment.BottomStart),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun BoxScope.MapPin(label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary)
        )
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
        ) {
            Text(
                text = label,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun CheckboxRow(
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
        Text(text)
    }
}

@Composable
private fun ToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun RadioSelectionRow(
    option: String,
    selectedOption: String,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onSelect),
        verticalAlignment = Alignment.CenterVertically
    ) {
        androidx.compose.material3.RadioButton(
            selected = selectedOption == option,
            onClick = onSelect
        )
        Text(
            text = option,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
private fun DetailValueRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
private fun PillText(text: String) {
    AssistChip(
        onClick = {},
        label = {
            Text(
                text = text,
                fontWeight = FontWeight.SemiBold
            )
        }
    )
}

@Composable
private fun PrototypeDropdownField(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedOption,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun PrototypeDateField(
    label: String,
    dateText: String,
    onDateSelected: (String) -> Unit
) {
    var showPicker by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
        OutlinedButton(
            onClick = { showPicker = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = dateText,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }

    if (showPicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = System.currentTimeMillis()
        )
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            onDateSelected(formatDate(it))
                        }
                        showPicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                showModeToggle = false
            )
        }
    }
}

private fun formatDate(millis: Long): String {
    return SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(millis))
}
