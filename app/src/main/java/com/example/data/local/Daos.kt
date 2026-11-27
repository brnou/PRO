package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
  @Query("SELECT * FROM cached_orders ORDER BY createdAt DESC")
  fun getAllOrders(): Flow<List<OrderEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertOrder(order: OrderEntity)

  @Query("DELETE FROM cached_orders WHERE id = :orderId")
  suspend fun deleteOrder(orderId: String)
}

@Dao
interface AppointmentDao {
  @Query("SELECT * FROM appointments ORDER BY createdAt DESC")
  fun getAllAppointments(): Flow<List<AppointmentEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertAppointment(appointment: AppointmentEntity)

  @Query("DELETE FROM appointments WHERE id = :id")
  suspend fun deleteAppointment(id: String)
}
