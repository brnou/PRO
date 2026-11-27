package com.example.ui.screens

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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.FrameDeal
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
fun VirtualTryOnDialog(
  frames: List<FrameDeal>,
  currentLanguage: AppLanguage,
  onDismiss: () -> Unit,
  onSelectFrame: (FrameDeal) -> Unit
) {
  var selectedFrameIndex by remember { mutableStateOf(0) }
  val activeFrame = frames.getOrNull(selectedFrameIndex) ?: frames.first()
  val isArabic = currentLanguage == AppLanguage.ARABIC

  Dialog(onDismissRequest = onDismiss) {
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = VisionWhite),
      border = BorderStroke(1.dp, VisionLightCardBorder),
      elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
      modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .testTag("virtual_try_on_dialog")
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(18.dp)
      ) {
        // Title Bar
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = if (isArabic) "تجربة النظارات الافتراضية (AR 3D)" else "Essayage Virtuel de Lunettes",
              fontWeight = FontWeight.Black,
              fontSize = 15.sp,
              color = VisionTextDark
            )
            Text(
              text = if (isArabic) "معاينة الإطار على ملامح الوجه" else "Visualisation en direct sur votre visage",
              fontSize = 11.sp,
              color = VisionTextMuted
            )
          }

          IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.Close, contentDescription = "Fermer", tint = VisionTextMuted)
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Virtual Mirror Simulation Box
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.2f)
            .clip(RoundedCornerShape(16.dp))
            .background(
              Brush.verticalGradient(
                listOf(Color(0xFFF1F5F9), Color(0xFFE2E8F0))
              )
            )
            .border(1.dp, VisionLightCardBorder, RoundedCornerShape(16.dp)),
          contentAlignment = Alignment.Center
        ) {
          // Face silhouette
          Icon(
            imageVector = Icons.Default.Face,
            contentDescription = null,
            tint = Color(0xFFCBD5E1),
            modifier = Modifier.size(160.dp)
          )

          // Frame overlaid on face
          Image(
            painter = painterResource(id = activeFrame.imageRes ?: R.drawable.monture_lunettes_classic),
            contentDescription = activeFrame.modelName,
            modifier = Modifier
              .size(150.dp)
              .padding(bottom = 12.dp),
            contentScale = ContentScale.Fit
          )

          // AR Active Badge
          Surface(
            color = VisionTechBlueDark,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
              .align(Alignment.TopStart)
              .padding(10.dp)
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(6.dp)
                  .clip(CircleShape)
                  .background(VisionChifaGreen)
              )
              Spacer(modifier = Modifier.width(5.dp))
              Text(
                text = "Simulation AR Active",
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = VisionWhite
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Active Frame Info
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = "${activeFrame.brand} - ${activeFrame.modelName}",
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              color = VisionTextDark
            )
            Text(
              text = "${activeFrame.material} • ${activeFrame.sellerName}",
              fontSize = 11.sp,
              color = VisionTextSecondary
            )
          }

          Text(
            text = "${activeFrame.priceDzd} DA",
            fontWeight = FontWeight.Black,
            fontSize = 15.sp,
            color = VisionTechBlueDark
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Carousel of frames to try
        Text(
          text = if (isArabic) "اختر إطاراً للتجربة :" else "Changer de monture à essayer :",
          fontSize = 11.sp,
          color = VisionTextMuted
        )
        Spacer(modifier = Modifier.height(6.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          items(frames.indices.toList()) { idx ->
            val frame = frames[idx]
            val isSelected = idx == selectedFrameIndex
            Surface(
              onClick = { selectedFrameIndex = idx },
              shape = RoundedCornerShape(10.dp),
              color = if (isSelected) VisionTechBlueSoft else VisionLightSubtle,
              border = BorderStroke(1.5.dp, if (isSelected) VisionTechBlue else VisionLightCardBorder)
            ) {
              Column(
                modifier = Modifier.padding(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
              ) {
                Image(
                  painter = painterResource(id = frame.imageRes ?: R.drawable.monture_lunettes_classic),
                  contentDescription = null,
                  modifier = Modifier.size(36.dp),
                  contentScale = ContentScale.Fit
                )
                Text(
                  text = frame.brand,
                  fontSize = 9.sp,
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                  color = if (isSelected) VisionTechBlueDark else VisionTextDark
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Select & Order Button
        Button(
          onClick = {
            onSelectFrame(activeFrame)
            onDismiss()
          },
          colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("select_tried_frame_button")
        ) {
          Icon(Icons.Default.Check, contentDescription = null, tint = VisionWhite, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isArabic) "اختيار هذا الإطار ومتابعة الطلب" else "Choisir cette monture & commander",
            fontWeight = FontWeight.Bold,
            color = VisionWhite
          )
        }
      }
    }
  }
}
