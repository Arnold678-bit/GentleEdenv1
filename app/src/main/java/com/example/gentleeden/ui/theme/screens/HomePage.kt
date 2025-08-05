package com.example.gentleeden.ui.theme.screens

import android.content.Context
import android.net.Uri
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.core.content.edit
import androidx.navigation.NavHostController
import com.example.gentleeden.R
// Assuming SentenceWithIcon is in this package, adjust if it's elsewhere
// import com.example.gentleeden.components.SentenceWithIcon // If it's in a sub-package 'components'
// import com.example.gentleeden.data.SentenceWithIconData // If you have a data class for it

import com.google.accompanist.pager.* // Ensure you have this dependency
import kotlinx.coroutines.*

// Define the Trainer data class if it's not defined elsewhere
data class Trainer(
    val imageRes: Int,
    val name: String,
    val bio: String
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF6200EE),
    onPrimary = Color.White,
    secondary = Color(0xFF03DAC6), // Added for completeness, adjust as needed
    onSecondary = Color.Black,   // Added for completeness, adjust as needed
    background = Color(0xFFF5F5F5),
    onBackground = Color(0xFF000000),
    surface = Color(0xFFFFFFFF), // Added for completeness, adjust as needed
    onSurface = Color(0xFF000000), // Added for completeness, adjust as needed
    surfaceVariant = Color(0xFFE0E0E0) // Used in TrainerCard
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFBB86FC),
    onPrimary = Color.Black,
    secondary = Color(0xFF03DAC6), // Added for completeness, adjust as needed
    onSecondary = Color.Black,   // Added for completeness, adjust as needed
    background = Color(0xFF121212),
    onBackground = Color(0xFFE0E0E0),
    surface = Color(0xFF121212),   // Added for completeness, adjust as needed
    onSurface = Color(0xFFE0E0E0), // Added for completeness, adjust as needed
    surfaceVariant = Color(0xFF373737) // Used in TrainerCard
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPagerApi::class)
@Composable
fun HomePage(navHostController: NavHostController, isDarkTheme: Boolean = false) {
    val context = LocalContext.current
    val sharedPrefs = context.getSharedPreferences("login_prefs", Context.MODE_PRIVATE)

    var isLoggedIn by rememberSaveable { mutableStateOf(sharedPrefs.getBoolean("loggedIn", false)) }
    var savedEmail by rememberSaveable { mutableStateOf(sharedPrefs.getString("savedEmail", "") ?: "") }
    var email by remember { mutableStateOf(savedEmail) }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current

    val trainers = listOf(
        Trainer(R.drawable.kinomacgregor, "Kino MacGregor", "Certified Ashtanga coach"),
        Trainer(R.drawable.tarastiles, "Taras Tiles", "Yoga Instructor & founder of Strala Yoga"),
        Trainer(R.drawable.adrienemishler, "Adriene Mishler", "Mindfulness & Stretching Guru"),
        Trainer(R.drawable.kathrynbudig, "Kathryn Budig", "Certified Yoga Instructor")
    )

    val pagerStateTrainers = rememberPagerState()
    LaunchedEffect(key1 = pagerStateTrainers.currentPage) { // Relaunch if page changes externally
        while (true) {
            delay(3000)
            val next = (pagerStateTrainers.currentPage + 1) % trainers.size
            pagerStateTrainers.animateScrollToPage(next)
        }
    }

    MaterialTheme(colorScheme = if (isDarkTheme) DarkColors else LightColors) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet { // Recommended for M3
                    Column(modifier = Modifier.padding(16.dp)) {
                        DrawerItem("Home") { scope.launch { drawerState.close() } }
                        DrawerItem("Logout") {
                            isLoggedIn = false
                            sharedPrefs.edit {
                                putBoolean("loggedIn", false)
                                remove("savedEmail")
                            }
                            email = ""
                            password = ""
                            savedEmail = ""
                            scope.launch { drawerState.close() }
                        }
                    }
                }
            }
        ) {
            Scaffold(
                topBar = {
                    val infiniteTransition = rememberInfiniteTransition(label = "neonAnim")

                    val animatedColor by infiniteTransition.animateColor(
                        initialValue = Color(0xFFE91E63),
                        targetValue = Color(0xFF00BCD4),
                        animationSpec = infiniteRepeatable(
                            animation = tween(durationMillis = 1200),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "neonAnimColor"
                    )

                    TopAppBar(
                        title = {
                            Text(
                                text = "GentleEden",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = animatedColor,
                                style = LocalTextStyle.current.copy(
                                    shadow = Shadow(
                                        color = animatedColor.copy(alpha = 0.7f),
                                        offset = Offset(2f, 2f),
                                        blurRadius = 12f
                                    )
                                )
                            )
                        },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Open Drawer")
                            }
                        }
                    )
                },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = { scope.launch { scrollState.animateScrollTo(0) } },
                        containerColor = MaterialTheme.colorScheme.primary
                    ) {
                        Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Scroll Up")
                    }
                }
            ) { paddingValues ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(paddingValues) // Use paddingValues from Scaffold
                        .padding(horizontal = 16.dp)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    if (!isLoggedIn) {
                        LoginForm(
                            email = email,
                            password = password,
                            passwordVisible = passwordVisible,
                            onEmailChange = { email = it },
                            onPasswordChange = { password = it },
                            onToggleVisibility = { passwordVisible = !passwordVisible },
                            onLogin = {
                                if (email.isNotBlank() && password.isNotBlank()) {
                                    isLoggedIn = true
                                    sharedPrefs.edit {
                                        putBoolean("loggedIn", true)
                                        putString("savedEmail", email)
                                    }
                                    savedEmail = email
                                    focusManager.clearFocus()
                                }
                            }
                        )
                        // Removed return@Column as it's not standard practice here.
                        // The content below will simply not be composed if !isLoggedIn.
                    } else { // Show this content only if logged in
                        WelcomeBanner()

                        MotivationalBlock(
                            title = "Start where you are, breathe, and grow.",
                            text = "This is your space to slow down, listen inward, and let your breath guide the way. Welcome to a journey of mindful motion and inner peace."
                        )

                        HorizontalPager(count = trainers.size, state = pagerStateTrainers) { page ->
                            TrainerCard(trainers[page])
                        }
                        // Add indicator for trainers pager if desired
                        HorizontalPagerIndicator(
                            pagerState = pagerStateTrainers,
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .padding(8.dp),
                            activeColor = MaterialTheme.colorScheme.primary
                        )

                        MotivationalBlock(
                            title = "Begin again, as many times as you need.",
                            text = "Just as the moon renews itself each month, so can you. Growth doesn’t demand perfection — only your willingness to return, again and again."
                        )

                        JoinGentleEdenSection()
                    }
                }
            }
        }
    }
}

