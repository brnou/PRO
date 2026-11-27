package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.VerifiedUser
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
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.AppLanguage
import com.example.data.model.UserProfile
import com.example.data.model.UserRole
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
 * Complete Login & Authentication System Dialog
 * Supports Login, Sign up, Role switching, and one-tap quick demo logins.
 */
@Composable
fun VisionAuthDialog(
  currentLanguage: AppLanguage,
  userProfile: UserProfile,
  onLogin: (String, String, UserRole) -> Unit,
  onRegister: (String, String, String, String, String, UserRole) -> Unit,
  onLogout: () -> Unit,
  onDismiss: () -> Unit
) {
  val isAr = currentLanguage == AppLanguage.ARABIC
  var selectedTab by remember { mutableIntStateOf(0) } // 0: Login, 1: Sign Up

  // Login form state
  var loginIdentifier by remember { mutableStateOf(if (userProfile.phone.isNotBlank()) userProfile.phone else "0550 12 34 56") }
  var loginPassword by remember { mutableStateOf("••••••••") }
  var selectedRole by remember { mutableStateOf(userProfile.role) }

  // Sign up form state
  var registerName by remember { mutableStateOf("") }
  var registerPhone by remember { mutableStateOf("") }
  var registerEmail by remember { mutableStateOf("") }
  var registerPassword by remember { mutableStateOf("") }
  var registerWilaya by remember { mutableStateOf("23 - Annaba") }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = VisionLightCard,
      border = BorderStroke(1.dp, VisionLightCardBorder),
      modifier = Modifier
        .padding(18.dp)
        .fillMaxWidth()
        .testTag("auth_system_dialog")
    ) {
      Column(
        modifier = Modifier
          .padding(20.dp)
          .fillMaxWidth()
          .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Header
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(40.dp)
                .background(VisionTechBlueSoft, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.VerifiedUser,
                contentDescription = null,
                tint = VisionTechBlue,
                modifier = Modifier.size(22.dp)
              )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = if (isAr) "نظام تسجيل الدخول" else "Espace Authentification",
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
                color = VisionTextDark
              )
              Text(
                text = "Vision Connect Algérie",
                fontSize = 11.sp,
                color = VisionTextMuted
              )
            }
          }
          IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.Close, contentDescription = "Fermer", tint = VisionTextMuted)
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (userProfile.isLoggedIn) {
          // Already Logged in card
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = VisionLightSubtle),
            border = BorderStroke(1.dp, VisionLightCardBorder),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Box(
                  modifier = Modifier
                    .size(48.dp)
                    .background(VisionTechBlue, CircleShape),
                  contentAlignment = Alignment.Center
                ) {
                  Text(
                    text = userProfile.name.take(1).uppercase(),
                    color = VisionWhite,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                  )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = userProfile.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = VisionTextDark
                  )
                  Text(
                    text = "${userProfile.phone} • ${userProfile.wilaya}",
                    fontSize = 12.sp,
                    color = VisionTextSecondary
                  )
                }
                Surface(
                  color = if (userProfile.role == UserRole.CUSTOMER) VisionTechBlueSoft else VisionChifaGreenLight,
                  shape = RoundedCornerShape(8.dp)
                ) {
                  Text(
                    text = if (userProfile.role == UserRole.CUSTOMER) "Client" else "Opticien",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (userProfile.role == UserRole.CUSTOMER) VisionTechBlueDark else VisionChifaGreen,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                  )
                }
              }

              Spacer(modifier = Modifier.height(14.dp))
              Divider(color = VisionLightCardBorder)
              Spacer(modifier = Modifier.height(12.dp))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Button(
                  onClick = onDismiss,
                  shape = RoundedCornerShape(12.dp),
                  colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
                  modifier = Modifier.weight(1f)
                ) {
                  Text(text = if (isAr) "متابعة التصفح" else "Continuer", fontSize = 13.sp)
                }

                OutlinedButton(
                  onClick = onLogout,
                  shape = RoundedCornerShape(12.dp),
                  border = BorderStroke(1.dp, VisionLightCardBorder),
                  modifier = Modifier.weight(1f)
                ) {
                  Icon(
                    imageVector = Icons.Default.ExitToApp,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = VisionTextSecondary
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(text = if (isAr) "تسجيل الخروج" else "Déconnexion", fontSize = 13.sp, color = VisionTextSecondary)
                }
              }
            }
          }
        } else {
          // Authentication Tabs
          TabRow(
            selectedTabIndex = selectedTab,
            containerColor = VisionLightSubtle,
            contentColor = VisionTechBlue,
            indicator = { tabPositions ->
              TabRowDefaults.Indicator(
                Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                color = VisionTechBlue
              )
            },
            modifier = Modifier
              .clip(RoundedCornerShape(12.dp))
              .fillMaxWidth()
          ) {
            Tab(
              selected = selectedTab == 0,
              onClick = { selectedTab = 0 },
              text = {
                Text(
                  text = if (isAr) "تسجيل الدخول" else "Connexion",
                  fontWeight = FontWeight.Bold,
                  fontSize = 13.sp,
                  color = if (selectedTab == 0) VisionTechBlue else VisionTextMuted
                )
              }
            )
            Tab(
              selected = selectedTab == 1,
              onClick = { selectedTab = 1 },
              text = {
                Text(
                  text = if (isAr) "حساب جديد" else "Créer un compte",
                  fontWeight = FontWeight.Bold,
                  fontSize = 13.sp,
                  color = if (selectedTab == 1) VisionTechBlue else VisionTextMuted
                )
              }
            )
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Role selection pills
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Surface(
              onClick = { selectedRole = UserRole.CUSTOMER },
              shape = RoundedCornerShape(12.dp),
              color = if (selectedRole == UserRole.CUSTOMER) VisionTechBlueSoft else VisionLightSubtle,
              border = BorderStroke(
                1.5.dp,
                if (selectedRole == UserRole.CUSTOMER) VisionTechBlue else VisionLightCardBorder
              ),
              modifier = Modifier.weight(1f)
            ) {
              Row(
                modifier = Modifier.padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
              ) {
                Icon(
                  imageVector = Icons.Default.Person,
                  contentDescription = null,
                  tint = if (selectedRole == UserRole.CUSTOMER) VisionTechBlue else VisionTextMuted,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (isAr) "حساب زبون" else "Client",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (selectedRole == UserRole.CUSTOMER) VisionTechBlueDark else VisionTextDark
                )
              }
            }

            Surface(
              onClick = { selectedRole = UserRole.SELLER },
              shape = RoundedCornerShape(12.dp),
              color = if (selectedRole == UserRole.SELLER) VisionTechBlueSoft else VisionLightSubtle,
              border = BorderStroke(
                1.5.dp,
                if (selectedRole == UserRole.SELLER) VisionTechBlue else VisionLightCardBorder
              ),
              modifier = Modifier.weight(1f)
            ) {
              Row(
                modifier = Modifier.padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
              ) {
                Icon(
                  imageVector = Icons.Default.Storefront,
                  contentDescription = null,
                  tint = if (selectedRole == UserRole.SELLER) VisionTechBlue else VisionTextMuted,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (isAr) "بائع أوبتيسيان" else "Vendeur Opticien",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (selectedRole == UserRole.SELLER) VisionTechBlueDark else VisionTextDark
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          if (selectedTab == 0) {
            // LOGIN FORM
            OutlinedTextField(
              value = loginIdentifier,
              onValueChange = { loginIdentifier = it },
              label = { Text(if (isAr) "الهاتف أو البريد الإلكتروني" else "Téléphone ou Email") },
              leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = VisionTechBlue) },
              singleLine = true,
              modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
              value = loginPassword,
              onValueChange = { loginPassword = it },
              label = { Text(if (isAr) "كلمة المرور" else "Mot de passe") },
              leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = VisionTechBlue) },
              visualTransformation = PasswordVisualTransformation(),
              singleLine = true,
              modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
              onClick = { onLogin(loginIdentifier, loginPassword, selectedRole) },
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("login_submit_button"),
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue)
            ) {
              Text(
                text = if (isAr) "دخول إلى المنصة" else "Se Connecter",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
              )
            }
          } else {
            // SIGN UP FORM
            OutlinedTextField(
              value = registerName,
              onValueChange = { registerName = it },
              label = { Text(if (isAr) "الاسم واللقب" else "Nom complet") },
              leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = VisionTechBlue) },
              singleLine = true,
              modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
              value = registerPhone,
              onValueChange = { registerPhone = it },
              label = { Text(if (isAr) "رقم الهاتف" else "Numéro de téléphone") },
              leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = VisionTechBlue) },
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
              singleLine = true,
              modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
              value = registerEmail,
              onValueChange = { registerEmail = it },
              label = { Text("Email") },
              leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = VisionTechBlue) },
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
              singleLine = true,
              modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
              value = registerWilaya,
              onValueChange = { registerWilaya = it },
              label = { Text(if (isAr) "الولاية" else "Wilaya (ex: 23 - Annaba)") },
              leadingIcon = { Icon(Icons.Default.Place, contentDescription = null, tint = VisionTechBlue) },
              singleLine = true,
              modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(14.dp))

            Button(
              onClick = {
                onRegister(registerName, registerPhone, registerEmail, registerPassword, registerWilaya, selectedRole)
              },
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("signup_submit_button"),
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue)
            ) {
              Text(
                text = if (isAr) "إنشاء وتفعيل الحساب" else "Créer mon Compte",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
              )
            }
          }

          Spacer(modifier = Modifier.height(18.dp))
          Divider(color = VisionLightCardBorder)
          Spacer(modifier = Modifier.height(12.dp))

          // 1-Click Quick Demo Login Buttons
          Text(
            text = if (isAr) "⚡ حسابات تجريبية سريعة بنقرة واحدة:" else "⚡ Connexion Rapide Démo en 1 Clic:",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = VisionTextMuted
          )
          Spacer(modifier = Modifier.height(8.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            OutlinedButton(
              onClick = { onLogin("amine.belmokhtar@gmail.com", "pass123", UserRole.CUSTOMER) },
              shape = RoundedCornerShape(10.dp),
              border = BorderStroke(1.dp, VisionTechBlue),
              modifier = Modifier.weight(1f)
            ) {
              Text("Amine (Client)", fontSize = 11.sp, color = VisionTechBlue, fontWeight = FontWeight.Bold)
            }

            OutlinedButton(
              onClick = { onLogin("optique.seybouse@gmail.com", "pass123", UserRole.SELLER) },
              shape = RoundedCornerShape(10.dp),
              border = BorderStroke(1.dp, VisionChifaGreen),
              modifier = Modifier.weight(1f)
            ) {
              Text("Optique (Vendeur)", fontSize = 11.sp, color = VisionChifaGreen, fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    }
  }
}

/**
 * Notifications Dialog
 */
@Composable
fun NotificationsDialog(
  currentLanguage: AppLanguage,
  onDismiss: () -> Unit
) {
  val isAr = currentLanguage == AppLanguage.ARABIC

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
        .testTag("notifications_dialog")
    ) {
      Column(
        modifier = Modifier
          .padding(20.dp)
          .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(36.dp)
                .background(VisionTechBlueSoft, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = null,
                tint = VisionTechBlue,
                modifier = Modifier.size(20.dp)
              )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = if (isAr) "الإشعارات والتنبيهات" else "Notifications & Alertes",
              fontWeight = FontWeight.Bold,
              fontSize = 16.sp,
              color = VisionTextDark
            )
          }
          IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.Close, contentDescription = "Fermer", tint = VisionTextMuted)
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Notification item 1: Appointment reminder
        Card(
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = VisionLightSubtle),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(38.dp)
                .background(VisionChifaGreenLight, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = VisionChifaGreen, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (isAr) "تذكير بموعد فحص النظر" else "Rappel RDV Examen de Vue",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isAr) "غداً عند الساعة 10:30 لدى Optique Seybouse Annaba" else "Demain à 10:30 chez Optique Seybouse Annaba",
                fontSize = 11.sp,
                color = VisionTextSecondary
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Notification item 2: Offer
        Card(
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = VisionLightSubtle),
          border = BorderStroke(1.dp, VisionLightCardBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(38.dp)
                .background(VisionTechBlueSoft, CircleShape),
              contentAlignment = Alignment.Center
            ) {
              Icon(Icons.Default.Shield, contentDescription = null, tint = VisionTechBlue, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (isAr) "تخفيض 25% مع عدسات بلو-كت" else "Offre -25% Verres Anti-Fatigue",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = VisionTextDark
              )
              Text(
                text = if (isAr) "متاح الآن لدى جميع المحلات الشريكة في عنابة والجزائر" else "Valable chez tous nos opticiens partenaires à Annaba et Alger",
                fontSize = 11.sp,
                color = VisionTextSecondary
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
          onClick = onDismiss,
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(text = if (isAr) "إغلاق" else "Compris", fontSize = 13.sp)
        }
      }
    }
  }
}
