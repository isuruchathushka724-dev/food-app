package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.ui.dineeasy.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val viewModel = remember { DineEasyViewModel() }
        val currentScreen by viewModel.currentScreen.collectAsState()

        Surface(modifier = Modifier.fillMaxSize()) {
          Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
            when (screen) {
              is Screen.Welcome -> WelcomeScreen(viewModel)
              is Screen.Login -> LoginScreen(viewModel)
              is Screen.SignUp -> SignUpScreen(viewModel)
              is Screen.Home -> HomeScreen(viewModel)
              is Screen.RestaurantSelection -> RestaurantSelectionScreen(viewModel)
              is Screen.RestaurantBooking -> RestaurantBookingScreen(viewModel)
              is Screen.BookingConfirmation -> BookingConfirmationScreen(viewModel)
              is Screen.FoodMenu -> FoodMenuScreen(viewModel)
              is Screen.FoodDetail -> FoodDetailScreen(screen.foodItem, viewModel)
              is Screen.CartList -> CartListScreen(viewModel)
              is Screen.Checkout -> CheckoutScreen(viewModel)
              is Screen.CustomerDetails -> CustomerDetailsScreen(viewModel)
              is Screen.PaymentMethod -> PaymentMethodScreen(viewModel)
              is Screen.AddCard -> AddCardScreen(viewModel)
              is Screen.OrderConfirmed -> OrderConfirmedScreen(viewModel)
              is Screen.PaymentSuccess -> PaymentSuccessScreen(viewModel)
              is Screen.TrackOrder -> TrackOrderScreen(viewModel)
              is Screen.VerifyOrderPin -> VerifyOrderPinScreen(viewModel)
              is Screen.GiveFeedback -> GiveFeedbackScreen(viewModel)
              is Screen.Notification -> NotificationScreen(viewModel)
              is Screen.HelpCenter -> HelpCenterScreen(viewModel)
              is Screen.UserProfile -> UserProfileScreen(viewModel)
              is Screen.EditProfile -> EditProfileScreen(viewModel)
              is Screen.DeleteProfileConfirm -> DeleteProfileConfirmScreen(viewModel)
            }
          }
        }
      }
    }
  }
}

