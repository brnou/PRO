package com.example.ui.components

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddBusiness
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FileOpen
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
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
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.text.font.FontFamily
import android.widget.Toast
import com.example.util.PdfReceiptGenerator
import java.io.File
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.FrameDeal
import com.example.data.model.LensCategory
import com.example.data.model.LensIndex
import com.example.data.model.PartnerPriceQuote
import com.example.data.model.UserProfile
import com.example.data.model.UserRole
import com.example.ui.theme.VisionChifaGreen
import com.example.ui.theme.VisionChifaGreenLight
import com.example.ui.theme.VisionLightBg
import com.example.ui.theme.VisionLightCard
import com.example.ui.theme.VisionLightCardBorder
import com.example.ui.theme.VisionLightSubtle
import com.example.ui.theme.VisionTechBlue
import com.example.ui.theme.VisionTechBlueDark
import com.example.ui.theme.VisionTechBlueLight
import com.example.ui.theme.VisionTechBlueSoft
import com.example.ui.theme.VisionTextDark
import com.example.ui.theme.VisionTextMuted
import com.example.ui.theme.VisionTextSecondary
import com.example.ui.theme.VisionWhite

@Composable
fun VisionTopBar(
  currentLanguage: AppLanguage,
  userProfile: UserProfile,
  onToggleLanguage: () -> Unit,
  onOpenNotifications: () -> Unit,
  onOpenLogin: () -> Unit,
  onToggleRole: () -> Unit = {},
  modifier: Modifier = Modifier
) {
  val isAr = currentLanguage == AppLanguage.ARABIC

  Surface(
    color = VisionLightCard,
    modifier = modifier.fillMaxWidth(),
    shadowElevation = 2.dp,
    border = BorderStroke(1.dp, VisionLightCardBorder)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      // 1. App Logo & Brand Title
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { onOpenLogin() }
      ) {
        AsyncImage(
          model = ImageRequest.Builder(LocalContext.current)
            .data(R.drawable.optique_du_centre_logo)
            .crossfade(true)
            .build(),
          contentDescription = "Vision Connect Logo",
          modifier = Modifier
            .size(38.dp)
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, VisionLightCardBorder, RoundedCornerShape(10.dp)),
          contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(10.dp))

        Column {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "VISION",
              fontWeight = FontWeight.Black,
              fontSize = 16.sp,
              color = VisionTextDark,
              letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
              text = "CONNECT",
              fontWeight = FontWeight.Bold,
              fontSize = 16.sp,
              color = VisionTechBlue,
              letterSpacing = 0.5.sp
            )
          }
          // User Greeting or Subtitle
          Text(
            text = if (userProfile.isLoggedIn) {
              if (isAr) "أهلاً بك، ${userProfile.name.take(12)}" else "Bonjour, ${userProfile.name.take(12)}"
            } else {
              if (isAr) "أهلاً بك / Bonjour" else "Bonjour / أهلاً بك"
            },
            fontSize = 11.sp,
            color = VisionTechBlue,
            fontWeight = FontWeight.SemiBold
          )
        }
      }

      // 2. Action Icons: Notification bell with badge, Auth Avatar, and Language switcher
      Row(verticalAlignment = Alignment.CenterVertically) {
        // Notification Icon with Badge
        IconButton(
          onClick = onOpenNotifications,
          modifier = Modifier
            .size(36.dp)
            .testTag("notification_button")
        ) {
          Box(contentAlignment = Alignment.TopEnd) {
            Icon(
              imageVector = androidx.compose.material.icons.Icons.Default.Notifications,
              contentDescription = "Notifications",
              tint = VisionTextDark,
              modifier = Modifier.size(22.dp)
            )
            // Notification Dot / Badge
            Box(
              modifier = Modifier
                .size(9.dp)
                .background(VisionTechBlue, CircleShape)
                .border(1.5.dp, VisionWhite, CircleShape)
            )
          }
        }

        Spacer(modifier = Modifier.width(4.dp))

        // 1-Tap Mode Switcher Pill (Patient <-> Vendeur)
        Surface(
          onClick = onToggleRole,
          shape = RoundedCornerShape(20.dp),
          color = if (userProfile.role == UserRole.SELLER) VisionTechBlueSoft else VisionLightSubtle,
          border = BorderStroke(
            1.dp,
            if (userProfile.role == UserRole.SELLER) VisionTechBlue else VisionLightCardBorder
          ),
          modifier = Modifier.testTag("auth_role_toggle_button")
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = if (userProfile.role == UserRole.SELLER) Icons.Default.Storefront else Icons.Default.Person,
              contentDescription = "Role Switcher",
              tint = if (userProfile.role == UserRole.SELLER) VisionTechBlueDark else VisionTextDark,
              modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isAr) {
                if (userProfile.role == UserRole.CUSTOMER) "لوحة البائع" else "واجهة الزبون"
              } else {
                if (userProfile.role == UserRole.CUSTOMER) "Espace Vendeur" else "Espace Client"
              },
              fontWeight = FontWeight.Bold,
              fontSize = 11.sp,
              color = if (userProfile.role == UserRole.SELLER) VisionTechBlueDark else VisionTextDark
            )
          }
        }

        Spacer(modifier = Modifier.width(4.dp))

        // Account / Login Dialog Icon
        IconButton(
          onClick = onOpenLogin,
          modifier = Modifier
            .size(34.dp)
            .testTag("auth_profile_button")
        ) {
          Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Mon Compte",
            tint = VisionTextDark,
            modifier = Modifier.size(20.dp)
          )
        }

        Spacer(modifier = Modifier.width(6.dp))

        // Language Switcher button (Toggle between FR and عربي)
        Surface(
          onClick = onToggleLanguage,
          shape = RoundedCornerShape(20.dp),
          color = VisionLightCard,
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier.testTag("language_toggle_button")
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.Translate,
              contentDescription = "Changer langue",
              tint = VisionTechBlue,
              modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isAr) "FR" else "عربي",
              fontWeight = FontWeight.Bold,
              fontSize = 11.sp,
              color = VisionTextDark
            )
          }
        }
      }
    }
  }
}

