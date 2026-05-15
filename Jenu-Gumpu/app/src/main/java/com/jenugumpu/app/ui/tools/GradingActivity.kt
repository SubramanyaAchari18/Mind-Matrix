package com.jenugumpu.app.ui.tools

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jenugumpu.app.databinding.ActivityGradingBinding

class GradingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGradingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGradingBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