@Composable
fun LoginForm(
    email: String,
    password: String,
    passwordVisible: Boolean,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onToggleVisibility: () -> Unit,
    onLogin: () -> Unit
) {
    Text("Login to continue", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
    Spacer(Modifier.height(16.dp))

    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        label = { Text("Email") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(12.dp))

    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        label = { Text("Password") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = onToggleVisibility) {
                Icon(
                    imageVector = if (passwordVisible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                    contentDescription = if (passwordVisible) "Hide password" else "Show password"
                )
            }
        },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(16.dp))
    Button(onClick = onLogin, modifier = Modifier.fillMaxWidth()) {
        Text("Login")
    }
    Spacer(Modifier.height(16.dp))
}

@Composable
fun DrawerItem(text: String, onClick: () -> Unit) {
    Text(
        text = text,
        fontSize = 18.sp,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        color = MaterialTheme.colorScheme.onSurface // Use appropriate color from theme
    )
}

@Composable
fun WelcomeBanner() {
    Text(
        text = "Welcome",
        fontSize = 40.sp,
        fontWeight = FontWeight.ExtraBold,
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(
                    listOf(
                        Color(0xFF7C4DFF),
                        Color(0xFF00BCD4),
                        Color(0xFFFF4081)
                    )
                )
            )
            .padding(20.dp),
        color = Color.White
    )
    Spacer(modifier = Modifier.height(16.dp))
    Image(
        painter = painterResource(id = R.drawable.yoga), // Ensure this drawable exists
        contentDescription = "Yoga Image",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp) // Adjusted height for potentially better visuals
    )
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun MotivationalBlock(title: String, text: String) {
    TextTitle(title, MaterialTheme.colorScheme.onBackground)
    Spacer(modifier = Modifier.height(8.dp)) // Add some space between title and text
    Text(
        text = text,
        fontSize = 18.sp,
        lineHeight = 28.sp,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black.copy(alpha = 0.8f)) // Slightly transparent black for better blending
            .padding(16.dp),
        color = Color.White
    )
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun TrainerCard(trainer: Trainer) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = trainer.imageRes), // Ensure these drawables exist
                contentDescription = trainer.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .aspectRatio(16f / 9f) // Maintain aspect ratio
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(trainer.name, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(trainer.bio, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f))
        }
    }
}

