package com.example.ui.dineeasy

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DineEasyGreen
import com.example.ui.theme.DineEasyGreenLight
import com.example.ui.theme.RatingGold
import com.example.ui.theme.SoftGray
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextLight
import com.example.ui.theme.MutedBlueAccent
import com.example.ui.theme.SoftTeal
import com.example.ui.theme.PaleMint

import androidx.compose.foundation.Image
import androidx.compose.runtime.remember
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

// --- STYLISH DINEEASY APP CORNER STANDARD ---
val OutlinedShape = RoundedCornerShape(12.dp)
val SoftCardShape = RoundedCornerShape(16.dp)

// --- TOP APPLICATION HEADER BAR WITH ACTION CONTROLS ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DineEasyTopBar(
    title: String,
    onBackClick: (() -> Unit)? = null,
    onNotificationClick: (() -> Unit)? = null,
    backgroundColor: Color = MaterialTheme.colorScheme.background,
    contentColor: Color = MaterialTheme.colorScheme.onBackground
) {
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = backgroundColor,
            titleContentColor = contentColor,
            navigationIconContentColor = contentColor,
            actionIconContentColor = contentColor
        ),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.RestaurantMenu,
                    contentDescription = "Logo icon",
                    tint = DineEasyGreen,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    letterSpacing = 0.5.sp
                )
            }
        },
        navigationIcon = {
            if (onBackClick != null) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.testTag("back_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back backstack navigation"
                    )
                }
            }
        },
        actions = {
            if (onNotificationClick != null) {
                IconButton(
                    onClick = onNotificationClick,
                    modifier = Modifier.testTag("notice_bell_button")
                ) {
                    BadgedBox(badge = {
                        Badge(containerColor = DineEasyGreen) {
                            Text("2", color = Color.White)
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = "Display active notices"
                        )
                    }
                }
            }
        },
        modifier = Modifier.shadow(2.dp)
    )
}

// --- CURVED STYLIZED BOTTOM NAVIGATION BAR ---
@Composable
fun DineEasyBottomBar(
    currentScreen: Screen,
    onNavigate: (Screen) -> Unit
) {
    Surface(
        color = Color(0xF0EDFDF9), // Very light translucent mint-white overlay
        border = BorderStroke(1.dp, Color(0x33A7E8E1)), // Soft aqua border
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tab 1: Home
            BottomTabItem(
                icon = Icons.Default.Home,
                label = "Home",
                selected = currentScreen is Screen.Home,
                onClick = { onNavigate(Screen.Home) },
                testTag_ = "nav_home"
            )

            // Tab 2: Orders / Active Bookings
            BottomTabItem(
                icon = Icons.Default.BarChart, // Analytics representation
                label = "Analytics",
                selected = currentScreen is Screen.HelpCenter,
                onClick = { onNavigate(Screen.HelpCenter) },
                testTag_ = "nav_analytics"
            )

            // Dynamic Raised Center Action (Food Menu / Table selector)
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .offset(y = (-18).dp)
                    .size(56.dp)
                    .shadow(6.dp, CircleShape)
                    .background(DineEasyGreen, CircleShape)
                    .clip(CircleShape)
                    .clickable { onNavigate(Screen.FoodMenu) }
                    .testTag("nav_quick_add")
            ) {
                Icon(
                    imageVector = Icons.Default.Fastfood,
                    contentDescription = "Quick Order Menu",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            // Tab 3: Cart List / Pay
            BottomTabItem(
                icon = Icons.Default.ReceiptLong,
                label = "My Bill",
                selected = currentScreen is Screen.CartList,
                onClick = { onNavigate(Screen.CartList) },
                testTag_ = "nav_my_bill"
            )

            // Tab 4: Account profile
            BottomTabItem(
                icon = Icons.Default.Person,
                label = "Account",
                selected = currentScreen is Screen.UserProfile || currentScreen is Screen.EditProfile,
                onClick = { onNavigate(Screen.UserProfile) },
                testTag_ = "nav_account"
            )
        }
    }
}

@Composable
fun BottomTabItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag_: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(8.dp)
            .testTag(testTag_)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) DineEasyGreen else Color(0xFF53716B), // Muted dark teal-slate for amazing high-fidelity legibility
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) DineEasyGreen else Color(0xFF53716B)
        )
    }
}

// --- REUSABLE FORM TEXT FIELDS (CUSTOM STYLED) ---
@Composable
fun DineEasyTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    leadingIcon: ImageVector? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    modifier: Modifier = Modifier,
    testTagStr: String = ""
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, fontSize = 14.sp) },
        placeholder = { Text(placeholder, fontSize = 14.sp, color = Color.Gray) },
        leadingIcon = leadingIcon?.let { { Icon(it, contentDescription = null, tint = DineEasyGreen) } },
        singleLine = true,
        shape = OutlinedShape,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = DineEasyGreen,
            focusedLabelColor = DineEasyGreen,
            cursorColor = DineEasyGreen
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag(testTagStr)
    )
}

// --- INTERACTIVE SELECTABLE RATING STARS BAR ---
@Composable
fun DineEasyStarRating(
    rating: Int,
    onRatingSelected: (Int) -> Unit,
    starSize: Int = 36,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..5) {
            Icon(
                imageVector = if (i <= rating) Icons.Filled.Star else Icons.Outlined.Star,
                contentDescription = "Rating $i stars",
                tint = if (i <= rating) RatingGold else Color.LightGray,
                modifier = Modifier
                    .size(starSize.dp)
                    .clickable { onRatingSelected(i) }
                    .padding(2.dp)
            )
        }
    }
}

// --- BUTTON WIDGET WITH DYNAMIC ACCENTS ---
@Composable
fun DineEasyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = DineEasyGreen,
    contentColor: Color = Color.White,
    enabled: Boolean = true,
    testTagStr: String = ""
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = contentColor,
            disabledContainerColor = Color.LightGray
        ),
        shape = RoundedCornerShape(24.dp), // Pill style as in sketches
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .testTag(testTagStr)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
    }
}

// --- CHEF PROFILE DECORATION AND APP BRAND HEADER ---
@Composable
fun DineEasyBrandHeader(
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(80.dp)
                    .background(DineEasyGreenLight, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Restaurant,
                    contentDescription = "DineEasy Chef",
                    tint = DineEasyGreen,
                    modifier = Modifier.size(44.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Dine",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 28.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Easy",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 28.sp,
                    color = DineEasyGreen
                )
            }
            Text(
                text = "Authentic Dining & Easy Bookings",
                fontSize = 13.sp,
                color = Color.Gray,
                letterSpacing = 0.5.sp
            )
        }
    }
}

// --- DYNAMIC LOCAL FOOD IMAGE RESOLVER ---
@Composable
fun LocalFoodImage(
    imageName: String,
    contentDescription: String?,
    modifier: Modifier = Modifier
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val resourceId = remember(imageName) {
        if (imageName.isEmpty()) null
        else {
            val resId = context.resources.getIdentifier(imageName, "drawable", context.packageName)
            if (resId != 0) resId else null
        }
    }

    if (resourceId != null) {
        Image(
            painter = painterResource(id = resourceId),
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = ContentScale.Crop
        )
    } else {
        // Falling back gracefully to a green vector card
        Box(
            modifier = modifier.background(DineEasyGreenLight),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.LunchDining,
                contentDescription = null,
                tint = DineEasyGreen,
                modifier = Modifier.size(40.dp)
            )
        }
    }
}

