package com.example.ui.dineeasy

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// --- DATA MODELS ---

data class UserProfile(
    val name: String = "Samudi Liyange",
    val email: String = "somudi12@gmail.com",
    val phone: String = "074 1694581",
    val address: String = "5/54/3 Miyanawita, Deraniyagala",
    val location: String = "Deraniyagala"
)

data class Restaurant(
    val id: String,
    val name: String,
    val place: String,
    val bookingRate: Double,
    val rating: Double,
    val description: String = "DineEasy partner restaurant providing authentic cuisines with fresh local ingredients.",
    val imageUrl: String = ""
)

data class FoodItem(
    val id: String,
    val name: String,
    val category: String, // Pizza, Fast Food, Dessert, Drinks
    val price: Double,
    val description: String,
    val rating: Double = 4.5,
    val time: String = "20 min",
    val imageUrl: String = ""
)

data class CartItem(
    val item: FoodItem,
    var quantity: Int
)

data class TableBooking(
    val id: String = "BKG-${(100000..999999).random()}",
    val restaurant: Restaurant,
    val date: String = "Today",
    val time: String = "07:30 PM",
    val guests: Int = 2,
    var status: String = "Confirmed" // Confirmed, Cancelled
)

data class Order(
    val orderId: String = "352116",
    val items: List<CartItem> = emptyList(),
    val shipToAddress: String = "5/54/3 Miyanawita, Deraniyagala",
    val subtotal: Double = 3250.0,
    val deliveryFee: Double = 250.0,
    val tax: Double = 150.0,
    val discount: Double = 400.0,
    val total: Double = 3250.0,
    val paymentMethod: String = "MasterCard (xxxx-1234)",
    val status: String = "Preparing", // Preparing, Delivery, Completed, Cancelled
    val deliveryPin: String = "8341"
)

data class PaymentCard(
    val cardNumber: String = "4410 7834 0000 9010",
    val cardHolder: String = "SAMUDI LIYANGE",
    val expiry: String = "05/27",
    val cvv: String = "123",
    val saveForFuture: Boolean = true
)

data class NotificationItem(
    val id: Int,
    val title: String,
    val message: String,
    val time: String,
    var read: Boolean = false
)

// --- SCREEN NAVIGATION DEFINITIONS ---
sealed class Screen {
    object Welcome : Screen()
    object Login : Screen()
    object SignUp : Screen()
    object Home : Screen()
    object RestaurantSelection : Screen()
    object RestaurantBooking : Screen()
    object BookingConfirmation : Screen()
    object FoodMenu : Screen()
    data class FoodDetail(val foodItem: FoodItem) : Screen()
    object CartList : Screen()
    object Checkout : Screen()
    object CustomerDetails : Screen()
    object PaymentMethod : Screen()
    object AddCard : Screen()
    object OrderConfirmed : Screen()
    object PaymentSuccess : Screen()
    object TrackOrder : Screen()
    object VerifyOrderPin : Screen()
    object GiveFeedback : Screen()
    object Notification : Screen()
    object HelpCenter : Screen()
    object UserProfile : Screen()
    object EditProfile : Screen()
    object DeleteProfileConfirm : Screen()
}

// --- VIEWMODEL ---

class DineEasyViewModel : ViewModel() {

    // --- STATIC SEED DATA ---
    val restaurants = listOf(
        Restaurant("1", "Cafe Colombo", "Colombo Road, Malabe", 1000.0, 4.8, "Authentic Sri Lankan culinary experience in the heart of Colombo."),
        Restaurant("2", "Jahorig Colombo Seven", "Colombo 07", 1200.0, 4.7, "High-end dining with premium local and international recipes."),
        Restaurant("3", "Monsoon Restaurants", "Park Street, Colombo", 1500.0, 4.9, "Specialized subcontinental curries and fusion delicacies."),
        Restaurant("4", "Coffee Colombo", "Galle Road, Bambalapitiya", 800.0, 4.6, "Outstanding brewed coffee alongside artisanal desserts and snacks."),
        Restaurant("5", "Restaurants Seven", "Inner Flower Road, Colombo", 1100.0, 4.5, "A cozy sanctuary offering traditional Sri Lankan home food."),
        Restaurant("6", "Boosters Restaurant", "Welikada, Rajagiriya", 1000.0, 4.6, "Dynamic juices, energy bites, and hearty organic rice options.")
    )