@OptIn(ExperimentalPagerApi::class)
@Composable
fun JoinGentleEdenSection() {
    val testimonials = listOf(
        " “As a beginner, I always feared I wouldn’t fit into a wellness space. But GentleEden never made me feel like I had to be more flexible, more spiritual, or more 'zen' to be worthy of peace. The sessions meet me exactly where I am. Now, my yoga practice isn’t about getting better — it’s about returning to myself with kindness, again and again.” -Amina,Nairobi",
        "“I came to GentleEden during one of the hardest seasons of my life — grief, burnout, and emotional exhaustion had worn me down. This platform became a soft place to land. The words spoken during each practice feel like medicine, and I’ve learned that healing doesn’t have to be loud or fast — it can be slow, intentional, and even gentle.”– Noah,Kakamega",
        "“What sets GentleEden apart is its soul. I’ve tried other apps where everything felt rushed or superficial. Here, it’s like each session is crafted with presence and empathy. The instructors guide with such warmth that I feel seen, even through my screen. I’m stronger, yes — but more importantly, I’m softer in the best way.” – Zawadi,Kisumu",
        "“GentleEden has become part of my daily ritual. It’s no longer just about doing yoga poses — it’s about reclaiming a quiet space within myself. I’ve learned how to slow down, how to breathe, how to listen. My anxiety has eased, my sleep has improved, and for the first time in years, I feel in tune with my own body and spirit.” – Mwende,Eldoret",
        "“There were days I opened the app not to stretch or meditate, but just to hear someone speak gently to me. The trainers here don’t just guide poses — they remind you that rest is sacred, that slowness is powerful, and that healing can come quietly. GentleEden gave me the permission I didn’t know I needed — to rebuild, restart, and reimagine my life in peaceful, intentional ways.” Kibe,35, recovering from burnout– ",
        "“GentleEden gave me more than a practice — it gave me a pause. In a world that constantly demands movement and hustle, this app helped me rediscover stillness. And in that stillness, I’ve uncovered parts of myself I’d buried beneath busyness. Their flows are thoughtful, their meditations sincere, and their words — they feel like they’re written just for me. This isn’t just yoga. It’s remembrance of self.” – Diana,41,navigating emotional healing"
    )
    val pagerStateTestimonials = rememberPagerState()
    LaunchedEffect(key1 = pagerStateTestimonials.currentPage) { // Relaunch if page changes externally
        while (true) {
            delay(4000)
            pagerStateTestimonials.animateScrollToPage((pagerStateTestimonials.currentPage + 1) % testimonials.size)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.9f)) // Use theme background
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextTitle("See why thousands trust GentleEden", MaterialTheme.colorScheme.onBackground)
        Spacer(Modifier.height(8.dp))
        Text("Experience personalized yoga & wellness from expert trainers.", fontSize = 16.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f))
        Spacer(Modifier.height(16.dp))

        HorizontalPager(count = testimonials.size, state = pagerStateTestimonials) { page ->
            Card(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row {
                        repeat(5) {
                            Icon(Icons.Default.Star, contentDescription = "Star", tint = Color.Yellow)
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        testimonials[page],
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        HorizontalPagerIndicator(
            pagerState = pagerStateTestimonials,
            activeColor = MaterialTheme.colorScheme.primary,
            inactiveColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Button(
            onClick = { /* TODO: Implement Join action */ },
            modifier = Modifier.fillMaxWidth(0.8f) // Make button not fully wide
        ) {
            Text("Join the GentleEden Family")
        }
        Spacer(Modifier.height(24.dp)) // Increased spacing

        Image(
            painter = painterResource(id = R.drawable.yoga5), // Ensure this drawable exists
            contentDescription = "Yoga meditation scene",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp) // Adjusted height
                .aspectRatio(16f / 9f)
        )
        Spacer(Modifier.height(24.dp))

        TextTitle("Expert guidance, tailored to you", MaterialTheme.colorScheme.onBackground)
        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Placeholder for SentenceWithIcon - Ensure this composable is defined
            // For now, I'll add a simple Text, replace with your actual component
            // SentenceWithIcon() // Your actual component call
            // SentenceWithIcon()
            // SentenceWithIcon()

            // Example of what SentenceWithIcon might be if it's simple:
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Text("Personalized plans", color = MaterialTheme.colorScheme.onBackground)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Spa, contentDescription = null, tint = MaterialTheme.colorScheme.primary) // Example icon
                Spacer(Modifier.width(8.dp))
                Text("Mindfulness exercises", color = MaterialTheme.colorScheme.onBackground)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.SelfImprovement, contentDescription = null, tint = MaterialTheme.colorScheme.primary) // Example icon
                Spacer(Modifier.width(8.dp))
                Text("Grow at your own pace", color = MaterialTheme.colorScheme.onBackground)
            }
        }
        Spacer(Modifier.height(16.dp)) // Add some padding at the end

        Column() {
            VideoPlayer(
               Uri.parse("https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"))

        }

    }
}

@Composable
fun TextTitle(text: String, color: Color?) {
    Text(
        text = text,
        fontSize = 32.sp,
        fontWeight = FontWeight.ExtraBold,
        color = color ?: MaterialTheme.colorScheme.onBackground, // Use theme color if null
        // maxLines = 2, // Consider removing if it causes unintended truncation
        lineHeight = 40.sp,
        textAlign = TextAlign.Center, // Often good for titles
        modifier = Modifier.fillMaxWidth() // Ensure title can span width
    )
}
