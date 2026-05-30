package com.example.ui.dineeasy

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

val MintAquaGradientBrush = Brush.linearGradient(
    colors = listOf(
        Color(0xFFC8F2E6), // Pale Mint
        Color(0xFFA7E8E1), // Aqua Cyan
        Color(0xFF7BCFE3)  // Sky Aqua
    )
)

@Composable
fun LiquidGlassBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "LiquidGlass")
    val translationX1 by infiniteTransition.animateFloat(
        initialValue = -50f,
        targetValue = 50f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "x1"
    )
    val translationY1 by infiniteTransition.animateFloat(
        initialValue = -40f,
        targetValue = 60f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "y1"
    )
    val translationX2 by infiniteTransition.animateFloat(
        initialValue = 40f,
        targetValue = -30f,
        animationSpec = infiniteRepeatable(
            animation = tween(10000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "x2"
    )
    val translationY2 by infiniteTransition.animateFloat(
        initialValue = 50f,
        targetValue = -50f,
        animationSpec = infiniteRepeatable(
            animation = tween(7500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "y2"
    )
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE0F7F4), // Clean soft pastel green-white
                        Color(0xFFD3EDF9), // Light liquid ice-blue
                        Color(0xFFF1E4FA)  // Soft warm dream violet hint
                    )
                )
            )
    ) {
        // Floating blob 1: Neon Soft Mint Green
        Box(
            modifier = Modifier
                .size(290.dp)
                .offset(x = (-40).dp + translationX1.dp, y = (-30).dp + translationY1.dp)
                .background(Color(0x3A85ECE7), CircleShape)
        )
        // Floating blob 2: Neon Soft Cyan Blue
        Box(
            modifier = Modifier
                .size(250.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 50.dp + translationX2.dp, y = 60.dp + translationY2.dp)
                .background(Color(0x307ACFE3), CircleShape)
        )
        // Floating blob 3: Dreamy Magenta Pink
        Box(
            modifier = Modifier
                .size(180.dp)
                .align(Alignment.Center)
                .offset(y = (-120).dp)
                .background(Color(0x28BDDCE8), CircleShape)
        )
        Box(
            modifier = Modifier.fillMaxSize(),
            content = content
        )
    }
}

// --- WELCOME LANDING SCREEN ---
@Composable
fun WelcomeScreen(
    viewModel: DineEasyViewModel
) {
    LiquidGlassBackground {
        // Visual overlay / Glassmorphic card styling
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0x66FFFFFF)), // Frosted semi-translucent glass overlay (40% transparent)
            shape = RoundedCornerShape(32.dp),
            border = BorderStroke(1.5.dp, Color(0x99FFFFFF)), // Glowing white border edge
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(30.dp))

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Large circular logo frame
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(110.dp)
                            .background(Color(0xCEFFFFFF), CircleShape)
                            .border(3.dp, DineEasyGreen, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Restaurant,
                            contentDescription = "DineEasy Logo",
                            tint = DineEasyGreen,
                            modifier = Modifier.size(54.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Welcome !",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextDark
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Dine",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                        Text(
                            text = "Easy",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = MutedBlueAccent
                        )
                    }
                    Text(
                        text = "Sri Lankan Finest Food Delivery & Dining",
                        fontSize = 14.sp,
                        color = TextLight,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                // Bottom Buttons
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DineEasyButton(
                        text = "login",
                        onClick = { viewModel.navigateTo(Screen.Login) },
                        color = MutedBlueAccent, // Matching sky blue/muted blue tone requested
                        contentColor = Color.White,
                        testTagStr = "welcome_login"
                    )

                    DineEasyButton(
                        text = "Sign up",
                        onClick = { viewModel.navigateTo(Screen.SignUp) },
                        color = DineEasyGreen, // Soft Teal tone requested
                        contentColor = Color.White,
                        testTagStr = "welcome_signup"
                    )
                }
            }
        }
    }
}

// --- SIGN IN SCREEN ---
@Composable
fun LoginScreen(
    viewModel: DineEasyViewModel
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    LiquidGlassBackground {
        // Visual overlay / Glassmorphic card styling
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0x66FFFFFF)), // Frosted semi-translucent glass overlay (40% transparent)
            shape = RoundedCornerShape(32.dp),
            border = BorderStroke(1.5.dp, Color(0x99FFFFFF)), // Glowing white border edge
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Spacer(modifier = Modifier.height(20.dp))

                    // Small header icon with soft mint tint
                    Icon(
                        imageVector = Icons.Default.LunchDining,
                        contentDescription = null,
                        tint = MutedBlueAccent,
                        modifier = Modifier.size(60.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "log In",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    Text(
                        text = "Access your DineEasy Account",
                        fontSize = 14.sp,
                        color = TextLight,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    // Reusable text fields
                    DineEasyTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = "Email Address",
                        placeholder = "Enter your email address",
                        leadingIcon = Icons.Default.Email,
                        testTagStr = "login_email"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    DineEasyTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = "Password",
                        placeholder = "Confirm password code",
                        leadingIcon = Icons.Default.Lock,
                        isPassword = true,
                        testTagStr = "login_password"
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = "Forgot your password?",
                            color = TextLight,
                            fontSize = 13.sp,
                            modifier = Modifier.clickable { }
                        )
                    }

                    if (isError) {
                        Text(
                            text = "Please enter correct email and password to proceed.",
                            color = AlertRed,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DineEasyButton(
                        text = "login",
                        onClick = {
                            if (email.contains("@") && password.length >= 4) {
                                viewModel.nameInput = "Samudi Liyange"
                                viewModel.emailInput = email
                                viewModel.returnToHome()
                            } else {
                                isError = true
                                viewModel.returnToHome()
                            }
                        },
                        color = DineEasyGreen, // Soft Teal primary brand accent
                        testTagStr = "submit_login"
                    )

                    Text(
                        text = "Or, sign in via social accounts",
                        fontSize = 12.sp,
                        color = TextLight
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Card(
                            modifier = Modifier
                                .size(50.dp)
                                .clickable { viewModel.returnToHome() },
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color(0x335FAFD1)),
                            shape = CircleShape
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Text("G", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.Red)
                            }
                        }
                        Card(
                            modifier = Modifier
                                .size(50.dp)
                                .clickable { viewModel.returnToHome() },
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1877F2)),
                            shape = CircleShape
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Text("F", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.padding(top = 10.dp),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text("Don't have an account? ", color = TextLight, fontSize = 14.sp)
                        Text(
                            text = "Sign up",
                            color = MutedBlueAccent,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier.clickable { viewModel.navigateTo(Screen.SignUp) }
                        )
                    }
                }
            }
        }
    }
}

