package com.jenugumpu.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface HarvestDao {
    @Insert
    suspend fun insertHarvest(harvest: HarvestEntity)

    @Query("SELECT * FROM harvest_log")
    suspend fun getAllHarvests(): List<HarvestEntity>

    @Query("SELECT * FROM harvest_log WHERE isSynced = 0")
    suspend fun getUnsyncedHarvests(): List<HarvestEntity>

    @Update
    suspend fun updateHarvest(harvest: HarvestEntity)
}
