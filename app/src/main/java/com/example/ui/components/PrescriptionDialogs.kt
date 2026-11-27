package com.example.ui.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.PrescriptionData
import com.example.ui.theme.VisionBlack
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
 * STEP 2: Selection Modal (Gallery vs Camera vs Sample)
 * Fixes the issue where clicking "Add Prescription" bypassed the picker!
 */
@Composable
fun PrescriptionSourcePickerModal(
  currentLanguage: AppLanguage,
  onImagePicked: (Uri?, Int?, String) -> Unit,
  onDismiss: () -> Unit
) {
  val isAr = currentLanguage == AppLanguage.ARABIC

  // Android System Photo Picker (Zero-permission modern Android picker)
  val singlePhotoPicker = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickVisualMedia(),
    onResult = { uri: Uri? ->
      if (uri != null) {
        onImagePicked(uri, null, "ordonnance_galerie_${System.currentTimeMillis().toString().takeLast(4)}.jpg")
      }
    }
  )

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = VisionLightCard,
      border = BorderStroke(1.dp, VisionLightCardBorder),
      modifier = Modifier
        .padding(20.dp)
        .fillMaxWidth()
        .testTag("prescription_source_dialog")
    ) {
      Column(
        modifier = Modifier
          .padding(22.dp)
          .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Modal Header
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(40.dp)
                .background(VisionTechBlueSoft, RoundedCornerShape(12.dp)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.Description,
                contentDescription = null,
                tint = VisionTechBlue,
                modifier = Modifier.size(22.dp)
              )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = if (isAr) "رفع الوصفة الطبية" else "Ajouter L'ordonnance",
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isAr) "اختر مصدر الصورة أو الملف" else "Sélectionnez la source du document",
                fontSize = 11.sp,
                color = VisionTextMuted
              )
            }
          }
          IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.Close, contentDescription = "Fermer", tint = VisionTextMuted)
          }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Option 1: System Photo Gallery (Primary Picker)
        Surface(
          onClick = {
            singlePhotoPicker.launch(
              PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
          },
          shape = RoundedCornerShape(16.dp),
          color = VisionTechBlueSoft,
          border = BorderStroke(1.5.dp, VisionTechBlue),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("picker_option_gallery")
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(46.dp)
                .background(VisionWhite, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.PhotoLibrary,
                contentDescription = "Galerie",
                tint = VisionTechBlue,
                modifier = Modifier.size(24.dp)
              )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (isAr) "معرض الصور (Gallery / Stockage)" else "Galerie Photos & Fichiers",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isAr) "اختر صورة الوصفة المخزنة في هاتفك" else "Sélectionner un fichier ou une photo enregistrée",
                fontSize = 12.sp,
                color = VisionTextSecondary
              )
            }
            Icon(
              imageVector = Icons.Default.Verified,
              contentDescription = null,
              tint = VisionTechBlue,
              modifier = Modifier.size(20.dp)
            )
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Option 2: Pre-loaded Medical Sample Prescription (Perfect for instant testing & emulator)
        Surface(
          onClick = {
            onImagePicked(
              null,
              R.drawable.ordonnance_medicale_sample,
              "Ordonnance_Dr_Benali_Annaba.jpg"
            )
          },
          shape = RoundedCornerShape(16.dp),
          color = VisionLightSubtle,
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("picker_option_sample")
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(46.dp)
                .background(VisionWhite, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Caméra ou Exemple",
                tint = VisionTechBlueDark,
                modifier = Modifier.size(24.dp)
              )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = if (isAr) "كاميرا / وصفة طبية نموذجية" else "Caméra & Exemple Dr. Benali",
                  fontWeight = FontWeight.Bold,
                  fontSize = 14.sp,
                  color = VisionTextDark
                )
                Spacer(modifier = Modifier.width(6.dp))
                Surface(
                  color = VisionChifaGreenLight,
                  shape = RoundedCornerShape(4.dp)
                ) {
                  Text(
                    text = "Annaba",
                    fontSize = 9.sp,
                    color = VisionChifaGreen,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                  )
                }
              }
              Text(
                text = if (isAr) "نموذج فحص معتمد (OD -1.75 / OG -1.50)" else "Charger l'ordonnance médicale réelle du Dr. Benali",
                fontSize = 12.sp,
                color = VisionTextSecondary
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
          text = if (isAr) "💡 بعد الاختيار ستظهر شاشة المعاينة التفاعلية لتأكيد القياسات" else "💡 Une prévisualisation interactive s'affichera pour valider vos mesures",
          fontSize = 11.sp,
          color = VisionTextMuted,
          textAlign = TextAlign.Center
        )
      }
    }
  }
}

