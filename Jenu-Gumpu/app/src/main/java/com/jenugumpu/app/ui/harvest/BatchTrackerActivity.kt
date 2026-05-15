package com.jenugumpu.app.ui.harvest

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jenugumpu.app.data.HarvestRepository
import com.jenugumpu.app.data.local.AppDatabase
import com.jenugumpu.app.databinding.ActivityBatchTrackerBinding
import kotlinx.coroutines.launch

class BatchTrackerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBatchTrackerBinding
    private lateinit var repository: HarvestRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBatchTrackerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dao = AppDatabase.getDatabase(applicationContext).harvestDao()
        repository = HarvestRepository(dao)

        lifecycleScope.launch {
            val list = repository.getAllHarvests()
            val textBuilder = StringBuilder()
            for (h in list) {
                textBuilder.append("Batch ID: ${h.batchId}\n")
                textBuilder.append("Date: ${h.date}\n")
                textBuilder.append("Source: ${h.floralSource}\n")
                textBuilder.append("Qty: ${h.quantity} KG\n")
                textBuilder.append("----------------------------\n")
            }
            if(list.isEmpty()){
                textBuilder.append("No batches recorded yet.")
            }
            binding.tvBatchList.text = textBuilder.toString()
        }
    }
}
