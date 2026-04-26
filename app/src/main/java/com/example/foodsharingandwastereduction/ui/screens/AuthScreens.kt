package com.example.foodsharingandwastereduction.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.foodsharingandwastereduction.ui.components.PasswordGuidelineCard
import com.example.foodsharingandwastereduction.ui.components.PasswordInputField
import com.example.foodsharingandwastereduction.ui.components.PasswordStrengthCard
import com.example.foodsharingandwastereduction.ui.components.PillText
import com.example.foodsharingandwastereduction.ui.components.PrototypeDropdownField
import com.example.foodsharingandwastereduction.ui.components.PrototypeNoteCard
import com.example.foodsharingandwastereduction.ui.components.ScreenList
import com.example.foodsharingandwastereduction.ui.components.SectionCard
import com.example.foodsharingandwastereduction.ui.components.ToggleRow
import com.example.foodsharingandwastereduction.ui.components.evaluatePassword

@Composable
fun SplashScreen(onStart: () -> Unit) {
    androidx.compose.foundation.layout.Box(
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
        ElevatedCard {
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
fun LoginScreen(
    onLogin: () -> Unit,
    onCreateAccount: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("alex@student.monash.edu") }
    var password by rememberSaveable { mutableStateOf("GreenFood2026") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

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
                PasswordInputField(
                    label = "Password",
                    value = password,
                    onValueChange = { password = it },
                    passwordVisible = passwordVisible,
                    onToggleVisibility = { passwordVisible = !passwordVisible }
                )
                TextButton(
                    onClick = {},
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Forgot password?")
                }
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
fun SignUpScreen(onContinue: () -> Unit) {
    var fullName by rememberSaveable { mutableStateOf("Alex Chen") }
    var email by rememberSaveable { mutableStateOf("alex@student.monash.edu") }
    var password by rememberSaveable { mutableStateOf("GreenFood2026") }
    var confirmPassword by rememberSaveable { mutableStateOf("GreenFood2026") }
    var acceptedTerms by rememberSaveable { mutableStateOf(true) }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    var confirmPasswordVisible by rememberSaveable { mutableStateOf(false) }
    val passwordFeedback = remember(password) { evaluatePassword(password) }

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
                PasswordInputField(
                    label = "Password",
                    value = password,
                    onValueChange = { password = it },
                    passwordVisible = passwordVisible,
                    onToggleVisibility = { passwordVisible = !passwordVisible }
                )
                PasswordStrengthCard(feedback = passwordFeedback)
                PasswordInputField(
                    label = "Confirm password",
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    passwordVisible = confirmPasswordVisible,
                    onToggleVisibility = { confirmPasswordVisible = !confirmPasswordVisible }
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
fun ProfileSetupScreen(onComplete: () -> Unit) {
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