    val foodItems = listOf(
        FoodItem("p1", "Chicken Pizza", "Pizza", 1800.0, "A classic margherita pizza loaded with shredded roasted chicken, rich tomato sauce, premium mozzarella cheese, and fresh basil.", 4.8, "20 min", "img_chicken_pizza"),
        FoodItem("p2", "Sausage Pizza", "Pizza", 1800.0, "Traditional pizza base topped with juicy sliced local chicken sausage, mozzarella, and dynamic herbs.", 4.6, "18 min", "img_chicken_pizza"),
        FoodItem("p3", "Devilled Chicken Pizza", "Pizza", 1850.0, "Spicy Sri Lankan style pizza featuring devilled chili chicken slices, red onions, bell peppers, extra mozzarella, and dried red chili flakes.", 4.9, "25 min", "img_devilled_pizza"),
        FoodItem("p4", "Thesuri Pizza", "Pizza", 1800.0, "Special signature vegan base loaded with sundried tomatoes, roasted garlic, fresh paneer cubes, and a baseline basil pesto.", 4.8, "20 min", "img_chicken_pizza"),
        
        // FAST FOOD
        FoodItem("f1", "Classic Beef Burger", "Fast Food", 1250.0, "Gourmet double beef cheeseburger with melting cheddar, fresh butter lettuce, tomato slices, toasted brioche bun, and house sauce.", 4.9, "12 min", "img_burger"),
        FoodItem("f1_2", "Crispy Double Chicken Burger", "Fast Food", 1100.0, "Thick double golden katsu fried chicken patties layered with creamy ranch sauce, crisp shredded cabbage, and tangy green pickles in premium warm toasted buns.", 4.8, "15 min", "img_burger"),
        FoodItem("f2", "Chicken Noodles (Large)", "Fast Food", 900.0, "Perfectly stir-fried noodles cooked with tender breast chicken strips, fresh cabbage, carrots, organic eggs, and wok sauces.", 4.7, "15 min", "img_chicken_rice"),
        FoodItem("f3", "Chicken Fried Rice (Large)", "Fast Food", 1040.0, "Traditional Sri Lankan wok fried rice served with devilled chicken, fried egg, chili paste, and fresh vegetables.", 4.8, "15 min", "img_chicken_rice"),
        FoodItem("f4", "Sri Lankan Rice & Curry", "Fast Food", 750.0, "Authentic Sri Lankan rice platter with white basmati rice, red dhal curry, gold potato curry, pol sambol, and crunchy papadum.", 5.0, "10 min", "img_rice_curry"),
        FoodItem("f5", "Nasi Goreng Sri Lankan", "Fast Food", 1100.0, "Indonesian-Sri Lankan style spice aromatic wok-cooked rice, devilled chicken skewers, fried egg, and peanut seasoning.", 4.9, "18 min", "img_chicken_rice"),
        FoodItem("f6", "Devilled Chicken Kottu (Large)", "Fast Food", 1150.0, "The absolute ultimate Sri Lankan street meal - shredded parotta flatbread chopped dynamically with eggs, crispy devilled chicken, and chili onion gravy.", 5.0, "15 min", "img_chicken_rice"),
        FoodItem("f7", "Cheese Blast Chicken Kottu", "Fast Food", 1350.0, "Richly indulgent street kottu loaded with tender stir-fried chicken bits, extra Mozzarella liquid cheese blend, fresh vegetables, and spicy curry drizzles.", 4.9, "15 min", "img_kottu"),
        FoodItem("f8", "Creamy Mushroom Carbonara Pasta", "Fast Food", 1450.0, "Rich, velvety Italian cream sauce pasta cooked with savory sauteed mushroom slices, cracked black pepper, and fresh parsley garnish under a snow of parmesan.", 4.8, "15 min", "img_pasta"),
        FoodItem("f9", "Spicy Umami Shoyu Ramen", "Fast Food", 1600.0, "Authentic steaming Japanese noodle soup in rich, shimmering soy-miso broth, topped with chashu meat slices, soft-boiled ajitsuke tamago egg, and fresh nori seaweed sheets.", 5.0, "20 min", "img_ramen"),
        
        // DESSERTS
        FoodItem("d1", "Chocolate Lava Cake", "Dessert", 650.0, "Decadent warm chocolate cake with a rich liquid chocolate center, served fresh with strawberry hints.", 4.9, "10 min", "img_chocolate_cake"),
        FoodItem("d2", "Watalappam (Sublime)", "Dessert", 450.0, "Traditional Sri Lankan spiced jaggery coconut custard baked with cashew nuts, cardamom, and nutmeg.", 4.8, "5 min", "img_chocolate_cake"),
        FoodItem("d3", "Caramel Pudding", "Dessert", 400.0, "Silky smooth classic custard with a rich amber gold liquid caramel sauce glaze.", 4.7, "5 min", "img_chocolate_cake"),
        
        // DRINKS
        FoodItem("dr1", "Fresh Mango Juice", "Drinks", 380.0, "Chilled pure natural mango juice made from fresh golden Sri Lankan Karthakolomban mangoes with mint garnish.", 4.9, "5 min", "img_mango_juice"),
        FoodItem("dr2", "Strawberry Mojito Mocktail", "Drinks", 480.0, "Chilled vibrant mocktail with pure strawberry blend, sliced lime wedges, crushed ice, and refreshing garden mint leaves.", 4.9, "5 min", "img_mojito"),
        FoodItem("dr3", "King Coconut Water", "Drinks", 220.0, "Naturally sweet and hydrating fresh cold Ceylon orange Thambili juice served in a cool glass.", 4.8, "5 min", "img_mango_juice"),
        FoodItem("dr4", "Cold Cream Coffee", "Drinks", 500.0, "Premium Sri Lankan dark brew whipped cream iced coffee with full milk.", 4.6, "6 min", "img_mango_juice"),
        FoodItem("dr5", "Coco Cola 1L", "Drinks", 450.0, "Refreshing sparkling cold cola bottle to accompany your gourmet foods.", 4.5, "5 min", "img_mango_juice")
    )

