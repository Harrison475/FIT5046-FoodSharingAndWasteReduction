@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.foodsharingandwastereduction

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.foodsharingandwastereduction.model.FoodItem
import com.example.foodsharingandwastereduction.model.PrototypeScreen
import com.example.foodsharingandwastereduction.model.mockDonationSpots
import com.example.foodsharingandwastereduction.model.mockFoodItems
import com.example.foodsharingandwastereduction.model.mockReminders
import com.example.foodsharingandwastereduction.ui.screens.AddEditFoodScreen
import com.example.foodsharingandwastereduction.ui.screens.DonationMapScreen
import com.example.foodsharingandwastereduction.ui.screens.FoodDetailScreen
import com.example.foodsharingandwastereduction.ui.screens.HomeDashboardScreen
import com.example.foodsharingandwastereduction.ui.screens.InventoryScreen
import com.example.foodsharingandwastereduction.ui.screens.LoginScreen
import com.example.foodsharingandwastereduction.ui.screens.ProfileScreen
import com.example.foodsharingandwastereduction.ui.screens.ProfileSetupScreen
import com.example.foodsharingandwastereduction.ui.screens.ReminderCentreScreen
import com.example.foodsharingandwastereduction.ui.screens.SearchResultsScreen
import com.example.foodsharingandwastereduction.ui.screens.ShareFoodScreen
import com.example.foodsharingandwastereduction.ui.screens.SignUpScreen
import com.example.foodsharingandwastereduction.ui.screens.SplashScreen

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
    val foodItems = remember {
        mutableStateListOf<FoodItem>().apply {
            addAll(mockFoodItems)
        }
    }
    var currentSearchQuery by rememberSaveable { mutableStateOf("fridge food") }
    var selectedFoodId by rememberSaveable { mutableIntStateOf(mockFoodItems.first().id) }
    val selectedFood = foodItems.firstOrNull { it.id == selectedFoodId } ?: foodItems.firstOrNull()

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

    fun openSearchResults(query: String) {
        currentSearchQuery = query
        openScreen(PrototypeScreen.SearchResults)
    }

    fun deleteFood(item: FoodItem) {
        val index = foodItems.indexOfFirst { it.id == item.id }
        if (index >= 0) {
            foodItems.removeAt(index)
        }
        if (selectedFoodId == item.id && foodItems.isNotEmpty()) {
            selectedFoodId = foodItems.first().id
        }
        if (foodItems.isEmpty()) {
            openScreen(PrototypeScreen.Inventory, addToHistory = false)
        }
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
                    onOpenFoodDetail = { openFoodDetail(it) },
                    highlightedItems = foodItems.take(2)
                )
                PrototypeScreen.Inventory -> InventoryScreen(
                    items = foodItems,
                    onOpenFood = ::openFoodDetail,
                    onEditItem = { openScreen(PrototypeScreen.AddFood) },
                    onShareItem = { openScreen(PrototypeScreen.Share, addToHistory = false) },
                    onDeleteItem = ::deleteFood,
                    onOpenSearchResults = ::openSearchResults
                )
                PrototypeScreen.SearchResults -> SearchResultsScreen(
                    query = currentSearchQuery,
                    foodItems = foodItems,
                    donationSpots = mockDonationSpots,
                    onOpenFood = ::openFoodDetail,
                    onOpenMap = { openScreen(PrototypeScreen.Map, addToHistory = false) }
                )
                PrototypeScreen.AddFood -> AddEditFoodScreen(
                    onSave = { openScreen(PrototypeScreen.Inventory, addToHistory = false) }
                )
                PrototypeScreen.FoodDetail -> {
                    selectedFood?.let { item ->
                        FoodDetailScreen(
                            item = item,
                            onEdit = { openScreen(PrototypeScreen.AddFood) },
                            onShare = { openScreen(PrototypeScreen.Share, addToHistory = false) },
                            onOpenMap = { openScreen(PrototypeScreen.Map, addToHistory = false) }
                        )
                    } ?: HomeDashboardScreen(
                        onOpenInventory = { openScreen(PrototypeScreen.Inventory, addToHistory = false) },
                        onOpenShare = { openScreen(PrototypeScreen.Share, addToHistory = false) },
                        onOpenMap = { openScreen(PrototypeScreen.Map, addToHistory = false) },
                        onOpenReminders = { openScreen(PrototypeScreen.Reminders) },
                        onOpenFoodDetail = { openFoodDetail(it) },
                        highlightedItems = foodItems.take(2)
                    )
                }
                PrototypeScreen.Share -> ShareFoodScreen(
                    onPublish = { openScreen(PrototypeScreen.Home, addToHistory = false) }
                )
                PrototypeScreen.Map -> DonationMapScreen(
                    spots = mockDonationSpots,
                    onOpenShare = { openScreen(PrototypeScreen.Share, addToHistory = false) }
                )
                PrototypeScreen.Reminders -> ReminderCentreScreen(
                    reminders = mockReminders,
                    onOpenFood = {
                        selectedFood?.let { openFoodDetail(it) }
                    }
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
