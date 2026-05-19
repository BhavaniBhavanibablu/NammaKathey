package com.example.nammakathey

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

data class StatueLocation(
    val heroName: String,
    val locationName: String,
    val distance: String,
    val address: String,
    val position: LatLng
)

@Composable
fun MapScreen(navController: NavController) {
    val statues = listOf(
        StatueLocation("Kittur Rani Chennamma", "Kittur Fort Entrance", "2.5 km", "Kittur, Belagavi District", LatLng(15.60, 74.79)),
        StatueLocation("Kempegowda", "BBMP Office Circle", "1.2 km", "Corporation Circle, Bengaluru", LatLng(12.97, 77.59)),
        StatueLocation("Onake Obavva", "Chitradurga Fort Entrance", "0.5 km", "Fort Road, Chitradurga", LatLng(14.23, 76.40)),
        StatueLocation("Tipu Sultan", "Srirangapatna Summer Palace", "3.8 km", "Srirangapatna, Mandya", LatLng(12.42, 76.69)),
        StatueLocation("Basavanna", "Basaveshwara Circle", "5.0 km", "Vijayapura Main Road", LatLng(16.83, 75.71))
    )

    val karnataka = LatLng(15.3173, 75.7139)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(karnataka, 6f)
    }

    Scaffold(
        bottomBar = { BottomNavBar(navController, "map") }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundCream)
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                "Nearby Hero Statues",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryOrange,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Real Google Map View
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState
                ) {
                    statues.forEach { statue ->
                        Marker(
                            state = MarkerState(position = statue.position),
                            title = statue.heroName,
                            snippet = statue.locationName
                        )
                    }
                }
            }

            Text(
                "List of Locations",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(statues) { statue ->
                    StatueItem(statue)
                }
            }
        }
    }
}

@Composable
fun StatueItem(statue: StatueLocation) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(statue.heroName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(statue.locationName, fontSize = 14.sp, color = Color.Gray)
                Text(statue.address, fontSize = 12.sp, color = Color.LightGray)
            }
            
            Column(horizontalAlignment = Alignment.End) {
                Text(statue.distance, fontWeight = FontWeight.Bold, color = PrimaryOrange)
                IconButton(onClick = { /* Open in external Maps app */ }) {
                    Icon(Icons.Default.Navigation, contentDescription = "Navigate", tint = Color(0xFF4CAF50))
                }
            }
        }
    }
}