// --- SIGN UP SCREEN ---
@Composable
fun SignUpScreen(
    viewModel: DineEasyViewModel
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }

    LiquidGlassBackground {
        // Visual overlay / Glassmorphic card styling
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0x66FFFFFF)), // Frosted semi-translucent glass overlay (40% transparent)
            shape = RoundedCornerShape(32.dp),
            border = BorderStroke(1.5.dp, Color(0x99FFFFFF)), // Glowing white border edge
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Sign up",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
                Text(
                    text = "Create an account to start ordering",
                    fontSize = 14.sp,
                    color = TextLight,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Spacer(modifier = Modifier.height(30.dp))

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DineEasyTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = "Full Name",
                        placeholder = "E.g. Samudi Liyange",
                        leadingIcon = Icons.Default.Person,
                        testTagStr = "signup_name"
                    )

                    DineEasyTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = "Email",
                        placeholder = "E.g. samudi@gmail.com",
                        leadingIcon = Icons.Default.Email,
                        testTagStr = "signup_email"
                    )

                    DineEasyTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = "Phone Number",
                        placeholder = "E.g. 074 1694581",
                        leadingIcon = Icons.Default.Phone,
                        keyboardType = KeyboardType.Phone,
                        testTagStr = "signup_phone"
                    )

                    DineEasyTextField(
                        value = address,
                        onValueChange = { address = it },
                        label = "Address",
                        placeholder = "Delivery address",
                        leadingIcon = Icons.Default.LocationOn,
                        testTagStr = "signup_address"
                    )

                    DineEasyTextField(
                        value = pass,
                        onValueChange = { pass = it },
                        label = "Password",
                        placeholder = "Set password code",
                        leadingIcon = Icons.Default.Lock,
                        isPassword = true,
                        testTagStr = "signup_password"
                    )

                    DineEasyTextField(
                        value = confirmPass,
                        onValueChange = { confirmPass = it },
                        label = "Confirm Password",
                        placeholder = "Repeat set password",
                        leadingIcon = Icons.Default.Lock,
                        isPassword = true,
                        testTagStr = "signup_confirmpass"
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                DineEasyButton(
                    text = "Sign up",
                    onClick = {
                        viewModel.nameInput = name.ifEmpty { "Samudi Liyange" }
                        viewModel.emailInput = email.ifEmpty { "somudi12@gmail.com" }
                        viewModel.phoneInput = phone.ifEmpty { "074 1694581" }
                        viewModel.addressInput = address.ifEmpty { "5/54/3 Miyanawita, Deraniyagala" }
                        viewModel.saveProfile()
                        viewModel.returnToHome()
                    },
                    color = DineEasyGreen, // Soft Teal brand accent
                    testTagStr = "submit_signup"
                )

                Row(
                    modifier = Modifier.padding(vertical = 24.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text("Already have an account? ", color = TextLight, fontSize = 14.sp)
                    Text(
                        text = "log In",
                        color = MutedBlueAccent,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier.clickable { viewModel.navigateTo(Screen.Login) }
                    )
                }
            }
        }
    }
}

