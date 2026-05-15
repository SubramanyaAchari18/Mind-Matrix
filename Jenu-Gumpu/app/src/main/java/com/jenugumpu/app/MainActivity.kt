package com.jenugumpu.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jenugumpu.app.databinding.ActivityMainBinding
import com.jenugumpu.app.ui.auth.LoginActivity
import com.jenugumpu.app.ui.harvest.HarvestLogActivity
import com.jenugumpu.app.ui.tools.GradingActivity
import com.jenugumpu.app.ui.tools.PriceMonitorActivity
import com.jenugumpu.app.ui.tools.ProfitCalculatorActivity
import com.jenugumpu.app.ui.harvest.BatchTrackerActivity
import com.jenugumpu.app.ui.tools.StockViewActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnHarvestLog.setOnClickListener {
            startActivity(Intent(this, HarvestLogActivity::class.java))
        }
        binding.btnGradingTool.setOnClickListener {
            startActivity(Intent(this, GradingActivity::class.java))
        }
        binding.btnPriceMonitor.setOnClickListener {
            startActivity(Intent(this, PriceMonitorActivity::class.java))
        }
        binding.btnStockView.setOnClickListener {
            startActivity(Intent(this, StockViewActivity::class.java))
        }
        binding.btnProfitCalculator.setOnClickListener {
            startActivity(Intent(this, ProfitCalculatorActivity::class.java))
        }
        binding.btnBatchTracker.setOnClickListener {
            startActivity(Intent(this, BatchTrackerActivity::class.java))
        }
    }
}
