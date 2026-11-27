package com.example.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.ViewInAr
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.AppointmentEntity
import com.example.data.model.AppLanguage
import com.example.data.model.FrameDeal
import com.example.data.model.OpticianStore
import com.example.data.model.PrescriptionData
import com.example.data.model.UserProfile
import com.example.ui.components.OptiqueDuCentreLogoBadge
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
 * SCREEN 1: HOME PAGE (واجهة الصفحة الرئيسية)
 * - Header: App Logo (Vision Connect), User greeting ("Bonjour / أهلاً بك"), and Notification icon.
 * - Hero Carousel / Banner: Highlighting smart optical services ("نظاراتك الطبية بين يديك").
 * - Quick Action Grid / Buttons:
 *   1. "رفع الوصفة الطبية" (Upload Prescription) [Primary CTA - triggers Media Picker]
 *   2. "حجز موعد فحص" (Book Eye Test)
 *   3. "مقارنة الأسعار" (Compare Prices)
 *   4. "المحلات المعتمدة" (Optician Stores)
 * - Featured Products Section: Horizontal list of trending optical frames with price and rating tags.
 * - Nearby Opticians Section: List of partner stores with quick contact details.
 */
@Composable
fun HomeScreen(
  currentLanguage: AppLanguage,
  userProfile: UserProfile,
  stores: List<OpticianStore>,
  deals: List<FrameDeal>,
  selectedFrame: FrameDeal,
  prescriptionData: PrescriptionData,
  hasPrescriptionUploaded: Boolean,
  bookedAppointments: List<AppointmentEntity>,
  onUploadPrescriptionClick: () -> Unit,
  onBookEyeTestClick: () -> Unit,
  onComparePricesClick: () -> Unit,
  onOpticianStoresClick: () -> Unit,
  onSelectFrameToOrder: (FrameDeal) -> Unit,
  onTryVirtualFrameClick: () -> Unit,
  onBookAppointmentClick: (OpticianStore) -> Unit,
  onOpenPdfReceipt: () -> Unit,
  onOpenLogin: () -> Unit,
  modifier: Modifier = Modifier
) {
  val isAr = currentLanguage == AppLanguage.ARABIC

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(VisionLightBg),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(18.dp)
  ) {
    // 1. HERO CAROUSEL BANNER: Highlighting Smart Optical Services ("نظاراتك الطبية بين يديك")
    item {
      VisionHeroCarouselBanner(
        isAr = isAr,
        onUploadClick = onUploadPrescriptionClick,
        onTryAR = onTryVirtualFrameClick
      )
    }

    // 2. QUICK ACTION GRID (4 Distinct Action Buttons)
    item {
      QuickActionsGridSection(
        isAr = isAr,
        hasPrescriptionUploaded = hasPrescriptionUploaded,
        onUploadPrescription = onUploadPrescriptionClick,
        onBookEyeTest = onBookEyeTestClick,
        onComparePrices = onComparePricesClick,
        onOpticianStores = onOpticianStoresClick
      )
    }

    // 2.5 STATUS CARD: If prescription has been uploaded and confirmed
    if (hasPrescriptionUploaded && prescriptionData.isConfirmed) {
      item {
        ConfirmedPrescriptionBadgeCard(
          isAr = isAr,
          prescriptionData = prescriptionData,
          onReopenPreview = onUploadPrescriptionClick,
          onComparePrices = onComparePricesClick
        )
      }
    }

    // 3. FEATURED PRODUCTS SECTION: Horizontal list of trending optical frames with price and rating tags
    item {
      FeaturedProductsSection(
        isAr = isAr,
        deals = deals,
        selectedFrame = selectedFrame,
        onSelectFrame = onSelectFrameToOrder,
        onTryAR = onTryVirtualFrameClick
      )
    }

    // 4. ACTIVE APPOINTMENTS (If user booked any)
    if (bookedAppointments.isNotEmpty()) {
      item {
        ActiveAppointmentsSummaryCard(
          isAr = isAr,
          appointments = bookedAppointments
        )
      }
    }

    // 5. NEARBY OPTICIANS SECTION: Partner stores with quick contact details
    item {
      NearbyOpticiansSection(
        isAr = isAr,
        stores = stores,
        onBookAppointment = onBookAppointmentClick,
        onViewAllStores = onOpticianStoresClick
      )
    }

    // 6. OFFICIAL CHIFA & DEVIS PDF QUICK ACCESS
    item {
      OfficialChifaDevisBanner(
        isAr = isAr,
        patientName = userProfile.name,
        selectedFrame = selectedFrame,
        onOpenPdf = onOpenPdfReceipt
      )
    }

    item {
      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}

/**
 * 1. Hero Carousel / Banner: Highlighting smart optical services ("نظاراتك الطبية بين يديك")
 */
@Composable
private fun VisionHeroCarouselBanner(
  isAr: Boolean,
  onUploadClick: () -> Unit,
  onTryAR: () -> Unit
) {
  var activeSlide by remember { mutableIntStateOf(0) }

  Card(
    shape = RoundedCornerShape(22.dp),
    colors = CardDefaults.cardColors(containerColor = VisionLightCard),
    border = BorderStroke(1.dp, VisionLightCardBorder),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier.fillMaxWidth()
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          Brush.linearGradient(
            listOf(VisionTechBlueSoft, VisionLightCard, VisionWhite)
          )
        )
        .padding(20.dp)
    ) {
      Column {
        // Carousel Header: Smart Optical Services Tag & Slide Indicators
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Surface(
            color = VisionWhite,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, VisionTechBlueSoft)
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = VisionTechBlue,
                modifier = Modifier.size(13.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = if (isAr) "خدمات بصرية ذكية" else "Optique Intelligente",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = VisionTechBlueDark
              )
            }
          }

          // Slide indicator pills
          Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            repeat(3) { index ->
              Box(
                modifier = Modifier
                  .size(width = if (activeSlide == index) 18.dp else 6.dp, height = 6.dp)
                  .clip(CircleShape)
                  .background(if (activeSlide == index) VisionTechBlue else VisionLightCardBorder)
                  .clickable { activeSlide = index }
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Slide Content
        when (activeSlide) {
          0 -> {
            Text(
              text = if (isAr) "نظاراتك الطبية بين يديك" else "Vos Lunettes Médicales en un Clic",
              fontWeight = FontWeight.Black,
              fontSize = 20.sp,
              color = VisionBlack,
              letterSpacing = (-0.3).sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = if (isAr) {
                "ارفع وصفتك الطبية الآن مباشرة عبر المعرض، قارن أسعار أفضل المحلات المعتمدة في عنابة والجزائر، مع دعم تعويض بطاقة الشفاء."
              } else {
                "Scannez votre ordonnance via la galerie, comparez les tarifs des opticiens agréés à Annaba et Alger avec prise en charge Chifa."
              },
              fontSize = 12.5.sp,
              lineHeight = 18.sp,
              color = VisionTextSecondary
            )
          }
          1 -> {
            Text(
              text = if (isAr) "تغطية بطاقة الشفاء (CNAS) 100%" else "Tiers-Payant Chifa & CNAS Agréé",
              fontWeight = FontWeight.Black,
              fontSize = 20.sp,
              color = VisionBlack
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = if (isAr) {
                "استفد من التعويض المباشر للنظارات والعدسات الطبية لدى شبكة المحلات المعتمدة بأسعار شفافة وعادلة."
              } else {
                "Bénéficiez du remboursement direct sur vos montures et verres correcteurs chez tous nos partenaires conventionnés."
              },
              fontSize = 12.5.sp,
              lineHeight = 18.sp,
              color = VisionTextSecondary
            )
          }
          else -> {
            Text(
              text = if (isAr) "تجربة النظارات ثلاثية الأبعاد (AR)" else "Essayage Virtuel 3D en Temps Réel",
              fontWeight = FontWeight.Black,
              fontSize = 20.sp,
              color = VisionBlack
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = if (isAr) {
                "جرب أحدث الموديلات العالمية على ملامح وجهك قبل الشراء بدقة واضحة وبنقرة واحدة."
              } else {
                "Visualisez instantanément chaque modèle sur votre visage grâce au simulateur d'essayage virtuel."
              },
              fontSize = 12.5.sp,
              lineHeight = 18.sp,
              color = VisionTextSecondary
            )
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Hero CTA Buttons
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Button(
            onClick = onUploadClick,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
            modifier = Modifier
              .weight(1f)
              .height(44.dp)
              .testTag("hero_primary_upload_button")
          ) {
            Icon(Icons.Default.UploadFile, contentDescription = null, tint = VisionWhite, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (isAr) "رفع الوصفة" else "Ajouter Ordonnance",
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp,
              color = VisionWhite
            )
          }

          OutlinedButton(
            onClick = onTryAR,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, VisionTechBlue),
            modifier = Modifier
              .weight(1f)
              .height(44.dp)
              .testTag("hero_try_ar_button")
          ) {
            Icon(Icons.Default.ViewInAr, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (isAr) "تجربة 3D" else "Essai 3D",
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp,
              color = VisionTechBlue
            )
          }
        }
      }
    }
  }
}

