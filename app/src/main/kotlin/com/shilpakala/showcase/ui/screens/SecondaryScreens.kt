package com.shilpakala.showcase.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.shilpakala.showcase.ui.theme.Accent
import com.shilpakala.showcase.ui.theme.Primary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Digital Gallery") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        val items = (1..24).map { i ->
            val material = if (i % 2 == 0) "Stone" else "Wood"
            val location = if (i % 3 == 0) "Karnataka" else if (i % 3 == 1) "Tamil Nadu" else "Kerala"
            val image = when(i % 4) {
                0 -> "https://images.unsplash.com/photo-1567591974574-e852631b1840?w=500"
                1 -> "https://images.unsplash.com/photo-1574170609519-d1d8d4b71f60?w=500"
                2 -> "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=500"
                else -> "https://images.unsplash.com/photo-1549490349-8643362247b5?w=500"
            }
            SculptureItem("$i", "Sculpture #$i", material, location, image)
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(items) { item ->
                GalleryCard(item) { navController.navigate("detail/${item.id}") }
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun GalleryCard(item: SculptureItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp)
    ) {
        Box {
            GlideImage(
                model = item.imageUrl,
                contentDescription = item.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .padding(8.dp)
            ) {
                Text(item.name, color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeritageScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Heritage Stories") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            StorySection(
                "Hoysala Style",
                "The Hoysala style of architecture and sculpture developed between the 11th and 14th centuries in Karnataka. Known for its soapstone carvings involving very fine detail including jewelry and hairstyles.",
                "https://images.unsplash.com/photo-1549490349-8643362247b5?w=500"
            )
            Spacer(modifier = Modifier.height(24.dp))
            StorySection(
                "Chola Bronzes",
                "Crafted during the Chola dynasty in Tamil Nadu, these bronze sculptures are worldwide icons for their lost-wax casting technique and perfect proportions.",
                "https://images.unsplash.com/photo-1574170609519-d1d8d4b71f60?w=500"
            )
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun StorySection(title: String, body: String, imageUrl: String) {
    Column {
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Primary)
        Spacer(modifier = Modifier.height(12.dp))
        GlideImage(
            model = imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(200.dp).clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(body, style = MaterialTheme.typography.bodyLarge)
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalGlideComposeApi::class)
@Composable
fun WorkInProgressScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Work in Progress") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        val wipProjects = listOf(
            WipProject(
                "1", "Dancing Shiva", "Master Artisan Ravi", 
                "https://images.unsplash.com/photo-1574170609519-d1d8d4b71f60?w=500",
                listOf(
                    WipStage("Raw Stone Selection", "Selecting the perfect granite block.", "Oct 12", true, "https://images.unsplash.com/photo-1518991033282-3d5f3fd3544d?w=200"),
                    WipStage("Rough Sketching", "Marking the proportions on stone.", "Oct 25", true, "https://images.unsplash.com/photo-1544413660-299165566b1d?w=200"),
                    WipStage("Chiseling Outlines", "Removing excess stone to reveal basic shape.", "Nov 15", true, "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=200"),
                    WipStage("Fine Detailing", "Carving intricate jewelry and expressions.", "Dec 05", false, "https://images.unsplash.com/photo-1567591974574-e852631b1840?w=200")
                )
            ),
            WipProject(
                "2", "Wooden Elephant", "Shilpi Somnath",
                "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=500",
                listOf(
                    WipStage("Selection of Teak", "Aged teak wood selected for durability.", "Nov 10", true, "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=200"),
                    WipStage("Basic Carving", "Defining the elephant's posture.", "Dec 01", true, "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=200"),
                    WipStage("Sanding & Polishing", "Making the surface smooth.", "Dec 20", false, "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=200")
                )
            )
        )

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            wipProjects.forEach { project ->
                WipProjectCard(project)
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun WipProjectCard(project: WipProject) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                GlideImage(
                    model = project.imageUrl,
                    contentDescription = null,
                    modifier = Modifier.size(60.dp).clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(project.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Primary)
                    Text("By ${project.artist}", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Timeline Status", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            
            project.stages.forEachIndexed { index, stage ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    // Timeline indicator
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(24.dp)) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(if (stage.isCompleted) Color(0xFF4CAF50) else Color.LightGray, RoundedCornerShape(6.dp))
                        )
                        if (index < project.stages.size - 1) {
                            Box(
                                modifier = Modifier
                                    .width(2.dp)
                                    .height(60.dp)
                                    .background(if (stage.isCompleted) Color(0xFF4CAF50) else Color.LightGray)
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    // Stage details
                    Row(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), verticalAlignment = Alignment.Top) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stage.title, fontWeight = FontWeight.Bold, color = if (stage.isCompleted) Color.Black else Color.Gray)
                            Text(stage.description, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            Text(stage.date, style = MaterialTheme.typography.labelSmall, color = Color.LightGray)
                        }
                        GlideImage(
                            model = stage.imageUrl,
                            contentDescription = null,
                            modifier = Modifier.size(50.dp).clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }
    }
}

data class WipProject(val id: String, val name: String, val artist: String, val imageUrl: String, val stages: List<WipStage>)
data class WipStage(val title: String, val description: String, val date: String, val isCompleted: Boolean, val imageUrl: String)

data class Artist(val id: String, val name: String, val bio: String, val location: String, val imageUrl: String, val email: String = "", val phone: String = "")

@OptIn(ExperimentalMaterial3Api::class, ExperimentalGlideComposeApi::class)
@Composable
fun ArtistsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Master Artisans") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        val artists = listOf(
            Artist("1", "Master Shilpi Somnath", "A 5th generation stone carver specializing in Hoysala style idols. Over 30 years of experience in working with black granite.", "Shivarapatna, Karnataka", "https://images.unsplash.com/photo-1544413660-299165566b1d?w=500"),
            Artist("2", "Artisan Ravi", "Expert in bronze casting and Vedic proportions. Known for intricate Nataraja statues.", "Swamimalai, Tamil Nadu", "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=500"),
            Artist("3", "Deva Raj", "Specializes in sandalwood and teak wood carvings of temple architecture.", "Mysuru, Karnataka", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=500")
        )

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            artists.forEach { artist ->
                ArtistListItem(artist) { navController.navigate("artist_profile/${artist.id}") }
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ArtistListItem(artist: Artist, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            GlideImage(
                model = artist.imageUrl,
                contentDescription = artist.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(artist.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, color = Primary)
                Text(artist.location, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                Spacer(modifier = Modifier.height(4.dp))
                Text(artist.bio, maxLines = 2, style = MaterialTheme.typography.bodySmall, color = Color.DarkGray)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalGlideComposeApi::class)
@Composable
fun ArtistProfileScreen(navController: NavController, artistId: String) {
    val context = LocalContext.current
    // Sample details
    val artist = Artist(
        "1", 
        "Master Shilpi Somnath", 
        "A 5th generation stone carver specializing in Hoysala style idols. Over 30 years of experience in working with black granite.", 
        "Shivarapatna, Karnataka", 
        "https://images.unsplash.com/photo-1544413660-299165566b1d?w=500",
        "somnath.shilpi@shilpakala.in",
        "+91 98450 12345"
    )
    
    val galleryItems = (1..6).map { i ->
            val material = "Stone"
            val image = when(i % 3) {
                0 -> "https://images.unsplash.com/photo-1567591974574-e852631b1840?w=500"
                1 -> "https://images.unsplash.com/photo-1574170609519-d1d8d4b71f60?w=500"
                else -> "https://images.unsplash.com/photo-1549490349-8643362247b5?w=500"
            }
            SculptureItem("$i", "Artwork $i", material, artist.location, image)
        }

    val sampleWip = WipProject(
        "3", "Upcoming Ganesha", artist.name,
        "https://images.unsplash.com/photo-1567591974574-e852631b1840?w=500",
        listOf(
            WipStage("Stone Sourcing", "Finding a pure black granite stone.", "Jan 05", true, "https://images.unsplash.com/photo-1518991033282-3d5f3fd3544d?w=200"),
            WipStage("Initial Chipping", "Giving the block a rough shape.", "Jan 20", false, "https://images.unsplash.com/photo-1544413660-299165566b1d?w=200")
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Artist Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Profile Header
            item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
                Column(
                    modifier = Modifier.padding(vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    GlideImage(
                        model = artist.imageUrl,
                        contentDescription = artist.name,
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(artist.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Primary)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                        Text(artist.location, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(artist.bio, textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyLarge)
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Contact Info
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Gray.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                            .padding(16.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        ContactInfoRow(Icons.Default.Email, "Email", artist.email) {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:${artist.email}")
                            }
                            context.startActivity(Intent.createChooser(intent, "Send Email"))
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        ContactInfoRow(Icons.Default.Phone, "Phone", artist.phone) {
                            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${artist.phone.replace(" ", "")}"))
                            context.startActivity(intent)
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_SENDTO).apply {
                                    data = Uri.parse("mailto:${artist.email}")
                                    putExtra(Intent.EXTRA_SUBJECT, "Inquiry for Sculpture Art")
                                }
                                context.startActivity(Intent.createChooser(intent, "Send Email"))
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Primary)
                        ) {
                            Icon(Icons.Default.Message, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("INITIATE CONTACT", fontWeight = FontWeight.Bold)
                        }
                    }
                    
                    Divider(modifier = Modifier.padding(vertical = 16.dp))
                    
                    Text(
                        "Featured Works", 
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.titleLarge, 
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Start
                    )
                }
            }
            
            items(galleryItems) { item ->
                GalleryCard(item) { navController.navigate("detail/${item.id}") }
            }

            // WIP Section
            item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
                Column(modifier = Modifier.padding(vertical = 16.dp)) {
                    Divider(modifier = Modifier.padding(vertical = 16.dp))
                    Text("Work in Progress", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))
                    WipProjectCard(sampleWip)
                }
            }
        }
    }
}

@Composable
fun ContactInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector, 
    label: String, 
    value: String,
    onClick: () -> Unit = {}
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = Primary)
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun ProfileScreen(navController: NavController) {
    GalleryScreen(navController) // Placeholder
}

@Composable
fun FavoritesScreen(navController: NavController) {
    GalleryScreen(navController) // Placeholder
}
