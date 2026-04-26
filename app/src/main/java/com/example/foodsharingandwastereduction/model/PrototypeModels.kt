package com.example.foodsharingandwastereduction.model

enum class PrototypeScreen(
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
    SearchResults("Search Results"),
    AddFood("Add or Edit Food"),
    FoodDetail("Food Detail"),
    Share("Share Food", true, "S", "Share"),
    Map("Donation Map", true, "M", "Map"),
    Reminders("Reminder Centre"),
    Profile("Profile", true, "P", "Profile")
}

data class FoodItem(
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

data class ReminderItem(
    val title: String,
    val timeText: String,
    val severity: String,
    val actionText: String,
    val freshnessStatus: String,
    val storageCondition: String,
    val expiryInfo: String
)

data class DonationSpot(
    val name: String,
    val distance: String,
    val accepts: String
)

val mockFoodItems = listOf(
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

val mockReminders = listOf(
    ReminderItem(
        title = "Vegetable Curry expires tonight",
        timeText = "Today, 7:00 PM",
        severity = "Urgent",
        actionText = "Share or consume",
        freshnessStatus = "High freshness risk",
        storageCondition = "Fridge storage, opened",
        expiryInfo = "Use by 24 Apr 2026"
    ),
    ReminderItem(
        title = "Spinach freshness dropping",
        timeText = "Today, 5:30 PM",
        severity = "High",
        actionText = "Cook soon",
        freshnessStatus = "Freshness decreasing",
        storageCondition = "Fridge storage, unopened",
        expiryInfo = "Best before 24 Apr 2026"
    ),
    ReminderItem(
        title = "Donation trip reminder",
        timeText = "Tomorrow, 10:00 AM",
        severity = "Normal",
        actionText = "Visit nearby pantry",
        freshnessStatus = "Share-ready",
        storageCondition = "Packed for donation pickup",
        expiryInfo = "Donation booking on 25 Apr 2026"
    )
)

val mockDonationSpots = listOf(
    DonationSpot("Clayton Community Pantry", "1.2 km", "Meals, vegetables, dairy"),
    DonationSpot("Monash Student Food Hub", "2.6 km", "Packaged food, fruit"),
    DonationSpot("Oakleigh Neighbourhood Kitchen", "4.0 km", "Cooked meals, bread")
)
