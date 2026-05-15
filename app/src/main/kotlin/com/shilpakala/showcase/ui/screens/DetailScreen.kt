package com.shilpakala.showcase.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import kotlinx.coroutines.delay
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.shilpakala.showcase.ui.theme.Accent
import com.shilpakala.showcase.ui.theme.Primary

@OptIn(ExperimentalMaterial3Api::class, ExperimentalGlideComposeApi::class)
@Composable
fun DetailScreen(navController: NavController, sculptureId: String) {
    val context = LocalContext.current
    var scale by remember { mutableStateOf(1f) }
    var isFavorite by remember { mutableStateOf(false) }
    
    val sculptureImages = listOf(
        "https://images.unsplash.com/photo-1567591974574-e852631b1840?w=1000",
        "https://images.unsplash.com/photo-1574170609519-d1d8d4b71f60?w=1000",
        "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?w=1000",
        "https://images.unsplash.com/photo-1549490349-8643362247b5?w=1000"
    )
    
    val pagerState = rememberPagerState(pageCount = { sculptureImages.size })
    
    // Sample data (In a real app, fetch by ID)
    val name = "Ganesha Idol"
    val material = "Black Granite Stone"
    val age = "Modern (Heritage Style)"
    val location = "Shivarapatna, Karnataka"
    val artist = "Master Shilpi Somnath"
    val description = "This exquisite Ganesha idol is carved from a single block of black granite. It follows the traditional Hoysala style of intricate jewelry and detailed expressions. This art form has been preserved for centuries in the village of Shivarapatna."
    val price = "Inquiry Required"
    
    Scaffold(
        bottomBar = {
            BottomAppBar(
                containerColor = Color.White,
                contentPadding = PaddingValues(16.dp)
            ) {
                Button(
                    onClick = {
                        val whatsappUrl = "https://wa.me/910000000000?text=Hello, I am interested in the ${name} (ID: ${sculptureId})"
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(whatsappUrl))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)) // WhatsApp Green
                ) {
                    Icon(Icons.Default.Message, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("ENQUIRE VIA WHATSAPP", fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Horizontal Carousel with Zoom capability
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
                    .background(Color.Black)
            ) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    GlideImage(
                        model = sculptureImages[page],
                        contentDescription = "$name - Image ${page + 1}",
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(scaleX = scale, scaleY = scale)
                            .clickable { if (scale == 1f) scale = 2f else scale = 1f },
                        contentScale = ContentScale.Fit
                    )
                }

                // Pager Indicators
                Row(
                    Modifier
                        .height(50.dp)
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter),
                    horizontalArrangement = Arrangement.Center
                ) {
                    repeat(sculptureImages.size) { iteration ->
                        val color = if (pagerState.currentPage == iteration) Color.White else Color.White.copy(alpha = 0.5f)
                        Box(
                            modifier = Modifier
                                .padding(2.dp)
                                .clip(CircleShape)
                                .background(color)
                                .size(8.dp)
                        )
                    }
                }
                
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier
                        .padding(16.dp)
                        .background(Color.White.copy(alpha = 0.5f), CircleShape)
                        .align(Alignment.TopStart)
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }

                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = {
                            val shareIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, "Check out this beautiful sculpture: $name by $artist. Viewing on Shilpa-Kala Showcase!")
                            }
                            context.startActivity(Intent.createChooser(shareIntent, "Share via"))
                        },
                        modifier = Modifier.background(Color.White.copy(alpha = 0.5f), CircleShape)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = "Share", tint = Primary)
                    }

                    IconButton(
                        onClick = { isFavorite = !isFavorite },
                        modifier = Modifier.background(Color.White.copy(alpha = 0.5f), CircleShape)
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) Color.Red else Primary
                        )
                    }
                }
                
                if (scale > 1f) {
                    Text(
                        "Tap to Zoom Out",
                        color = Color.White,
                        modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }

            Column(modifier = Modifier.padding(24.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(name, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold, color = Primary)
                        Text(material, style = MaterialTheme.typography.titleMedium, color = Accent)
                    }
                    Text(price, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Artist Mini Profile
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Primary.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    GlideImage(
                        model = "https://images.unsplash.com/photo-1544413660-299165566b1d?w=200",
                        contentDescription = artist,
                        modifier = Modifier.size(50.dp).clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Carved by", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                        Text(artist, fontWeight = FontWeight.Bold, color = Primary)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    TextButton(onClick = { navController.navigate("artists") }) {
                        Text("View Profile", color = Accent)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("The Story")
                Text(description, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray, lineHeight = 24.sp)

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Video Showcase")
                
                // Sample Video URL
                val videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
                
                VideoPlayer(
                    videoUrl = videoUrl,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                var isUploading by remember { mutableStateOf(false) }
                var uploadProgress by remember { mutableStateOf(0f) }
                
                if (isUploading) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Primary.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Uploading Video...", fontWeight = FontWeight.Bold, color = Primary)
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { uploadProgress },
                            modifier = Modifier.fillMaxWidth(),
                            color = Accent
                        )
                        LaunchedEffect(Unit) {
                            while (uploadProgress < 1f) {
                                delay(100)
                                uploadProgress += 0.05f
                            }
                            isUploading = false
                            uploadProgress = 0f
                        }
                    }
                } else {
                    OutlinedButton(
                        onClick = { isUploading = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Primary)
                    ) {
                        Icon(Icons.Default.VideoCall, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("UPLOAD SHORT VIDEO CLIP", color = Primary)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Details")
                DetailRow(Icons.Default.LocationOn, "Origin", location)
                DetailRow(Icons.Default.History, "Style", age)
                DetailRow(Icons.Default.Settings, "Technique", "Hand-carved with Chisel")

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Work-in-Progress Timeline")
                TimelineRow("Stage 1", "Raw Granite Selection", "Oct 2023", true)
                TimelineRow("Stage 2", "Rough Outline Carving", "Nov 2023", true)
                TimelineRow("Stage 3", "Detailing Jewelry & Features", "Jan 2024", true)
                TimelineRow("Stage 4", "Polishing & Finishing", "Feb 2024", false)
                
                Spacer(modifier = Modifier.height(32.dp))

                SectionTitle("User Reviews")
                
                var showAddReview by remember { mutableStateOf(false) }
                var newReviewComment by remember { mutableStateOf("") }
                var newReviewRating by remember { mutableStateOf(5) }
                
                val reviews = remember {
                    mutableStateListOf(
                        Review("1", "Anjali R.", 5, "Absolutely breathtaking! The detail on the jewelry is incredible. A true masterpiece of Hoysala art."),
                        Review("2", "Vikram Singh", 4, "Excellent craftsmanship. The stone quality is top-notch. Wish there were more photos of the back.")
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    reviews.forEach { review ->
                        ReviewItem(review)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                if (!showAddReview) {
                    OutlinedButton(
                        onClick = { showAddReview = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("WRITE A REVIEW")
                    }
                } else {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Primary.copy(alpha = 0.05f)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Your Rating", fontWeight = FontWeight.Bold, color = Primary)
                            Row {
                                repeat(5) { index ->
                                    IconButton(onClick = { newReviewRating = index + 1 }) {
                                        Icon(
                                            imageVector = if (index < newReviewRating) Icons.Default.Star else Icons.Default.StarBorder,
                                            contentDescription = null,
                                            tint = if (index < newReviewRating) Accent else Color.Gray
                                        )
                                    }
                                }
                            }
                            
                            OutlinedTextField(
                                value = newReviewComment,
                                onValueChange = { newReviewComment = it },
                                label = { Text("Your Comment") },
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 3,
                                shape = RoundedCornerShape(12.dp)
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                TextButton(onClick = { showAddReview = false }) {
                                    Text("CANCEL")
                                }
                                Button(
                                    onClick = {
                                        if (newReviewComment.isNotBlank()) {
                                            reviews.add(0, Review(
                                                id = System.currentTimeMillis().toString(),
                                                reviewerName = "You",
                                                rating = newReviewRating,
                                                comment = newReviewComment
                                            ))
                                            showAddReview = false
                                            newReviewComment = ""
                                            newReviewRating = 5
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Primary)
                                ) {
                                    Text("POST REVIEW")
                                }
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

data class Review(val id: String, val reviewerName: String, val rating: Int, val comment: String)

@Composable
fun ReviewItem(review: Review) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Accent.copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(review.reviewerName.first().toString(), fontWeight = FontWeight.Bold, color = Primary)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(review.reviewerName, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                Row {
                    repeat(review.rating) {
                        Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.size(14.dp), tint = Accent)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(review.comment, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
        Spacer(modifier = Modifier.height(8.dp))
        Divider(color = Color.LightGray.copy(alpha = 0.5f))
    }
}

@Composable
fun VideoPlayer(
    videoUrl: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.fromUri(Uri.parse(videoUrl))
            setMediaItem(mediaItem)
            prepare()
            playWhenReady = false
        }
    }

    DisposableEffect(
        AndroidView(
            factory = {
                PlayerView(it).apply {
                    player = exoPlayer
                    useController = true
                }
            },
            modifier = modifier
        )
    ) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> {
                    exoPlayer.pause()
                }
                Lifecycle.Event.ON_RESUME -> {
                    // Decide if you want auto-play, usually best not to unless user started it
                }
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            exoPlayer.release()
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = Primary,
        modifier = Modifier.padding(bottom = 8.dp)
    )
    Divider(thickness = 2.dp, color = Accent.copy(alpha = 0.3f))
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun DetailRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = Accent)
        Spacer(modifier = Modifier.width(8.dp))
        Text("$label: ", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun TimelineRow(stage: String, title: String, date: String, isCompleted: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(if (isCompleted) Primary else Color.LightGray, CircleShape)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text("$stage: $title", fontWeight = FontWeight.Bold, color = if (isCompleted) Primary else Color.Gray)
            Text(date, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
        }
    }
}
