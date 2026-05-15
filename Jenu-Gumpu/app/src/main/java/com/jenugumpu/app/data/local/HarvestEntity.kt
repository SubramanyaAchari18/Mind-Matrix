package com.jenugumpu.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "harvest_log")
data class HarvestEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val batchId: String,
    val date: String,
    val location: String,
    val quantity: Double,
    val floralSource: String,
    val isSynced: Boolean = false
)
