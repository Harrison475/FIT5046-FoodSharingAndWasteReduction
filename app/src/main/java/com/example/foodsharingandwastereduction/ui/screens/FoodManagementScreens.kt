package com.example.foodsharingandwastereduction.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.foodsharingandwastereduction.model.FoodItem
import com.example.foodsharingandwastereduction.ui.components.CheckboxRow
import com.example.foodsharingandwastereduction.ui.components.DetailValueRow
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
fun AddEditFoodScreen(onSave: () -> Unit) {
    val todayMillis = remember { todayAtStartOfDayMillis() }
    var itemName by rememberSaveable { mutableStateOf("Vegetable Curry") }
    var category by rememberSaveable { mutableStateOf("Cooked Meal") }
    var storageMethod by rememberSaveable { mutableStateOf("Fridge") }
    var purchaseDateMillis by rememberSaveable { mutableLongStateOf(addDays(todayMillis, -1)) }
    var openedDateMillis by rememberSaveable { mutableLongStateOf(todayMillis) }
    var expiryDateMillis by rememberSaveable { mutableLongStateOf(addDays(todayMillis, 2)) }
    var handoverDateMillis by rememberSaveable { mutableLongStateOf(addDays(todayMillis, 1)) }
    var handoverMethod by rememberSaveable { mutableStateOf("Pick-up") }
    var handoverWindow by rememberSaveable { mutableStateOf("6:00 PM - 7:30 PM") }
    var handoverLocation by rememberSaveable { mutableStateOf("Monash Clayton Library entrance") }
    var collectionNote by rememberSaveable { mutableStateOf("Bring your own container for collection.") }
    var opened by rememberSaveable { mutableStateOf(true) }
    var readyToShare by rememberSaveable { mutableStateOf(true) }
    var smartAlert by rememberSaveable { mutableStateOf(true) }
    var selectedAction by rememberSaveable { mutableStateOf("Share") }
    val expiryDateError = if (expiryDateMillis < todayMillis) {
        "Expiry date cannot be earlier than today."
    } else {
        null
    }

    ScreenList {
        item {
            SectionCard(
                title = "Food Basic Information",
                subtitle = "This section keeps labels visible and uses guided controls for important food details."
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
                    selectedDateMillis = purchaseDateMillis,
                    onDateSelected = { purchaseDateMillis = it }
                )
                PrototypeDateField(
                    label = "Opened date",
                    selectedDateMillis = openedDateMillis,
                    onDateSelected = { openedDateMillis = it }
                )
                PrototypeDateField(
                    label = "Expiry date",
                    selectedDateMillis = expiryDateMillis,
                    onDateSelected = { expiryDateMillis = it },
                    errorText = expiryDateError
                )
            }
        }
        item {
            SectionCard(
                title = "Handover Time and Place",
                subtitle = "Collection details are grouped separately so the longer form is easier to scan."
            ) {
                PrototypeDateField(
                    label = "Handover date",
                    selectedDateMillis = handoverDateMillis,
                    onDateSelected = { handoverDateMillis = it }
                )
                PrototypeDropdownField(
                    label = "Handover method",
                    options = listOf("Pick-up", "Meet-up", "Donation drop-off"),
                    selectedOption = handoverMethod,
                    onOptionSelected = { handoverMethod = it }
                )
                PrototypeDropdownField(
                    label = "Pickup time window",
                    options = listOf("12:00 PM - 1:00 PM", "3:00 PM - 4:00 PM", "6:00 PM - 7:30 PM"),
                    selectedOption = handoverWindow,
                    onOptionSelected = { handoverWindow = it }
                )
                OutlinedTextField(
                    value = handoverLocation,
                    onValueChange = { handoverLocation = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Pickup location") }
                )
                OutlinedTextField(
                    value = collectionNote,
                    onValueChange = { collectionNote = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Collection note") },
                    supportingText = {
                        Text("Example: Meet near the campus library or student lounge.")
                    }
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
fun FoodDetailScreen(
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