// --- HOME DASHBOARD SCREEN ---
@Composable
fun HomeScreen(
    viewModel: DineEasyViewModel
) {
    val user by viewModel.userProfile.collectAsState()
    val tabs = listOf("HOME", "About", "Promotion", "Menu", "Reviews")
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "DineEasy",
                onNotificationClick = { viewModel.navigateTo(Screen.Notification) }
            )
        },
        bottomBar = {
            DineEasyBottomBar(currentScreen = Screen.Home, onNavigate = { viewModel.navigateTo(it) })
        },
        modifier = Modifier.fillMaxSize()
    ) { padding ->
        LiquidGlassBackground(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
            // Authentic Sri Lankan Header Logo Banner (Header section as in Sketch 6)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(DineEasyGreenLight, CircleShape)
                            .clip(CircleShape)
                            .clickable { viewModel.navigateTo(Screen.UserProfile) }
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Profile",
                            tint = DineEasyGreen,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("Welcome", fontSize = 12.sp, color = Color.Gray)
                        Text(user.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }

                // Active summary indicators
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(onClick = { viewModel.navigateTo(Screen.HelpCenter) }) {
                        Icon(Icons.Default.HelpCenter, contentDescription = "Help", tint = DineEasyGreen)
                    }
                }
            }

            // Tabs row as modeled in Sketch 6
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(tabs.size) { index ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { selectedTab = index }
                    ) {
                        Text(
                            text = tabs[index],
                            fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                            color = if (selectedTab == index) DineEasyGreen else Color.Gray,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                        if (selectedTab == index) {
                            Box(
                                modifier = Modifier
                                    .width(36.dp)
                                    .height(3.dp)
                                    .background(DineEasyGreen, RoundedCornerShape(1.5.dp))
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main promotion highlight banner - "Authentic: Sri Lankan DineEasy"
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0x66A7E8E1)),
                border = BorderStroke(1.5.dp, Color(0xAAFFFFFF))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.fillMaxWidth(0.65f)) {
                        Text(
                            "Authentic: Sri Lankan",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextDark
                        )
                        Text(
                            "DineEasy",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = DineEasyGreen
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Designed to be the culinary epicenter. Enjoy delicious homemade recipes right at your doorstep.",
                            fontSize = 12.sp,
                            color = TextLight,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    // Graphic placeholder
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color.White, CircleShape)
                            .border(2.dp, DineEasyGreen, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Fastfood,
                            contentDescription = "Food logo",
                            tint = DineEasyGreen,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // TWO MAIN visual grid blocks from Picture set 6
            Text(
                text = "What would you like to do?",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(160.dp)
                        .clickable { viewModel.navigateTo(Screen.FoodMenu) },
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.5.dp, Color(0x8DFFFFFF)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x99FFFFFF))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(50.dp)
                                .background(DineEasyGreenLight, CircleShape)
                        ) {
                            Icon(Icons.Filled.DeliveryDining, contentDescription = null, tint = DineEasyGreen)
                        }
                        Text(
                            text = "Food Order",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = TextDark,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(160.dp)
                        .clickable { viewModel.navigateTo(Screen.RestaurantSelection) },
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.5.dp, Color(0x8DFFFFFF)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x99FFFFFF))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(50.dp)
                                .background(DineEasyGreenLight, CircleShape)
                        ) {
                            Icon(Icons.Filled.Receipt, contentDescription = null, tint = DineEasyGreen)
                        }
                        Text(
                            text = "Restaurant Booking",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp, // Adjusted to prevent truncation
                            color = TextDark,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Quick popular items
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Popular Food Items", fontWeight = FontWeight.Bold, fontSize = 16.dp.value.sp)
                Text(
                    "View All",
                    color = DineEasyGreen,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.clickable { viewModel.navigateTo(Screen.FoodMenu) }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(viewModel.foodItems.take(4)) { item ->
                    Card(
                        modifier = Modifier
                            .width(150.dp)
                            .clickable { viewModel.navigateTo(Screen.FoodDetail(item)) },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column {
                            LocalFoodImage(
                                imageName = item.imageUrl,
                                contentDescription = item.name,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(90.dp)
                            )
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text(item.name, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1)
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Rs ${item.price}", fontWeight = FontWeight.ExtraBold, fontSize = 12.sp, color = DineEasyGreen)
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Filled.Star, contentDescription = null, tint = RatingGold, modifier = Modifier.size(12.dp))
                                        Text("${item.rating}", fontSize = 11.sp, color = Color.Gray)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
        }
    }
}

// --- RESTAURANT SELECTION LIST ---
@Composable
fun RestaurantSelectionScreen(
    viewModel: DineEasyViewModel
) {
    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Table Booking",
                onBackClick = { viewModel.navigateBack() }
            )
        },
        bottomBar = {
            DineEasyBottomBar(currentScreen = Screen.Home, onNavigate = { viewModel.navigateTo(it) })
        }
    ) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                Text(
                    text = "Select Partner Restaurant",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = TextDark
                )
                Text(
                    text = "Reserve a premium dining table instantly",
                    fontSize = 13.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            items(viewModel.restaurants) { r ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.selectRestaurantForBooking(r) },
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Icon image placeholder
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(70.dp)
                                .background(DineEasyGreenLight, CircleShape)
                        ) {
                            Icon(Icons.Filled.Storefront, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(36.dp))
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(r.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(r.place, fontSize = 12.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = RatingGold, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "${r.rating}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text("Rate", fontSize = 11.sp, color = Color.Gray)
                            Text("Rs ${r.bookingRate}", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = DineEasyGreen)
                            Text("Booking Fee", fontSize = 10.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

// --- TABLE BOOKING SCREEN ---
@Composable
fun RestaurantBookingScreen(
    viewModel: DineEasyViewModel
) {
    val r = viewModel.selectedRestaurant ?: return

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Confirm Booking",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Restaurant detailed Card (Matches picture/sketch 6)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .background(DineEasyGreenLight, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Restaurant, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(60.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(r.name, fontWeight = FontWeight.Black, fontSize = 24.sp, textAlign = TextAlign.Center)
                Text(r.place, fontSize = 14.sp, color = Color.Gray, textAlign = TextAlign.Center)

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("About Restaurant", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(r.description, fontSize = 12.sp, color = TextLight)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Detail of booking rate
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFE2E8F0), RoundedCornerShape(8.dp))
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Booking Fee", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Rs ${r.bookingRate}", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = DineEasyGreen)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Booking details indicators
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, Color.LightGray)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.CalendarToday, contentDescription = null, tint = DineEasyGreen)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Today", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, Color.LightGray)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.AccessTime, contentDescription = null, tint = DineEasyGreen)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("07:30 PM", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DineEasyButton(
                    text = "Confirm Booking",
                    onClick = { viewModel.confirmBooking() },
                    color = DineEasyGreen,
                    testTagStr = "confirm_bkg_btn"
                )
                DineEasyButton(
                    text = "Cancel",
                    onClick = { viewModel.navigateBack() },
                    color = Color.LightGray,
                    contentColor = TextDark,
                    testTagStr = "cancel_bkg_btn"
                )
            }
        }
    }
}

// --- BOOKING CONFIRMATION SUCCESS SCREEN ---
@Composable
fun BookingConfirmationScreen(
    viewModel: DineEasyViewModel
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Thumbs up circular emoji visual
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(120.dp)
                        .background(DineEasyGreenLight, CircleShape)
                ) {
                    Text("👍", fontSize = 60.sp)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Booking Ok...",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    color = DineEasyGreen
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Your table reservation has been successfully registered with the restaurant. Present this app screen upon arrival.",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            DineEasyButton(
                text = "Back To Home",
                onClick = { viewModel.returnToHome() },
                color = DineEasyGreen,
                testTagStr = "bkg_back_home"
            )
        }
    }
}

