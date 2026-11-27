package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.local.AppointmentEntity
import com.example.data.local.OrderEntity
import com.example.data.local.VisionConnectDatabase
import com.example.data.model.AppLanguage
import com.example.data.model.FrameDeal
import com.example.data.model.LensCategory
import com.example.data.model.LensIndex
import com.example.data.model.OpticianStore
import com.example.data.model.PartnerPriceQuote
import com.example.data.model.PrescriptionData
import com.example.data.model.UserProfile
import com.example.data.model.UserRole
import com.example.data.repository.VisionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VisionViewModel(application: Application) : AndroidViewModel(application) {

  private val database = VisionConnectDatabase.getDatabase(application)
  val repository = VisionRepository(database.orderDao(), database.appointmentDao())

  val cachedOrders: StateFlow<List<OrderEntity>> = repository.cachedOrders.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val bookedAppointments: StateFlow<List<AppointmentEntity>> = repository.bookedAppointments.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    emptyList()
  )

  val allFrames: StateFlow<List<FrameDeal>> = repository.allFrames.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(5000),
    repository.topDeals
  )

  // Current User Profile & Auth
  private val _userProfile = MutableStateFlow(
    UserProfile(
      name = "أمين بلمختار",
      phone = "0550 12 34 56",
      email = "amine.belmokhtar@gmail.com",
      wilaya = "23 - Annaba (عنابة)",
      role = UserRole.CUSTOMER,
      isLoggedIn = true
    )
  )
  val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

  val currentUserRole: StateFlow<UserRole> = _userProfile
    .map { it.role }
    .stateIn(viewModelScope, SharingStarted.Eagerly, UserRole.CUSTOMER)

  // Current tab (0: Home/Dashboard, 1: Prescription Flow, 2: Stores Locator, 3: Appointments/Orders)
  private val _selectedTab = MutableStateFlow(0)
  val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

  // App Language (Arabic RTL or French)
  private val _currentLanguage = MutableStateFlow(AppLanguage.FRENCH)
  val currentLanguage: StateFlow<AppLanguage> = _currentLanguage.asStateFlow()

  // Order configuration state
  private val _selectedFrame = MutableStateFlow(repository.topDeals.first())
  val selectedFrame: StateFlow<FrameDeal> = _selectedFrame.asStateFlow()

  private val _selectedLensCategory = MutableStateFlow(LensCategory.ANTI_FATIGUE)
  val selectedLensCategory: StateFlow<LensCategory> = _selectedLensCategory.asStateFlow()

  private val _selectedLensIndex = MutableStateFlow(LensIndex.SLIM_156)
  val selectedLensIndex: StateFlow<LensIndex> = _selectedLensIndex.asStateFlow()

  // Prescription Upload State (Fixing the flow)
  private val _prescriptionData = MutableStateFlow(
    PrescriptionData(
      imageRes = R.drawable.ordonnance_medicale_sample,
      fileName = "Ordonnance_Dr_Benali_Annaba.jpg",
      sphereRight = "-1.75",
      sphereLeft = "-1.50",
      cylinderRight = "-0.50",
      cylinderLeft = "-0.25",
      axisRight = "90°",
      axisLeft = "85°",
      pdMm = "62",
      isConfirmed = false
    )
  )
  val prescriptionData: StateFlow<PrescriptionData> = _prescriptionData.asStateFlow()

  val sphereRight: StateFlow<String> = _prescriptionData
    .map { it.sphereRight }
    .stateIn(viewModelScope, SharingStarted.Eagerly, "-1.75")

  val sphereLeft: StateFlow<String> = _prescriptionData
    .map { it.sphereLeft }
    .stateIn(viewModelScope, SharingStarted.Eagerly, "-1.50")

  val cylinderRight: StateFlow<String> = _prescriptionData
    .map { it.cylinderRight }
    .stateIn(viewModelScope, SharingStarted.Eagerly, "-0.50")

  val cylinderLeft: StateFlow<String> = _prescriptionData
    .map { it.cylinderLeft }
    .stateIn(viewModelScope, SharingStarted.Eagerly, "-0.25")

  val axisRight: StateFlow<String> = _prescriptionData
    .map { it.axisRight }
    .stateIn(viewModelScope, SharingStarted.Eagerly, "90°")

  val axisLeft: StateFlow<String> = _prescriptionData
    .map { it.axisLeft }
    .stateIn(viewModelScope, SharingStarted.Eagerly, "85°")

  fun updatePrescriptionValues(
    rSph: String,
    lSph: String,
    rCyl: String = _prescriptionData.value.cylinderRight,
    lCyl: String = _prescriptionData.value.cylinderLeft
  ) {
    updatePrescriptionDiopters(rSph, lSph, rCyl, lCyl)
  }

  private val _hasPrescriptionUploaded = MutableStateFlow(false)
  val hasPrescriptionUploaded: StateFlow<Boolean> = _hasPrescriptionUploaded.asStateFlow()

  // Patient inputs for checkout
  private val _patientNameInput = MutableStateFlow("Amine Belmokhtar")
  val patientNameInput: StateFlow<String> = _patientNameInput.asStateFlow()

  private val _patientPhoneInput = MutableStateFlow("0550 12 34 56")
  val patientPhoneInput: StateFlow<String> = _patientPhoneInput.asStateFlow()

  private val _patientWilayaInput = MutableStateFlow("23 - Annaba (عنابة)")
  val patientWilayaInput: StateFlow<String> = _patientWilayaInput.asStateFlow()

  // Quotes comparison list
  val quotes: List<PartnerPriceQuote>
    get() = repository.calculateQuotes(
      selectedFrame.value,
      selectedLensCategory.value,
      selectedLensIndex.value
    )

  private val _selectedQuoteStoreId = MutableStateFlow("optique_seybouse_annaba")
  val selectedQuoteStoreId: StateFlow<String> = _selectedQuoteStoreId.asStateFlow()

  // Dialog states
  private val _showImagePickerModal = MutableStateFlow(false)
  val showImagePickerModal: StateFlow<Boolean> = _showImagePickerModal.asStateFlow()

  private val _showPrescriptionPreviewModal = MutableStateFlow(false)
  val showPrescriptionPreviewModal: StateFlow<Boolean> = _showPrescriptionPreviewModal.asStateFlow()

  private val _showVirtualTryOnDialog = MutableStateFlow(false)
  val showVirtualTryOnDialog: StateFlow<Boolean> = _showVirtualTryOnDialog.asStateFlow()

  private val _showLoginDialog = MutableStateFlow(false)
  val showLoginDialog: StateFlow<Boolean> = _showLoginDialog.asStateFlow()

  private val _showNotificationsSheet = MutableStateFlow(false)
  val showNotificationsSheet: StateFlow<Boolean> = _showNotificationsSheet.asStateFlow()

  private val _showPdfPreviewDialog = MutableStateFlow(false)
  val showPdfPreviewDialog: StateFlow<Boolean> = _showPdfPreviewDialog.asStateFlow()

  private val _activeAppointmentStore = MutableStateFlow<OpticianStore?>(null)
  val activeAppointmentStore: StateFlow<OpticianStore?> = _activeAppointmentStore.asStateFlow()

  private val _lastSubmittedOrderId = MutableStateFlow<String?>(null)
  val lastSubmittedOrderId: StateFlow<String?> = _lastSubmittedOrderId.asStateFlow()

  private val _statusMessage = MutableStateFlow<String?>(null)
  val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

  // --- Authentication System ---
  fun login(emailOrPhone: String, pass: String, role: UserRole) {
    val name = if (emailOrPhone.contains("amine", ignoreCase = true) || emailOrPhone.startsWith("05")) {
      "Amine Belmokhtar"
    } else {
      "Utilisateur Vision"
    }
    _userProfile.value = UserProfile(
      name = name,
      phone = if (emailOrPhone.startsWith("0")) emailOrPhone else "0550 12 34 56",
      email = if (emailOrPhone.contains("@")) emailOrPhone else "amine.belmokhtar@gmail.com",
      wilaya = "23 - Annaba",
      role = role,
      isLoggedIn = true
    )
    _patientNameInput.value = name
    _showLoginDialog.value = false
    _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
      "تم تسجيل الدخول بنجاح! أهلاً بك $name"
    } else {
      "Connexion réussie! Bienvenue $name"
    }
  }

  fun register(name: String, phone: String, email: String, pass: String, wilaya: String, role: UserRole) {
    _userProfile.value = UserProfile(
      name = name.ifBlank { "Client Vision Connect" },
      phone = phone.ifBlank { "0550 12 34 56" },
      email = email.ifBlank { "client@visionconnect.dz" },
      wilaya = wilaya.ifBlank { "23 - Annaba" },
      role = role,
      isLoggedIn = true
    )
    _patientNameInput.value = name
    _patientPhoneInput.value = phone
    _patientWilayaInput.value = wilaya
    _showLoginDialog.value = false
    _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
      "تم إنشاء حسابك وتأكيده بنجاح!"
    } else {
      "Compte créé et activé avec succès!"
    }
  }

  fun logout() {
    _userProfile.value = UserProfile(
      name = "Invité",
      phone = "",
      email = "",
      wilaya = "23 - Annaba",
      role = UserRole.CUSTOMER,
      isLoggedIn = false
    )
    _showLoginDialog.value = false
    _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
      "تم تسجيل الخروج"
    } else {
      "Vous avez été déconnecté"
    }
  }

  fun setUserRole(role: UserRole) {
    _userProfile.value = _userProfile.value.copy(role = role)
    _selectedTab.value = 0
    _showLoginDialog.value = false
    _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
      if (role == UserRole.CUSTOMER) "تم تفعيل واجهة الزبون" else "تم تفعيل واجهة البائع / أوبتيسيان معتمد"
    } else {
      if (role == UserRole.CUSTOMER) "Espace Client activé" else "Espace Vendeur Opticien activé"
    }
  }

  fun toggleUserRole() {
    val nextRole = if (_userProfile.value.role == UserRole.CUSTOMER) UserRole.SELLER else UserRole.CUSTOMER
    setUserRole(nextRole)
  }

  // --- Prescription Flow Fix Methods ---
  fun openPrescriptionPicker() {
    _showImagePickerModal.value = true
  }

  fun closePrescriptionPicker() {
    _showImagePickerModal.value = false
  }

  fun onPrescriptionImagePicked(uri: Uri?, resId: Int?, fileName: String) {
    _prescriptionData.value = _prescriptionData.value.copy(
      imageUri = uri?.toString(),
      imageRes = resId,
      fileName = fileName,
      isConfirmed = false
    )
    _showImagePickerModal.value = false
    // Open the Interactive Preview Screen! (Does NOT bypass to checkout)
    _showPrescriptionPreviewModal.value = true
  }

  fun openPrescriptionPreview() {
    _showPrescriptionPreviewModal.value = true
  }

  fun closePrescriptionPreview() {
    _showPrescriptionPreviewModal.value = false
  }

  fun updatePrescriptionDiopters(
    rSph: String,
    lSph: String,
    rCyl: String = _prescriptionData.value.cylinderRight,
    lCyl: String = _prescriptionData.value.cylinderLeft,
    rAxis: String = _prescriptionData.value.axisRight,
    lAxis: String = _prescriptionData.value.axisLeft,
    pd: String = _prescriptionData.value.pdMm
  ) {
    _prescriptionData.value = _prescriptionData.value.copy(
      sphereRight = rSph,
      sphereLeft = lSph,
      cylinderRight = rCyl,
      cylinderLeft = lCyl,
      axisRight = rAxis,
      axisLeft = lAxis,
      pdMm = pd
    )
  }

  /**
   * ONLY AFTER user confirms the uploaded image & diopter preview:
   * Proceed to Checkout / Confirm Order step.
   */
  fun confirmPrescriptionAndProceed(onConfirmed: () -> Unit) {
    _prescriptionData.value = _prescriptionData.value.copy(isConfirmed = true)
    _hasPrescriptionUploaded.value = true
    _showPrescriptionPreviewModal.value = false
    _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
      "تم تأكيد الوصفة الطبية! يمكنك الآن اختيار نوع العدسات ومقارنة أسعار المحلات."
    } else {
      "Ordonnance confirmée avec succès! Choisissez vos verres et comparez les devis."
    }
    onConfirmed()
  }

  // --- UI Helpers ---
  fun toggleNotificationsSheet() {
    _showNotificationsSheet.value = !_showNotificationsSheet.value
  }

  fun openLoginDialog() {
    _showLoginDialog.value = true
  }

  fun closeLoginDialog() {
    _showLoginDialog.value = false
  }

  fun openPdfPreview() {
    _showPdfPreviewDialog.value = true
  }

  fun closePdfPreview() {
    _showPdfPreviewDialog.value = false
  }

  fun addNewSellerProduct(
    brand: String,
    model: String,
    style: String,
    priceDzd: Int,
    material: String,
    description: String,
    imageRes: Int
  ) {
    val deal = FrameDeal(
      id = "frame_" + System.currentTimeMillis(),
      brand = brand.ifBlank { "Optique Seybouse Annaba" },
      modelName = model.ifBlank { "Modèle Saphir Classic" },
      arabicTitle = "$brand - $model",
      style = style.ifBlank { "Moderne Élégant" },
      priceDzd = if (priceDzd > 0) priceDzd else 9800,
      originalPriceDzd = (if (priceDzd > 0) priceDzd else 9800) + 3200,
      discountPercent = 25,
      hasBlueLightFilter = true,
      material = material.ifBlank { "Acétate & Titane" },
      popularBadge = "Nouveau en Magasin Annaba",
      imageRes = imageRes,
      sellerName = "Optique Seybouse Annaba",
      description = description.ifBlank { "Monture de créateur haute durabilité avec finition soignée." }
    )
    repository.addSellerProduct(deal)
    _selectedFrame.value = deal
    _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
      "تم نشر منتج الإطار الجديد بنجاح في متجرك!"
    } else {
      "Monture ajoutée avec succès au catalogue du magasin!"
    }
  }

  fun deleteSellerProduct(frameId: String) {
    repository.deleteSellerProduct(frameId)
    _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
      "تم حذف الإطار من المتجر."
    } else {
      "Monture retirée de votre catalogue."
    }
  }

  fun setTab(index: Int) {
    _selectedTab.value = index
  }

  fun toggleLanguage() {
    _currentLanguage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
      AppLanguage.FRENCH
    } else {
      AppLanguage.ARABIC
    }
  }

  fun selectFrame(frame: FrameDeal) {
    _selectedFrame.value = frame
  }

  fun selectLensCategory(category: LensCategory) {
    _selectedLensCategory.value = category
  }

  fun selectLensIndex(index: LensIndex) {
    _selectedLensIndex.value = index
  }

  fun togglePrescriptionUploaded(uploaded: Boolean) {
    _hasPrescriptionUploaded.value = uploaded
  }

  fun updatePatientInfo(name: String, phone: String, wilaya: String) {
    _patientNameInput.value = name
    _patientPhoneInput.value = phone
    _patientWilayaInput.value = wilaya
  }

  fun selectQuoteStore(storeId: String) {
    _selectedQuoteStoreId.value = storeId
  }

  fun openVirtualTryOn() {
    _showVirtualTryOnDialog.value = true
  }

  fun closeVirtualTryOn() {
    _showVirtualTryOnDialog.value = false
  }

  fun openAppointmentDialog(store: OpticianStore) {
    _activeAppointmentStore.value = store
  }

  fun closeAppointmentDialog() {
    _activeAppointmentStore.value = null
  }

  fun submitOrder(onSuccess: (String) -> Unit) {
    val quote = quotes.find { it.storeId == selectedQuoteStoreId.value } ?: quotes.first()
    viewModelScope.launch {
      val orderId = repository.saveOrder(
        patientName = _patientNameInput.value,
        patientPhone = _patientPhoneInput.value,
        wilaya = _patientWilayaInput.value,
        frame = _selectedFrame.value,
        lensCategory = _selectedLensCategory.value,
        lensIndex = _selectedLensIndex.value,
        quote = quote,
        hasPhoto = _hasPrescriptionUploaded.value,
        rightSphere = _prescriptionData.value.sphereRight,
        leftSphere = _prescriptionData.value.sphereLeft
      )
      _lastSubmittedOrderId.value = orderId
      _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
        "تم تسجيل طلبك محلياً بنجاح! رقم الطلب: $orderId"
      } else {
        "Commande enregistrée localement avec succès! Réf: $orderId"
      }
      onSuccess(orderId)
    }
  }

  fun confirmAppointment(
    store: OpticianStore,
    name: String,
    phone: String,
    date: String,
    time: String,
    service: String,
    onSuccess: (String) -> Unit
  ) {
    viewModelScope.launch {
      val appointmentId = repository.bookAppointment(
        store = store,
        patientName = name,
        patientPhone = phone,
        dateStr = date,
        timeSlot = time,
        serviceType = service
      )
      _activeAppointmentStore.value = null
      _statusMessage.value = if (_currentLanguage.value == AppLanguage.ARABIC) {
        "تم تأكيد حجز الموعد لدى ${store.name}! رقم الموعد: $appointmentId"
      } else {
        "Rendez-vous confirmé chez ${store.name}! N°: $appointmentId"
      }
      onSuccess(appointmentId)
    }
  }

  fun clearStatusMessage() {
    _statusMessage.value = null
  }
}
