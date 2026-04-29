package com.example.antokeberapps

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.antokeberapps.databinding.ActivityMainBinding
import com.example.antokeberapps.home.pertemuan_2.SecondActivity
import com.example.antokeberapps.home.pertemuan_2.pertemuan_3.ThrdActivity
import com.example.antokeberapps.home.pertemuan_2.pertemuan_4.FourthActivity
import com.example.antokeberapps.home.pertemuan_2.pertemuan_5.FifthActivity
import com.example.antokeberapps.home.pertemuan_2.pertemuan_7.SeventhActivity

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)

        binding.buttonlogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Konfirmasi Logout")
                .setMessage("Apakah kamu yakin ingin keluar?")
                .setPositiveButton("Ya") { dialog, _ ->
                    val editor = sharedPref.edit()
                    editor.clear()
                    editor.apply()

                    dialog.dismiss()

                    val intent = Intent(this, AuthActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Tidak") { dialog, _ -> dialog.dismiss() }
                .show()
        }

        binding.buttonseventh.setOnClickListener {
            val intent = Intent(this, SeventhActivity::class.java)
            startActivity(intent)

        }
        binding.btn2.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)

        }
        binding.btn3.setOnClickListener {
            val intent = Intent(this, ThrdActivity::class.java)
            startActivity(intent)

        }
        binding.btn4.setOnClickListener {
            val intent = Intent(this, FourthActivity::class.java)
            startActivity(intent)

        }
        binding.btn5.setOnClickListener {
            val intent = Intent(this, FifthActivity::class.java)
            startActivity(intent)

        }
//        binding.buttonlogout.setOnClickListener{
//            val intent = Intent(this, FourthActivity::class.java)
//            intent.putExtra("nama", "Politeknik Caltex Riau")
//            intent.putExtra("asal", "Rumbai")
//            intent.putExtra("umur", 25)

//            startActivity(intent)
//
//        }

    }
    }

