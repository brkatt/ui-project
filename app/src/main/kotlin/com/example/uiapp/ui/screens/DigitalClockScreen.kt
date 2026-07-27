package com.example.uiapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

data class TimeZoneInfo(
    val name: String,
    val zoneId: ZoneId,
    val color: Color
)

@Composable
fun DigitalClockScreen() {
    val timeZones = listOf(
        TimeZoneInfo("New York", ZoneId.of("America/New_York"), Color(0xFFFF6B6B)),
        TimeZoneInfo("London", ZoneId.of("Europe/London"), Color(0xFF4ECDC4)),
        TimeZoneInfo("Dubai", ZoneId.of("Asia/Dubai"), Color(0xFFFFE66D)),
        TimeZoneInfo("Tokyo", ZoneId.of("Asia/Tokyo"), Color(0xFF95E1D3)),
        TimeZoneInfo("Sydney", ZoneId.of("Australia/Sydney"), Color(0xFFF38181)),
        TimeZoneInfo("São Paulo", ZoneId.of("America/Sao_Paulo"), Color(0xFFAA96DA)),
    )

    var currentTime by remember { mutableStateOf(LocalDateTime.now()) }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = LocalDateTime.now()
            delay(1000) // Update every second
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Text(
            "World Clock",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        // Time zones list
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(timeZones) { timeZone ->
                TimeZoneCard(currentTime, timeZone)
            }
        }
    }
}

@Composable
fun TimeZoneCard(
    currentTime: LocalDateTime,
    timeZone: TimeZoneInfo
) {
    val zoneTime = currentTime.atZone(ZoneId.systemDefault())
        .withZoneSameInstant(timeZone.zoneId)
        .toLocalDateTime()

    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")
    val dateFormatter = DateTimeFormatter.ofPattern("EEE, dd MMM")

    val timeString = zoneTime.format(timeFormatter)
    val dateString = zoneTime.format(dateFormatter)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        shape = RoundedCornerShape(16.dp),
        color = timeZone.color.copy(alpha = 0.15f),
        shadowElevation = 4.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .border(
                    width = 2.dp,
                    color = timeZone.color,
                    shape = RoundedCornerShape(16.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    timeZone.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = timeZone.color
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    timeString,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontFamily = FontFamily.Monospace
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    dateString,
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }
        }
    }
}