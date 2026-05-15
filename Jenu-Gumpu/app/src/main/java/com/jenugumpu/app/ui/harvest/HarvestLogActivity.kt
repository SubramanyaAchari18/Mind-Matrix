package com.jenugumpu.app.ui.harvest

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jenugumpu.app.data.HarvestRepository
import com.jenugumpu.app.data.local.AppDatabase
import com.jenugumpu.app.data.local.HarvestEntity
import com.jenugumpu.app.databinding.ActivityHarvestLogBinding
import kotlinx.coroutines.launch
import java.util.UUID

class HarvestLogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHarvestLogBinding
    private lateinit var repository: HarvestRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHarvestLogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dao = AppDatabase.getDatabase(applicationContext).harvestDao()
        repository = HarvestRepository(dao)

        binding.btnSave.setOnClickListener {
            val date = binding.etDate.text.toString()
            val location = binding.etLocation.text.toString()
            val qtyStr = binding.etQuantity.text.toString()
            val floralSource = binding.etFloralSource.text.toString()

            if (date.isNotEmpty() && location.isNotEmpty() && qtyStr.isNotEmpty() && floralSource.isNotEmpty()) {
                val qty = qtyStr.toDoubleOrNull() ?: 0.0
                val batchId = "BATCH-" + UUID.randomUUID().toString().substring(0, 8).uppercase()

                val harvest = HarvestEntity(
                    batchId = batchId,
                    date = date,
                    location = location,
                    quantity = qty,
                    floralSource = floralSource
                )

                lifecycleScope.launch {
                    repository.insertHarvest(harvest)
                    Toast.makeText(this@HarvestLogActivity, "Saved with Batch ID: $batchId", Toast.LENGTH_LONG).show()
                    finish()
                }
            } else {
                Toast.makeText(this, "Empty fields not allowed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
