package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.AppointmentEntity
import com.example.data.local.OrderEntity
import com.example.data.model.AppLanguage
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

/**
 * Clean Customer Dashboard screen showing appointments, ordered frames, and optician details
 * NO technical code lines or database queries shown to the patient.
 */
@Composable
fun CloudSyncGuideScreen(
  currentLanguage: AppLanguage,
  orders: List<OrderEntity>,
  appointments: List<AppointmentEntity>,
  onOpenPdfReceipt: () -> Unit,
  onNavigateToPrescription: () -> Unit,
  modifier: Modifier = Modifier
) {
  val isAr = currentLanguage == AppLanguage.ARABIC

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(VisionLightBg),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // 1. Header Card
    item {
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = VisionLightCard),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier = Modifier
                  .size(42.dp)
                  .clip(CircleShape)
                  .background(VisionTechBlueSoft),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  Icons.Default.CalendarMonth,
                  contentDescription = null,
                  tint = VisionTechBlueDark,
                  modifier = Modifier.size(22.dp)
                )
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(
                  text = if (isAr) "مواعيدي وطلبات النظارات" else "Mes Rendez-vous & Commandes",
                  fontWeight = FontWeight.Black,
                  fontSize = 17.sp,
                  color = VisionTextDark
                )
                Text(
                  text = if (isAr) "متابعة فورية مع محلات البصريات في عنابة والجزائر" else "Suivi direct avec vos opticiens à Annaba et Alger",
                  fontSize = 11.sp,
                  color = VisionTextMuted
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          // Action: View PDF Receipt Button
          Button(
            onClick = onOpenPdfReceipt,
            colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("open_pdf_receipt_button")
          ) {
            Icon(Icons.Default.Print, contentDescription = null, tint = VisionWhite, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (isAr) "عرض وطباعة وصل Devis PDF الرسمي" else "Consulter & Télécharger le Reçu Devis PDF",
              fontSize = 12.5.sp,
              fontWeight = FontWeight.Bold,
              color = VisionWhite
            )
          }
        }
      }
    }

    // 2. SECTION: MES RENDEZ-VOUS (Appointments)
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = if (isAr) "المواعيد المحجوزة (Rendez-vous)" else "Mes Rendez-vous en Magasin",
          fontWeight = FontWeight.Bold,
          fontSize = 15.sp,
          color = VisionTextDark
        )

        Surface(
          color = VisionTechBlueSoft,
          shape = RoundedCornerShape(10.dp)
        ) {
          Text(
            text = "${appointments.size} RDV",
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Bold,
            color = VisionTechBlueDark,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
          )
        }
      }
    }

    if (appointments.isEmpty()) {
      item {
        Card(
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = VisionWhite),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = VisionTextMuted, modifier = Modifier.size(36.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = if (isAr) "لا توجد مواعيد محجوزة حالياً" else "Aucun rendez-vous planifié pour le moment",
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              color = VisionTextDark
            )
            Text(
              text = if (isAr) "يمكنك حجز موعد فحص نظر مجاني لدى بصريات سيبوس عنابة" else "Prenez rendez-vous facilement chez un opticien partenaire à Annaba",
              fontSize = 11.sp,
              color = VisionTextMuted
            )
          }
        }
      }
    } else {
      items(appointments) { rdv ->
        Card(
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = VisionWhite),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Storefront, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = rdv.storeName,
                  fontWeight = FontWeight.Bold,
                  fontSize = 13.5.sp,
                  color = VisionTextDark
                )
              }

              Surface(
                color = VisionChifaGreenLight,
                shape = RoundedCornerShape(8.dp)
              ) {
                Text(
                  text = if (isAr) "مؤكد في المتجر ✓" else "Confirmé Magasin ✓",
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold,
                  color = VisionChifaGreen,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
              text = "📅 ${rdv.dateString} à ${rdv.timeSlot} • Motif: ${rdv.serviceType}",
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Medium,
              color = VisionTextSecondary
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.LocationOn, contentDescription = null, tint = VisionTextMuted, modifier = Modifier.size(12.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = rdv.storeAddress,
                fontSize = 10.5.sp,
                color = VisionTextMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
              text = "Patient: ${rdv.patientName} (${rdv.patientPhone})",
              fontSize = 10.sp,
              color = VisionTextMuted
            )
          }
        }
      }
    }

    // 3. SECTION: MES MONTURES COMMANDÉES (Orders)
    item {
      Spacer(modifier = Modifier.height(10.dp))
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = if (isAr) "إطارات النظارات المطلوبة (Commandes)" else "Mes Montures & Lunettes Commandées",
          fontWeight = FontWeight.Bold,
          fontSize = 15.sp,
          color = VisionTextDark
        )

        Surface(
          color = VisionTechBlueSoft,
          shape = RoundedCornerShape(10.dp)
        ) {
          Text(
            text = "${orders.size} ${if (isAr) "طلب" else "commandes"}",
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Bold,
            color = VisionTechBlueDark,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
          )
        }
      }
    }

    if (orders.isEmpty()) {
      item {
        Card(
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = VisionWhite),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.ShoppingBag, contentDescription = null, tint = VisionTextMuted, modifier = Modifier.size(36.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = if (isAr) "لم تقم بطلب نظارات بعد" else "Aucune commande de lunettes active",
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              color = VisionTextDark
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
              onClick = onNavigateToPrescription,
              colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
              shape = RoundedCornerShape(8.dp)
            ) {
              Text(
                text = if (isAr) "بدء طلب نظارات جديدة" else "Commander des lunettes",
                fontSize = 11.5.sp,
                color = VisionWhite
              )
            }
          }
        }
      }
    } else {
      items(orders) { order ->
        Card(
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = VisionWhite),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column {
                Text(
                  text = "${order.frameBrand} - ${order.frameModel}",
                  fontWeight = FontWeight.Bold,
                  fontSize = 13.5.sp,
                  color = VisionTextDark
                )
                Text(
                  text = "Réf: ${order.id}",
                  fontSize = 9.5.sp,
                  color = VisionTextMuted
                )
              }

              Text(
                text = "${order.totalPriceDzd} DA",
                fontWeight = FontWeight.Black,
                fontSize = 14.sp,
                color = VisionTechBlueDark
              )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Divider(color = VisionLightCardBorder)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
              text = "Opticien : ${order.selectedOptician}",
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Medium,
              color = VisionTextSecondary
            )

            Text(
              text = "Verres : ${order.lensType} (${order.lensIndex})",
              fontSize = 11.sp,
              color = VisionTextSecondary
            )

            Text(
              text = "Dioptries : OD: ${order.rightSphere} | OG: ${order.leftSphere}",
              fontSize = 10.5.sp,
              color = VisionTextMuted
            )

            Spacer(modifier = Modifier.height(6.dp))

            Surface(
              color = VisionChifaGreenLight,
              shape = RoundedCornerShape(6.dp)
            ) {
              Text(
                text = "Statut : ${order.status}",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = VisionChifaGreen,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
              )
            }
          }
        }
      }
    }

    // 4. Opticien Traitant Info Card (Annaba)
    item {
      Spacer(modifier = Modifier.height(6.dp))
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = VisionLightSubtle),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = if (isAr) "المحل الشريك في عنابة (Optique Seybouse)" else "Votre Opticien Agréé à Annaba",
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = VisionTextDark
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "12 Cours de la Révolution, 23000 Annaba • Tél: 038 86 12 45",
            fontSize = 11.sp,
            color = VisionTextSecondary
          )
          Text(
            text = if (isAr) "معتمد لدى الصندوق الوطني للضمان الاجتماعي CNAS لتغطية بطاقة الشفاء." else "Conventionné avec la CNAS / CASNOS pour la prise en charge intégrale carte Chifa.",
            fontSize = 10.sp,
            color = VisionChifaGreen
          )
        }
      }
    }

    item {
      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}
