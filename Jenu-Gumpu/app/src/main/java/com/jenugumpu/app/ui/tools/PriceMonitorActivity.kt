package com.jenugumpu.app.ui.tools

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jenugumpu.app.databinding.ActivityPriceMonitorBinding

class PriceMonitorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPriceMonitorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPriceMonitorBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
