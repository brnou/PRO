package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.AppLanguage
import com.example.data.model.OpticianStore
import com.example.ui.theme.VisionChifaGreen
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
fun AppointmentDialog(
  store: OpticianStore,
  currentLanguage: AppLanguage,
  onDismiss: () -> Unit,
  onConfirm: (patientName: String, phone: String, date: String, time: String, service: String) -> Unit
) {
  var name by remember { mutableStateOf("أمين بلمختار") }
  var phone by remember { mutableStateOf("0550 12 34 56") }

  val dates = if (currentLanguage == AppLanguage.ARABIC) {
    listOf("اليوم (السبت)", "غداً (الأحد)", "الاثنين 14", "الثلاثاء 15")
  } else {
    listOf("Aujourd'hui", "Demain (Dim)", "Lundi 14", "Mardi 15")
  }
  var selectedDate by remember { mutableStateOf(dates.first()) }

  val timeSlots = listOf("09:30", "11:00", "14:30", "16:00", "17:30")
  var selectedTime by remember { mutableStateOf("11:00") }

  val services = if (currentLanguage == AppLanguage.ARABIC) {
    listOf("فحص النظر وقياس العدسات (مجاني)", "تعديل وتركيب الإطار", "استلام النظارات الطبية")
  } else {
    listOf("Examen de vue gratuit", "Ajustement & montage monture", "Retrait commande lunettes")
  }
  var selectedService by remember { mutableStateOf(services.first()) }

  Dialog(onDismissRequest = onDismiss) {
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = VisionWhite),
      border = BorderStroke(1.dp, VisionLightCardBorder),
      elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
      modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .testTag("appointment_booking_dialog")
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(18.dp)
      ) {
        // Header with Store Name
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = if (currentLanguage == AppLanguage.ARABIC) "حجز موعد فحص واستشارة" else "Prendre Rendez-vous Optique",
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              color = VisionTechBlueDark
            )
            Text(
              text = store.name,
              fontWeight = FontWeight.Black,
              fontSize = 16.sp,
              color = VisionTextDark
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = VisionTextMuted, modifier = Modifier.size(13.dp))
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = store.address,
                fontSize = 11.sp,
                color = VisionTextSecondary,
                maxLines = 1
              )
            }
          }

          IconButton(onClick = onDismiss, modifier = Modifier.size(30.dp)) {
            Icon(imageVector = Icons.Default.Close, contentDescription = "Fermer", tint = VisionTextMuted)
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Patient Name & Phone Inputs
        OutlinedTextField(
          value = name,
          onValueChange = { name = it },
          label = { Text(if (currentLanguage == AppLanguage.ARABIC) "الاسم واللقب" else "Nom et prénom") },
          colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = VisionTextDark,
            unfocusedTextColor = VisionTextDark,
            focusedBorderColor = VisionTechBlue,
            unfocusedBorderColor = VisionLightCardBorder,
            focusedContainerColor = VisionWhite,
            unfocusedContainerColor = VisionWhite
          ),
          modifier = Modifier.fillMaxWidth(),
          singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
          value = phone,
          onValueChange = { phone = it },
          label = { Text(if (currentLanguage == AppLanguage.ARABIC) "رقم الهاتف في الجزائر" else "Numéro de téléphone") },
          colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = VisionTextDark,
            unfocusedTextColor = VisionTextDark,
            focusedBorderColor = VisionTechBlue,
            unfocusedBorderColor = VisionLightCardBorder,
            focusedContainerColor = VisionWhite,
            unfocusedContainerColor = VisionWhite
          ),
          modifier = Modifier.fillMaxWidth(),
          singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Date selection chips
        Text(
          text = if (currentLanguage == AppLanguage.ARABIC) "اختر اليوم :" else "Date souhaitée :",
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          color = VisionTextDark
        )
        Spacer(modifier = Modifier.height(6.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          items(dates) { d ->
            val isSelected = d == selectedDate
            Surface(
              onClick = { selectedDate = d },
              shape = RoundedCornerShape(8.dp),
              color = if (isSelected) VisionTechBlue else VisionLightSubtle,
              border = BorderStroke(1.dp, if (isSelected) VisionTechBlueDark else VisionLightCardBorder)
            ) {
              Text(
                text = d,
                fontSize = 11.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) VisionWhite else VisionTextDark,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Time slot selection
        Text(
          text = if (currentLanguage == AppLanguage.ARABIC) "التوقيت :" else "Horaire :",
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          color = VisionTextDark
        )
        Spacer(modifier = Modifier.height(6.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          items(timeSlots) { t ->
            val isSelected = t == selectedTime
            Surface(
              onClick = { selectedTime = t },
              shape = RoundedCornerShape(8.dp),
              color = if (isSelected) VisionTechBlue else VisionLightSubtle,
              border = BorderStroke(1.dp, if (isSelected) VisionTechBlueDark else VisionLightCardBorder)
            ) {
              Text(
                text = t,
                fontSize = 11.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) VisionWhite else VisionTextDark,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Service Type
        Text(
          text = if (currentLanguage == AppLanguage.ARABIC) "نوع الخدمة :" else "Motif de consultation :",
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          color = VisionTextDark
        )
        Spacer(modifier = Modifier.height(6.dp))

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          services.forEach { s ->
            val isSelected = s == selectedService
            Surface(
              onClick = { selectedService = s },
              shape = RoundedCornerShape(8.dp),
              color = if (isSelected) VisionTechBlueSoft else VisionLightSubtle,
              border = BorderStroke(1.dp, if (isSelected) VisionTechBlue else VisionLightCardBorder),
              modifier = Modifier.fillMaxWidth()
            ) {
              Text(
                text = s,
                fontSize = 11.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) VisionTechBlueDark else VisionTextDark,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Confirm Button
        Button(
          onClick = {
            onConfirm(name, phone, selectedDate, selectedTime, selectedService)
            onDismiss()
          },
          colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("confirm_appointment_button")
        ) {
          Icon(Icons.Default.CheckCircle, contentDescription = null, tint = VisionWhite, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (currentLanguage == AppLanguage.ARABIC) "تأكيد الحجز وتلقي رسالة SMS" else "Confirmer le Rendez-vous",
            fontWeight = FontWeight.Bold,
            color = VisionWhite
          )
        }
      }
    }
  }
}