    // --- OBSERVABLE STATE FLOWS ---

    // User Profile state
    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    // Screen Backstack
    private val _navigationHistory = mutableListOf<Screen>(Screen.Welcome)
    private val _currentScreen = MutableStateFlow<Screen>(Screen.Welcome)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Cart State
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    // Current Selection States
    var selectedRestaurant by mutableStateOf<Restaurant?>(null)
        private set
    var activeCategory by mutableStateOf("All")

    // Active Bookings
    private val _bookings = MutableStateFlow<List<TableBooking>>(emptyList())
    val bookings: StateFlow<List<TableBooking>> = _bookings.asStateFlow()

    // Active Cards
    private val _cards = MutableStateFlow<List<PaymentCard>>(listOf(PaymentCard()))
    val cards: StateFlow<List<PaymentCard>> = _cards.asStateFlow()
    var selectedPaymentIndex by mutableStateOf(0)

    // Active Orders
    private val _orders = MutableStateFlow<List<Order>>(emptyList())
    val orders: StateFlow<List<Order>> = _orders.asStateFlow()
    var currentTrackingOrder by mutableStateOf<Order?>(null)

    // Notifications List
    private val _notifications = MutableStateFlow<List<NotificationItem>>(listOf(
        NotificationItem(1, "Order Prepared", "Your Order ID: 352116 has been successfully packed by Kitchen and is ready to ship.", "07:15 PM"),
        NotificationItem(2, "Booking Confirmed", "Table reservation at Cafe Colombo is confirmed for tonight! Present your DineEasy app.", "06:40 PM")
    ))
    val notifications: StateFlow<List<NotificationItem>> = _notifications.asStateFlow()