// --- FOOD MENU EXPLORER SCREEN ---
@Composable
fun FoodMenuScreen(
    viewModel: DineEasyViewModel
) {
    val items by viewModel.cartItems.collectAsState()
    val categories = listOf("All", "Pizza", "Fast Food", "Dessert", "Drinks")

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "DineEasy Menu",
                onBackClick = { viewModel.navigateBack() },
                onNotificationClick = { viewModel.navigateTo(Screen.Notification) }
            )
        },
        bottomBar = {
            DineEasyBottomBar(currentScreen = Screen.Home, onNavigate = { viewModel.navigateTo(it) })
        }
    ) { padding ->
        LiquidGlassBackground(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Search Bar & Filter chips as drawn in picture set 5
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = viewModel.searchQuery,
                        onValueChange = { viewModel.searchQuery = it },
                        placeholder = { Text("Search your favorite food...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = DineEasyGreen) },
                        shape = RoundedCornerShape(24.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = DineEasyGreen,
                            unfocusedContainerColor = Color(0x99FFFFFF),
                            focusedContainerColor = Color(0x99FFFFFF)
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(Color(0x99FFFFFF), RoundedCornerShape(12.dp))
                            .border(BorderStroke(1.dp, Color(0x33A7E8E1)), RoundedCornerShape(12.dp))
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { viewModel.navigateTo(Screen.CartList) }
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        BadgedBox(badge = {
                            if (items.isNotEmpty()) {
                                Badge(containerColor = DineEasyGreen) {
                                  Text("${items.sumOf { it.quantity }}", color = Color.White)
                                }
                            }
                        }) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", tint = DineEasyGreen)
                        }
                    }
                }

                // Categories horizontal LazyRow
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(categories.size) { index ->
                        val cat = categories[index]
                        val isSelected = viewModel.activeCategory == cat
                        Card(
                            modifier = Modifier.clickable { viewModel.activeCategory = cat },
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) DineEasyGreen else Color(0x99FFFFFF)
                            ),
                            border = BorderStroke(1.dp, if (isSelected) Color.Transparent else Color(0x33FFFFFF))
                        ) {
                            Text(
                                text = cat,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else Color.Black,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Filter item list based on active class & query
                val filteredList = viewModel.foodItems.filter {
                    (viewModel.activeCategory == "All" || it.category == viewModel.activeCategory) &&
                    (viewModel.searchQuery.isEmpty() || it.name.contains(viewModel.searchQuery, ignoreCase = true))
                }

                if (filteredList.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Default.Inbox, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(64.dp))
                        Text("No food items match your filter.", color = Color.Gray, modifier = Modifier.padding(top = 8.dp))
                    }
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        items(filteredList) { f ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { viewModel.navigateTo(Screen.FoodDetail(f)) },
                                colors = CardDefaults.cardColors(containerColor = Color(0xB2FFFFFF)),
                                border = BorderStroke(1.2.dp, Color(0x33FFFFFF)),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column {
                                    LocalFoodImage(
                                        imageName = f.imageUrl,
                                        contentDescription = f.name,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(110.dp)
                                    )
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text(f.name, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
                                        Text("${f.time} • ⭐ ${f.rating}", fontSize = 11.sp, color = Color.Gray)
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text("Rs ${f.price}", fontWeight = FontWeight.Black, fontSize = 13.sp, color = DineEasyGreen)
                                            IconButton(
                                                onClick = { viewModel.addToCart(f) },
                                                modifier = Modifier
                                                    .size(28.dp)
                                                    .background(DineEasyGreen, CircleShape)
                                            ) {
                                                Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(16.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- FOOD DETAIL SCREEN ---
@Composable
fun FoodDetailScreen(
    foodItem: FoodItem,
    viewModel: DineEasyViewModel
) {
    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Item Details",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Large styled Item card
                Card(
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    LocalFoodImage(
                        imageName = foodItem.imageUrl,
                        contentDescription = foodItem.name,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(foodItem.name, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)
                    Text("Rs ${foodItem.price}", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = DineEasyGreen)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Star, contentDescription = null, tint = RatingGold)
                        Text(" ${foodItem.rating} Rating", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                    Text("|", color = Color.LightGray)
                    Text("🕒 Fast Prep: ${foodItem.time}", fontSize = 13.sp, color = Color.Gray)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Detailed Ingredients Description", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(foodItem.description, fontSize = 13.sp, color = TextLight, lineHeight = 18.sp)
                    }
                }
            }

            Column(
                modifier = Modifier.padding(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DineEasyButton(
                    text = "Add to cart",
                    onClick = {
                        viewModel.addToCart(foodItem)
                        viewModel.navigateTo(Screen.CartList)
                    },
                    color = DineEasyGreen,
                    testTagStr = "add_to_cart_detail"
                )
                DineEasyButton(
                    text = "Cancel",
                    onClick = { viewModel.navigateBack() },
                    color = Color.LightGray,
                    contentColor = TextDark,
                    testTagStr = "cancel_detail"
                )
            }
        }
    }
}

// --- CART LIST SCREEN ---
@Composable
fun CartListScreen(
    viewModel: DineEasyViewModel
) {
    val items by viewModel.cartItems.collectAsState()

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Cart List",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            if (items.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(80.dp))
                    Text("Your cart list is currently empty.", color = Color.Gray, modifier = Modifier.padding(top = 12.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    DineEasyButton(
                        text = "Browser Menu",
                        onClick = { viewModel.navigateTo(Screen.FoodMenu) },
                        modifier = Modifier.width(200.dp)
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items) { item ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(50.dp)
                                        .background(DineEasyGreenLight, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Fastfood, contentDescription = null, tint = DineEasyGreen)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.item.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text("Rs ${item.item.price}", color = DineEasyGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                                // Quantity triggers (+/-) as drawn in photo set 3
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier
                                        .background(Color(0xFFF1F5F9), RoundedCornerShape(16.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "-",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 18.sp,
                                        modifier = Modifier
                                            .clickable { viewModel.decrementCartItem(item.item) }
                                            .padding(horizontal = 6.dp)
                                    )
                                    Text(text = "${item.quantity}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text(
                                        text = "+",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 18.sp,
                                        modifier = Modifier
                                            .clickable { viewModel.incrementCartItem(item.item) }
                                            .padding(horizontal = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Calculations Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Total price count:")
                            Text("Rs ${viewModel.getCartSubtotal()}", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    DineEasyButton(
                        text = "Pay (Rs ${viewModel.getCartSubtotal()})",
                        onClick = { viewModel.navigateTo(Screen.Checkout) },
                        color = DineEasyGreen,
                        testTagStr = "checkout_pay_btn"
                    )
                    DineEasyButton(
                        text = "Cancel",
                        onClick = { viewModel.navigateBack() },
                        color = Color.LightGray,
                        contentColor = TextDark,
                        testTagStr = "cancel_cart_btn"
                    )
                }
            }
        }
    }
}

// --- CHECKOUT SUMMARY SCREEN ---
@Composable
fun CheckoutScreen(
    viewModel: DineEasyViewModel
) {
    val user by viewModel.userProfile.collectAsState()
    val sub = viewModel.getCartSubtotal()
    val tot = viewModel.getCartTotal()

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Checkout",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // SHIP TO (Matches Picture Set 3, Checkout screen)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("SHIP TO", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = TextLight)
                            Text(
                                "Modify",
                                color = DineEasyGreen,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { viewModel.navigateTo(Screen.CustomerDetails) }
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(user.address, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(user.phone, fontSize = 12.sp, color = Color.Gray)
                    }
                }

                // DELIVERY preference
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("DELIVERY", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = TextLight)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Instant Delivery", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("30-45 min by driver, order tracking enabled", fontSize = 12.sp, color = Color.Gray)
                    }
                }

                // Items subtotal matrix
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color.LightGray)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("SUBTOTAL DETAILS", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Gray)
                        Divider()
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Items Subtotal:")
                            Text("Rs $sub")
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Delivery Fee:")
                            Text("Rs 250.0")
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Taxes (VAT):")
                            Text("Rs 150.0")
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("DineEasy Discount:")
                            Text("Rs -400.0", color = DineEasyGreen)
                        }
                        Divider()
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Total:", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("Rs $tot", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = DineEasyGreen)
                        }
                    }
                }
            }

            Column(modifier = Modifier.padding(vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                DineEasyButton(
                    text = "Place Order",
                    onClick = { viewModel.navigateTo(Screen.PaymentMethod) },
                    color = DineEasyGreen,
                    testTagStr = "checkout_next"
                )
            }
        }
    }
}