@Composable
fun VisionBottomBar(
  selectedTab: Int,
  userRole: UserRole,
  onTabSelected: (Int) -> Unit,
  currentLanguage: AppLanguage,
  modifier: Modifier = Modifier
) {
  val isAr = currentLanguage == AppLanguage.ARABIC

  val customerItems = if (isAr) {
    listOf(
      Triple(0, "لوحة التحكم", Icons.Default.Home),
      Triple(1, "طلب عدسات", Icons.Default.Visibility),
      Triple(2, "بصريات عنابة", Icons.Default.LocationOn),
      Triple(3, "مواعيدي", Icons.Default.CalendarMonth)
    )
  } else {
    listOf(
      Triple(0, "Tableau de Bord", Icons.Default.Home),
      Triple(1, "Commander", Icons.Default.Visibility),
      Triple(2, "Opticiens", Icons.Default.LocationOn),
      Triple(3, "Mes RDV", Icons.Default.CalendarMonth)
    )
  }

  val sellerItems = if (isAr) {
    listOf(
      Triple(0, "إطارات المتجر", Icons.Default.Inventory2),
      Triple(1, "إضافة نظارة", Icons.Default.AddBusiness),
      Triple(2, "مواعيد الزبائن", Icons.Default.CalendarMonth),
      Triple(3, "محلات معتمدة", Icons.Default.Storefront)
    )
  } else {
    listOf(
      Triple(0, "Mes Produits", Icons.Default.Inventory2),
      Triple(1, "Ajouter Monture", Icons.Default.AddBusiness),
      Triple(2, "RDV Patients", Icons.Default.CalendarMonth),
      Triple(3, "Mon Magasin", Icons.Default.Storefront)
    )
  }

  val items = if (userRole == UserRole.CUSTOMER) customerItems else sellerItems

  NavigationBar(
    containerColor = VisionLightCard,
    contentColor = VisionTextDark,
    tonalElevation = 6.dp,
    modifier = modifier.navigationBarsPadding()
  ) {
    items.forEach { (index, title, icon) ->
      val selected = selectedTab == index
      NavigationBarItem(
        selected = selected,
        onClick = { onTabSelected(index) },
        icon = {
          Icon(
            imageVector = icon,
            contentDescription = title,
            modifier = Modifier.size(21.dp)
          )
        },
        label = {
          Text(
            text = title,
            fontSize = 10.5.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
          )
        },
        colors = NavigationBarItemDefaults.colors(
          selectedIconColor = VisionTechBlue,
          selectedTextColor = VisionTechBlue,
          unselectedIconColor = VisionTextMuted,
          unselectedTextColor = VisionTextMuted,
          indicatorColor = VisionTechBlueSoft
        ),
        modifier = Modifier.testTag("nav_tab_$index")
      )
    }
  }
}