/**
 * 2. QUICK ACTION GRID:
 * 1. "رفع الوصفة الطبية" (Upload Prescription) [Primary CTA]
 * 2. "حجز موعد فحص" (Book Eye Test)
 * 3. "مقارنة الأسعار" (Compare Prices)
 * 4. "المحلات المعتمدة" (Optician Stores)
 */
@Composable
private fun QuickActionsGridSection(
  isAr: Boolean,
  hasPrescriptionUploaded: Boolean,
  onUploadPrescription: () -> Unit,
  onBookEyeTest: () -> Unit,
  onComparePrices: () -> Unit,
  onOpticianStores: () -> Unit
) {
  Column(modifier = Modifier.fillMaxWidth()) {
    Text(
      text = if (isAr) "الخدمات والإجراءات السريعة" else "Actions Rapides",
      fontWeight = FontWeight.Bold,
      fontSize = 16.sp,
      color = VisionTextDark
    )

    Spacer(modifier = Modifier.height(10.dp))

    // 2x2 Grid of Actions
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      // Row 1
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        // ACTION 1: رفع الوصفة الطبية (Upload Prescription) [PRIMARY CTA]
        Card(
          onClick = onUploadPrescription,
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = VisionTechBlueSoft),
          border = BorderStroke(1.5.dp, VisionTechBlue),
          modifier = Modifier
            .weight(1f)
            .height(115.dp)
            .testTag("action_upload_prescription")
        ) {
          Column(
            modifier = Modifier
              .fillMaxSize()
              .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.Top
            ) {
              Box(
                modifier = Modifier
                  .size(38.dp)
                  .background(VisionTechBlue, CircleShape),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.Description,
                  contentDescription = null,
                  tint = VisionWhite,
                  modifier = Modifier.size(20.dp)
                )
              }

              Surface(
                color = if (hasPrescriptionUploaded) VisionChifaGreenLight else VisionWhite,
                shape = RoundedCornerShape(8.dp)
              ) {
                Text(
                  text = if (hasPrescriptionUploaded) (if (isAr) "تم الرفع ✓" else "Ajoutée ✓") else (if (isAr) "رئيسي" else "Principal"),
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (hasPrescriptionUploaded) VisionChifaGreen else VisionTechBlue,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            }

            Column {
              Text(
                text = if (isAr) "رفع الوصفة الطبية" else "Ajouter L'ordonnance",
                fontWeight = FontWeight.Bold,
                fontSize = 13.5.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isAr) "فتح المعرض أو الكاميرا" else "Galerie ou Caméra",
                fontSize = 11.sp,
                color = VisionTextSecondary
              )
            }
          }
        }

        // ACTION 2: حجز موعد فحص (Book Eye Test)
        Card(
          onClick = onBookEyeTest,
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = VisionLightCard),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier
            .weight(1f)
            .height(115.dp)
            .testTag("action_book_eye_test")
        ) {
          Column(
            modifier = Modifier
              .fillMaxSize()
              .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
          ) {
            Box(
              modifier = Modifier
                .size(38.dp)
                .background(VisionLightSubtle, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = null,
                tint = VisionTechBlueDark,
                modifier = Modifier.size(20.dp)
              )
            }

            Column {
              Text(
                text = if (isAr) "حجز موعد فحص" else "Prendre RDV",
                fontWeight = FontWeight.Bold,
                fontSize = 13.5.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isAr) "فحص نظر عند طبيب/محل" else "Examen de la vue",
                fontSize = 11.sp,
                color = VisionTextSecondary
              )
            }
          }
        }
      }

      // Row 2
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        // ACTION 3: مقارنة الأسعار (Compare Prices)
        Card(
          onClick = onComparePrices,
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = VisionLightCard),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier
            .weight(1f)
            .height(115.dp)
            .testTag("action_compare_prices")
        ) {
          Column(
            modifier = Modifier
              .fillMaxSize()
              .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
          ) {
            Box(
              modifier = Modifier
                .size(38.dp)
                .background(VisionLightSubtle, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.SwapHoriz,
                contentDescription = null,
                tint = VisionTechBlueDark,
                modifier = Modifier.size(20.dp)
              )
            }

            Column {
              Text(
                text = if (isAr) "مقارنة الأسعار" else "Comparer les Prix",
                fontWeight = FontWeight.Bold,
                fontSize = 13.5.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isAr) "عروض محلات عنابة والجزائر" else "Devis partenaires",
                fontSize = 11.sp,
                color = VisionTextSecondary
              )
            }
          }
        }

        // ACTION 4: المحلات المعتمدة (Optician Stores)
        Card(
          onClick = onOpticianStores,
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = VisionLightCard),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier
            .weight(1f)
            .height(115.dp)
            .testTag("action_optician_stores")
        ) {
          Column(
            modifier = Modifier
              .fillMaxSize()
              .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
          ) {
            Box(
              modifier = Modifier
                .size(38.dp)
                .background(VisionLightSubtle, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.Storefront,
                contentDescription = null,
                tint = VisionTechBlueDark,
                modifier = Modifier.size(20.dp)
              )
            }

            Column {
              Text(
                text = if (isAr) "المحلات المعتمدة" else "Opticiens Agréés",
                fontWeight = FontWeight.Bold,
                fontSize = 13.5.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isAr) "عناوين وهواتف الشركاء" else "Annaba & Alger",
                fontSize = 11.sp,
                color = VisionTextSecondary
              )
            }
          }
        }
      }
    }
  }
}

