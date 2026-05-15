package com.shilpakala.showcase.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.shilpakala.showcase.ui.theme.Accent
import com.shilpakala.showcase.ui.theme.Primary

@OptIn(ExperimentalMaterial3Api::class, ExperimentalGlideComposeApi::class)
@Composable
fun HomeScreen(navController: NavController) {
    var isSearchExpanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    if (isSearchExpanded) {
        BackHandler {
            isSearchExpanded = false
            searchQuery = ""
        }
    }

    Scaffold(
        topBar = {
            if (isSearchExpanded) {
                TopAppBar(
                    title = {
                        TextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search sculptures...") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                            )
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { 
                            isSearchExpanded = false 
                            searchQuery = ""
                        }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear")
                            }
                        }
                    }
                )
            } else {
                CenterAlignedTopAppBar(
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "SHILPA-KALA",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            )
                            Text(
                                "National Pride",
                                style = MaterialTheme.typography.labelSmall,
                                color = Accent
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                        }
                        IconButton(onClick = { isSearchExpanded = true }) {
                            Icon(Icons.Default.Search, contentDescription = "Search")
                        }
                    }
                )
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") },
                    selected = true,
                    onClick = {}
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.PhotoLibrary, contentDescription = null) },
                    label = { Text("Gallery") },
                    selected = false,
                    onClick = { navController.navigate("gallery") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.People, contentDescription = null) },
                    label = { Text("Artists") },
                    selected = false,
                    onClick = { navController.navigate("artists") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.History, contentDescription = null) },
                    label = { Text("Timeline") },
                    selected = false,
                    onClick = { navController.navigate("wip") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.PersonOutline, contentDescription = null) },
                    label = { Text("Profile") },
                    selected = false,
                    onClick = { navController.navigate("profile") }
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Hero Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            ) {
                GlideImage(
                    model = "https://images.unsplash.com/photo-1549490349-8643362247b5?q=80&w=1000",
                    contentDescription = "Hoysala Sculpture",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)))
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(24.dp)
                ) {
                    Text(
                        "Preserving Heritage.",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Empowering Artisans.\nConnecting Culture.",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { navController.navigate("gallery") },
                        colors = ButtonDefaults.buttonColors(containerColor = Accent),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Explore Gallery", color = Color.White)
                    }
                }
            }

            // Categories Section
            SectionHeader("Explore Categories") { /* View All */ }
            
            val categories = listOf(
                CategoryItem("Stone Sculptures", "https://images.unsplash.com/photo-1518991033282-3d5f3fd3544d?w=500", "gallery"),
                CategoryItem("Wood Carvings", "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=500", "gallery"),
                CategoryItem("Artist Portfolio", "https://images.unsplash.com/photo-1544413660-299165566b1d?w=500", "artists"),
                CategoryItem("Heritage Stories", "https://images.unsplash.com/photo-1564507004663-b6dfb3c824d5?w=500", "heritage"),
                CategoryItem("Work in Progress", "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=500", "wip")
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(categories) { category ->
                    CategoryCard(category) { navController.navigate(category.route) }
                }
            }

            // Featured Section
            SectionHeader("Featured Sculptures") { /* View All */ }
            
            val featured = listOf(
                SculptureItem("1", "Ganesha Idol", "Stone", "Karnataka", "https://images.unsplash.com/photo-1567591974574-e852631b1840?w=500"),
                SculptureItem("2", "Nataraja", "Bronze", "Tamil Nadu", "https://images.unsplash.com/photo-1574170609519-d1d8d4b71f60?w=500"),
                SculptureItem("3", "Wooden Elephant", "Teak Wood", "Kerala", "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=500")
            )

            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                featured.forEach { item ->
                    FeaturedCard(item) { navController.navigate("detail/${item.id}") }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun SectionHeader(title: String, onViewAll: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            "View All >",
            style = MaterialTheme.typography.labelLarge,
            color = Color.Gray,
            modifier = Modifier.clickable { onViewAll() }
        )
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun CategoryCard(category: CategoryItem, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(100.dp)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GlideImage(
            model = category.imageUrl,
            contentDescription = category.name,
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            category.name,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            maxLines = 2
        )
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun FeaturedCard(item: SculptureItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box {
            GlideImage(
                model = item.imageUrl,
                contentDescription = item.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            
            // Favorite Button
            IconButton(
                onClick = {},
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
            ) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = Primary)
            }

            // Info Bar
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.9f))
                    .padding(12.dp)
            ) {
                Text(item.name, fontWeight = FontWeight.Bold, color = Primary)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color.Gray)
                    Text("${item.material} • ${item.location}", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                }
            }
        }
    }
}

data class CategoryItem(val name: String, val imageUrl: String, val route: String)
data class SculptureItem(val id: String, val name: String, val material: String, val location: String, val imageUrl: String)
