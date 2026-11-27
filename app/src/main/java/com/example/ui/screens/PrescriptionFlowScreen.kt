package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Tune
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.FrameDeal
import com.example.data.model.LensCategory
import com.example.data.model.LensIndex
import com.example.data.model.PartnerPriceQuote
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

import com.example.data.model.PrescriptionData

@Composable
fun PrescriptionFlowScreen(
  currentLanguage: AppLanguage,
  availableFrames: List<FrameDeal>,
  selectedFrame: FrameDeal,
  onSelectFrame: (FrameDeal) -> Unit,
  prescriptionData: PrescriptionData,
  hasPrescriptionUploaded: Boolean,
  onTriggerImagePicker: () -> Unit,
  onTogglePrescriptionUploaded: (Boolean) -> Unit,
  selectedLensCategory: LensCategory,
  onSelectLensCategory: (LensCategory) -> Unit,
  selectedLensIndex: LensIndex,
  onSelectLensIndex: (LensIndex) -> Unit,
  patientName: String,
  patientPhone: String,
  patientWilaya: String,
  onUpdatePatientInfo: (String, String, String) -> Unit,
  sphereRight: String,
  sphereLeft: String,
  cylinderRight: String,
  cylinderLeft: String,
  onUpdatePrescriptionValues: (String, String, String, String) -> Unit,
  quotes: List<PartnerPriceQuote>,
  selectedQuoteStoreId: String,
  onSelectQuoteStore: (String) -> Unit,
  onOpenPdfReceipt: () -> Unit,
  onSubmitOrder: () -> Unit,
  modifier: Modifier = Modifier
) {
  val isArabic = currentLanguage == AppLanguage.ARABIC
  var showManualPrescriptionDetails by remember { mutableStateOf(false) }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(VisionLightBg),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(18.dp)
  ) {
    // Top Title & Step Indicator
    item {
      Column {
        Text(
          text = if (isArabic) "طلب النظارات والعدسات الطبية" else "Commander Verres & Monture",
          fontWeight = FontWeight.Black,
          fontSize = 20.sp,
          color = VisionTextDark
        )
        Text(
          text = if (isArabic) "رفع الوصفة • اختيار المواصفات • مقارنة أسعار المحلات في عنابة والجزائر" else "Ordonnance • Choix des verres • Devis partenaires Annaba & Alger",
          fontSize = 12.sp,
          color = VisionTextMuted
        )
      }
    }

    // Step 1: Selected Frame Card (can switch)
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = VisionWhite),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = if (isArabic) "1. الإطار المختار" else "1. Monture sélectionnée",
              fontWeight = FontWeight.Bold,
              fontSize = 14.sp,
              color = VisionTechBlueDark
            )
            Surface(
              color = VisionTechBlueSoft,
              shape = RoundedCornerShape(6.dp)
            ) {
              Text(
                text = "${selectedFrame.priceDzd} DA",
                fontWeight = FontWeight.Black,
                fontSize = 13.sp,
                color = VisionTechBlueDark,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
              )
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
              painter = painterResource(id = selectedFrame.imageRes ?: R.drawable.monture_lunettes_classic),
              contentDescription = selectedFrame.modelName,
              modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF8FAFC)),
              contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = "${selectedFrame.brand} - ${selectedFrame.modelName}",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = VisionTextDark
              )
              Text(
                text = "${selectedFrame.material} • ${selectedFrame.style}",
                fontSize = 12.sp,
                color = VisionTextSecondary
              )
              Text(
                text = "Magasin : ${selectedFrame.sellerName}",
                fontSize = 11.sp,
                color = VisionTechBlue
              )
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Horizontal selector to change frame
          Text(
            text = if (isArabic) "تغيير الإطار :" else "Changer de monture :",
            fontSize = 11.sp,
            color = VisionTextMuted
          )
          Spacer(modifier = Modifier.height(6.dp))

          LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(availableFrames) { frame ->
              val isCur = frame.id == selectedFrame.id
              Surface(
                onClick = { onSelectFrame(frame) },
                shape = RoundedCornerShape(8.dp),
                color = if (isCur) VisionTechBlueSoft else VisionLightSubtle,
                border = BorderStroke(1.dp, if (isCur) VisionTechBlue else VisionLightCardBorder)
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Image(
                    painter = painterResource(id = frame.imageRes ?: R.drawable.monture_lunettes_classic),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    contentScale = ContentScale.Fit
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = "${frame.brand} (${frame.priceDzd} DA)",
                    fontSize = 10.5.sp,
                    fontWeight = if (isCur) FontWeight.Bold else FontWeight.Normal,
                    color = if (isCur) VisionTechBlueDark else VisionTextDark
                  )
                }
              }
            }
          }
        }
      }
    }

    // Step 2: Prescription Upload Card
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = VisionWhite),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = if (isArabic) "2. رفع الوصفة الطبية (Ordonnance)" else "2. Téléversement de l'Ordonnance",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = VisionTechBlueDark
          )

          Spacer(modifier = Modifier.height(8.dp))

          Surface(
            onClick = onTriggerImagePicker,
            shape = RoundedCornerShape(12.dp),
            color = if (hasPrescriptionUploaded) Color(0xFFF0FDF4) else VisionLightSubtle,
            border = BorderStroke(
              1.dp,
              if (hasPrescriptionUploaded) VisionChifaGreen else Color(0xFFCBD5E1)
            ),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("prescription_upload_dropzone")
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Icon(
                imageVector = if (hasPrescriptionUploaded) Icons.Default.CheckCircle else Icons.Default.AddPhotoAlternate,
                contentDescription = null,
                tint = if (hasPrescriptionUploaded) VisionChifaGreen else VisionTechBlue,
                modifier = Modifier.size(34.dp)
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = if (hasPrescriptionUploaded) {
                  if (isArabic) "تم اختيار الوصفة وتأكيدها ✓" else "Ordonnance sélectionnée et validée ✓"
                } else {
                  if (isArabic) "رفع الوصفة الطبية (معرض الصور / كاميرا)" else "Ajouter l'Ordonnance (Galerie / Caméra)"
                },
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = VisionTextDark
              )
              Text(
                text = if (hasPrescriptionUploaded) prescriptionData.fileName else (if (isArabic) "اضغط لفتح المعرض أو الكاميرا وتأكيد القياسات" else "Cliquez pour ouvrir la galerie et vérifier l'aperçu"),
                fontSize = 11.sp,
                color = VisionTextSecondary
              )
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Toggle Manual Details
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .clickable { showManualPrescriptionDetails = !showManualPrescriptionDetails },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = if (isArabic) "تعديل القياسات البصرية يدوياً (OD / OG)" else "Vérifier ou ajuster les mesures (OD / OG)",
              fontSize = 12.sp,
              color = VisionTechBlue,
              fontWeight = FontWeight.SemiBold
            )
            Icon(
              imageVector = if (showManualPrescriptionDetails) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
              contentDescription = null,
              tint = VisionTechBlue,
              modifier = Modifier.size(18.dp)
            )
          }

          AnimatedVisibility(visible = showManualPrescriptionDetails) {
            Column(modifier = Modifier.padding(top = 10.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                OutlinedTextField(
                  value = sphereRight,
                  onValueChange = { onUpdatePrescriptionValues(it, sphereLeft, cylinderRight, cylinderLeft) },
                  label = { Text("OD Sphère", fontSize = 11.sp) },
                  modifier = Modifier.weight(1f),
                  singleLine = true
                )
                OutlinedTextField(
                  value = sphereLeft,
                  onValueChange = { onUpdatePrescriptionValues(sphereRight, it, cylinderRight, cylinderLeft) },
                  label = { Text("OG Sphère", fontSize = 11.sp) },
                  modifier = Modifier.weight(1f),
                  singleLine = true
                )
              }
            }
          }
        }
      }
    }

    // Step 3: Lens Category Selection
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = VisionWhite),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = if (isArabic) "3. نوع معالجة العدسات" else "3. Traitement des Verres",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = VisionTechBlueDark
          )

          Spacer(modifier = Modifier.height(10.dp))

          LensCategory.values().forEach { category ->
            val isSelected = category == selectedLensCategory
            Surface(
              onClick = { onSelectLensCategory(category) },
              shape = RoundedCornerShape(10.dp),
              color = if (isSelected) VisionTechBlueSoft else VisionLightSubtle,
              border = BorderStroke(
                1.5.dp,
                if (isSelected) VisionTechBlue else VisionLightCardBorder
              ),
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = if (isArabic) category.labelAr else category.labelFr,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.5.sp,
                    color = VisionTextDark
                  )
                  Text(
                    text = if (isArabic) category.descriptionAr else category.descriptionFr,
                    fontSize = 10.5.sp,
                    color = VisionTextSecondary
                  )
                }
                Text(
                  text = "+${category.baseCostDzd} DA",
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.sp,
                  color = VisionTechBlueDark
                )
              }
            }
          }
        }
      }
    }

    // Step 4: Lens Index (Thinness)
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = VisionWhite),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = if (isArabic) "4. سمك وترقيق الزجاج (Index)" else "4. Amincissement du Verre (Indice)",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = VisionTechBlueDark
          )

          Spacer(modifier = Modifier.height(10.dp))

          LensIndex.values().forEach { index ->
            val isSelected = index == selectedLensIndex
            Surface(
              onClick = { onSelectLensIndex(index) },
              shape = RoundedCornerShape(10.dp),
              color = if (isSelected) VisionTechBlueSoft else VisionLightSubtle,
              border = BorderStroke(
                1.5.dp,
                if (isSelected) VisionTechBlue else VisionLightCardBorder
              ),
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = if (isArabic) index.labelAr else index.labelFr,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.5.sp,
                    color = VisionTextDark
                  )
                  Text(
                    text = if (isArabic) index.thicknessNoteAr else index.thicknessNoteFr,
                    fontSize = 10.5.sp,
                    color = VisionTextSecondary
                  )
                }
                Text(
                  text = "+${index.surchargeDzd} DA",
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.sp,
                  color = VisionTechBlueDark
                )
              }
            }
          }
        }
      }
    }

    // Step 5: Partner Store Price Comparison (Quotes)
    item {
      Column {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = if (isArabic) "5. مقارنة أسعار المحلات الشريكة" else "5. Comparateur de Devis Partenaires",
              fontWeight = FontWeight.Bold,
              fontSize = 15.sp,
              color = VisionTextDark
            )
            Text(
              text = if (isArabic) "عنابة والجزائر • تفصيل بطاقة الشفاء" else "Prix nets calculés avec remboursement Chifa",
              fontSize = 11.sp,
              color = VisionTextMuted
            )
          }

          // PDF Button right here
          OutlinedButton(
            onClick = onOpenPdfReceipt,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, VisionTechBlue)
          ) {
            Icon(Icons.Default.Print, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = "PDF Devis", fontSize = 11.sp, color = VisionTechBlue, fontWeight = FontWeight.Bold)
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        quotes.forEach { quote ->
          val isSelected = quote.storeId == selectedQuoteStoreId
          Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
              containerColor = if (isSelected) VisionTechBlueSoft else VisionWhite
            ),
            border = BorderStroke(
              if (isSelected) 2.dp else 1.dp,
              if (isSelected) VisionTechBlue else VisionLightCardBorder
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 4.dp)
              .clickable { onSelectQuoteStore(quote.storeId) }
              .testTag("quote_card_${quote.storeId}")
          ) {
            Column(modifier = Modifier.padding(14.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(
                    imageVector = if (isSelected) Icons.Default.CheckCircle else Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = if (isSelected) VisionTechBlue else Color(0xFFCBD5E1),
                    modifier = Modifier.size(18.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = quote.storeName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.5.sp,
                    color = VisionTextDark
                  )
                }

                Text(
                  text = "${quote.totalPriceDzd} DA",
                  fontWeight = FontWeight.Black,
                  fontSize = 15.sp,
                  color = VisionTechBlueDark
                )
              }

              Text(
                text = quote.location,
                fontSize = 11.sp,
                color = VisionTextSecondary,
                modifier = Modifier.padding(start = 26.dp)
              )

              if (quote.acceptsChifa) {
                Spacer(modifier = Modifier.height(4.dp))
                Row(modifier = Modifier.padding(start = 26.dp)) {
                  Text(
                    text = "Prise en charge Chifa (CNAS) : -${quote.chifaRefundEstimateDzd} DA",
                    fontSize = 10.5.sp,
                    color = VisionChifaGreen,
                    fontWeight = FontWeight.Bold
                  )
                }
              }
            }
          }
        }
      }
    }

    // Step 6: Customer Info & Order Submit
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = VisionWhite),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = if (isArabic) "6. تأكيد الطلب واستلام الوصل" else "6. Validation de la Commande",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = VisionTechBlueDark
          )

          Spacer(modifier = Modifier.height(10.dp))

          OutlinedTextField(
            value = patientName,
            onValueChange = { onUpdatePatientInfo(it, patientPhone, patientWilaya) },
            label = { Text(if (isArabic) "الاسم واللقب" else "Nom et prénom") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
          )

          Spacer(modifier = Modifier.height(8.dp))

          OutlinedTextField(
            value = patientPhone,
            onValueChange = { onUpdatePatientInfo(patientName, it, patientWilaya) },
            label = { Text(if (isArabic) "رقم الهاتف في الجزائر" else "Téléphone en Algérie") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
          )

          Spacer(modifier = Modifier.height(8.dp))

          OutlinedTextField(
            value = patientWilaya,
            onValueChange = { onUpdatePatientInfo(patientName, patientPhone, it) },
            label = { Text(if (isArabic) "الولاية (مثال: 23 - عنابة)" else "Wilaya (ex: 23 - Annaba)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
          )

          Spacer(modifier = Modifier.height(14.dp))

          Button(
            onClick = onSubmitOrder,
            colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
              .fillMaxWidth()
              .height(50.dp)
              .testTag("submit_prescription_order_button")
          ) {
            Icon(Icons.Default.Check, contentDescription = null, tint = VisionWhite, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (isArabic) "تأكيد الطلب وحفظ الوصل PDF" else "Valider la Commande & Obtenir le Reçu PDF",
              fontSize = 13.5.sp,
              fontWeight = FontWeight.Bold,
              color = VisionWhite
            )
          }
        }
      }
    }

    item {
      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}