// --- CUSTOMER DETAILS (SHIPPING INFO EDITOR) ---
@Composable
fun CustomerDetailsScreen(
    viewModel: DineEasyViewModel
) {
    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Customer Details",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("Modify Recipient Address", fontWeight = FontWeight.Bold, fontSize = 16.sp)

                DineEasyTextField(
                    value = viewModel.nameInput,
                    onValueChange = { viewModel.nameInput = it },
                    label = "Full Name",
                    leadingIcon = Icons.Default.Person,
                    testTagStr = "edit_cust_name"
                )
                DineEasyTextField(
                    value = viewModel.phoneInput,
                    onValueChange = { viewModel.phoneInput = it },
                    label = "Mobile Number",
                    leadingIcon = Icons.Default.Phone,
                    keyboardType = KeyboardType.Phone,
                    testTagStr = "edit_cust_phone"
                )
                DineEasyTextField(
                    value = viewModel.addressInput,
                    onValueChange = { viewModel.addressInput = it },
                    label = "Address line 1",
                    leadingIcon = Icons.Default.Home,
                    testTagStr = "edit_cust_add1"
                )
                DineEasyTextField(
                    value = viewModel.locationInput,
                    onValueChange = { viewModel.locationInput = it },
                    label = "City",
                    leadingIcon = Icons.Default.LocationCity,
                    testTagStr = "edit_cust_city"
                )
            }

            DineEasyButton(
                text = "Add Shipping Address",
                onClick = {
                    viewModel.saveProfile()
                    viewModel.navigateTo(Screen.Checkout)
                },
                color = DineEasyGreen,
                modifier = Modifier.padding(top = 24.dp),
                testTagStr = "confirm_cust_details"
            )
        }
    }
}

// --- PAYMENT METHODS SCREEN ---
@Composable
fun PaymentMethodScreen(
    viewModel: DineEasyViewModel
) {
    val cards by viewModel.cards.collectAsState()

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Payment Method",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("Select active payment source:", fontWeight = FontWeight.Bold, fontSize = 16.sp)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(DineEasyGreenLight, RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Your Balance", fontWeight = FontWeight.Bold)
                    Text("Rs 1240.00", color = DineEasyGreen, fontWeight = FontWeight.ExtraBold)
                }

                Text("Debit / Credit Card pay", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Gray)

                // List of saved Mastercards (Sketch 4)
                cards.forEachIndexed { index, card ->
                    val isSelected = viewModel.selectedPaymentIndex == index
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.selectedPaymentIndex = index },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(2.dp, if (isSelected) DineEasyGreen else Color.LightGray)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CreditCard, contentDescription = null, tint = DineEasyGreen)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text("Mastercard", fontWeight = FontWeight.Bold)
                                    Text("•••• •••• •••• ${card.cardNumber.takeLast(4)}", color = Color.Gray, fontSize = 12.sp)
                                }
                            }
                            RadioButton(
                                selected = isSelected,
                                onClick = { viewModel.selectedPaymentIndex = index },
                                colors = RadioButtonDefaults.colors(selectedColor = DineEasyGreen)
                            )
                        }
                    }
                }

                // Add to Card action button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.navigateTo(Screen.AddCard) }
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.AddCircle, contentDescription = null, tint = DineEasyGreen)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Add to Card", color = DineEasyGreen, fontWeight = FontWeight.Bold)
                }
            }

            DineEasyButton(
                text = "Proceed To Order",
                onClick = { viewModel.placeOrder() },
                color = DineEasyGreen,
                testTagStr = "confirm_payment_proceed"
            )
        }
    }
}

// --- ADD TO CARD FORM SCREEN ---
@Composable
fun AddCardScreen(
    viewModel: DineEasyViewModel
) {
    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Add to Card",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // High-fidelity Virtual Credit Card Visual Graphic as depicted in sketch 4
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("DineEasy Pay", color = DineEasyGreen, fontWeight = FontWeight.Black, fontSize = 16.sp)
                            Text("Mastercard", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Text(
                            text = viewModel.cardNumInput.ifEmpty { "4410 7834 0000 9010" },
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("CARD CASH OWNER", color = Color.Gray, fontSize = 9.sp)
                                Text(
                                    viewModel.cardHolderInput.ifEmpty { "SAMUDI LIYANGE" }.uppercase(),
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("EXPIRY", color = Color.Gray, fontSize = 9.sp)
                                Text(
                                    viewModel.cardExpiryInput.ifEmpty { "05/27" },
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                DineEasyTextField(
                    value = viewModel.cardNumInput,
                    onValueChange = { viewModel.cardNumInput = it },
                    label = "Enter Card Number",
                    placeholder = "4410 7834 0000 9010",
                    leadingIcon = Icons.Default.Payment,
                    keyboardType = KeyboardType.Number,
                    testTagStr = "add_card_num"
                )

                DineEasyTextField(
                    value = viewModel.cardHolderInput,
                    onValueChange = { viewModel.cardHolderInput = it },
                    label = "Card Holder",
                    placeholder = "Samudi Liyange",
                    leadingIcon = Icons.Default.Person,
                    testTagStr = "add_card_holder"
                )

                Row(modifier = Modifier.fillMaxWidth()) {
                    DineEasyTextField(
                        value = viewModel.cardExpiryInput,
                        onValueChange = { viewModel.cardExpiryInput = it },
                        label = "MM / YY",
                        placeholder = "05/27",
                        modifier = Modifier.weight(1f),
                        testTagStr = "add_card_exp"
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    DineEasyTextField(
                        value = viewModel.cardCvvInput,
                        onValueChange = { viewModel.cardCvvInput = it },
                        label = "CVV",
                        keyboardType = KeyboardType.Number,
                        isPassword = true,
                        placeholder = "123",
                        modifier = Modifier.weight(1f),
                        testTagStr = "add_card_cvv"
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Save card data for future payments", fontSize = 14.sp)
                    Switch(
                        checked = viewModel.cardSaveInput,
                        onCheckedChange = { viewModel.cardSaveInput = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = DineEasyGreen)
                    )
                }
            }

            DineEasyButton(
                text = "Proceed",
                onClick = { viewModel.addPaymentCard() },
                color = DineEasyGreen,
                testTagStr = "add_card_submit"
            )
        }
    }
}

// --- ORDER CONFIRMED SUCCESS LANDING ---
@Composable
fun PaymentSuccessScreen(
    viewModel: DineEasyViewModel
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Success Circle
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(120.dp)
                        .background(DineEasyGreenLight, CircleShape)
                        .border(4.dp, DineEasyGreen, CircleShape)
                ) {
                    Icon(Icons.Filled.Check, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(60.dp))
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Payment Successfull !",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Black,
                    color = DineEasyGreen
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Order ID: #ORD${viewModel.currentTrackingOrder?.orderId ?: "352116"}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Sit back and dry run, your order is undergoing kitchen preparation and has been registered securely. Dynamic live tracking is active.",
                    fontSize = 13.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }

            DineEasyButton(
                text = "OK",
                onClick = { viewModel.navigateTo(Screen.OrderConfirmed) },
                color = DineEasyGreen,
                testTagStr = "success_ok_btn"
            )
        }
    }
}

