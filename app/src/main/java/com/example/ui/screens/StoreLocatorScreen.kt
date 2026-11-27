package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.OpticianStore
import com.example.ui.theme.VisionChifaGreen
import com.example.ui.theme.VisionChifaGreenLight
import com.example.ui.theme.VisionLightBg
import com.example.ui.theme.VisionLightCard
import com.example.ui.theme.VisionLightCardBorder
import com.example.ui.theme.VisionLightSubtle
import com.example.ui.theme.VisionTechBlue
import com.example.ui.theme.VisionTechBlueDark
import com.example.ui.theme.VisionTechBlueSoft
import com.example.ui.theme.VisionTextDark
import com.example.ui.theme.VisionTextMuted
import com.example.ui.theme.VisionTextSecondary
import com.example.ui.theme.VisionWhite

@Composable
fun StoreLocatorScreen(
  currentLanguage: AppLanguage,
  stores: List<OpticianStore>,
  onBookAppointmentClick: (OpticianStore) -> Unit,
  modifier: Modifier = Modifier
) {
  val isArabic = currentLanguage == AppLanguage.ARABIC
  val context = LocalContext.current

  var searchQuery by remember { mutableStateOf("") }
  val wilayas = if (isArabic) {
    listOf("الكل", "23 - عنابة", "16 - الجزائر", "31 - وهران", "25 - قسنطينة")
  } else {
    listOf("Tous", "23 - Annaba", "16 - Alger", "31 - Oran", "25 - Constantine")
  }
  var selectedWilaya by remember { mutableStateOf(wilayas.first()) }

  val filteredStores = stores.filter { store ->
    val matchesSearch = searchQuery.isBlank() ||
      store.name.contains(searchQuery, ignoreCase = true) ||
      store.arabicName.contains(searchQuery, ignoreCase = true) ||
      store.address.contains(searchQuery, ignoreCase = true) ||
      store.city.contains(searchQuery, ignoreCase = true)

    val matchesWilaya = when {
      selectedWilaya.contains("23") || selectedWilaya.contains("Annaba") || selectedWilaya.contains("عنابة") -> store.wilayaCode == "23"
      selectedWilaya.contains("16") || selectedWilaya.contains("Alger") || selectedWilaya.contains("الجزائر") -> store.wilayaCode == "16"
      selectedWilaya.contains("31") || selectedWilaya.contains("Oran") || selectedWilaya.contains("وهران") -> store.wilayaCode == "31"
      selectedWilaya.contains("25") || selectedWilaya.contains("Constantine") || selectedWilaya.contains("قسنطينة") -> store.wilayaCode == "25"
      else -> true
    }

    matchesSearch && matchesWilaya
  }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(VisionLightBg),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Header
    item {
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = VisionLightCard),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(VisionTechBlueSoft),
              contentAlignment = Alignment.Center
            ) {
              Icon(Icons.Default.Storefront, contentDescription = null, tint = VisionTechBlueDark, modifier = Modifier.size(22.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = if (isArabic) "محلات وبصريات معتمدة في الجزائر" else "Réseau d'Opticiens Agréés",
                fontWeight = FontWeight.Black,
                fontSize = 17.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isArabic) "تركيز خاص على ولاية عنابة (23) والجزائر العاصمة (16)" else "Partenaires conventionnés Chifa à Annaba & Alger",
                fontSize = 11.sp,
                color = VisionTextMuted
              )
            }
          }
        }
      }
    }

    // Search Bar
    item {
      OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        placeholder = {
          Text(
            if (isArabic) "ابحث في عنابة، سيبوس، الجزائر، أو اسم المحل..." else "Rechercher à Annaba, Alger ou par nom de magasin...",
            color = VisionTextMuted,
            fontSize = 12.5.sp
          )
        },
        leadingIcon = {
          Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = VisionTechBlue)
        },
        colors = OutlinedTextFieldDefaults.colors(
          focusedTextColor = VisionTextDark,
          unfocusedTextColor = VisionTextDark,
          focusedBorderColor = VisionTechBlue,
          unfocusedBorderColor = VisionLightCardBorder,
          focusedContainerColor = VisionWhite,
          unfocusedContainerColor = VisionWhite
        ),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("store_search_input"),
        singleLine = true
      )
    }

    // Wilaya Filter Chips
    item {
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(wilayas) { w ->
          val isSelected = w == selectedWilaya
          Surface(
            onClick = { selectedWilaya = w },
            shape = RoundedCornerShape(20.dp),
            color = if (isSelected) VisionTechBlue else VisionWhite,
            border = BorderStroke(1.dp, if (isSelected) VisionTechBlueDark else VisionLightCardBorder)
          ) {
            Text(
              text = w,
              fontSize = 12.sp,
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
              color = if (isSelected) VisionWhite else VisionTextDark,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
            )
          }
        }
      }
    }

    // Store Count Badge
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = if (isArabic) "${filteredStores.size} محل معتمد" else "${filteredStores.size} opticiens trouvés",
          fontSize = 12.5.sp,
          color = VisionTextSecondary,
          fontWeight = FontWeight.SemiBold
        )

        Surface(
          color = VisionChifaGreenLight,
          shape = RoundedCornerShape(12.dp)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = VisionChifaGreen, modifier = Modifier.size(12.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isArabic) "تعويض بطاقة الشفاء مضمون" else "Prise en charge Chifa",
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              color = VisionChifaGreen
            )
          }
        }
      }
    }

    // Stores List
    items(filteredStores) { store ->
      StoreItemCard(
        store = store,
        isArabic = isArabic,
        onBookAppointment = { onBookAppointmentClick(store) },
        onCallStore = {
          val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${store.phone}"))
          context.startActivity(dialIntent)
        }
      )
    }

    item {
      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}

