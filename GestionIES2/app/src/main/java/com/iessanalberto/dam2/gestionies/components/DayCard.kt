package com.iessanalberto.dam2.gestionies.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iessanalberto.dam2.gestionies.R
import com.iessanalberto.dam2.gestionies.models.DateForCard

@Composable
fun DayCard(
    dateForCard: DateForCard,
    onClick: (String) -> Unit,
    isSelected: Boolean
) {
    ElevatedCard(elevation = CardDefaults.cardElevation(defaultElevation = 7.dp),
        modifier = Modifier
            .size(width = 70.dp, height = 100.dp)
            .clickable { onClick(dateForCard.date) },
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (isSelected)colorResource(R.color.blue_app) else Color.White),
    )
    {
        Column(modifier = Modifier.padding(6.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = dateForCard.dayOfWeek.substring(0,3),
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = if (isSelected) Color.White else Color.Black,
                textAlign = TextAlign.Center)
            Text(text = dateForCard.numberDay, fontSize = 30.sp,
                color = if (isSelected) Color.White else Color.Black,
                textAlign = TextAlign.Center)
            Text(text = dateForCard.monthName.substring(0,3),
                fontSize = 15.sp,
                color = if (isSelected) Color.White else Color.Black,
                textAlign = TextAlign.Center)
        }
    }
}