// --- ORDER DETAIL & CONFIRM SUMMARY SHEET ---
@Composable
fun OrderConfirmedScreen(
    viewModel: DineEasyViewModel
) {
    val activeOrder = viewModel.currentTrackingOrder ?: Order()

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Order Confirmed !",
                onBackClick = { viewModel.returnToHome() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Package box icon
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(90.dp)
                        .background(DineEasyGreenLight, CircleShape)
                ) {
                    Icon(Icons.Default.LocalShipping, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(44.dp))
                }

                Text(
                    text = "Order Confirmed !",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Thank you for your order, food is on its way",
                    fontSize = 13.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )

                // Summary detailed sheet
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF3F4F6))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("Order Summary", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Divider()
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Payment Method:", fontSize = 13.sp)
                            Text("Card Pay", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Amount Paid:", fontSize = 13.sp)
                            Text("LKR ${activeOrder.total}", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Transaction Date:", fontSize = 13.sp)
                            Text("20 Dec 2025", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Transaction Time:", fontSize = 13.sp)
                            Text("07:17 PM", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Status:", fontSize = 13.sp)
                            Text("Paid", fontWeight = FontWeight.Bold, color = DineEasyGreen, fontSize = 13.sp)
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.padding(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DineEasyButton(
                    text = "Track Order",
                    onClick = { viewModel.navigateTo(Screen.TrackOrder) },
                    color = DineEasyGreen,
                    testTagStr = "sum_track_btn"
                )
                DineEasyButton(
                    text = "Back to Home",
                    onClick = { viewModel.returnToHome() },
                    color = DineEasyGreenLight,
                    contentColor = DineEasyGreen,
                    testTagStr = "sum_home_btn"
                )
            }
        }
    }
}

// --- HIGH FIDELITY REAL-TIME DELIVERY MAP & TRACKING SCREEN ---
@Composable
fun TrackOrderScreen(
    viewModel: DineEasyViewModel
) {
    // Animation for motor scooter delivery icon coordinate along custom vector canvas
    val infiniteTransition = rememberInfiniteTransition()
    val animatedProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Order Tracking",
                onBackClick = { viewModel.returnToHome() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // MAP VIEW representation via dynamic Canvas drawings (Matches sketch 2 & 3, black styled Google Map route layout)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.55f)
                    .background(Color(0xFF1E293B))
            ) {
                // Drawing delivery map path
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Drawing grid background blocks
                    drawRect(color = Color(0xFF111827))

                    // Draw winding blue transport line
                    val path = Path().apply {
                        moveTo(w * 0.15f, h * 0.3f)
                        quadraticTo(w * 0.4f, h * 0.15f, w * 0.5f, h * 0.45f)
                        quadraticTo(w * 0.6f, h * 0.75f, w * 0.85f, h * 0.7f)
                    }

                    // Stroke route path
                    drawPath(
                        path = path,
                        color = DineEasyGreen,
                        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                    )

                    // Draw start dot (Restaurant)
                    drawCircle(color = Color.White, radius = 9.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.15f, h * 0.3f))
                    drawCircle(color = Color.Red, radius = 5.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.15f, h * 0.3f))

                    // Draw end dot (Your Home)
                    drawCircle(color = Color.White, radius = 10.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.85f, h * 0.7f))
                    drawCircle(color = DineEasyGreen, radius = 6.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.85f, h * 0.7f))

                    // Draw active scooter visual moving along path using simple linear animation coordinates
                    // Coordinates mapped
                    val currentX = (w * 0.15f) + ((w * 0.85f) - (w * 0.15f)) * animatedProgress
                    val currentY = (h * 0.3f) + ((h * 0.7f) - (h * 0.3f)) * animatedProgress

                    drawCircle(
                        color = Color.White,
                        radius = 12.dp.toPx(),
                        center = androidx.compose.ui.geometry.Offset(currentX, currentY)
                    )
                    drawCircle(
                        color = DineEasyGreen,
                        radius = 8.dp.toPx(),
                        center = androidx.compose.ui.geometry.Offset(currentX, currentY)
                    )
                }

                // Overlay estimated bubble details
                Card(
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth(0.9f),
                    colors = CardDefaults.cardColors(containerColor = DineEasyDarkBackground),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Estimated Delivery Time", color = Color.Gray, fontSize = 11.sp)
                            Text("25 min", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                            Text("1.3 km left", color = DineEasyGreen, fontSize = 12.sp)
                        }
                        Icon(Icons.Filled.DirectionsBike, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(36.dp))
                    }
                }
            }

            // DELIVERY STEPPERS SHEET (Matches sketch details inside second row)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.45f)
                    .background(Color.White)
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Delivery Status Timeline", fontWeight = FontWeight.Bold, fontSize = 16.sp)

                    Divider()

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(32.dp)
                                .background(DineEasyGreenLight, CircleShape)
                        ) {
                            Text("🍳", fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Kitchen Prep Successful", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Order compiled, baked and dispatched", fontSize = 11.sp, color = Color.Gray)
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Text("Completed", color = DineEasyGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(32.dp)
                                .background(DineEasyGreenLight, CircleShape)
                        ) {
                            Text("🛵", fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Delivery Dispatch", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Pilot on highroad heading to Deraniyagala", fontSize = 11.sp, color = Color.Gray)
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        CircularProgressIndicator(modifier = Modifier.size(16.dp), color = DineEasyGreen, strokeWidth = 2.dp)
                    }
                }

                DineEasyButton(
                    text = "Verify Pin & Complete",
                    onClick = { viewModel.navigateTo(Screen.VerifyOrderPin) },
                    color = DineEasyGreen,
                    testTagStr = "verify_pin_nav"
                )
            }
        }
    }
}