@Composable
private fun StoreItemCard(
  store: OpticianStore,
  isArabic: Boolean,
  onBookAppointment: () -> Unit,
  onCallStore: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = VisionWhite),
    border = BorderStroke(1.dp, VisionLightCardBorder),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("store_card_${store.id}")
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      // Top Row: Store Name & VIP tag
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = if (isArabic && store.arabicName.isNotBlank()) store.arabicName else store.name,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = VisionTextDark
          )
          Text(
            text = "${store.city} (Wilaya ${store.wilayaCode})",
            fontSize = 11.5.sp,
            color = VisionTechBlueDark,
            fontWeight = FontWeight.SemiBold
          )
        }

        if (store.isPartnerVip) {
          Surface(
            color = VisionTechBlueSoft,
            shape = RoundedCornerShape(6.dp)
          ) {
            Text(
              text = "PARTENAIRE VIP",
              fontSize = 9.sp,
              fontWeight = FontWeight.Black,
              color = VisionTechBlueDark,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      // Address
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.LocationOn, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(14.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = store.address, fontSize = 11.sp, color = VisionTextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Rating & Hours & Chifa badge
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(13.dp))
          Spacer(modifier = Modifier.width(3.dp))
          Text(text = "${store.rating}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = VisionTextDark)
          Spacer(modifier = Modifier.width(8.dp))
          Text(text = store.openingHours, fontSize = 10.5.sp, color = VisionTextMuted)
        }

        if (store.acceptsChifa) {
          Surface(
            color = VisionChifaGreenLight,
            shape = RoundedCornerShape(4.dp)
          ) {
            Text(
              text = "Conventionné Chifa ✓",
              fontSize = 9.5.sp,
              fontWeight = FontWeight.Bold,
              color = VisionChifaGreen,
              modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))
      Divider(color = VisionLightCardBorder)
      Spacer(modifier = Modifier.height(10.dp))

      // Actions: Call & Book
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        OutlinedButton(
          onClick = onCallStore,
          shape = RoundedCornerShape(10.dp),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier.weight(1f)
        ) {
          Icon(Icons.Default.Phone, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(15.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(text = store.phone, fontSize = 11.sp, color = VisionTextDark, maxLines = 1)
        }

        Button(
          onClick = onBookAppointment,
          colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.weight(1.2f)
        ) {
          Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = VisionWhite, modifier = Modifier.size(15.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isArabic) "حجز موعد" else "Prendre RDV",
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = VisionWhite
          )
        }
      }
    }
  }
}
