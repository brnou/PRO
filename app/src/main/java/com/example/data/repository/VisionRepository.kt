package com.example.data.repository

import com.example.R
import com.example.data.local.AppointmentDao
import com.example.data.local.AppointmentEntity
import com.example.data.local.OrderDao
import com.example.data.local.OrderEntity
import com.example.data.model.FrameDeal
import com.example.data.model.LensCategory
import com.example.data.model.LensIndex
import com.example.data.model.OpticianStore
import com.example.data.model.PartnerPriceQuote
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class VisionRepository(
  private val orderDao: OrderDao,
  private val appointmentDao: AppointmentDao
) {

  val cachedOrders: Flow<List<OrderEntity>> = orderDao.getAllOrders()
  val bookedAppointments: Flow<List<AppointmentEntity>> = appointmentDao.getAllAppointments()

  val partnerStores: List<OpticianStore> = listOf(
    // Annaba (Wilaya 23) - Local Optical Shops
    OpticianStore(
      id = "optique_seybouse_annaba",
      name = "Optique Seybouse Annaba",
      arabicName = "بصريات سيبوس - عنابة",
      city = "Annaba (عنابة)",
      wilayaCode = "23",
      address = "12 Cours de la Révolution, 23000 Annaba",
      phone = "038 86 12 45 / 0555 40 12 88",
      rating = 4.9,
      reviewsCount = 294,
      isPartnerVip = true,
      acceptsChifa = true,
      openingHours = "08:30 - 19:30 (Sam - Jeu)",
      lensBasePrice = 2900
    ),
    OpticianStore(
      id = "optique_edough_annaba",
      name = "Optique Edough Saint-Cloud",
      arabicName = "بصريات إيدوغ - سانت كلو عنابة",
      city = "Annaba (عنابة)",
      wilayaCode = "23",
      address = "Boulevard de l'ALN, Front de Mer Saint-Cloud, Annaba",
      phone = "038 45 78 90",
      rating = 4.8,
      reviewsCount = 186,
      isPartnerVip = true,
      acceptsChifa = true,
      openingHours = "09:00 - 20:00 (7j/7)",
      lensBasePrice = 3100
    ),
    OpticianStore(
      id = "optique_centrale_annaba",
      name = "Optique Centrale Annaba",
      arabicName = "البصريات المركزية - وسط مدينة عنابة",
      city = "Annaba (عنابة)",
      wilayaCode = "23",
      address = "Rue Ibn Khaldoun (Près de la Grande Poste), Annaba",
      phone = "038 80 34 21",
      rating = 4.7,
      reviewsCount = 142,
      isPartnerVip = false,
      acceptsChifa = true,
      openingHours = "09:00 - 19:00",
      lensBasePrice = 2800
    ),
    // Alger (Wilaya 16)
    OpticianStore(
      id = "optique_du_centre",
      name = "Optique Du Centre Alger",
      arabicName = "نظارات المركز - الجزائر الوسطى",
      city = "Alger (الجزائر)",
      wilayaCode = "16",
      address = "42 Rue Didouche Mourad, Alger Centre",
      phone = "021 63 45 89 / 0550 12 34 56",
      rating = 4.9,
      reviewsCount = 348,
      isPartnerVip = true,
      acceptsChifa = true,
      openingHours = "09:00 - 19:30 (Sam - Jeu)",
      lensBasePrice = 3000
    ),
    OpticianStore(
      id = "vision_plus_bab_ezzouar",
      name = "Vision Plus Optique",
      arabicName = "فيزيون بلس - باب الزوار",
      city = "Alger (الجزائر)",
      wilayaCode = "16",
      address = "Centre Commercial Bab Ezzouar, Niveau 1",
      phone = "023 83 91 10",
      rating = 4.8,
      reviewsCount = 215,
      isPartnerVip = true,
      acceptsChifa = true,
      openingHours = "10:00 - 21:00 (7j/7)",
      lensBasePrice = 3500
    ),
    // Oran (Wilaya 31)
    OpticianStore(
      id = "optique_oran_med",
      name = "L'Artisan de la Vue Oran",
      arabicName = "حرفي البصر - وهران",
      city = "Oran (وهران)",
      wilayaCode = "31",
      address = "14 Boulevard de la Soummam, Oran",
      phone = "041 33 20 18",
      rating = 4.9,
      reviewsCount = 264,
      isPartnerVip = true,
      acceptsChifa = true,
      openingHours = "09:00 - 19:00",
      lensBasePrice = 3200
    ),
    // Constantine (Wilaya 25)
    OpticianStore(
      id = "constantine_vision_cirta",
      name = "Optique Cirta Constantine",
      arabicName = "بصريات سيرتا - قسنطينة",
      city = "Constantine (قسنطينة)",
      wilayaCode = "25",
      address = "Avenue Aouati Mostefa, Constantine",
      phone = "031 92 14 55",
      rating = 4.6,
      reviewsCount = 132,
      isPartnerVip = false,
      acceptsChifa = true,
      openingHours = "08:30 - 18:30",
      lensBasePrice = 2900
    ),
    // Sétif (Wilaya 19)
    OpticianStore(
      id = "optique_setif_ain_fouara",
      name = "Centre Optique Sétif",
      arabicName = "مركز البصريات سطيف",
      city = "Sétif (سطيف)",
      wilayaCode = "19",
      address = "Rue Constantine en face Aïn El Fouara",
      phone = "036 84 10 32",
      rating = 4.7,
      reviewsCount = 98,
      isPartnerVip = false,
      acceptsChifa = true,
      openingHours = "09:00 - 18:30",
      lensBasePrice = 2800
    )
  )

  private val _framesList = MutableStateFlow(
    listOf(
      FrameDeal(
        id = "f1",
        brand = "Optique Du Centre Signature",
        modelName = "Classic Aviator Gold 58",
        arabicTitle = "إطار كلاسيكي مذهب من بصريات المركز",
        style = "Aviator Métal Doré",
        priceDzd = 8900,
        originalPriceDzd = 13500,
        discountPercent = 34,
        hasBlueLightFilter = true,
        material = "Titane & Alliage Ultra-Léger",
        popularBadge = "Best Seller Annaba & Alger",
        imageRes = R.drawable.monture_lunettes_classic,
        sellerName = "Optique Du Centre",
        description = "Monture métallique aviateur plaquée or mat, plaquettes silicone confortables, ergonomie idéale pour verres progressifs ou unifocaux."
      ),
      FrameDeal(
        id = "f2",
        brand = "Ray-Ban Eyewear",
        modelName = "Clubmaster Square Acetate",
        arabicTitle = "رايبان كلوب ماستر أصلي أسود وذهبي",
        style = "Semi-Rimless Moderne",
        priceDzd = 17500,
        originalPriceDzd = 22000,
        discountPercent = 20,
        hasBlueLightFilter = true,
        material = "Acétate Italien & Métal Ciselé",
        popularBadge = "Garantie Officielle 2 Ans",
        imageRes = R.drawable.monture_lunettes_modern,
        sellerName = "Optique Seybouse Annaba",
        description = "Le style iconique revisité en acétate noir intense et liseré doré. Livré avec étui d'origine et certificat d'authenticité."
      ),
      FrameDeal(
        id = "f3",
        brand = "Silhouette Titanium",
        modelName = "Titan Minimal Aviator Ultra",
        arabicTitle = "سيلهويت تيتانيوم بدون إطار خفيفة للغاية",
        style = "Aviateur Titane Minimaliste",
        priceDzd = 24000,
        originalPriceDzd = 29500,
        discountPercent = 18,
        hasBlueLightFilter = true,
        material = "High-Tech Titanium 1.8g",
        popularBadge = "Poids Plume (1.8g)",
        imageRes = R.drawable.monture_lunettes_aviator,
        sellerName = "Optique Edough Annaba",
        description = "Monture hypoallergénique sans vis, ultra flexible résistant aux chocs. Fabrication de haute précision autrichienne."
      ),
      FrameDeal(
        id = "f4",
        brand = "Armani Exchange",
        modelName = "Matte Navy Modern Wayfarer",
        arabicTitle = "أرماني إكستشينج كاجوال كحلي غير لامع",
        style = "Square Wayfarer",
        priceDzd = 11900,
        originalPriceDzd = 15900,
        discountPercent = 25,
        hasBlueLightFilter = true,
        material = "Bio-Acétate Haute Densité",
        imageRes = R.drawable.monture_lunettes_modern,
        sellerName = "Optique Seybouse Annaba",
        description = "Design contemporain urbain, charnières flex 180°, parfait pour un usage quotidien au bureau ou en extérieur."
      ),
      FrameDeal(
        id = "f5",
        brand = "Vision Connect Tech",
        modelName = "Blue-Blocker Smart Series 01",
        arabicTitle = "نظارات الحماية الذكية لشاشات الكومبيوتر",
        style = "Round Modern Transparent",
        priceDzd = 5500,
        originalPriceDzd = 8200,
        discountPercent = 33,
        hasBlueLightFilter = true,
        material = "TR90 Polymère Mémoire de Forme",
        popularBadge = "Offre Étudiant / Télétravail",
        imageRes = R.drawable.monture_lunettes_classic,
        sellerName = "Optique Centrale Annaba",
        description = "Monture légère transparente et résistante, équipée de verres neutres de repos filtrant 100% UV400 et lumière bleue 420nm."
      )
    )
  )

  val allFrames: Flow<List<FrameDeal>> = _framesList.asStateFlow()
  val topDeals: List<FrameDeal> get() = _framesList.value

  fun addSellerProduct(newFrame: FrameDeal) {
    _framesList.value = listOf(newFrame) + _framesList.value
  }

  fun deleteSellerProduct(frameId: String) {
    _framesList.value = _framesList.value.filter { it.id != frameId }
  }

  fun calculateQuotes(
    selectedFrame: FrameDeal,
    lensCategory: LensCategory,
    lensIndex: LensIndex
  ): List<PartnerPriceQuote> {
    // Select partner stores from Annaba and Alger for price comparison
    val quoteStores = partnerStores.filter { 
      it.id in listOf("optique_seybouse_annaba", "optique_edough_annaba", "optique_du_centre") 
    }.ifEmpty { partnerStores.take(3) }
    
    return quoteStores.map { store ->
      val baseLens = store.lensBasePrice + (lensCategory.baseCostDzd * 0.7).toInt() + lensIndex.surchargeDzd
      val frameCost = if (store.isPartnerVip) {
        (selectedFrame.priceDzd * 0.95).toInt() // Special VIP partner discount
      } else {
        selectedFrame.priceDzd
      }
      val total = frameCost + baseLens
      val discount = if (store.isPartnerVip) 1500 else 500
      val finalTotal = total - discount
      val chifaEstimate = if (store.acceptsChifa) 3000 else 0

      PartnerPriceQuote(
        storeId = store.id,
        storeName = store.name,
        location = store.address,
        framePriceDzd = frameCost,
        lensPriceDzd = baseLens,
        discountDzd = discount,
        totalPriceDzd = finalTotal,
        chifaRefundEstimateDzd = chifaEstimate,
        isVipPartner = store.isPartnerVip,
        acceptsChifa = store.acceptsChifa,
        turnaroundDays = if (store.isPartnerVip) 2 else 4
      )
    }
  }

  suspend fun saveOrder(
    patientName: String,
    patientPhone: String,
    wilaya: String,
    frame: FrameDeal,
    lensCategory: LensCategory,
    lensIndex: LensIndex,
    quote: PartnerPriceQuote,
    hasPhoto: Boolean,
    rightSphere: String,
    leftSphere: String
  ): String {
    val orderId = "VC-" + UUID.randomUUID().toString().substring(0, 8).uppercase()
    val entity = OrderEntity(
      id = orderId,
      patientName = patientName.ifBlank { "عميل Vision Connect" },
      patientPhone = patientPhone.ifBlank { "0550 00 00 00" },
      wilaya = wilaya,
      frameBrand = frame.brand,
      frameModel = frame.modelName,
      lensType = lensCategory.labelAr,
      lensIndex = lensIndex.labelAr,
      selectedOptician = quote.storeName,
      totalPriceDzd = quote.totalPriceDzd,
      hasPrescriptionPhoto = hasPhoto,
      rightSphere = rightSphere.ifBlank { "0.00" },
      leftSphere = leftSphere.ifBlank { "0.00" },
      status = "En attente de confirmation (قيد التأكيد)"
    )
    orderDao.insertOrder(entity)
    return orderId
  }

  suspend fun bookAppointment(
    store: OpticianStore,
    patientName: String,
    patientPhone: String,
    dateStr: String,
    timeSlot: String,
    serviceType: String
  ): String {
    val appointmentId = "RDV-" + UUID.randomUUID().toString().substring(0, 6).uppercase()
    val entity = AppointmentEntity(
      id = appointmentId,
      storeName = store.name,
      storeAddress = store.address,
      patientName = patientName.ifBlank { "الزائر الكريم" },
      patientPhone = patientPhone.ifBlank { "0550 00 00 00" },
      dateString = dateStr,
      timeSlot = timeSlot,
      serviceType = serviceType
    )
    appointmentDao.insertAppointment(entity)
    return appointmentId
  }
}