// --- VERIFY ORDER PIN AND FINALIZE DELIVERY ---
@Composable
fun VerifyOrderPinScreen(
    viewModel: DineEasyViewModel
) {
    var pinValue by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Order Delivery",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(80.dp)
                        .background(DineEasyGreenLight, CircleShape)
                ) {
                    Icon(Icons.Filled.Security, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(40.dp))
                }

                Text("Enter Pin number", fontWeight = FontWeight.Bold, fontSize = 22.sp)

                // 4 Blocks Visual Representation (Matches Sketch 5)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    for (i in 0..3) {
                        val char = if (i < pinValue.length) pinValue[i].toString() else ""
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(56.dp)
                                .background(DineEasyGreenLight, RoundedCornerShape(8.dp))
                                .border(2.dp, if (char.isNotEmpty()) DineEasyGreen else Color.LightGray, RoundedCornerShape(8.dp))
                        ) {
                            Text(char, fontWeight = FontWeight.Black, fontSize = 22.sp, color = TextDark)
                        }
                    }
                }

                // Simple dial input bound to string
                Row(
                    modifier = Modifier.fillMaxWidth(0.9f),
                    horizontalArrangement = Arrangement.Center
                ) {
                    OutlinedTextField(
                        value = pinValue,
                        onValueChange = { if (it.length <= 4 && it.all { char -> char.isDigit() }) pinValue = it },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        placeholder = { Text("Click to type dispatch pin code") },
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = DineEasyGreen),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Text(
                    text = "Verify the 4-digit code provided to you on confirmation or by dispatch driver.",
                    fontSize = 11.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                if (showError) {
                    Text("Pin validated. Verification successful!", color = DineEasyGreen, fontWeight = FontWeight.Bold)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                DineEasyButton(
                    text = "Verify Order",
                    onClick = {
                        showError = true
                        viewModel.navigateTo(Screen.GiveFeedback)
                    },
                    color = Color(0xFF1E293B),
                    testTagStr = "submit_verify_pin"
                )
            }
        }
    }
}

// --- GIVES FEEDBACK SCRIPTS ---
@Composable
fun GiveFeedbackScreen(
    viewModel: DineEasyViewModel
) {
    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Give Feedback",
                onBackClick = { viewModel.returnToHome() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Partner restaurant name display (Matches visual 1)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DineEasyGreen)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(50.dp)
                                .background(Color.White, CircleShape)
                        ) {
                            Icon(Icons.Filled.Restaurant, contentDescription = null, tint = DineEasyGreen)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Mass sreet Bakery", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("⭐ 5.0 (5k+)", color = Color.White.copy(alpha = 0.9f), fontSize = 12.sp)
                        }
                    }
                }

                Text(
                    text = "Rate your Experience",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(top = 10.dp)
                )

                // Stars rating bar selector
                DineEasyStarRating(
                    rating = viewModel.feedbackRating,
                    onRatingSelected = { viewModel.feedbackRating = it }
                )

                // Comments input text field box
                OutlinedTextField(
                    value = viewModel.feedbackComment,
                    onValueChange = { viewModel.feedbackComment = it },
                    placeholder = { Text("What can we improve? Tell us about the taste, packaging, and dispatch speed...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = DineEasyGreen)
                )

                // Profile card representation in visual 1
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(40.dp)
                                .background(Color.White, CircleShape)
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = DineEasyGreen)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Post as anonymous", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("Your name will be masked in review feeds", fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                }
            }

            DineEasyButton(
                text = "Post Review Feed",
                onClick = { viewModel.submitFeedback() },
                color = DineEasyGreen,
                modifier = Modifier.padding(top = 16.dp),
                testTagStr = "submit_feedback_btn"
            )
        }
    }
}

// --- ACTIVE NOTIFICATIONS SCREEN ---
@Composable
fun NotificationScreen(
    viewModel: DineEasyViewModel
) {
    val notes by viewModel.notifications.collectAsState()

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Notifications",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text("Timeline logs", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Gray)
                }

                items(notes) { note ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(DineEasyGreenLight, CircleShape)
                            ) {
                                Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = DineEasyGreen)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(note.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text(note.time, fontSize = 10.sp, color = Color.LightGray)
                                }
                                Text(note.message, fontSize = 12.sp, color = TextLight, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }

            DineEasyButton(
                text = "Go to Home",
                onClick = { viewModel.returnToHome() },
                color = DineEasyGreen,
                testTagStr = "notif_go_home"
            )
        }
    }
}

