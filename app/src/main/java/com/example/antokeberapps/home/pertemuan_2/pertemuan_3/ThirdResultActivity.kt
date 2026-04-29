package com.example.antokeberapps.home.pertemuan_2.pertemuan_3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.antokeberapps.databinding.ActivityThirdResultBinding
import com.example.antokeberapps.home.pertemuan_2.pertemuan_4.DashboardActivity

import kotlin.jvm.java

class ThirdResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityThirdResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityThirdResultBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.button2.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)

            finish()
        }
    }
}