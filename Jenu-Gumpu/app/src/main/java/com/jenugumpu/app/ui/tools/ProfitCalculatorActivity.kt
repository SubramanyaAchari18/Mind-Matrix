package com.jenugumpu.app.ui.tools

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jenugumpu.app.databinding.ActivityProfitCalculatorBinding

class ProfitCalculatorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfitCalculatorBinding

    // Example Fixed Retail Price
    private val RETAIL_PRICE_PER_KG = 600.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfitCalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculate.setOnClickListener {
            val qtyStr = binding.etQuantity.text.toString()
            val costStr = binding.etProcessingCost.text.toString()
            
            val qty = qtyStr.toDoubleOrNull() ?: 0.0
            val cost = costStr.toDoubleOrNull() ?: 0.0
            
            val grossRevenue = qty * RETAIL_PRICE_PER_KG
            val totalCost = qty * cost
            val netProfit = grossRevenue - totalCost
            
            binding.tvResult.text = "Gross Revenue: ₹$grossRevenue\nTotal Processing Cost: ₹$totalCost\n\nNet Earnings: ₹$netProfit"
        }
    }
}