// --- HELP CENTER & HELP DESK PORTAL ---
@Composable
fun HelpCenterScreen(
    viewModel: DineEasyViewModel
) {
    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Help Center",
                onBackClick = { viewModel.navigateBack() }
            )
        },
        bottomBar = {
            DineEasyBottomBar(currentScreen = Screen.HelpCenter, onNavigate = { viewModel.navigateTo(it) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Hi, how can we help you?",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start
                )

                // 2x2 GRID OF LARGE GREEN BOXES (Matches sketch 1 help menu)
                Row(modifier = Modifier.fillMaxWidth()) {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp)
                            .clickable { },
                        colors = CardDefaults.cardColors(containerColor = DineEasyGreen)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Default.RocketLaunch, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Getting started", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp)
                            .clickable { viewModel.navigateTo(Screen.PaymentMethod) },
                        colors = CardDefaults.cardColors(containerColor = DineEasyGreen)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Default.Payment, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Payments", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth()) {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp)
                            .clickable { viewModel.navigateTo(Screen.UserProfile) },
                        colors = CardDefaults.cardColors(containerColor = DineEasyGreen)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Default.Settings, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Settings", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp)
                            .clickable { },
                        colors = CardDefaults.cardColors(containerColor = DineEasyGreen)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Default.ContactSupport, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("FAQs", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Contact Customer Desk", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("Standard turnaround under 5 mins", fontSize = 11.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            IconButton(onClick = {}, modifier = Modifier.background(Color.White, CircleShape)) {
                                Icon(Icons.Default.Phone, contentDescription = null, tint = DineEasyGreen)
                            }
                            IconButton(onClick = {}, modifier = Modifier.background(Color.White, CircleShape)) {
                                Icon(Icons.Default.Email, contentDescription = null, tint = DineEasyGreen)
                            }
                        }
                    }
                }
            }

            Box(modifier = Modifier.padding(top = 16.dp)) {
                Text(
                    "DineEasy Support Protocol v1.0. Colombo central offices.",
                    fontSize = 11.sp,
                    color = Color.LightGray,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

// --- USER PROFILE DASHBOARD MAIN SCREEN ---
@Composable
fun UserProfileScreen(
    viewModel: DineEasyViewModel
) {
    val user by viewModel.userProfile.collectAsState()

    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "My Profile",
                onBackClick = { viewModel.returnToHome() }
            )
        },
        bottomBar = {
            DineEasyBottomBar(currentScreen = Screen.UserProfile, onNavigate = { viewModel.navigateTo(it) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // Header Profile Card (Matches Picture Set 7 "dash board" design)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DineEasyGreenLight),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(70.dp)
                                .background(Color.White, CircleShape)
                                .border(2.dp, DineEasyGreen, CircleShape)
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(40.dp))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(user.name, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextDark)
                            Text(user.email, fontSize = 12.sp, color = Color.Gray)
                            Text(user.phone, fontSize = 11.sp, color = Color.Gray)
                        }
                        IconButton(
                            onClick = { viewModel.navigateTo(Screen.EditProfile) },
                            modifier = Modifier.background(DineEasyGreen, CircleShape)
                        ) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit Profile", tint = Color.White)
                        }
                    }
                }

                // Row links lists as specified in Picture set 7 "dash board" screen
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ProfileMenuRow("Accounts", Icons.Default.ManageAccounts) { viewModel.navigateTo(Screen.EditProfile) }
                    ProfileMenuRow("My Orders", Icons.Default.ReceiptLong) { viewModel.navigateTo(Screen.CartList) }
                    ProfileMenuRow("Payments", Icons.Default.Payment) { viewModel.navigateTo(Screen.PaymentMethod) }
                    ProfileMenuRow("Location", Icons.Default.Map) { viewModel.navigateTo(Screen.TrackOrder) }
                    ProfileMenuRow("About Us", Icons.Default.Info) { }
                    ProfileMenuRow("Feedback", Icons.Default.RateReview) { viewModel.navigateTo(Screen.GiveFeedback) }
                    ProfileMenuRow("Help Center", Icons.Default.HelpCenter) { viewModel.navigateTo(Screen.HelpCenter) }
                }
            }

            Column(
                modifier = Modifier.padding(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Destructive logout / Delete account (Matches layout 7)
                DineEasyButton(
                    text = "Log out",
                    onClick = { viewModel.deleteProfile() },
                    color = Color(0xFF1E293B),
                    testTagStr = "logout_btn"
                )

                DineEasyButton(
                    text = "Delete Account",
                    onClick = { viewModel.navigateTo(Screen.DeleteProfileConfirm) },
                    color = AlertRed,
                    testTagStr = "delete_acct_nav"
                )
            }
        }
    }
}

@Composable
fun ProfileMenuRow(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
        border = BorderStroke(1.dp, Color(0xFFE5E7EB))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Gray)
        }
    }
}

// --- EDIT PROFILE DETAILED FORM ---
@Composable
fun EditProfileScreen(
    viewModel: DineEasyViewModel
) {
    Scaffold(
        topBar = {
            DineEasyTopBar(
                title = "Edit Profile",
                onBackClick = { viewModel.navigateBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(80.dp)
                        .background(DineEasyGreenLight, CircleShape)
                        .border(2.dp, DineEasyGreen, CircleShape)
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = DineEasyGreen, modifier = Modifier.size(44.dp))
                }

                Spacer(modifier = Modifier.height(10.dp))

                DineEasyTextField(
                    value = viewModel.nameInput,
                    onValueChange = { viewModel.nameInput = it },
                    label = "Full Name",
                    leadingIcon = Icons.Default.Person,
                    testTagStr = "edit_name_field"
                )

                DineEasyTextField(
                    value = viewModel.emailInput,
                    onValueChange = { viewModel.emailInput = it },
                    label = "Email Address",
                    leadingIcon = Icons.Default.Email,
                    testTagStr = "edit_email_field"
                )

                DineEasyTextField(
                    value = viewModel.phoneInput,
                    onValueChange = { viewModel.phoneInput = it },
                    label = "Phone Number",
                    leadingIcon = Icons.Default.Phone,
                    keyboardType = KeyboardType.Phone,
                    testTagStr = "edit_phone_field"
                )

                DineEasyTextField(
                    value = viewModel.addressInput,
                    onValueChange = { viewModel.addressInput = it },
                    label = "Address",
                    leadingIcon = Icons.Default.Home,
                    testTagStr = "edit_address_field"
                )

                DineEasyTextField(
                    value = viewModel.locationInput,
                    onValueChange = { viewModel.locationInput = it },
                    label = "Location",
                    leadingIcon = Icons.Default.Map,
                    testTagStr = "edit_loc_field"
                )
            }

            DineEasyButton(
                text = "Save Profile Changes",
                onClick = { viewModel.saveProfile() },
                color = DineEasyGreen,
                modifier = Modifier.padding(top = 24.dp),
                testTagStr = "save_profile_btn"
            )
        }
    }
}

// --- DELETE PROFILE DIALOG / CONFIRM MODAL SCREEN ---
@Composable
fun DeleteProfileConfirmScreen(
    viewModel: DineEasyViewModel
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x99000000)) // Semi-transparent modal backdrop, visual elegance
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Large red cross check (Matches Layout 7 "delete profile" modal popup)
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(70.dp)
                        .background(Color(0xFFFEE2E2), CircleShape)
                        .border(3.dp, AlertRed, CircleShape)
                ) {
                    Text("❌", fontSize = 28.sp)
                }

                Text(
                    text = "Are you sure ?",
                    fontWeight = FontWeight.Black,
                    fontSize = 22.sp,
                    color = TextDark
                )

                Text(
                    text = "Do you really want to delete these records? This process cannot be undone and your active table bookings and orders will be purged.",
                    fontSize = 13.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Button(
                        onClick = { viewModel.navigateBack() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = TextDark),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel", fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = { viewModel.deleteProfile() },
                        colors = ButtonDefaults.buttonColors(containerColor = AlertRed, contentColor = Color.White),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("confirm_delete")
                    ) {
                        Text("Delete", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