/**
 * 2.5 Confirmed Prescription Banner
 */
@Composable
private fun ConfirmedPrescriptionBadgeCard(
  isAr: Boolean,
  prescriptionData: PrescriptionData,
  onReopenPreview: () -> Unit,
  onComparePrices: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = VisionWhite),
    border = BorderStroke(1.dp, VisionChifaGreen),
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier
          .size(42.dp)
          .background(VisionChifaGreenLight, CircleShape),
        contentAlignment = Alignment.Center
      ) {
        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = VisionChifaGreen, modifier = Modifier.size(24.dp))
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = if (isAr) "الوصفة الطبية مؤكدة" else "Ordonnance Confirmée",
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = VisionTextDark
          )
          Spacer(modifier = Modifier.width(6.dp))
          Surface(color = VisionChifaGreenLight, shape = RoundedCornerShape(4.dp)) {
            Text(
              text = "OD ${prescriptionData.sphereRight} / OG ${prescriptionData.sphereLeft}",
              fontSize = 9.sp,
              fontWeight = FontWeight.Bold,
              color = VisionChifaGreen,
              modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
            )
          }
        }
        Text(
          text = prescriptionData.fileName,
          fontSize = 11.sp,
          color = VisionTextMuted,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      Button(
        onClick = onComparePrices,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue)
      ) {
        Text(text = if (isAr) "متابعة" else "Continuer", fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }
    }
  }
}