@Composable
fun OptiqueDuCentreLogoBadge(
  modifier: Modifier = Modifier
) {
  Surface(
    color = VisionLightCard,
    shape = RoundedCornerShape(12.dp),
    shadowElevation = 2.dp,
    border = BorderStroke(1.dp, VisionLightCardBorder),
    modifier = modifier.padding(2.dp)
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Image(
        painter = painterResource(id = R.drawable.optique_du_centre_logo),
        contentDescription = "Optique Du Centre",
        modifier = Modifier
          .size(32.dp)
          .clip(CircleShape),
        contentScale = ContentScale.Crop
      )
      Spacer(modifier = Modifier.width(8.dp))
      Column {
        Text(
          text = "OPTIQUE DU CENTRE",
          fontWeight = FontWeight.Bold,
          fontSize = 11.sp,
          color = VisionTextDark,
          letterSpacing = 0.5.sp
        )
        Text(
          text = "Partenaire Officiel Agréé",
          fontSize = 9.sp,
          color = VisionTechBlue,
          fontWeight = FontWeight.Medium
        )
      }
    }
  }
}

/**
 * Login / Role Switcher Dialog
 * Gives clean choice between "Customer / Client" and "Seller / Vendeur Opticien"
 */
@Composable
fun LoginRoleDialog(
  currentRole: UserRole,
  currentLanguage: AppLanguage,
  onSelectRole: (UserRole) -> Unit,
  onDismiss: () -> Unit
) {
  val isAr = currentLanguage == AppLanguage.ARABIC

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = VisionLightCard,
      border = BorderStroke(1.dp, VisionLightCardBorder),
      modifier = Modifier
        .padding(20.dp)
        .fillMaxWidth()
    ) {
      Column(
        modifier = Modifier
          .padding(22.dp)
          .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Header
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Image(
            painter = painterResource(id = R.drawable.optique_du_centre_logo),
            contentDescription = "Logo",
            modifier = Modifier
              .size(36.dp)
              .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
          )
          Text(
            text = if (isAr) "تسجيل الدخول / نوع الحساب" else "Connexion & Rôle",
            fontWeight = FontWeight.Bold,
            fontSize = 17.sp,
            color = VisionTextDark
          )
          IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.Close, contentDescription = "Fermer", tint = VisionTextMuted)
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = if (isAr) {
            "اختر نوع حسابك للدخول إلى منصة Vision Connect في الجزائر"
          } else {
            "Choisissez votre espace pour accéder aux fonctionnalités de Vision Connect Algérie"
          },
          fontSize = 13.sp,
          color = VisionTextSecondary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Option 1: CUSTOMER (Client)
        Surface(
          onClick = { onSelectRole(UserRole.CUSTOMER) },
          shape = RoundedCornerShape(16.dp),
          color = if (currentRole == UserRole.CUSTOMER) VisionTechBlueSoft else VisionLightSubtle,
          border = BorderStroke(
            1.5.dp,
            if (currentRole == UserRole.CUSTOMER) VisionTechBlue else VisionLightCardBorder
          ),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("select_customer_role")
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(if (currentRole == UserRole.CUSTOMER) VisionTechBlue else Color(0xFFE2E8F0)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                Icons.Default.Person,
                contentDescription = null,
                tint = if (currentRole == UserRole.CUSTOMER) VisionWhite else VisionTextDark,
                modifier = Modifier.size(24.dp)
              )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = if (isAr) "فضاء الزبون (Client)" else "Espace Client Particulier",
                  fontWeight = FontWeight.Bold,
                  fontSize = 15.sp,
                  color = VisionTextDark
                )
                if (currentRole == UserRole.CUSTOMER) {
                  Spacer(modifier = Modifier.width(6.dp))
                  Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = "Actif",
                    tint = VisionTechBlue,
                    modifier = Modifier.size(16.dp)
                  )
                }
              }
              Spacer(modifier = Modifier.height(3.dp))
              Text(
                text = if (isAr) {
                  "رفع الوصفة الطبية، حجز مواعيد عند أوبتيسيان في عنابة، مقارنة الأسعار، وتحميل وصل Devis PDF."
                } else {
                  "Scanner ordonnance, prendre RDV chez un opticien à Annaba, devis lunettes & comparateur de prix."
                },
                fontSize = 11.5.sp,
                color = VisionTextSecondary
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Option 2: SELLER (Vendeur / Opticien Agréé)
        Surface(
          onClick = { onSelectRole(UserRole.SELLER) },
          shape = RoundedCornerShape(16.dp),
          color = if (currentRole == UserRole.SELLER) VisionTechBlueSoft else VisionLightSubtle,
          border = BorderStroke(
            1.5.dp,
            if (currentRole == UserRole.SELLER) VisionTechBlue else VisionLightCardBorder
          ),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("select_seller_role")
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(if (currentRole == UserRole.SELLER) VisionTechBlueDark else Color(0xFFE2E8F0)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                Icons.Default.Storefront,
                contentDescription = null,
                tint = if (currentRole == UserRole.SELLER) VisionWhite else VisionTextDark,
                modifier = Modifier.size(24.dp)
              )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = if (isAr) "فضاء البائع / محل بصريات (Vendeur)" else "Espace Vendeur / Opticien Agréé",
                  fontWeight = FontWeight.Bold,
                  fontSize = 15.sp,
                  color = VisionTextDark
                )
                if (currentRole == UserRole.SELLER) {
                  Spacer(modifier = Modifier.width(6.dp))
                  Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = "Actif",
                    tint = VisionTechBlue,
                    modifier = Modifier.size(16.dp)
                  )
                }
              }
              Spacer(modifier = Modifier.height(3.dp))
              Text(
                text = if (isAr) {
                  "إضافة وعرض إطارات النظارات للبيع مع الأسعار والوصف، إدارة مخزون المحل، ومتابعة مواعيد الزبائن."
                } else {
                  "Publier vos montures à vendre avec prix et descriptions, gérer votre stock et confirmer les RDV."
                },
                fontSize = 11.5.sp,
                color = VisionTextSecondary
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
          onClick = onDismiss,
          colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = if (isAr) "متابعة والتأكيد" else "Continuer",
            fontWeight = FontWeight.Bold,
            color = VisionWhite
          )
        }
      }
    }
  }
}

