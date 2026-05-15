package com.jenugumpu.app.ui.tools

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jenugumpu.app.data.HarvestRepository
import com.jenugumpu.app.data.local.AppDatabase
import com.jenugumpu.app.databinding.ActivityStockViewBinding
import kotlinx.coroutines.launch

class StockViewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStockViewBinding
    private lateinit var repository: HarvestRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStockViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dao = AppDatabase.getDatabase(applicationContext).harvestDao()
        repository = HarvestRepository(dao)

        lifecycleScope.launch {
            val list = repository.getAllHarvests()
            var total = 0.0
            for (h in list) {
                total += h.quantity
            }
            binding.tvTotalStock.text = "Total Community Stock:\n\n$total KG"
        }
    }
}
