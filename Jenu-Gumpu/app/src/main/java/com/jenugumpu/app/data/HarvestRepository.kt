package com.jenugumpu.app.data

import com.google.firebase.firestore.FirebaseFirestore
import com.jenugumpu.app.data.local.HarvestDao
import com.jenugumpu.app.data.local.HarvestEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HarvestRepository(private val dao: HarvestDao) {
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun insertHarvest(harvest: HarvestEntity) {
        dao.insertHarvest(harvest)
        syncLocalToRemote()
    }

    suspend fun getAllHarvests(): List<HarvestEntity> {
        return dao.getAllHarvests()
    }

    fun syncLocalToRemote() {
        CoroutineScope(Dispatchers.IO).launch {
            val unsynced = dao.getUnsyncedHarvests()
            for (harvest in unsynced) {
                val data = hashMapOf(
                    "batchId" to harvest.batchId,
                    "date" to harvest.date,
                    "location" to harvest.location,
                    "quantity" to harvest.quantity,
                    "floralSource" to harvest.floralSource
                )
                firestore.collection("harvests").document(harvest.batchId).set(data)
                    .addOnSuccessListener {
                        CoroutineScope(Dispatchers.IO).launch {
                            dao.updateHarvest(harvest.copy(isSynced = true))
                        }
                    }
            }
        }
    }
}