    // Temporary Form states for simple visual binding
    var nameInput by mutableStateOf("")
    var emailInput by mutableStateOf("")
    var phoneInput by mutableStateOf("")
    var addressInput by mutableStateOf("")
    var locationInput by mutableStateOf("")

    // Card Input States
    var cardNumInput by mutableStateOf("")
    var cardHolderInput by mutableStateOf("")
    var cardExpiryInput by mutableStateOf("")
    var cardCvvInput by mutableStateOf("")
    var cardSaveInput by mutableStateOf(true)

    // Feedback Rating Screen state
    var feedbackRating by mutableStateOf(5)
    var feedbackComment by mutableStateOf("")

    // Search query
    var searchQuery by mutableStateOf("")

    // --- CONTROLLER FUNCTIONS ---

    fun navigateTo(screen: Screen) {
        _navigationHistory.add(screen)
        _currentScreen.value = screen
        
        // Sync inputs when editing profile
        if (screen is Screen.EditProfile) {
            val user = _userProfile.value
            nameInput = user.name
            emailInput = user.email
            phoneInput = user.phone
            addressInput = user.address
            locationInput = user.location
        }
    }

    fun navigateBack() {
        if (_navigationHistory.size > 1) {
            _navigationHistory.removeAt(_navigationHistory.size - 1)
            _currentScreen.value = _navigationHistory.last()
        } else {
            _currentScreen.value = Screen.Home
        }
    }

    fun returnToHome() {
        _navigationHistory.clear()
        _navigationHistory.add(Screen.Home)
        _currentScreen.value = Screen.Home
    }

    // --- PROFILE ACTIONS ---
    fun saveProfile() {
        _userProfile.update {
            it.copy(
                name = nameInput.ifEmpty { it.name },
                email = emailInput.ifEmpty { it.email },
                phone = phoneInput.ifEmpty { it.phone },
                address = addressInput.ifEmpty { it.address },
                location = locationInput.ifEmpty { it.location }
            )
        }
        navigateTo(Screen.UserProfile)
    }

    fun deleteProfile() {
        // Reset state or mock log out
        _userProfile.value = UserProfile("Samudi Liyange", "somudi12@gmail.com", "", "", "")
        _cartItems.value = emptyList()
        _bookings.value = emptyList()
        _orders.value = emptyList()
        _navigationHistory.clear()
        navigateTo(Screen.Welcome)
    }

