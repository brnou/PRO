package com.example.ui

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.AppLanguage
import com.example.data.model.UserRole
import com.example.ui.components.InteractivePrescriptionPreviewModal
import com.example.ui.components.NotificationsDialog
import com.example.ui.components.PdfReceiptDialog
import com.example.ui.components.PrescriptionSourcePickerModal
import com.example.ui.components.VisionAuthDialog
import com.example.ui.components.VisionBottomBar
import com.example.ui.components.VisionTopBar
import com.example.ui.screens.AppointmentDialog
import com.example.ui.screens.CloudSyncGuideScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PrescriptionFlowScreen
import com.example.ui.screens.SellerScreen
import com.example.ui.screens.StoreLocatorScreen
import com.example.ui.screens.VirtualTryOnDialog
import com.example.ui.theme.VisionLightBg

@Composable
fun VisionConnectApp(
  viewModel: VisionViewModel = viewModel()
) {
  val selectedTab by viewModel.selectedTab.collectAsState()
  val currentUserRole by viewModel.currentUserRole.collectAsState()
  val userProfile by viewModel.userProfile.collectAsState()
  val showLoginDialog by viewModel.showLoginDialog.collectAsState()
  val showPdfPreviewDialog by viewModel.showPdfPreviewDialog.collectAsState()
  val showNotificationsSheet by viewModel.showNotificationsSheet.collectAsState()
  val showImagePickerModal by viewModel.showImagePickerModal.collectAsState()
  val showPrescriptionPreviewModal by viewModel.showPrescriptionPreviewModal.collectAsState()
  val prescriptionData by viewModel.prescriptionData.collectAsState()

  val currentLanguage by viewModel.currentLanguage.collectAsState()

  val cachedOrders by viewModel.cachedOrders.collectAsState()
  val bookedAppointments by viewModel.bookedAppointments.collectAsState()
  val allFrames by viewModel.allFrames.collectAsState()

  val selectedFrame by viewModel.selectedFrame.collectAsState()
  val selectedLensCategory by viewModel.selectedLensCategory.collectAsState()
  val selectedLensIndex by viewModel.selectedLensIndex.collectAsState()
  val hasPrescriptionUploaded by viewModel.hasPrescriptionUploaded.collectAsState()

  val patientName by viewModel.patientNameInput.collectAsState()
  val patientPhone by viewModel.patientPhoneInput.collectAsState()
  val patientWilaya by viewModel.patientWilayaInput.collectAsState()

  val sphereRight by viewModel.sphereRight.collectAsState()
  val sphereLeft by viewModel.sphereLeft.collectAsState()
  val cylinderRight by viewModel.cylinderRight.collectAsState()
  val cylinderLeft by viewModel.cylinderLeft.collectAsState()
  val axisRight by viewModel.axisRight.collectAsState()
  val axisLeft by viewModel.axisLeft.collectAsState()

  val selectedQuoteStoreId by viewModel.selectedQuoteStoreId.collectAsState()
  val showVirtualTryOn by viewModel.showVirtualTryOnDialog.collectAsState()
  val activeAppointmentStore by viewModel.activeAppointmentStore.collectAsState()
  val statusMessage by viewModel.statusMessage.collectAsState()

  val snackbarHostState = remember { SnackbarHostState() }

  LaunchedEffect(statusMessage) {
    statusMessage?.let { msg ->
      snackbarHostState.showSnackbar(msg)
      viewModel.clearStatusMessage()
    }
  }

  val layoutDirection = if (currentLanguage == AppLanguage.ARABIC) {
    LayoutDirection.Rtl
  } else {
    LayoutDirection.Ltr
  }

  CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
    Scaffold(
      topBar = {
        VisionTopBar(
          currentLanguage = currentLanguage,
          userProfile = userProfile,
          onToggleLanguage = { viewModel.toggleLanguage() },
          onOpenNotifications = { viewModel.toggleNotificationsSheet() },
          onOpenLogin = { viewModel.openLoginDialog() },
          onToggleRole = { viewModel.toggleUserRole() }
        )
      },
      bottomBar = {
        VisionBottomBar(
          selectedTab = selectedTab,
          userRole = currentUserRole,
          onTabSelected = { viewModel.setTab(it) },
          currentLanguage = currentLanguage
        )
      },
      snackbarHost = { SnackbarHost(snackbarHostState) },
      containerColor = VisionLightBg,
      modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding)
          .background(VisionLightBg)
      ) {
        Crossfade(targetState = Pair(currentUserRole, selectedTab), label = "ScreenTransition") { (role, tabIndex) ->
          if (role == UserRole.CUSTOMER) {
            // CUSTOMER INTERFACE
            when (tabIndex) {
              0 -> HomeScreen(
                currentLanguage = currentLanguage,
                userProfile = userProfile,
                stores = viewModel.repository.partnerStores,
                deals = allFrames,
                selectedFrame = selectedFrame,
                prescriptionData = prescriptionData,
                hasPrescriptionUploaded = hasPrescriptionUploaded,
                bookedAppointments = bookedAppointments,
                onUploadPrescriptionClick = { viewModel.openPrescriptionPicker() },
                onBookEyeTestClick = {
                  val store = viewModel.repository.partnerStores.firstOrNull()
                  if (store != null) {
                    viewModel.openAppointmentDialog(store)
                  } else {
                    viewModel.setTab(2)
                  }
                },
                onComparePricesClick = { viewModel.setTab(1) },
                onOpticianStoresClick = { viewModel.setTab(2) },
                onSelectFrameToOrder = { frame ->
                  viewModel.selectFrame(frame)
                  viewModel.setTab(1)
                },
                onTryVirtualFrameClick = {
                  viewModel.openVirtualTryOn()
                },
                onBookAppointmentClick = { store ->
                  viewModel.openAppointmentDialog(store)
                },
                onOpenPdfReceipt = {
                  viewModel.openPdfPreview()
                },
                onOpenLogin = {
                  viewModel.openLoginDialog()
                }
              )

              1 -> PrescriptionFlowScreen(
                currentLanguage = currentLanguage,
                availableFrames = allFrames,
                selectedFrame = selectedFrame,
                onSelectFrame = { viewModel.selectFrame(it) },
                prescriptionData = prescriptionData,
                hasPrescriptionUploaded = hasPrescriptionUploaded,
                onTriggerImagePicker = { viewModel.openPrescriptionPicker() },
                onTogglePrescriptionUploaded = { viewModel.togglePrescriptionUploaded(it) },
                selectedLensCategory = selectedLensCategory,
                onSelectLensCategory = { viewModel.selectLensCategory(it) },
                selectedLensIndex = selectedLensIndex,
                onSelectLensIndex = { viewModel.selectLensIndex(it) },
                patientName = patientName,
                patientPhone = patientPhone,
                patientWilaya = patientWilaya,
                onUpdatePatientInfo = { n, p, w -> viewModel.updatePatientInfo(n, p, w) },
                sphereRight = sphereRight,
                sphereLeft = sphereLeft,
                cylinderRight = cylinderRight,
                cylinderLeft = cylinderLeft,
                onUpdatePrescriptionValues = { rSph, lSph, rCyl, lCyl ->
                  viewModel.updatePrescriptionValues(rSph, lSph, rCyl, lCyl)
                },
                quotes = viewModel.quotes,
                selectedQuoteStoreId = selectedQuoteStoreId,
                onSelectQuoteStore = { viewModel.selectQuoteStore(it) },
                onOpenPdfReceipt = {
                  viewModel.openPdfPreview()
                },
                onSubmitOrder = {
                  viewModel.submitOrder {
                    viewModel.setTab(3) // Switch to customer orders tab to view order
                  }
                }
              )

              2 -> StoreLocatorScreen(
                currentLanguage = currentLanguage,
                stores = viewModel.repository.partnerStores,
                onBookAppointmentClick = { store ->
                  viewModel.openAppointmentDialog(store)
                }
              )

              3 -> CloudSyncGuideScreen(
                currentLanguage = currentLanguage,
                orders = cachedOrders,
                appointments = bookedAppointments,
                onOpenPdfReceipt = { viewModel.openPdfPreview() },
                onNavigateToPrescription = { viewModel.setTab(1) }
              )

              else -> HomeScreen(
                currentLanguage = currentLanguage,
                userProfile = userProfile,
                stores = viewModel.repository.partnerStores,
                deals = allFrames,
                selectedFrame = selectedFrame,
                prescriptionData = prescriptionData,
                hasPrescriptionUploaded = hasPrescriptionUploaded,
                bookedAppointments = bookedAppointments,
                onUploadPrescriptionClick = { viewModel.openPrescriptionPicker() },
                onBookEyeTestClick = { viewModel.setTab(2) },
                onComparePricesClick = { viewModel.setTab(1) },
                onOpticianStoresClick = { viewModel.setTab(2) },
                onSelectFrameToOrder = { frame ->
                  viewModel.selectFrame(frame)
                  viewModel.setTab(1)
                },
                onTryVirtualFrameClick = { viewModel.openVirtualTryOn() },
                onBookAppointmentClick = { store -> viewModel.openAppointmentDialog(store) },
                onOpenPdfReceipt = { viewModel.openPdfPreview() },
                onOpenLogin = { viewModel.openLoginDialog() }
              )
            }
          } else {
            // SELLER / OPTICIEN INTERFACE
            when (tabIndex) {
              0, 1 -> SellerScreen(
                currentLanguage = currentLanguage,
                frames = allFrames,
                customerOrders = cachedOrders,
                onAddNewProduct = { brand, model, style, price, material, desc, imageRes ->
                  viewModel.addNewSellerProduct(brand, model, style, price, material, desc, imageRes)
                },
                onOpenRoleSwitcher = { viewModel.toggleUserRole() },
                onDeleteProduct = { viewModel.deleteSellerProduct(it) }
              )

              2 -> CloudSyncGuideScreen(
                currentLanguage = currentLanguage,
                orders = cachedOrders,
                appointments = bookedAppointments,
                onOpenPdfReceipt = { viewModel.openPdfPreview() },
                onNavigateToPrescription = { viewModel.setTab(0) }
              )

              3 -> StoreLocatorScreen(
                currentLanguage = currentLanguage,
                stores = viewModel.repository.partnerStores,
                onBookAppointmentClick = { store ->
                  viewModel.openAppointmentDialog(store)
                }
              )

              else -> SellerScreen(
                currentLanguage = currentLanguage,
                frames = allFrames,
                customerOrders = cachedOrders,
                onAddNewProduct = { brand, model, style, price, material, desc, imageRes ->
                  viewModel.addNewSellerProduct(brand, model, style, price, material, desc, imageRes)
                },
                onOpenRoleSwitcher = { viewModel.toggleUserRole() },
                onDeleteProduct = { viewModel.deleteSellerProduct(it) }
              )
            }
          }
        }
      }

      // Dialog 1: Login & Authentication System Dialog
      if (showLoginDialog) {
        VisionAuthDialog(
          currentLanguage = currentLanguage,
          userProfile = userProfile,
          onLogin = { id, pass, role ->
            viewModel.login(id, pass, role)
          },
          onRegister = { name, phone, email, pass, wilaya, role ->
            viewModel.register(name, phone, email, pass, wilaya, role)
          },
          onLogout = { viewModel.logout() },
          onDismiss = { viewModel.closeLoginDialog() }
        )
      }

      // Dialog 1.5: Notifications & Alerts Dialog
      if (showNotificationsSheet) {
        NotificationsDialog(
          currentLanguage = currentLanguage,
          onDismiss = { viewModel.toggleNotificationsSheet() }
        )
      }

      // Dialog 2: Prescription Media Picker Modal (Camera, Gallery, Sample)
      if (showImagePickerModal) {
        PrescriptionSourcePickerModal(
          currentLanguage = currentLanguage,
          onImagePicked = { uri, resId, name ->
            viewModel.onPrescriptionImagePicked(uri, resId, name)
          },
          onDismiss = { viewModel.closePrescriptionPicker() }
        )
      }

      // Dialog 2.5: Interactive Prescription Preview Modal (Diopters & verification)
      if (showPrescriptionPreviewModal) {
        InteractivePrescriptionPreviewModal(
          currentLanguage = currentLanguage,
          prescriptionData = prescriptionData,
          onChangeImageClick = {
            viewModel.closePrescriptionPreview()
            viewModel.openPrescriptionPicker()
          },
          onUpdateDiopters = { rSph, lSph, rCyl, lCyl, rAxis, lAxis, pd ->
            viewModel.updatePrescriptionDiopters(rSph, lSph, rCyl, lCyl, rAxis, lAxis, pd)
          },
          onConfirmAndProceed = {
            viewModel.confirmPrescriptionAndProceed {
              viewModel.setTab(1) // Move to order flow (choose lenses and check quotes)
            }
          },
          onDismiss = { viewModel.closePrescriptionPreview() }
        )
      }

      // Dialog 3: Official Optical PDF Receipt / Devis Dialog
      if (showPdfPreviewDialog) {
        val currentQuote = viewModel.quotes.firstOrNull { it.storeId == selectedQuoteStoreId }
          ?: viewModel.quotes.first()

        PdfReceiptDialog(
          patientName = patientName,
          patientPhone = patientPhone,
          wilaya = patientWilaya,
          selectedFrame = selectedFrame,
          lensCategory = selectedLensCategory,
          lensIndex = selectedLensIndex,
          quote = currentQuote,
          sphereR = sphereRight,
          sphereL = sphereLeft,
          cylinderR = cylinderRight,
          cylinderL = cylinderLeft,
          axisR = axisRight,
          axisL = axisLeft,
          currentLanguage = currentLanguage,
          onDismiss = { viewModel.closePdfPreview() }
        )
      }

      // Dialog 4: Virtual Try-On AR Dialog
      if (showVirtualTryOn) {
        VirtualTryOnDialog(
          frames = allFrames,
          currentLanguage = currentLanguage,
          onDismiss = { viewModel.closeVirtualTryOn() },
          onSelectFrame = { frame ->
            viewModel.selectFrame(frame)
            viewModel.setTab(1)
          }
        )
      }

      // Dialog 5: Optician Appointment Booking Dialog
      activeAppointmentStore?.let { store ->
        AppointmentDialog(
          store = store,
          currentLanguage = currentLanguage,
          onDismiss = { viewModel.closeAppointmentDialog() },
          onConfirm = { name, phone, date, time, service ->
            viewModel.confirmAppointment(store, name, phone, date, time, service) {
              viewModel.setTab(3) // View booked appointment in appointments tab
            }
          }
        )
      }
    }
  }
}
