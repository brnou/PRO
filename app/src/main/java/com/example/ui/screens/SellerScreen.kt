package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.OrderEntity
import com.example.data.model.AppLanguage
import com.example.data.model.FrameDeal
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
 * Specialized Minimalist Seller Dashboard for Opticians & Stores.
 * Includes:
 * 1. Interface to input new product details (frame name, price, description, material, style, photo)
 * 2. Real-time list view of currently listed products with search, delete, and stock management
 * 3. Recent customer orders and prescriptions received
 */
@Composable
fun SellerScreen(
  currentLanguage: AppLanguage,
  frames: List<FrameDeal>,
  customerOrders: List<OrderEntity>,
  onAddNewProduct: (brand: String, model: String, style: String, price: Int, material: String, desc: String, imageRes: Int) -> Unit,
  onOpenRoleSwitcher: () -> Unit,
  onDeleteProduct: ((String) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val isAr = currentLanguage == AppLanguage.ARABIC
  val context = LocalContext.current

  // Tabs: 0: Currently Listed Products (User explicit request), 1: Add New Product Form (User explicit request), 2: Customer Orders
  var selectedSubTab by remember { mutableIntStateOf(0) }

  // Search filter for listed products
  var searchQuery by remember { mutableStateOf("") }

  // Form State for inputting new product details
  var frameNameInput by remember { mutableStateOf("") }
  var priceInput by remember { mutableStateOf("") }
  var descriptionInput by remember { mutableStateOf("") }
  var materialInput by remember { mutableStateOf("Titane & Acétate") }
  var styleInput by remember { mutableStateOf("Métal Aviateur") }
  var selectedImageRes by remember { mutableStateOf(R.drawable.monture_lunettes_classic) }

  var showSuccessBanner by remember { mutableStateOf(false) }
  var lastAddedFrameName by remember { mutableStateOf("") }

  // Filtered frames based on search
  val displayedFrames = remember(frames, searchQuery) {
    if (searchQuery.isBlank()) {
      frames
    } else {
      frames.filter {
        it.brand.contains(searchQuery, ignoreCase = true) ||
          it.modelName.contains(searchQuery, ignoreCase = true) ||
          it.description.contains(searchQuery, ignoreCase = true) ||
          it.material.contains(searchQuery, ignoreCase = true)
      }
    }
  }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(VisionLightBg)
  ) {
    // Top Minimalist Store Bar
    Surface(
      color = VisionWhite,
      border = BorderStroke(1.dp, VisionLightCardBorder),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(VisionTechBlueSoft)
                .border(1.dp, VisionTechBlue.copy(alpha = 0.2f), RoundedCornerShape(10.dp)),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.Storefront,
                contentDescription = null,
                tint = VisionTechBlue,
                modifier = Modifier.size(22.dp)
              )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = if (isAr) "بصريات سيبوس عنابة" else "Optique Seybouse Annaba",
                  fontWeight = FontWeight.Bold,
                  fontSize = 15.sp,
                  color = VisionTextDark
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                  imageVector = Icons.Default.Verified,
                  contentDescription = "Agréé",
                  tint = VisionChifaGreen,
                  modifier = Modifier.size(15.dp)
                )
              }
              Text(
                text = if (isAr) "لوحة تحكم البائع • عنابة (23) • معتمد CHIFA" else "Tableau de Bord Vendeur • Annaba (23) • Conventionné CHIFA",
                fontSize = 11.5.sp,
                color = VisionTextSecondary
              )
            }
          }

          // Switch back to customer view button
          OutlinedButton(
            onClick = onOpenRoleSwitcher,
            shape = RoundedCornerShape(20.dp),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
            border = BorderStroke(1.dp, VisionLightCardBorder),
            modifier = Modifier.testTag("switch_to_customer_button")
          ) {
            Icon(
              imageVector = Icons.Default.SwapHoriz,
              contentDescription = null,
              tint = VisionTechBlue,
              modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isAr) "وضع الزبون" else "Vue Client",
              fontSize = 11.sp,
              color = VisionTechBlue,
              fontWeight = FontWeight.SemiBold
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Minimalist Store Metrics KPI Row
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          // KPI 1: Active Listings
          Surface(
            color = VisionLightSubtle,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, VisionLightCardBorder),
            modifier = Modifier.weight(1f)
          ) {
            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
              Text(
                text = if (isAr) "الإطارات المعروضة" else "Montures actives",
                fontSize = 10.5.sp,
                color = VisionTextMuted
              )
              Text(
                text = "${frames.size}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = VisionTextDark
              )
            }
          }

          // KPI 2: Customer Orders
          Surface(
            color = VisionLightSubtle,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, VisionLightCardBorder),
            modifier = Modifier.weight(1f)
          ) {
            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
              Text(
                text = if (isAr) "طلبات الزبائن" else "Commandes reçues",
                fontSize = 10.5.sp,
                color = VisionTextMuted
              )
              Text(
                text = "${customerOrders.size}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = VisionTechBlue
              )
            }
          }

          // KPI 3: CHIFA Status
          Surface(
            color = VisionLightSubtle,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, VisionLightCardBorder),
            modifier = Modifier.weight(1f)
          ) {
            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
              Text(
                text = if (isAr) "الضمان الاجتماعي" else "Tiers-Payant",
                fontSize = 10.5.sp,
                color = VisionTextMuted
              )
              Text(
                text = "CHIFA Activé",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = VisionChifaGreen
              )
            }
          }
        }
      }
    }

    // Minimalist Tab Navigation: [Produits en Vente] | [+ Nouveau Produit] | [Commandes]
    TabRow(
      selectedTabIndex = selectedSubTab,
      containerColor = VisionWhite,
      contentColor = VisionTechBlue,
      indicator = { tabPositions ->
        TabRowDefaults.SecondaryIndicator(
          modifier = Modifier.tabIndicatorOffset(tabPositions[selectedSubTab]),
          color = VisionTechBlue,
          height = 2.5.dp
        )
      },
      divider = {
        HorizontalDivider(color = VisionLightCardBorder, thickness = 1.dp)
      }
    ) {
      Tab(
        selected = selectedSubTab == 0,
        onClick = { selectedSubTab = 0 },
        modifier = Modifier.testTag("tab_seller_products")
      ) {
        Row(
          modifier = Modifier.padding(vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Inventory2,
            contentDescription = null,
            tint = if (selectedSubTab == 0) VisionTechBlue else VisionTextMuted,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isAr) "المنتجات المعروضة (${frames.size})" else "Produits en vente (${frames.size})",
            fontSize = 12.5.sp,
            fontWeight = if (selectedSubTab == 0) FontWeight.Bold else FontWeight.Medium,
            color = if (selectedSubTab == 0) VisionTechBlue else VisionTextSecondary
          )
        }
      }

      Tab(
        selected = selectedSubTab == 1,
        onClick = { selectedSubTab = 1 },
        modifier = Modifier.testTag("tab_seller_add_product")
      ) {
        Row(
          modifier = Modifier.padding(vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Add,
            contentDescription = null,
            tint = if (selectedSubTab == 1) VisionTechBlue else VisionTextMuted,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isAr) "+ إضافة منتج" else "+ Nouveau produit",
            fontSize = 12.5.sp,
            fontWeight = if (selectedSubTab == 1) FontWeight.Bold else FontWeight.Medium,
            color = if (selectedSubTab == 1) VisionTechBlue else VisionTextSecondary
          )
        }
      }

      Tab(
        selected = selectedSubTab == 2,
        onClick = { selectedSubTab = 2 },
        modifier = Modifier.testTag("tab_seller_orders")
      ) {
        Row(
          modifier = Modifier.padding(vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.ShoppingBag,
            contentDescription = null,
            tint = if (selectedSubTab == 2) VisionTechBlue else VisionTextMuted,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isAr) "الطلبات (${customerOrders.size})" else "Commandes (${customerOrders.size})",
            fontSize = 12.5.sp,
            fontWeight = if (selectedSubTab == 2) FontWeight.Bold else FontWeight.Medium,
            color = if (selectedSubTab == 2) VisionTechBlue else VisionTextSecondary
          )
        }
      }
    }

    // Success Banner when a product is published
    AnimatedVisibility(
      visible = showSuccessBanner,
      enter = fadeIn(),
      exit = fadeOut()
    ) {
      Surface(
        color = VisionChifaGreenLight,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, VisionChifaGreen.copy(alpha = 0.3f)),
        modifier = Modifier
          .padding(horizontal = 16.dp, vertical = 8.dp)
          .fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = VisionChifaGreen,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (isAr) "✓ تم نشر «$lastAddedFrameName» بنجاح في متجرك!" else "✓ «$lastAddedFrameName» a été publié avec succès !",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = VisionChifaGreen,
            modifier = Modifier.weight(1f)
          )
          IconButton(
            onClick = { showSuccessBanner = false },
            modifier = Modifier.size(24.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Close,
              contentDescription = "Fermer",
              tint = VisionChifaGreen,
              modifier = Modifier.size(14.dp)
            )
          }
        }
      }
    }

    // Tab Contents
    when (selectedSubTab) {
      // TAB 0: List View of Currently Listed Products
      0 -> {
        Column(modifier = Modifier.fillMaxSize()) {
          // Minimalist Search Bar
          Surface(
            color = VisionWhite,
            border = BorderStroke(1.dp, VisionLightCardBorder),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 10.dp)
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Recherche",
                tint = VisionTextMuted,
                modifier = Modifier.size(18.dp)
              )
              Spacer(modifier = Modifier.width(8.dp))
              OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                  Text(
                    text = if (isAr) "ابحث عن إطار بالاسم أو الماركة..." else "Rechercher une monture par nom ou marque...",
                    fontSize = 12.5.sp,
                    color = VisionTextMuted
                  )
                },
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("seller_search_input"),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                  focusedBorderColor = Color.Transparent,
                  unfocusedBorderColor = Color.Transparent,
                  focusedContainerColor = Color.Transparent,
                  unfocusedContainerColor = Color.Transparent
                )
              )
            }
          }

          // Header summary with quick "+ Ajouter" button
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(
              text = if (isAr) "${displayedFrames.size} إطار معروض حالياً" else "${displayedFrames.size} montures en catalogue",
              fontSize = 12.sp,
              fontWeight = FontWeight.SemiBold,
              color = VisionTextSecondary
            )

            OutlinedButton(
              onClick = { selectedSubTab = 1 },
              shape = RoundedCornerShape(8.dp),
              contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
              border = BorderStroke(1.dp, VisionTechBlue.copy(alpha = 0.5f))
            ) {
              Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                tint = VisionTechBlue,
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = if (isAr) "إضافة جديدة" else "Ajouter",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = VisionTechBlue
              )
            }
          }

          // List View of Products
          LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            items(displayedFrames, key = { it.id }) { frame ->
              SellerProductCard(
                frame = frame,
                isAr = isAr,
                onDelete = {
                  if (onDeleteProduct != null) {
                    onDeleteProduct(frame.id)
                    Toast.makeText(
                      context,
                      if (isAr) "تم إزالة الإطار من المتجر" else "Monture retirée du catalogue",
                      Toast.LENGTH_SHORT
                    ).show()
                  }
                }
              )
            }

            item {
              Spacer(modifier = Modifier.height(24.dp))
            }
          }
        }
      }

      // TAB 1: Interface to Input New Product Details
      1 -> {
        LazyColumn(
          modifier = Modifier
            .fillMaxSize()
            .testTag("seller_add_product_form"),
          contentPadding = PaddingValues(16.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
          item {
            // Form Title & Instructions
            Text(
              text = if (isAr) "إضافة إطار طبي جديد إلى كتالوج المتجر" else "Ajouter une nouvelle monture au catalogue",
              fontSize = 15.sp,
              fontWeight = FontWeight.Bold,
              color = VisionTextDark
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = if (isAr) "أدخل تفاصيل الإطار (الاسم، السعر، والوصف) ليظهر فوراً لزبائن المنصة" else "Renseignez le nom, le prix et la description de la monture pour la rendre disponible.",
              fontSize = 11.5.sp,
              color = VisionTextSecondary
            )
          }

          // 1. Frame Name Input (Mandatory User Request)
          item {
            Surface(
              color = VisionWhite,
              shape = RoundedCornerShape(12.dp),
              border = BorderStroke(1.dp, VisionLightCardBorder),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(14.dp)) {
                Text(
                  text = if (isAr) "اسم وموديل الإطار *" else "Nom et Modèle de la Monture *",
                  fontSize = 12.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = VisionTextDark
                )
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                  value = frameNameInput,
                  onValueChange = { frameNameInput = it },
                  placeholder = {
                    Text(
                      text = if (isAr) "مثال: Silhouette Titan Minimal Aviator" else "ex: Silhouette Titan Minimal Aviator / Ray-Ban Clubmaster",
                      fontSize = 12.sp,
                      color = VisionTextMuted
                    )
                  },
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("seller_input_frame_name"),
                  singleLine = true,
                  shape = RoundedCornerShape(8.dp),
                  colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = VisionTechBlue,
                    unfocusedBorderColor = VisionLightCardBorder,
                    focusedContainerColor = VisionLightSubtle,
                    unfocusedContainerColor = VisionLightSubtle
                  )
                )
              }
            }
          }

          // 2. Price Input (Mandatory User Request)
          item {
            Surface(
              color = VisionWhite,
              shape = RoundedCornerShape(12.dp),
              border = BorderStroke(1.dp, VisionLightCardBorder),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(14.dp)) {
                Text(
                  text = if (isAr) "سعر البيع (بالدينار الجزائري DA) *" else "Prix de vente public (en Dinars Algériens DA) *",
                  fontSize = 12.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = VisionTextDark
                )
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                  value = priceInput,
                  onValueChange = { input ->
                    if (input.all { it.isDigit() }) {
                      priceInput = input
                    }
                  },
                  placeholder = {
                    Text(text = "ex: 12500", fontSize = 12.sp, color = VisionTextMuted)
                  },
                  trailingIcon = {
                    Text(
                      text = "DA",
                      fontWeight = FontWeight.Bold,
                      fontSize = 13.sp,
                      color = VisionTechBlue,
                      modifier = Modifier.padding(end = 12.dp)
                    )
                  },
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                  singleLine = true,
                  shape = RoundedCornerShape(8.dp),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("seller_input_price"),
                  colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = VisionTechBlue,
                    unfocusedBorderColor = VisionLightCardBorder,
                    focusedContainerColor = VisionLightSubtle,
                    unfocusedContainerColor = VisionLightSubtle
                  )
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Price presets for quick entry
                Text(
                  text = if (isAr) "اقتراحات سريعة للأسعار:" else "Suggestions de prix rapides :",
                  fontSize = 11.sp,
                  color = VisionTextMuted
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  modifier = Modifier.fillMaxWidth()
                ) {
                  listOf("6500", "11900", "15500", "24000").forEach { preset ->
                    Surface(
                      onClick = { priceInput = preset },
                      shape = RoundedCornerShape(6.dp),
                      color = if (priceInput == preset) VisionTechBlueSoft else VisionLightSubtle,
                      border = BorderStroke(
                        1.dp,
                        if (priceInput == preset) VisionTechBlue else VisionLightCardBorder
                      ),
                      modifier = Modifier.weight(1f)
                    ) {
                      Box(
                        modifier = Modifier.padding(vertical = 6.dp),
                        contentAlignment = Alignment.Center
                      ) {
                        Text(
                          text = "$preset DA",
                          fontSize = 11.sp,
                          fontWeight = FontWeight.SemiBold,
                          color = if (priceInput == preset) VisionTechBlueDark else VisionTextDark
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // 3. Description Input (Mandatory User Request)
          item {
            Surface(
              color = VisionWhite,
              shape = RoundedCornerShape(12.dp),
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
                    text = if (isAr) "الوصف الفني والميزات *" else "Description technique & Finition *",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = VisionTextDark
                  )
                  Text(
                    text = "${descriptionInput.length}/300",
                    fontSize = 10.5.sp,
                    color = VisionTextMuted
                  )
                }
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                  value = descriptionInput,
                  onValueChange = {
                    if (it.length <= 300) descriptionInput = it
                  },
                  placeholder = {
                    Text(
                      text = if (isAr) "اكتب وصفاً للإطار (المواد المستخدمة، الراحة، نوع الوجه المناسب، الضمان)..." else "Décrivez la monture : légèreté, charnières flex, morphologie de visage conseillée, garantie 1 an...",
                      fontSize = 12.sp,
                      color = VisionTextMuted
                    )
                  },
                  minLines = 3,
                  maxLines = 5,
                  shape = RoundedCornerShape(8.dp),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("seller_input_description"),
                  colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = VisionTechBlue,
                    unfocusedBorderColor = VisionLightCardBorder,
                    focusedContainerColor = VisionLightSubtle,
                    unfocusedContainerColor = VisionLightSubtle
                  )
                )
              }
            }
          }

          // 4. Material and Style Selection
          item {
            Surface(
              color = VisionWhite,
              shape = RoundedCornerShape(12.dp),
              border = BorderStroke(1.dp, VisionLightCardBorder),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(14.dp)) {
                Text(
                  text = if (isAr) "المادة المصنعة" else "Matériau de fabrication",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = VisionTextDark
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  modifier = Modifier.fillMaxWidth()
                ) {
                  items(
                    listOf(
                      "Titane & Acétate",
                      "Titane Pur Ultra-Léger",
                      "Bio-Acétate Italien",
                      "Métal Inoxydable",
                      "TR90 Polymère Souple"
                    )
                  ) { mat ->
                    FilterChip(
                      selected = materialInput == mat,
                      onClick = { materialInput = mat },
                      label = { Text(text = mat, fontSize = 11.sp) },
                      colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VisionTechBlueSoft,
                        selectedLabelColor = VisionTechBlueDark
                      ),
                      border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = materialInput == mat,
                        borderColor = VisionLightCardBorder,
                        selectedBorderColor = VisionTechBlue
                      )
                    )
                  }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                  text = if (isAr) "شكل الإطار / النمط" else "Forme & Style",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = VisionTextDark
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  modifier = Modifier.fillMaxWidth()
                ) {
                  items(
                    listOf(
                      "Métal Aviateur",
                      "Rectangle Contemporain",
                      "Ronde Vintage",
                      "Carrée Wayfarer",
                      "Sans Cadre (Percée)"
                    )
                  ) { sty ->
                    FilterChip(
                      selected = styleInput == sty,
                      onClick = { styleInput = sty },
                      label = { Text(text = sty, fontSize = 11.sp) },
                      colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VisionTechBlueSoft,
                        selectedLabelColor = VisionTechBlueDark
                      ),
                      border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = styleInput == sty,
                        borderColor = VisionLightCardBorder,
                        selectedBorderColor = VisionTechBlue
                      )
                    )
                  }
                }
              }
            }
          }

          // 5. Visual Asset Selection (Photos)
          item {
            Surface(
              color = VisionWhite,
              shape = RoundedCornerShape(12.dp),
              border = BorderStroke(1.dp, VisionLightCardBorder),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(14.dp)) {
                Text(
                  text = if (isAr) "صورة الإطار المعروض" else "Photo de la monture",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = VisionTextDark
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                  val photoOptions = listOf(
                    Pair(R.drawable.monture_lunettes_classic, "Classic Round"),
                    Pair(R.drawable.monture_lunettes_aviator, "Aviator Titanium"),
                    Pair(R.drawable.monture_lunettes_modern, "Modern Square")
                  )

                  photoOptions.forEach { (resId, label) ->
                    val isSelected = selectedImageRes == resId
                    Surface(
                      onClick = { selectedImageRes = resId },
                      shape = RoundedCornerShape(8.dp),
                      color = VisionLightSubtle,
                      border = BorderStroke(
                        if (isSelected) 2.dp else 1.dp,
                        if (isSelected) VisionTechBlue else VisionLightCardBorder
                      ),
                      modifier = Modifier.weight(1f)
                    ) {
                      Column(
                        modifier = Modifier.padding(6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                      ) {
                        AsyncImage(
                          model = ImageRequest.Builder(LocalContext.current)
                            .data(resId)
                            .crossfade(true)
                            .build(),
                          contentDescription = label,
                          modifier = Modifier
                            .height(50.dp)
                            .fillMaxWidth(),
                          contentScale = ContentScale.Fit
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                          text = label,
                          fontSize = 9.5.sp,
                          color = if (isSelected) VisionTechBlueDark else VisionTextSecondary,
                          fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // 6. Submit Button: Publish Product
          item {
            Button(
              onClick = {
                val parsedPrice = priceInput.toIntOrNull() ?: 0
                val finalName = frameNameInput.trim()
                if (finalName.isBlank()) {
                  Toast.makeText(
                    context,
                    if (isAr) "يرجى كتابة اسم الإطار والموديل" else "Veuillez renseigner le nom de la monture",
                    Toast.LENGTH_SHORT
                  ).show()
                  return@Button
                }
                if (parsedPrice <= 0) {
                  Toast.makeText(
                    context,
                    if (isAr) "يرجى تحديد سعر بيع صحيح" else "Veuillez entrer un prix de vente valide",
                    Toast.LENGTH_SHORT
                  ).show()
                  return@Button
                }

                // Call add new product logic
                val brandName = if (finalName.contains(" ")) finalName.substringBefore(" ") else "Optique Seybouse"
                val modelName = if (finalName.contains(" ")) finalName.substringAfter(" ") else finalName

                onAddNewProduct(
                  brandName,
                  modelName,
                  styleInput,
                  parsedPrice,
                  materialInput,
                  descriptionInput.ifBlank { "Monture optique de haute qualité sélectionnée par l'opticien." },
                  selectedImageRes
                )

                lastAddedFrameName = finalName
                showSuccessBanner = true

                // Reset form fields
                frameNameInput = ""
                priceInput = ""
                descriptionInput = ""

                // Switch back to tab 0 to view listed products immediately!
                selectedSubTab = 0
              },
              colors = ButtonDefaults.buttonColors(containerColor = VisionTechBlue),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("seller_submit_product_button")
            ) {
              Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                tint = VisionWhite,
                modifier = Modifier.size(18.dp)
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = if (isAr) "نشر الإطار في الكتالوج" else "Publier la monture dans le catalogue",
                fontSize = 13.5.sp,
                color = VisionWhite,
                fontWeight = FontWeight.Bold
              )
            }

            Spacer(modifier = Modifier.height(20.dp))
          }
        }
      }

      // TAB 2: Customer Orders & Prescriptions
      2 -> {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          item {
            Text(
              text = if (isAr) "طلبات النظارات والوصفات الطبية الواردة" else "Commandes et ordonnances clients reçues",
              fontSize = 15.sp,
              fontWeight = FontWeight.Bold,
              color = VisionTextDark
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = if (isAr) "قائمة الطلبات الموجهة إلى متجركم مع بيانات المريض والقياسات" else "Suivi des commandes transmises à votre magasin avec mesures dioptriques.",
              fontSize = 11.5.sp,
              color = VisionTextSecondary
            )
          }

          if (customerOrders.isEmpty()) {
            item {
              Surface(
                color = VisionWhite,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, VisionLightCardBorder),
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(
                  modifier = Modifier.padding(32.dp),
                  horizontalAlignment = Alignment.CenterHorizontally
                ) {
                  Icon(
                    imageVector = Icons.Default.ShoppingBag,
                    contentDescription = null,
                    tint = VisionTextMuted,
                    modifier = Modifier.size(36.dp)
                  )
                  Spacer(modifier = Modifier.height(10.dp))
                  Text(
                    text = if (isAr) "لا توجد طلبات جديدة حالياً" else "Aucune commande en attente",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.5.sp,
                    color = VisionTextDark
                  )
                  Text(
                    text = if (isAr) "الطلبات التي يقوم بها الزبائن ستظهر هنا مباشرة" else "Les commandes passées par les clients apparaîtront ici.",
                    fontSize = 11.sp,
                    color = VisionTextMuted
                  )
                }
              }
            }
          } else {
            items(customerOrders) { order ->
              Surface(
                color = VisionWhite,
                shape = RoundedCornerShape(12.dp),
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
                      text = "COMMANDE #${order.id.take(8).uppercase()}",
                      fontWeight = FontWeight.Bold,
                      fontSize = 11.sp,
                      color = VisionTechBlue
                    )
                    Surface(
                      color = VisionChifaGreenLight,
                      shape = RoundedCornerShape(4.dp)
                    ) {
                      Text(
                        text = order.status,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = VisionChifaGreen,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                      )
                    }
                  }

                  Spacer(modifier = Modifier.height(6.dp))

                  Text(
                    text = "Client : ${order.patientName} (${order.patientPhone})",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = VisionTextDark
                  )

                  Text(
                    text = "Wilaya : ${order.wilaya}",
                    fontSize = 11.sp,
                    color = VisionTextSecondary
                  )

                  HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = VisionLightCardBorder
                  )

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Column {
                      Text(
                        text = "Monture : ${order.frameBrand} ${order.frameModel}",
                        fontSize = 11.5.sp,
                        color = VisionTextDark
                      )
                      Text(
                        text = "Verres : ${order.lensType} (${order.lensIndex})",
                        fontSize = 10.5.sp,
                        color = VisionTextMuted
                      )
                    }

                    Text(
                      text = "${order.totalPriceDzd} DA",
                      fontSize = 14.sp,
                      fontWeight = FontWeight.Bold,
                      color = VisionTechBlue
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
}

/**
 * Minimalist Product Card for Currently Listed Products
 */
@Composable
private fun SellerProductCard(
  frame: FrameDeal,
  isAr: Boolean,
  onDelete: () -> Unit
) {
  Surface(
    color = VisionWhite,
    shape = RoundedCornerShape(12.dp),
    border = BorderStroke(1.dp, VisionLightCardBorder),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("seller_product_card_${frame.id}")
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
      ) {
        // Thumbnail Image
        val imageRes = frame.imageRes ?: R.drawable.monture_lunettes_classic
        Box(
          modifier = Modifier
            .size(72.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(VisionLightSubtle)
            .border(1.dp, VisionLightCardBorder, RoundedCornerShape(8.dp)),
          contentAlignment = Alignment.Center
        ) {
          AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
              .data(imageRes)
              .crossfade(true)
              .build(),
            contentDescription = "${frame.brand} ${frame.modelName}",
            modifier = Modifier
              .size(62.dp)
              .padding(4.dp),
            contentScale = ContentScale.Fit
          )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Product Details
        Column(modifier = Modifier.weight(1f)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "${frame.brand} • ${frame.modelName}",
              fontWeight = FontWeight.Bold,
              fontSize = 13.5.sp,
              color = VisionTextDark,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )

            // Stock Pill
            Surface(
              color = VisionChifaGreenLight,
              shape = RoundedCornerShape(4.dp)
            ) {
              Text(
                text = if (isAr) "متوفر" else "En vitrine",
                fontSize = 9.5.sp,
                fontWeight = FontWeight.Bold,
                color = VisionChifaGreen,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
              )
            }
          }

          Spacer(modifier = Modifier.height(2.dp))

          // Price
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "${frame.priceDzd} DA",
              fontSize = 14.5.sp,
              fontWeight = FontWeight.Bold,
              color = VisionTechBlue
            )
            if (frame.originalPriceDzd > frame.priceDzd) {
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "${frame.originalPriceDzd} DA",
                fontSize = 10.5.sp,
                color = VisionTextMuted,
                textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
              )
            }
          }

          Spacer(modifier = Modifier.height(4.dp))

          // Material & Style chips
          Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Surface(
              color = VisionLightSubtle,
              shape = RoundedCornerShape(4.dp),
              border = BorderStroke(0.5.dp, VisionLightCardBorder)
            ) {
              Text(
                text = frame.material,
                fontSize = 9.sp,
                color = VisionTextSecondary,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.5.dp)
              )
            }

            Surface(
              color = VisionLightSubtle,
              shape = RoundedCornerShape(4.dp),
              border = BorderStroke(0.5.dp, VisionLightCardBorder)
            ) {
              Text(
                text = frame.style,
                fontSize = 9.sp,
                color = VisionTextSecondary,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.5.dp)
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      // Description
      Text(
        text = frame.description,
        fontSize = 11.5.sp,
        color = VisionTextSecondary,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
      )

      HorizontalDivider(
        modifier = Modifier.padding(vertical = 8.dp),
        color = VisionLightCardBorder
      )

      // Card Bottom Actions: Seller info & Delete action
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.LocationOn,
            contentDescription = null,
            tint = VisionTextMuted,
            modifier = Modifier.size(12.dp)
          )
          Spacer(modifier = Modifier.width(3.dp))
          Text(
            text = "Magasin Annaba • Réf #${frame.id.takeLast(5)}",
            fontSize = 10.sp,
            color = VisionTextMuted
          )
        }

        // Delete button
        IconButton(
          onClick = onDelete,
          modifier = Modifier.size(28.dp)
        ) {
          Icon(
            imageVector = Icons.Default.Delete,
            contentDescription = "Supprimer",
            tint = Color(0xFFE11D48),
            modifier = Modifier.size(16.dp)
          )
        }
      }
    }
  }
}