/**
 * 3. FEATURED PRODUCTS SECTION: Horizontal list of trending optical frames with price and rating tags
 */
@Composable
private fun FeaturedProductsSection(
  isAr: Boolean,
  deals: List<FrameDeal>,
  selectedFrame: FrameDeal,
  onSelectFrame: (FrameDeal) -> Unit,
  onTryAR: () -> Unit
) {
  Column(modifier = Modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text(
          text = if (isAr) "إطارات النظارات الرائجة" else "Montures Populaires & Tendances",
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          color = VisionTextDark
        )
        Text(
          text = if (isAr) "أحدث التصاميم متوفرة لدى محلات عنابة" else "Modèles originaux certifiés en magasin",
          fontSize = 11.sp,
          color = VisionTextMuted
        )
      }

      OutlinedButton(
        onClick = onTryAR,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, VisionTechBlueSoft)
      ) {
        Icon(Icons.Default.ViewInAr, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(13.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = if (isAr) "تجربة 3D" else "Essai 3D", fontSize = 11.sp, color = VisionTechBlue, fontWeight = FontWeight.Bold)
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(14.dp),
      contentPadding = PaddingValues(horizontal = 2.dp)
    ) {
      items(deals) { deal ->
        val isSelected = deal.id == selectedFrame.id

        Card(
          onClick = { onSelectFrame(deal) },
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.cardColors(containerColor = VisionLightCard),
          border = BorderStroke(
            if (isSelected) 2.dp else 1.dp,
            if (isSelected) VisionTechBlue else VisionLightCardBorder
          ),
          elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
          modifier = Modifier
            .width(220.dp)
            .testTag("frame_deal_card_${deal.id}")
        ) {
          Column(modifier = Modifier.fillMaxWidth()) {
            // Frame Image Box with rating tag overlay
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .background(VisionLightSubtle)
            ) {
              if (deal.imageRes != null) {
                AsyncImage(
                  model = ImageRequest.Builder(LocalContext.current)
                    .data(deal.imageRes)
                    .crossfade(true)
                    .build(),
                  contentDescription = deal.modelName,
                  modifier = Modifier.fillMaxSize(),
                  contentScale = ContentScale.Crop
                )
              } else {
                Box(
                  modifier = Modifier.fillMaxSize(),
                  contentAlignment = Alignment.Center
                ) {
                  Icon(
                    imageVector = Icons.Default.Visibility,
                    contentDescription = null,
                    tint = VisionTechBlue,
                    modifier = Modifier.size(36.dp)
                  )
                }
              }

              // Rating Tag
              Surface(
                color = VisionBlack.copy(alpha = 0.8f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                  .padding(8.dp)
                  .align(Alignment.TopStart)
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFB800),
                    modifier = Modifier.size(11.dp)
                  )
                  Spacer(modifier = Modifier.width(3.dp))
                  Text(
                    text = "${deal.rating}",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = VisionWhite
                  )
                }
              }

              // Selected checkmark indicator
              if (isSelected) {
                Surface(
                  color = VisionTechBlue,
                  shape = CircleShape,
                  modifier = Modifier
                    .padding(8.dp)
                    .align(Alignment.TopEnd)
                ) {
                  Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Sélectionné",
                    tint = VisionWhite,
                    modifier = Modifier
                      .size(20.dp)
                      .padding(2.dp)
                  )
                }
              }
            }

            // Frame Information
            Column(modifier = Modifier.padding(12.dp)) {
              Text(
                text = deal.brand,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = VisionTechBlue
              )
              Text(
                text = deal.modelName,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = VisionTextDark,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )

              Spacer(modifier = Modifier.height(4.dp))

              Text(
                text = deal.material,
                fontSize = 10.sp,
                color = VisionTextMuted
              )

              Spacer(modifier = Modifier.height(8.dp))

              // Price Row
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(
                  text = "${deal.priceDzd} DA",
                  fontWeight = FontWeight.Black,
                  fontSize = 15.sp,
                  color = VisionBlack
                )

                Surface(
                  color = if (isSelected) VisionTechBlue else VisionLightSubtle,
                  shape = RoundedCornerShape(8.dp),
                  onClick = { onSelectFrame(deal) }
                ) {
                  Text(
                    text = if (isSelected) (if (isAr) "مختار" else "Choisi") else (if (isAr) "اختيار" else "Choisir"),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) VisionWhite else VisionTextDark,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}

/**
 * 4. ACTIVE APPOINTMENTS SUMMARY
 */
@Composable
private fun ActiveAppointmentsSummaryCard(
  isAr: Boolean,
  appointments: List<AppointmentEntity>
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = VisionLightCard),
    border = BorderStroke(1.dp, VisionLightCardBorder),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isAr) "مواعيدك القادمة (${appointments.size})" else "Vos Rendez-vous Prévus (${appointments.size})",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = VisionTextDark
          )
        }
        Surface(color = VisionChifaGreenLight, shape = RoundedCornerShape(6.dp)) {
          Text(
            text = if (isAr) "مؤكد" else "Confirmé",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = VisionChifaGreen,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      val latest = appointments.first()
      Text(
        text = "${latest.storeName} • ${latest.storeAddress}",
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp,
        color = VisionTextDark
      )
      Text(
        text = "${latest.dateString} à ${latest.timeSlot} (${latest.serviceType})",
        fontSize = 12.sp,
        color = VisionTextSecondary
      )
    }
  }
}

