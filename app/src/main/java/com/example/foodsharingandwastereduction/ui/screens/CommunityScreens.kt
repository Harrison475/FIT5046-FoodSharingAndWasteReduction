package com.example.foodsharingandwastereduction.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.foodsharingandwastereduction.model.DonationSpot
import com.example.foodsharingandwastereduction.model.ReminderItem
import com.example.foodsharingandwastereduction.ui.components.CheckboxRow
import com.example.foodsharingandwastereduction.ui.components.DetailValueRow
import com.example.foodsharingandwastereduction.ui.components.DonationSpotCard
import com.example.foodsharingandwastereduction.ui.components.MockMapCard
import com.example.foodsharingandwastereduction.ui.components.PillText
import com.example.foodsharingandwastereduction.ui.components.PrototypeDateField
import com.example.foodsharingandwastereduction.ui.components.PrototypeDropdownField
import com.example.foodsharingandwastereduction.ui.components.RadioSelectionRow
import com.example.foodsharingandwastereduction.ui.components.ScreenList
import com.example.foodsharingandwastereduction.ui.components.SectionCard
import com.example.foodsharingandwastereduction.ui.components.ToggleRow
import com.example.foodsharingandwastereduction.ui.components.addDays
import com.example.foodsharingandwastereduction.ui.components.todayAtStartOfDayMillis

@Composable
fun ShareFoodScreen(onPublish: () -> Unit) {
    val todayMillis = remember { todayAtStartOfDayMillis() }
    var listingTitle by rememberSaveable { mutableStateOf("Vegetable Curry - 2 portions") }
    var shareType by rememberSaveable { mutableStateOf("Cooked meal") }
    var availabilityDateMillis by rememberSaveable { mutableLongStateOf(addDays(todayMillis, 1)) }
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
                    selectedDateMillis = availabilityDateMillis,
                    onDateSelected = { availabilityDateMillis = it }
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
fun DonationMapScreen(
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
        items(spots.size) { index ->
            DonationSpotCard(spot = spots[index])
        }
    }
}

@Composable
fun ReminderCentreScreen(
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
        items(reminders.size) { index ->
            val reminder = reminders[index]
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
                    DetailValueRow("Freshness status", reminder.freshnessStatus)
                    DetailValueRow("Storage condition", reminder.storageCondition)
                    DetailValueRow("Expiry information", reminder.expiryInfo)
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
fun ProfileScreen(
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
                DetailValueRow("Account email", "alex@student.monash.edu")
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
