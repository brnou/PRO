package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cached_orders")
data class OrderEntity(
  @PrimaryKey
  val id: String,
  val patientName: String,
  val patientPhone: String,
  val wilaya: String,
  val frameBrand: String,
  val frameModel: String,
  val lensType: String,
  val lensIndex: String,
  val selectedOptician: String,
  val totalPriceDzd: Int,
  val hasPrescriptionPhoto: Boolean,
  val rightSphere: String,
  val leftSphere: String,
  val status: String,
  val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "appointments")
data class AppointmentEntity(
  @PrimaryKey
  val id: String,
  val storeName: String,
  val storeAddress: String,
  val patientName: String,
  val patientPhone: String,
  val dateString: String,
  val timeSlot: String,
  val serviceType: String,
  val createdAt: Long = System.currentTimeMillis()
)