/**
 * Custom PDF Ordonnance & Devis Preview Dialog
 * Renders an official printable Algerian optical sheet with stamp, patient details, frame, lenses, Chifa CNAS refund
 */
@Composable
fun PdfReceiptDialog(
  patientName: String,
  patientPhone: String,
  wilaya: String,
  selectedFrame: FrameDeal,
  lensCategory: LensCategory,
  lensIndex: LensIndex,
  quote: PartnerPriceQuote,
  sphereR: String,
  sphereL: String,
  cylinderR: String,
  cylinderL: String,
  axisR: String,
  axisL: String,
  currentLanguage: AppLanguage,
  onDismiss: () -> Unit
) {
  val isAr = currentLanguage == AppLanguage.ARABIC
  val context = LocalContext.current
  var generatedPdfFile by remember { mutableStateOf<File?>(null) }
  var isProcessing by remember { mutableStateOf(false) }

  val doGeneratePdf: () -> File? = {
    PdfReceiptGenerator.generateReceiptPdf(
      context = context,
      patientName = patientName,
      patientPhone = patientPhone,
      patientWilaya = wilaya,
      selectedFrame = selectedFrame,
      lensCategory = lensCategory,
      lensIndex = lensIndex,
      quote = quote,
      sphereR = sphereR,
      sphereL = sphereL,
      cylinderR = cylinderR,
      cylinderL = cylinderL,
      axisR = axisR,
      axisL = axisL
    )
  }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      shape = RoundedCornerShape(16.dp),
      color = VisionWhite,
      shadowElevation = 8.dp,
      modifier = Modifier
        .padding(16.dp)
        .fillMaxWidth()
    ) {
      Column(
        modifier = Modifier
          .padding(18.dp)
          .verticalScroll(rememberScrollState())
      ) {
        // Close & Action Bar
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.Description,
              contentDescription = null,
              tint = VisionTechBlue,
              modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (isAr) "معاينة وصل Devis PDF الرسمي" else "Devis & Ordonnance Optique (PDF)",
              fontWeight = FontWeight.Bold,
              fontSize = 15.sp,
              color = VisionTextDark
            )
          }

          IconButton(onClick = onDismiss) {
            Icon(Icons.Default.Close, contentDescription = "Fermer", tint = VisionTextMuted)
          }
        }

        Divider(color = Color(0xFFE2E8F0), thickness = 1.dp, modifier = Modifier.padding(vertical = 10.dp))

        // Document Sheet (White paper styling)
        Surface(
          color = Color(0xFFFCFCFC),
          shape = RoundedCornerShape(8.dp),
          border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            // Document Header
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.Top
            ) {
              Column {
                Text(
                  text = "RÉPUBLIQUE ALGÉRIENNE DÉMOCRATIQUE ET POPULAIRE",
                  fontSize = 8.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF475569)
                )
                Text(
                  text = "MINISTÈRE DE LA SANTÉ • SERVICE OPTOMÉTRIE",
                  fontSize = 8.sp,
                  color = Color(0xFF64748B)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = "BORDEREAU DEVIS & PRESCRIPTION OPTIQUE",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Black,
                  color = VisionTechBlueDark
                )
              }

              Image(
                painter = painterResource(id = R.drawable.optique_du_centre_logo),
                contentDescription = "Logo",
                modifier = Modifier
                  .size(36.dp)
                  .clip(RoundedCornerShape(6.dp)),
                contentScale = ContentScale.Crop
              )
            }

            Spacer(modifier = Modifier.height(10.dp))
            Divider(color = Color(0xFFE2E8F0))
            Spacer(modifier = Modifier.height(10.dp))

            // Patient Info & Optician Details
            Row(modifier = Modifier.fillMaxWidth()) {
              Column(modifier = Modifier.weight(1f)) {
                Text(text = if (isAr) "بيانات المريض (Patient):" else "Patient :", fontSize = 10.sp, color = VisionTextMuted)
                Text(text = patientName.ifBlank { "Amine Belmokhtar" }, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = VisionTextDark)
                Text(text = "Tél: ${patientPhone.ifBlank { "038 86 12 45" }}", fontSize = 11.sp, color = VisionTextSecondary)
                Text(text = "Wilaya: ${wilaya.ifBlank { "23 - Annaba" }}", fontSize = 11.sp, color = VisionTextSecondary)
              }

              Column(modifier = Modifier.weight(1f)) {
                Text(text = if (isAr) "المحل المعتمد (Magasin):" else "Opticien Partenaire :", fontSize = 10.sp, color = VisionTextMuted)
                Text(text = quote.storeName, fontWeight = FontWeight.Bold, fontSize = 12.5.sp, color = VisionTechBlueDark)
                Text(text = quote.location, fontSize = 10.sp, color = VisionTextSecondary)
                Text(
                  text = "Convention CHIFA / CNAS: Agréé ✓",
                  fontSize = 10.sp,
                  color = VisionChifaGreen,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Prescription Parameters Table
            Surface(
              color = VisionLightSubtle,
              shape = RoundedCornerShape(6.dp),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(8.dp)) {
                Text(
                  text = if (isAr) "القياسات البصرية (Mesures de Correction Réfractive)" else "Correction Dioptrique :",
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold,
                  color = VisionTextDark
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth()) {
                  Text(text = "OD (Oeil Droit) : Sph: $sphereR | Cyl: $cylinderR | Axe: $axisR", fontSize = 10.sp, color = VisionTextSecondary)
                }
                Row(modifier = Modifier.fillMaxWidth()) {
                  Text(text = "OG (Oeil Gauche) : Sph: $sphereL | Cyl: $cylinderL | Axe: $axisL", fontSize = 10.sp, color = VisionTextSecondary)
                }
              }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Monture & Verres Breakdown
            Text(
              text = if (isAr) "تفاصيل الطلب والأسعار (Détails Devis)" else "Détail des Prestations :",
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = VisionTextDark
            )
            Spacer(modifier = Modifier.height(6.dp))

            // Frame Line
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Column {
                Text(
                  text = "Monture : ${selectedFrame.brand} - ${selectedFrame.modelName}",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Medium,
                  color = VisionTextDark
                )
                Text(text = "Matière : ${selectedFrame.material}", fontSize = 9.5.sp, color = VisionTextMuted)
              }
              Text(
                text = "${selectedFrame.priceDzd} DA",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = VisionTextDark
              )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Lenses Line
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Column {
                Text(
                  text = "Verres : ${if (isAr) lensCategory.labelAr else lensCategory.labelFr}",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Medium,
                  color = VisionTextDark
                )
                Text(text = if (isAr) lensIndex.labelAr else lensIndex.labelFr, fontSize = 9.5.sp, color = VisionTextMuted)
              }
              Text(
                text = "${quote.lensPriceDzd} DA",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = VisionTextDark
              )
            }

            // Remise VIP
            if (quote.discountDzd > 0) {
              Spacer(modifier = Modifier.height(4.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text(text = "Remise Partenaire Vision Connect", fontSize = 10.sp, color = VisionTechBlue)
                Text(text = "-${quote.discountDzd} DA", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = VisionTechBlue)
              }
            }

            // Chifa CNAS Refund
            if (quote.acceptsChifa) {
              Spacer(modifier = Modifier.height(4.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text(text = "Estimation Prise en charge Chifa (CNAS)", fontSize = 10.sp, color = VisionChifaGreen)
                Text(text = "-${quote.chifaRefundEstimateDzd} DA", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = VisionChifaGreen)
              }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Divider(color = Color(0xFFCBD5E1))
            Spacer(modifier = Modifier.height(8.dp))

            // Net Total
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = if (isAr) "الصافي للدفع (Net à Payer) :" else "Total Net à Régler :",
                fontWeight = FontWeight.Black,
                fontSize = 13.sp,
                color = VisionTextDark
              )
              Text(
                text = "${quote.totalPriceDzd} DA",
                fontWeight = FontWeight.Black,
                fontSize = 15.sp,
                color = VisionTechBlueDark
              )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Official Stamp & Verification Code
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              // Barcode representation
              Column {
                Text(
                  text = "||||| |||| || |||||| |||||",
                  fontFamily = FontFamily.Monospace,
                  letterSpacing = 2.sp,
                  fontSize = 14.sp,
                  color = Color(0xFF334155)
                )
                Text(text = "RÉF: VC-ALG-2026-8842", fontSize = 8.sp, color = VisionTextMuted)
              }

              // Optical Store Stamp Box
              Surface(
                color = Color(0xFFEFF6FF),
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, VisionTechBlue)
              ) {
                Column(
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  horizontalAlignment = Alignment.CenterHorizontally
                ) {
                  Text(text = "CACHET OPTICIEN", fontSize = 7.5.sp, fontWeight = FontWeight.Bold, color = VisionTechBlueDark)
                  Text(text = quote.storeName, fontSize = 8.sp, color = VisionTechBlue)
                  Text(text = "AGRÉÉ MSPRH", fontSize = 7.sp, color = VisionTechBlueDark)
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // PDF Generation Success Status Card
        if (generatedPdfFile != null) {
          Surface(
            color = VisionChifaGreenLight,
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, VisionChifaGreen.copy(alpha = 0.3f)),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Default.CheckCircle,
                  contentDescription = null,
                  tint = VisionChifaGreen,
                  modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = if (isAr) "تم تحميل وتوليد ملف PDF بنجاح!" else "PDF officiel téléchargé avec succès !",
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.5.sp,
                  color = VisionChifaGreen
                )
              }
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = if (isAr) "تم حفظ المستند في مجلد Downloads لجهازك." else "Enregistré dans le dossier Téléchargements.",
                fontSize = 11.sp,
                color = VisionTextSecondary
              )
              Spacer(modifier = Modifier.height(10.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Button(
                  onClick = {
                    generatedPdfFile?.let { PdfReceiptGenerator.openPdf(context, it) }
                  },
                  colors = ButtonDefaults.buttonColors(containerColor = VisionChifaGreen),
                  shape = RoundedCornerShape(8.dp),
                  modifier = Modifier.weight(1f)
                ) {
                  Icon(Icons.Default.FileOpen, contentDescription = null, tint = VisionWhite, modifier = Modifier.size(15.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(text = if (isAr) "فتح المستند" else "Ouvrir", fontSize = 11.5.sp, color = VisionWhite, fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                  onClick = {
                    generatedPdfFile?.let { PdfReceiptGenerator.sharePdf(context, it) }
                  },
                  shape = RoundedCornerShape(8.dp),
                  modifier = Modifier.weight(1f)
                ) {
                  Icon(Icons.Default.Share, contentDescription = null, tint = VisionTextDark, modifier = Modifier.size(15.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(text = if (isAr) "إرسال / مشاركة" else "Partager", fontSize = 11.5.sp, color = VisionTextDark)
                }
              }
            }
          }
          Spacer(modifier = Modifier.height(12.dp))
        }

        // Action Buttons: Share & Download
        Row(modifier = Modifier.fillMaxWidth()) {
          OutlinedButton(
            onClick = {
              val file = generatedPdfFile ?: doGeneratePdf()
              if (file != null) {
                generatedPdfFile = file
                PdfReceiptGenerator.sharePdf(context, file, "Devis & Ordonnance Vision Connect")
              } else {
                Toast.makeText(context, "Erreur de génération PDF", Toast.LENGTH_SHORT).show()
              }
            },
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.weight(1f)
          ) {
            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = if (isAr) "مشاركة" else "Partager", fontSize = 12.sp)
          }

          Spacer(modifier = Modifier.width(10.dp))

          Button(
            onClick = {
              isProcessing = true
              val file = doGeneratePdf()
              isProcessing = false
              if (file != null) {
                generatedPdfFile = file
                Toast.makeText(
                  context,
                  if (isAr) "✓ تم حفظ ملف PDF في مجلد التنزيلات!" else "✓ Devis PDF enregistré dans Téléchargements !",
                  Toast.LENGTH_LONG
                ).show()
                // Also trigger system view intent for instant review
                PdfReceiptGenerator.openPdf(context, file)
              } else {
                Toast.makeText(context, "Erreur de téléchargement", Toast.LENGTH_SHORT).show()
              }
            },
            colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.weight(1.5f)
          ) {
            Icon(
              imageVector = if (generatedPdfFile != null) Icons.Default.Download else Icons.Default.Print,
              contentDescription = null,
              tint = VisionWhite,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (isAr) "تحميل / طباعة PDF" else "Télécharger PDF",
              fontSize = 12.sp,
              color = VisionWhite,
              fontWeight = FontWeight.Bold
            )
          }
        }
      }
    }
  }
}
