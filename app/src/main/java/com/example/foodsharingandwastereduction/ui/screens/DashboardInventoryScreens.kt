package com.example.foodsharingandwastereduction.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.foodsharingandwastereduction.model.FoodItem
import com.example.foodsharingandwastereduction.model.DonationSpot
import com.example.foodsharingandwastereduction.ui.components.DashboardStatCard
import com.example.foodsharingandwastereduction.ui.components.DonationSpotCard
import com.example.foodsharingandwastereduction.ui.components.FoodSummaryCard
import com.example.foodsharingandwastereduction.ui.components.PillText
import com.example.foodsharingandwastereduction.ui.components.PrototypeDropdownField
import com.example.foodsharingandwastereduction.ui.components.ScreenList
import com.example.foodsharingandwastereduction.ui.components.SectionCard

@Composable
fun HomeDashboardScreen(
    onOpenInventory: () -> Unit,
    onOpenShare: () -> Unit,
    onOpenMap: () -> Unit,
    onOpenReminders: () -> Unit,
    onOpenFoodDetail: (FoodItem) -> Unit,
    highlightedItems: List<FoodItem>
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
                if (highlightedItems.isEmpty()) {
                    Text("No food items available in the prototype list.")
                } else {
                    highlightedItems.forEach { item ->
                        FoodSummaryCard(
                            item = item,
                            onOpen = { onOpenFoodDetail(item) }
                        )
                    }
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
fun InventoryScreen(
    items: List<FoodItem>,
    onOpenFood: (FoodItem) -> Unit,
    onEditItem: () -> Unit,
    onShareItem: () -> Unit,
    onDeleteItem: (FoodItem) -> Unit,
    onOpenSearchResults: (String) -> Unit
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
                    label = { Text("Search food items") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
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
                FilledTonalButton(
                    onClick = { onOpenSearchResults(searchQuery) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("View search results")
                }
            }
        }
        items(items.size) { index ->
            val item = items[index]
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
                        Button(
                            onClick = { onDeleteItem(item) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete"
                            )
                        }
                    }
                    OutlinedButton(
                        onClick = onShareItem,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Share")
                    }
                    HorizontalDivider(
                        modifier = Modifier.fillMaxWidth(),
                        thickness = 1.dp,
                        color = Color.LightGray
                    )
                }
            }
        }
    }
}

@Composable
fun SearchResultsScreen(
    query: String,
    foodItems: List<FoodItem>,
    donationSpots: List<DonationSpot>,
    onOpenFood: (FoodItem) -> Unit,
    onOpenMap: () -> Unit
) {
    val normalizedQuery = query.trim().lowercase()
    val matchedFoodItems = foodItems.filter {
        normalizedQuery.isBlank() ||
            it.name.lowercase().contains(normalizedQuery) ||
            it.category.lowercase().contains(normalizedQuery) ||
            it.note.lowercase().contains(normalizedQuery)
    }
    val matchedShareListings = foodItems.filter {
        it.shareReady && (
            normalizedQuery.isBlank() ||
                it.name.lowercase().contains(normalizedQuery) ||
                it.category.lowercase().contains(normalizedQuery)
            )
    }
    val matchedDonationSpots = donationSpots.filter {
        normalizedQuery.isBlank() ||
            it.name.lowercase().contains(normalizedQuery) ||
            it.accepts.lowercase().contains(normalizedQuery)
    }

    ScreenList {
        item {
            SectionCard(
                title = "Search Results",
                subtitle = "This screen displays filtered food items, share listings, and donation spots using LazyColumn."
            ) {
                Text("Query: ${if (query.isBlank()) "All items" else query}")
                OutlinedButton(
                    onClick = onOpenMap,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Open donation map")
                }
            }
        }
        item {
            SectionCard(
                title = "Food Items",
                subtitle = "Search results from inventory records."
            ) {
                if (matchedFoodItems.isEmpty()) {
                    Text("No food items match this search.")
                } else {
                    matchedFoodItems.forEach { item ->
                        FoodSummaryCard(
                            item = item,
                            onOpen = { onOpenFood(item) }
                        )
                    }
                }
            }
        }
        item {
            SectionCard(
                title = "Share Listings",
                subtitle = "Results that are ready to share with the community."
            ) {
                if (matchedShareListings.isEmpty()) {
                    Text("No share listings match this search.")
                } else {
                    matchedShareListings.forEach { item ->
                        FoodSummaryCard(
                            item = item,
                            onOpen = { onOpenFood(item) }
                        )
                    }
                }
            }
        }
        item {
            SectionCard(
                title = "Donation Spots",
                subtitle = "Nearby pickup or donation locations related to the search."
            ) {
                if (matchedDonationSpots.isEmpty()) {
                    Text("No donation spots match this search.")
                } else {
                    matchedDonationSpots.forEach { spot ->
                        DonationSpotCard(spot = spot)
                    }
                }
            }
        }
    }
}
