package com.example.data.model

enum class UserRole {
  CUSTOMER, // Client / زبون
  SELLER    // Vendeur Opticien / بائع معتمد
}

data class OpticianStore(
  val id: String,
  val name: String,
  val arabicName: String,
  val city: String,
  val wilayaCode: String,
  val address: String,
  val phone: String,
  val rating: Double,
  val reviewsCount: Int,
  val isPartnerVip: Boolean,
  val acceptsChifa: Boolean,
  val openingHours: String,
  val lensBasePrice: Int
)

data class FrameDeal(
  val id: String,
  val brand: String,
  val modelName: String,
  val arabicTitle: String,
  val style: String,
  val priceDzd: Int,
  val originalPriceDzd: Int,
  val discountPercent: Int,
  val hasBlueLightFilter: Boolean,
  val material: String,
  val popularBadge: String? = null,
  val imageRes: Int? = null,
  val sellerName: String = "Optique Du Centre",
  val description: String = "",
  val rating: Double = 4.9,
  val reviewsCount: Int = 38
)

data class UserProfile(
  val name: String = "أمين بلمختار",
  val phone: String = "0550 12 34 56",
  val email: String = "amine.belmokhtar@gmail.com",
  val wilaya: String = "23 - Annaba",
  val role: UserRole = UserRole.CUSTOMER,
  val isLoggedIn: Boolean = true
)

data class PrescriptionData(
  val imageUri: String? = null,
  val imageRes: Int? = null,
  val fileName: String = "Ordonnance_Dr_Benali.jpg",
  val sphereRight: String = "-1.50",
  val sphereLeft: String = "-1.75",
  val cylinderRight: String = "-0.50",
  val cylinderLeft: String = "-0.25",
  val axisRight: String = "90°",
  val axisLeft: String = "85°",
  val pdMm: String = "62",
  val isConfirmed: Boolean = false
)

enum class LensCategory(
  val labelEn: String,
  val labelFr: String,
  val labelAr: String,
  val descriptionFr: String,
  val descriptionAr: String,
  val baseCostDzd: Int
) {
  SINGLE_VISION(
    labelEn = "Single Vision",
    labelFr = "Unifocaux (Vision de près ou loin)",
    labelAr = "أحادية الرؤية (قريب أو بعيد)",
    descriptionFr = "Correction de la myopie, hypermétropie ou astigmatisme simple",
    descriptionAr = "لتصحيح قصر أو بعد النظر البسيط",
    baseCostDzd = 3000
  ),
  ANTI_FATIGUE(
    labelEn = "Digital Screen Blue-Cut",
    labelFr = "Filtre Anti-Lumière Bleue (Écrans)",
    labelAr = "حماية الشاشات والضوء الأزرق",
    descriptionFr = "Bloque 420nm pour ordinateurs, smartphones et fatigue visuelle",
    descriptionAr = "فلتر مخصص للحواسيب والهواتف الذكية 420nm",
    baseCostDzd = 4800
  ),
  PROGRESSIVE(
    labelEn = "Progressive Multi-Focal",
    labelFr = "Verres Progressifs (Multi-foyers)",
    labelAr = "عدسات تقدمية (متعددة البؤر)",
    descriptionFr = "Vision nette à toutes les distances sans démarcation visible",
    descriptionAr = "رؤية متكاملة لجميع المسافات بدون خط فاصل",
    baseCostDzd = 9500
  ),
  PHOTOCHROMIC(
    labelEn = "Photochromic Transition",
    labelFr = "Photochromiques (Teinte Variable UV)",
    labelAr = "عدسات شمسية متغيرة (فوتوكروميك)",
    descriptionFr = "S'assombrissent au soleil et redeviennent clairs à l'intérieur",
    descriptionAr = "تتحول إلى داكنة مع أشعة الشمس والـ UV تلقائياً",
    baseCostDzd = 7200
  )
}

enum class LensIndex(
  val labelEn: String,
  val labelFr: String,
  val labelAr: String,
  val thicknessNoteFr: String,
  val thicknessNoteAr: String,
  val surchargeDzd: Int
) {
  STANDARD_150(
    labelEn = "Standard (1.50)",
    labelFr = "Standard (Indice 1.50)",
    labelAr = "سمك قياسي 1.50",
    thicknessNoteFr = "Recommandé pour faibles corrections (jusqu'à ±2.00)",
    thicknessNoteAr = "مناسب للدرجات الضعيفة (حتى ±2.00)",
    surchargeDzd = 0
  ),
  SLIM_156(
    labelEn = "Slim Light (1.56)",
    labelFr = "Aminci Confort (Indice 1.56)",
    labelAr = "رقيقة خفيفة 1.56",
    thicknessNoteFr = "20% plus léger et plus fin pour corrections modérées",
    thicknessNoteAr = "تخفيف الوزن بنسبة 20% للدرجات المتوسطة",
    surchargeDzd = 2200
  ),
  ULTRA_SLIM_167(
    labelEn = "Ultra Thin (1.67)",
    labelFr = "Extra-Fin Haute Résistance (1.67)",
    labelAr = "فائقة الرقة 1.67",
    thicknessNoteFr = "40% plus fin, idéal pour montures fines ou invisibles",
    thicknessNoteAr = "تخفيف 40%، مقاومة للصدمات وإطارات بدون حواف",
    surchargeDzd = 5500
  ),
  HI_INDEX_174(
    labelEn = "Hi-Index Elite (1.74)",
    labelFr = "Ultra-Plat Prestige (Indice 1.74)",
    labelAr = "أنحف عدسة 1.74",
    thicknessNoteFr = "Le verre organique le plus fin pour fortes dioptries",
    thicknessNoteAr = "أعلى معيار نحافة للدرجات القوية جداً",
    surchargeDzd = 9200
  )
}

data class PartnerPriceQuote(
  val storeId: String,
  val storeName: String,
  val location: String,
  val framePriceDzd: Int,
  val lensPriceDzd: Int,
  val discountDzd: Int,
  val totalPriceDzd: Int,
  val chifaRefundEstimateDzd: Int,
  val isVipPartner: Boolean,
  val acceptsChifa: Boolean,
  val turnaroundDays: Int
)

enum class AppLanguage {
  ARABIC,
  FRENCH
}