    // --- CART ACTIONS ---
    fun addToCart(foodItem: FoodItem) {
        _cartItems.update { current ->
            val existing = current.find { it.item.id == foodItem.id }
            if (existing != null) {
                current.map {
                    if (it.item.id == foodItem.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                current + CartItem(foodItem, 1)
            }
        }
    }

    fun incrementCartItem(foodItem: FoodItem) {
        _cartItems.update { current ->
            current.map {
                if (it.item.id == foodItem.id) it.copy(quantity = it.quantity + 1) else it
            }
        }
    }

    fun decrementCartItem(foodItem: FoodItem) {
        _cartItems.update { current ->
            current.mapNotNull {
                if (it.item.id == foodItem.id) {
                    if (it.quantity > 1) it.copy(quantity = it.quantity - 1) else null
                } else {
                    it
                }
            }
        }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }

    // Calculations
    fun getCartSubtotal(): Double {
        return _cartItems.value.sumOf { it.item.price * it.quantity }
    }

    fun getCartTotal(): Double {
        val sub = getCartSubtotal()
        if (sub == 0.0) return 0.0
        return sub + 250.0 + 150.0 - 400.0 // + Delivery + Tax - Discount
    }

    // --- BOOKING ACTIONS ---
    fun selectRestaurantForBooking(restaurant: Restaurant) {
        selectedRestaurant = restaurant
        navigateTo(Screen.RestaurantBooking)
    }

    fun confirmBooking() {
        val restaurant = selectedRestaurant ?: return
        val newBkg = TableBooking(restaurant = restaurant)
        _bookings.update { it + newBkg }
        
        // Add dispatch notification
        val nextId = _notifications.value.size + 1
        _notifications.update { current ->
            listOf(NotificationItem(nextId, "Booking Confirmed", "Your reservation at ${restaurant.name} has been processed successfully.", "Just Now")) + current
        }
        navigateTo(Screen.BookingConfirmation)
    }

    fun cancelBooking(bookingId: String) {
        _bookings.update { current ->
            current.map {
                if (it.id == bookingId) it.copy(status = "Cancelled") else it
            }
        }
    }

    // --- CREDIT CARD ACTIONS ---
    fun addPaymentCard() {
        val newCard = PaymentCard(
            cardNumber = if (cardNumInput.isNotEmpty()) cardNumInput else "4410 7834 5555 9012",
            cardHolder = if (cardHolderInput.isNotEmpty()) cardHolderInput.uppercase() else "SAMUDI LIYANGE",
            expiry = if (cardExpiryInput.isNotEmpty()) cardExpiryInput else "07/28",
            cvv = if (cardCvvInput.isNotEmpty()) cardCvvInput else "000",
            saveForFuture = cardSaveInput
        )
        if (cardSaveInput) {
            _cards.update { it + newCard }
            selectedPaymentIndex = _cards.value.size - 1
        }
        
        // Reset card inputs
        cardNumInput = ""
        cardHolderInput = ""
        cardExpiryInput = ""
        cardCvvInput = ""
        
        navigateTo(Screen.PaymentMethod)
    }

    // --- CHECKOUT & ORDER ACTIONS ---
    fun placeOrder() {
        val itemsInCart = _cartItems.value
        if (itemsInCart.isEmpty()) return
        
        val sub = getCartSubtotal()
        val tot = getCartTotal()
        val chosenMethod = if (selectedPaymentIndex < _cards.value.size) {
            val card = _cards.value[selectedPaymentIndex]
            "Paid with Mastercard (****-${card.cardNumber.takeLast(4)})"
        } else {
            "Points or Cash on Delivery"
        }

        val newOrder = Order(
            orderId = (100000..999999).random().toString(),
            items = itemsInCart,
            shipToAddress = _userProfile.value.address,
            subtotal = sub,
            total = tot,
            paymentMethod = chosenMethod,
            status = "Preparing"
        )

        _orders.update { it + newOrder }
        currentTrackingOrder = newOrder
        
        // Add dispatch notification
        val nextId = _notifications.value.size + 1
        _notifications.update { current ->
            listOf(NotificationItem(nextId, "Order Placed", "Order #${newOrder.orderId} for Rs ${newOrder.total} is now being prepared by the restaurant.", "Just Now")) + current
        }

        clearCart()
        navigateTo(Screen.PaymentSuccess)
    }

    fun setOrderCancelled(orderId: String) {
        _orders.update { current ->
            current.map {
                if (it.orderId == orderId) it.copy(status = "Cancelled") else it
            }
        }
        if (currentTrackingOrder?.orderId == orderId) {
            currentTrackingOrder = currentTrackingOrder?.copy(status = "Cancelled")
        }
        navigateTo(Screen.Home)
    }

    fun submitFeedback() {
        // Mock feedback record addition, reset states
        feedbackComment = ""
        feedbackRating = 5
        returnToHome()
    }
}
