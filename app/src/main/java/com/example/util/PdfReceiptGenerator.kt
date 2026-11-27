package com.example.util

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.core.content.FileProvider
import com.example.data.model.FrameDeal
import com.example.data.model.LensCategory
import com.example.data.model.LensIndex
import com.example.data.model.PartnerPriceQuote
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PdfReceiptGenerator {

  /**
   * Generates a formal, printable Algerian Optical Devis & Prescription PDF.
   * Conforms to standard A4 dimensions (595 x 842 points).
   */
  fun generateReceiptPdf(
    context: Context,
    patientName: String,
    patientPhone: String,
    patientWilaya: String,
    selectedFrame: FrameDeal,
    lensCategory: LensCategory,
    lensIndex: LensIndex,
    quote: PartnerPriceQuote,
    sphereR: String,
    sphereL: String,
    cylinderR: String,
    cylinderL: String,
    axisR: String,
    axisL: String
  ): File? {
    try {
      val document = PdfDocument()
      val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
      val page = document.startPage(pageInfo)
      val canvas = page.canvas

      val paint = Paint().apply { isAntiAlias = true }
      val textPaint = Paint().apply {
        isAntiAlias = true
        color = Color.rgb(15, 23, 42) // Slate 900
      }

      // Background Paper
      paint.color = Color.WHITE
      canvas.drawRect(0f, 0f, 595f, 842f, paint)

      // Outer Decorative Border
      paint.color = Color.rgb(226, 232, 240) // Slate 200
      paint.style = Paint.Style.STROKE
      paint.strokeWidth = 1.5f
      canvas.drawRoundRect(RectF(24f, 24f, 571f, 818f), 12f, 12f, paint)

      // Header Banner Background
      paint.style = Paint.Style.FILL
      paint.color = Color.rgb(248, 250, 252) // Slate 50
      canvas.drawRoundRect(RectF(34f, 34f, 561f, 110f), 8f, 8f, paint)

      // Header National Texts
      textPaint.textAlign = Paint.Align.CENTER
      textPaint.textSize = 9f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(71, 85, 105)
      canvas.drawText("RÉPUBLIQUE ALGÉRIENNE DÉMOCRATIQUE ET POPULAIRE", 297f, 52f, textPaint)

      textPaint.textSize = 8f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
      textPaint.color = Color.rgb(100, 116, 139)
      canvas.drawText("MINISTÈRE DE LA SANTÉ • RÉSEAU NATIONAL OPTOMÉTRIE CHIFA / CNAS", 297f, 66f, textPaint)

      // Document Title
      textPaint.textSize = 14f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(10, 132, 255) // Tech Blue
      canvas.drawText("DEVIS ESTIMATIF ET ORDONNANCE OPTIQUE MÉDICALE", 297f, 88f, textPaint)

      textPaint.textSize = 8.5f
      textPaint.typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
      textPaint.color = Color.rgb(100, 116, 139)
      val dateStr = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
      canvas.drawText("RÉFÉRENCE : VC-ALG-2026-8842  •  ÉMIS LE : $dateStr", 297f, 102f, textPaint)

      // Divider
      paint.color = Color.rgb(203, 213, 225)
      paint.strokeWidth = 1f
      canvas.drawLine(34f, 124f, 561f, 124f, paint)

      // Left Column: Patient Info
      textPaint.textAlign = Paint.Align.LEFT
      textPaint.textSize = 10f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(15, 23, 42)
      canvas.drawText("INFORMATIONS DU PATIENT", 40f, 142f, textPaint)

      textPaint.textSize = 9.5f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
      textPaint.color = Color.rgb(51, 65, 85)
      val pName = if (patientName.isNotBlank()) patientName else "Amine Belmokhtar"
      val pPhone = if (patientPhone.isNotBlank()) patientPhone else "0661 24 88 90"
      val pWilaya = if (patientWilaya.isNotBlank()) patientWilaya else "23 - Annaba"
      canvas.drawText("Nom & Prénom : $pName", 40f, 158f, textPaint)
      canvas.drawText("Téléphone : $pPhone", 40f, 172f, textPaint)
      canvas.drawText("Wilaya de Résidence : $pWilaya", 40f, 186f, textPaint)
      canvas.drawText("Couverture : Assuré Social CNAS / CASNOS (Carte Chifa)", 40f, 200f, textPaint)

      // Right Column: Partner Optician Store Info
      canvas.drawText("OPTICIEN PARTENAIRE AGRÉÉ", 310f, 142f, textPaint.apply {
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        color = Color.rgb(15, 23, 42)
      })
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
      textPaint.color = Color.rgb(51, 65, 85)
      canvas.drawText("Établissement : ${quote.storeName}", 310f, 158f, textPaint)
      canvas.drawText("Localisation : ${quote.location}", 310f, 172f, textPaint)
      canvas.drawText("Agrément Ministère : MSPRH / CONV-CHIFA-2026-N12", 310f, 186f, textPaint)

      textPaint.color = Color.rgb(22, 163, 74) // Green
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      canvas.drawText("✓ Tiers-Payant CHIFA Activé", 310f, 200f, textPaint)

      // Section 1: Prescription Diopters Box
      val diopterBox = RectF(34f, 218f, 561f, 305f)
      paint.style = Paint.Style.FILL
      paint.color = Color.rgb(241, 245, 249) // Slate 100
      canvas.drawRoundRect(diopterBox, 8f, 8f, paint)

      paint.style = Paint.Style.STROKE
      paint.color = Color.rgb(203, 213, 225)
      canvas.drawRoundRect(diopterBox, 8f, 8f, paint)

      textPaint.color = Color.rgb(15, 23, 42)
      textPaint.textSize = 10f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      canvas.drawText("MESURES DE CORRECTION OPTOMÉTRIQUE (ORDONNANCE)", 46f, 236f, textPaint)

      // Diopter Table Header
      textPaint.textSize = 9f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(71, 85, 105)
      canvas.drawText("Oeil", 55f, 256f, textPaint)
      canvas.drawText("Sphère (Sph)", 140f, 256f, textPaint)
      canvas.drawText("Cylindre (Cyl)", 240f, 256f, textPaint)
      canvas.drawText("Axe (°)", 340f, 256f, textPaint)
      canvas.drawText("Écart Pupillaire (EP)", 440f, 256f, textPaint)

      // OD row
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
      textPaint.color = Color.rgb(15, 23, 42)
      canvas.drawText("OD (Droit)", 55f, 274f, textPaint)
      canvas.drawText(sphereR, 140f, 274f, textPaint)
      canvas.drawText(cylinderR, 240f, 274f, textPaint)
      canvas.drawText(axisR, 340f, 274f, textPaint)
      canvas.drawText("63 mm (31.5 / 31.5)", 440f, 274f, textPaint)

      // OG row
      canvas.drawText("OG (Gauche)", 55f, 292f, textPaint)
      canvas.drawText(sphereL, 140f, 292f, textPaint)
      canvas.drawText(cylinderL, 240f, 292f, textPaint)
      canvas.drawText(axisL, 340f, 292f, textPaint)
      canvas.drawText("Standard", 440f, 292f, textPaint)

      // Section 2: Devis / Products & Services Breakdown
      textPaint.textSize = 11f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(15, 23, 42)
      canvas.drawText("DÉTAIL DU DEVIS & PRESTATIONS OPTIQUES", 40f, 335f, textPaint)

      // Table Header Row
      paint.style = Paint.Style.FILL
      paint.color = Color.rgb(241, 245, 249)
      canvas.drawRoundRect(RectF(34f, 346f, 561f, 370f), 4f, 4f, paint)

      textPaint.textSize = 9.5f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(51, 65, 85)
      canvas.drawText("Désignation de l'Article / Prestation", 46f, 362f, textPaint)
      textPaint.textAlign = Paint.Align.RIGHT
      canvas.drawText("Montant (DZD / DA)", 549f, 362f, textPaint)

      // Row 1: Monture
      textPaint.textAlign = Paint.Align.LEFT
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(15, 23, 42)
      canvas.drawText("1. Monture : ${selectedFrame.brand} - ${selectedFrame.modelName}", 46f, 390f, textPaint)
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
      textPaint.color = Color.rgb(100, 116, 139)
      canvas.drawText("Matière : ${selectedFrame.material} • Style : ${selectedFrame.style}", 56f, 404f, textPaint)
      textPaint.textAlign = Paint.Align.RIGHT
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(15, 23, 42)
      canvas.drawText("${selectedFrame.priceDzd} DA", 549f, 390f, textPaint)

      // Line
      paint.color = Color.rgb(241, 245, 249)
      canvas.drawLine(34f, 416f, 561f, 416f, paint)

      // Row 2: Verres
      textPaint.textAlign = Paint.Align.LEFT
      canvas.drawText("2. Verres Médicaux : ${lensCategory.labelFr} (${lensIndex.labelFr})", 46f, 436f, textPaint)
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
      textPaint.color = Color.rgb(100, 116, 139)
      canvas.drawText("Traitement Anti-reflets multicouches & Protection Anti-Lumière Bleue", 56f, 450f, textPaint)
      textPaint.textAlign = Paint.Align.RIGHT
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(15, 23, 42)
      canvas.drawText("${quote.lensPriceDzd} DA", 549f, 436f, textPaint)

      // Line
      canvas.drawLine(34f, 462f, 561f, 462f, paint)

      // Row 3: Montage & Centrage Optique (Offert)
      textPaint.textAlign = Paint.Align.LEFT
      canvas.drawText("3. Montage, Centrage Pupillaire & Ajustage en Atelier", 46f, 482f, textPaint)
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
      canvas.drawText("Pris en charge par l'opticien partenaire Vision Connect", 56f, 496f, textPaint)
      textPaint.textAlign = Paint.Align.RIGHT
      textPaint.color = Color.rgb(22, 163, 74)
      canvas.drawText("INCLUS (0 DA)", 549f, 482f, textPaint)

      // Remise Partenaire
      var curY = 515f
      if (quote.discountDzd > 0) {
        textPaint.textAlign = Paint.Align.LEFT
        textPaint.color = Color.rgb(10, 132, 255)
        canvas.drawText("Remise Partenaire Vision Connect :", 46f, curY, textPaint)
        textPaint.textAlign = Paint.Align.RIGHT
        canvas.drawText("-${quote.discountDzd} DA", 549f, curY, textPaint)
        curY += 20f
      }

      // Estimation Chifa
      if (quote.acceptsChifa) {
        textPaint.textAlign = Paint.Align.LEFT
        textPaint.color = Color.rgb(22, 163, 74)
        canvas.drawText("Estimation Prise en Charge Chifa (CNAS / Tiers-Payant) :", 46f, curY, textPaint)
        textPaint.textAlign = Paint.Align.RIGHT
        canvas.drawText("-${quote.chifaRefundEstimateDzd} DA", 549f, curY, textPaint)
        curY += 24f
      } else {
        curY += 10f
      }

      // Total Box
      paint.color = Color.rgb(248, 250, 252)
      paint.style = Paint.Style.FILL
      canvas.drawRoundRect(RectF(34f, curY, 561f, curY + 44f), 8f, 8f, paint)

      paint.color = Color.rgb(10, 132, 255)
      paint.style = Paint.Style.STROKE
      paint.strokeWidth = 1.5f
      canvas.drawRoundRect(RectF(34f, curY, 561f, curY + 44f), 8f, 8f, paint)

      textPaint.textAlign = Paint.Align.LEFT
      textPaint.textSize = 12f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(15, 23, 42)
      canvas.drawText("MONTANT TOTAL NET À RÉGLER :", 46f, curY + 27f, textPaint)

      textPaint.textAlign = Paint.Align.RIGHT
      textPaint.textSize = 16f
      textPaint.color = Color.rgb(10, 132, 255)
      canvas.drawText("${quote.totalPriceDzd} DA", 549f, curY + 28f, textPaint)

      curY += 60f

      // Stamp & Signatures Box
      val stampBox = RectF(34f, curY, 561f, curY + 110f)
      paint.style = Paint.Style.STROKE
      paint.color = Color.rgb(226, 232, 240)
      canvas.drawRoundRect(stampBox, 8f, 8f, paint)

      textPaint.textAlign = Paint.Align.LEFT
      textPaint.textSize = 8.5f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(100, 116, 139)
      canvas.drawText("SIGNATURE DU BÉNÉFICIAIRE / PATIENT", 50f, curY + 20f, textPaint)
      canvas.drawText("Lu et approuvé", 50f, curY + 95f, textPaint.apply {
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.ITALIC)
      })

      // Optician Cachet on the right
      val cachetRect = RectF(340f, curY + 12f, 545f, curY + 98f)
      paint.style = Paint.Style.STROKE
      paint.color = Color.rgb(10, 132, 255)
      paint.strokeWidth = 1.5f
      canvas.drawRoundRect(cachetRect, 6f, 6f, paint)

      textPaint.textAlign = Paint.Align.CENTER
      textPaint.textSize = 8f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
      textPaint.color = Color.rgb(10, 132, 255)
      canvas.drawText("CACHET ET SIGNATURE DE L'OPTICIEN", 442f, curY + 30f, textPaint)

      textPaint.textSize = 9.5f
      textPaint.color = Color.rgb(15, 23, 42)
      canvas.drawText(quote.storeName, 442f, curY + 48f, textPaint)

      textPaint.textSize = 7.5f
      textPaint.color = Color.rgb(100, 116, 139)
      canvas.drawText("Opticien Lunetier Agréé • Annaba", 442f, curY + 64f, textPaint)
      textPaint.color = Color.rgb(22, 163, 74)
      canvas.drawText("CONVENTIONNÉ CHIFA / CNAS ✓", 442f, curY + 80f, textPaint)

      // Barcode & Legal Footer
      val footerY = 780f
      textPaint.textAlign = Paint.Align.CENTER
      textPaint.textSize = 14f
      textPaint.typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
      textPaint.letterSpacing = 0.2f
      textPaint.color = Color.rgb(51, 65, 85)
      canvas.drawText("||||| |||| || |||||| ||||| |||||||", 297f, footerY, textPaint)

      textPaint.letterSpacing = 0f
      textPaint.textSize = 7.5f
      textPaint.typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
      textPaint.color = Color.rgb(148, 163, 184)
      canvas.drawText("Ce document officiel fait foi de devis légal auprès des organismes sociaux algériens (CNAS, CASNOS, Mutuelles).", 297f, footerY + 16f, textPaint)
      canvas.drawText("Généré via la plateforme Vision Connect Algérie • www.visionconnect.dz", 297f, footerY + 28f, textPaint)

      document.finishPage(page)

      // Save document to file
      val fileName = "Vision_Connect_Devis_${System.currentTimeMillis()}.pdf"
      val outputDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) ?: context.filesDir
      val pdfFile = File(outputDir, fileName)

      val fileOutputStream = FileOutputStream(pdfFile)
      document.writeTo(fileOutputStream)
      fileOutputStream.flush()
      fileOutputStream.close()
      document.close()

      // Also copy to public Downloads folder if Android 10+ (Q) using MediaStore
      saveToPublicDownloads(context, pdfFile, fileName)

      return pdfFile
    } catch (e: Exception) {
      e.printStackTrace()
      return null
    }
  }

  private fun saveToPublicDownloads(context: Context, srcFile: File, fileName: String) {
    try {
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        val contentValues = ContentValues().apply {
          put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
          put(MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
          put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/VisionConnect")
        }
        val resolver = context.contentResolver
        val uri: Uri? = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
        if (uri != null) {
          resolver.openOutputStream(uri)?.use { out: OutputStream ->
            srcFile.inputStream().use { input ->
              input.copyTo(out)
            }
          }
        }
      }
    } catch (ignored: Exception) {
      // Ignored if direct copy fails; srcFile remains valid in externalFilesDir
    }
  }

  fun openPdf(context: Context, file: File) {
    try {
      val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
      val intent = Intent(Intent.ACTION_VIEW).apply {
        setDataAndType(uri, "application/pdf")
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
      }
      context.startActivity(intent)
    } catch (e: Exception) {
      // If no default PDF viewer installed, fallback to share chooser
      sharePdf(context, file, "Vision Connect Devis")
    }
  }

  fun sharePdf(context: Context, file: File, title: String = "Devis & Ordonnance Vision Connect") {
    try {
      val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
      val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "application/pdf"
        putExtra(Intent.EXTRA_STREAM, uri)
        putExtra(Intent.EXTRA_SUBJECT, title)
        putExtra(
          Intent.EXTRA_TEXT,
          "Voici le Devis & Ordonnance Optique officiel Vision Connect (RÉF: VC-ALG-2026-8842)."
        )
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
      }
      val chooser = Intent.createChooser(shareIntent, "Partager le PDF via...").apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
      }
      context.startActivity(chooser)
    } catch (e: Exception) {
      Toast.makeText(context, "Erreur de partage: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
    }
  }
}