/**
 * 5. NEARBY OPTICIANS SECTION: List of partner stores with quick contact details
 */
@Composable
private fun NearbyOpticiansSection(
  isAr: Boolean,
  stores: List<OpticianStore>,
  onBookAppointment: (OpticianStore) -> Unit,
  onViewAllStores: () -> Unit
) {
  val context = LocalContext.current

  Column(modifier = Modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text(
          text = if (isAr) "المحلات المعتمدة القريبة منك" else "Opticiens Partenaires Agréés",
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          color = VisionTextDark
        )
        Text(
          text = if (isAr) "محلات شريكة رسمية في عنابة والجزائر العاصمة" else "Annaba & Alger • Tiers-payant Chifa",
          fontSize = 11.sp,
          color = VisionTextMuted
        )
      }

      OutlinedButton(
        onClick = onViewAllStores,
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, VisionLightCardBorder)
      ) {
        Text(
          text = if (isAr) "الكل" else "Voir tous",
          fontSize = 11.sp,
          color = VisionTechBlueDark,
          fontWeight = FontWeight.Bold
        )
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    stores.take(3).forEach { store ->
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = VisionLightCard),
        border = BorderStroke(1.dp, VisionLightCardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 10.dp)
          .testTag("optician_store_card_${store.id}")
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          // Store Name, Rating & Chifa Badge
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (isAr) store.arabicName else store.name,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = VisionTextDark
              )
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(12.dp))
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                  text = "${store.city} • ${store.address}",
                  fontSize = 11.sp,
                  color = VisionTextSecondary
                )
              }
            }

            // Rating
            Surface(
              color = VisionLightSubtle,
              shape = RoundedCornerShape(8.dp)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB800), modifier = Modifier.size(11.dp))
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                  text = "${store.rating}",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = VisionTextDark
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Chifa Status & Hours
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Surface(
              color = VisionChifaGreenLight,
              shape = RoundedCornerShape(6.dp)
            ) {
              Text(
                text = if (isAr) "تأمين الشفاء مقبول ✓" else "Chifa CNAS Agréé ✓",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = VisionChifaGreen,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
              )
            }

            Text(
              text = store.openingHours,
              fontSize = 11.sp,
              color = VisionTextMuted
            )
          }

          Spacer(modifier = Modifier.height(12.dp))
          Divider(color = VisionLightCardBorder)
          Spacer(modifier = Modifier.height(10.dp))

          // Contact Actions: Call Store & Book Appointment
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            // Direct Phone Call Button
            OutlinedButton(
              onClick = {
                try {
                  val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${store.phone.replace(" ", "")}"))
                  context.startActivity(intent)
                } catch (_: Exception) {}
              },
              shape = RoundedCornerShape(10.dp),
              border = BorderStroke(1.dp, VisionLightCardBorder),
              modifier = Modifier.weight(1f)
            ) {
              Icon(Icons.Default.Phone, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(14.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text(text = store.phone, fontSize = 11.sp, color = VisionTextDark, fontWeight = FontWeight.Medium)
            }

            // Book Appointment Button
            Button(
              onClick = { onBookAppointment(store) },
              shape = RoundedCornerShape(10.dp),
              colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
              modifier = Modifier.weight(1f)
            ) {
              Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = VisionWhite, modifier = Modifier.size(14.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text(text = if (isAr) "حجز موعد" else "Prendre RDV", fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    }
  }
}

/**
 * 6. OFFICIAL CHIFA & DEVIS PDF QUICK ACCESS
 */
@Composable
private fun OfficialChifaDevisBanner(
  isAr: Boolean,
  patientName: String,
  selectedFrame: FrameDeal,
  onOpenPdf: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = VisionWhite),
    border = BorderStroke(1.dp, VisionLightCardBorder),
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier
          .size(46.dp)
          .background(VisionTechBlueSoft, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
      ) {
        Icon(Icons.Default.Print, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(24.dp))
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = if (isAr) "فاتورة وتقدير أسعار Devis PDF" else "Devis Optique & Facture Chifa",
          fontWeight = FontWeight.Bold,
          fontSize = 13.5.sp,
          color = VisionTextDark
        )
        Text(
          text = if (isAr) "معاينة الوثيقة الرسمية للتعويض لدى مصالح CNAS" else "Document officiel prêt pour remboursement CNAS",
          fontSize = 11.sp,
          color = VisionTextSecondary
        )
      }

      Button(
        onClick = onOpenPdf,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = VisionBlack)
      ) {
        Text(text = if (isAr) "معاينة" else "Voir PDF", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = VisionWhite)
      }
    }
  }
}