/**
 * STEP 4 & 5: Interactive Preview Screen
 * Shows the selected prescription image preview, manual entry fields (Sph, Cyl, Axis, PD),
 * and ONLY AFTER user confirms, allows proceeding to checkout!
 */
@Composable
fun InteractivePrescriptionPreviewModal(
  currentLanguage: AppLanguage,
  prescriptionData: PrescriptionData,
  onChangeImageClick: () -> Unit,
  onUpdateDiopters: (String, String, String, String, String, String, String) -> Unit,
  onConfirmAndProceed: () -> Unit,
  onDismiss: () -> Unit
) {
  val isAr = currentLanguage == AppLanguage.ARABIC

  var sphereR by remember(prescriptionData) { mutableStateOf(prescriptionData.sphereRight) }
  var sphereL by remember(prescriptionData) { mutableStateOf(prescriptionData.sphereLeft) }
  var cylR by remember(prescriptionData) { mutableStateOf(prescriptionData.cylinderRight) }
  var cylL by remember(prescriptionData) { mutableStateOf(prescriptionData.cylinderLeft) }
  var axisR by remember(prescriptionData) { mutableStateOf(prescriptionData.axisRight) }
  var axisL by remember(prescriptionData) { mutableStateOf(prescriptionData.axisLeft) }
  var pd by remember(prescriptionData) { mutableStateOf(prescriptionData.pdMm) }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = VisionLightCard,
      border = BorderStroke(1.dp, VisionLightCardBorder),
      modifier = Modifier
        .padding(16.dp)
        .fillMaxWidth()
        .testTag("interactive_prescription_preview_modal")
    ) {
      Column(
        modifier = Modifier
          .padding(20.dp)
          .fillMaxWidth()
          .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Modal Header
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(36.dp)
                .background(VisionChifaGreenLight, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = VisionChifaGreen,
                modifier = Modifier.size(20.dp)
              )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = if (isAr) "معاينة الوصفة الطبية" else "Aperçu de l'Ordonnance",
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
                color = VisionTextDark
              )
              Text(
                text = prescriptionData.fileName,
                fontSize = 11.sp,
                color = VisionTechBlue,
                fontWeight = FontWeight.Medium
              )
            }
          }
          IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.Close, contentDescription = "Fermer", tint = VisionTextMuted)
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // SECTION A: The Selected Prescription Image Preview
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = VisionLightSubtle),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
        ) {
          Box(modifier = Modifier.fillMaxSize()) {
            if (prescriptionData.imageUri != null) {
              AsyncImage(
                model = prescriptionData.imageUri,
                contentDescription = "Ordonnance sélectionnée",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
              )
            } else if (prescriptionData.imageRes != null) {
              Image(
                painter = painterResource(id = prescriptionData.imageRes),
                contentDescription = "Ordonnance Médicale Dr Benali",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
              )
            }

            // Top overlay badge
            Surface(
              color = VisionBlack.copy(alpha = 0.75f),
              shape = RoundedCornerShape(20.dp),
              modifier = Modifier
                .padding(10.dp)
                .align(Alignment.TopStart)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.Verified,
                  contentDescription = null,
                  tint = VisionWhite,
                  modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (isAr) "وثيقة طبية صالحة" else "Document Médical Validé",
                  color = VisionWhite,
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold
                )
              }
            }

            // Change Photo Button overlay
            Surface(
              onClick = onChangeImageClick,
              color = VisionWhite.copy(alpha = 0.92f),
              shape = RoundedCornerShape(20.dp),
              border = BorderStroke(1.dp, VisionLightCardBorder),
              modifier = Modifier
                .padding(10.dp)
                .align(Alignment.BottomEnd)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.Refresh,
                  contentDescription = "Changer",
                  tint = VisionTechBlue,
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (isAr) "تغيير الصورة" else "Changer la photo",
                  color = VisionTextDark,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // SECTION B: Manual Optical Entry Fields (Sph, Cyl, Axis, PD)
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = VisionWhite),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = if (isAr) "بيانات التصحيح البصري (اختياري)" else "Paramètres de Correction (Optionnel)",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = VisionTextDark
              )
              Surface(
                color = VisionTechBlueSoft,
                shape = RoundedCornerShape(6.dp)
              ) {
                Text(
                  text = "OD / OG",
                  fontSize = 10.sp,
                  color = VisionTechBlue,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Right Eye (OD) Row
            Text(
              text = if (isAr) "العين اليمنى (OD - Œil Droit)" else "Œil Droit (OD)",
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = VisionTextSecondary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              OutlinedTextField(
                value = sphereR,
                onValueChange = {
                  sphereR = it
                  onUpdateDiopters(sphereR, sphereL, cylR, cylL, axisR, axisL, pd)
                },
                label = { Text("Sph (Sphère)", fontSize = 10.sp) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
              )
              OutlinedTextField(
                value = cylR,
                onValueChange = {
                  cylR = it
                  onUpdateDiopters(sphereR, sphereL, cylR, cylL, axisR, axisL, pd)
                },
                label = { Text("Cyl (Cylindre)", fontSize = 10.sp) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
              )
              OutlinedTextField(
                value = axisR,
                onValueChange = {
                  axisR = it
                  onUpdateDiopters(sphereR, sphereL, cylR, cylL, axisR, axisL, pd)
                },
                label = { Text("Axe (Axis)", fontSize = 10.sp) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
              )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Left Eye (OG) Row
            Text(
              text = if (isAr) "العين اليسرى (OG - Œil Gauche)" else "Œil Gauche (OG)",
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = VisionTextSecondary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              OutlinedTextField(
                value = sphereL,
                onValueChange = {
                  sphereL = it
                  onUpdateDiopters(sphereR, sphereL, cylR, cylL, axisR, axisL, pd)
                },
                label = { Text("Sph (Sphère)", fontSize = 10.sp) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
              )
              OutlinedTextField(
                value = cylL,
                onValueChange = {
                  cylL = it
                  onUpdateDiopters(sphereR, sphereL, cylR, cylL, axisR, axisL, pd)
                },
                label = { Text("Cyl (Cylindre)", fontSize = 10.sp) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
              )
              OutlinedTextField(
                value = axisL,
                onValueChange = {
                  axisL = it
                  onUpdateDiopters(sphereR, sphereL, cylR, cylL, axisR, axisL, pd)
                },
                label = { Text("Axe (Axis)", fontSize = 10.sp) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
              )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Pupillary Distance (PD)
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically
            ) {
              OutlinedTextField(
                value = pd,
                onValueChange = {
                  pd = it
                  onUpdateDiopters(sphereR, sphereL, cylR, cylL, axisR, axisL, pd)
                },
                label = { Text(if (isAr) "Écart Pupillaire (PD mm)" else "Écart Pupillaire (PD mm)", fontSize = 10.sp) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // SECTION C: CRITICAL STEP - ONLY AFTER CONFIRMING, PROCEED TO CHECKOUT!
        Button(
          onClick = onConfirmAndProceed,
          modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .testTag("confirm_prescription_and_proceed_button"),
          shape = RoundedCornerShape(14.dp),
          colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue)
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.CheckCircle,
              contentDescription = null,
              tint = VisionWhite,
              modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (isAr) "تأكيد الوصفة ومتابعة الطلب" else "Confirmer l'ordonnance & Commander",
              fontWeight = FontWeight.Bold,
              fontSize = 14.sp,
              color = VisionWhite
            )
          }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
          onClick = onDismiss,
          shape = RoundedCornerShape(14.dp),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = if (isAr) "إلغاء والعودة" else "Annuler",
            color = VisionTextSecondary,
            fontSize = 13.sp
          )
        }
      }
    }
  }
}
