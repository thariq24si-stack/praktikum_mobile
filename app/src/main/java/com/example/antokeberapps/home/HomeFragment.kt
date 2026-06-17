package com.example.antokeberapps.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.fragment.app.Fragment
import com.example.antokeberapps.AuthActivity
import com.example.antokeberapps.databinding.FragmentHomeBinding
import com.example.antokeberapps.home.pertemuan_10.TenthActivity
import com.example.antokeberapps.home.pertemuan_13.ThirteenthActivity
import com.example.antokeberapps.home.pertemuan_2.SecondActivity
import com.example.antokeberapps.home.pertemuan_2.pertemuan_7.SeventhActivity
import com.example.antokeberapps.home.pertemuan_3.ThrdActivity
import com.example.antokeberapps.home.pertemuan_4.FourthActivity
import com.example.antokeberapps.home.pertemuan_5.FifthActivity
import com.example.antokeberapps.home.pertemuan_9.NinthActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as AppCompatActivity)
            .setSupportActionBar(binding.toolbar)

        (requireActivity() as AppCompatActivity)
            .supportActionBar?.title = "Home"

        binding.btn2.setOnClickListener {
            val intent = Intent(requireContext(), SecondActivity::class.java)
            intent.putExtra("judul", "Pertemuan 2")
            intent.putExtra(
                "description",
                "Deskripsi materi yang dibahas saat Pertemuan 2"
            )
            startActivity(intent)
        }

        binding.btn3.setOnClickListener {
            startActivity(
                Intent(requireContext(), ThrdActivity::class.java)
            )
        }

        binding.btn4.setOnClickListener {
            val intent = Intent(requireContext(), FourthActivity::class.java)
            intent.putExtra("name", "Politeknik Caltex Riau")
            intent.putExtra("from", "Rumbai")
            intent.putExtra("age", 25)
            startActivity(intent)
        }

        binding.btn5.setOnClickListener {
            startActivity(
                Intent(requireContext(), FifthActivity::class.java)
            )
        }

        binding.buttonseventh.setOnClickListener {
            startActivity(
                Intent(requireContext(), SeventhActivity::class.java)
            )
        }

        binding.btn9.setOnClickListener {
            startActivity(
                Intent(requireContext(), NinthActivity::class.java)
            )
        }

        binding.btn10.setOnClickListener {
            startActivity(
                Intent(requireContext(), TenthActivity::class.java)
            )
        }

        // Pertemuan 13
        binding.btn13.setOnClickListener {
            startActivity(
                Intent(requireContext(), ThirteenthActivity::class.java)
            )
        }

        binding.buttonlogout.setOnClickListener {

            val sharedPref =
                requireContext().getSharedPreferences(
                    "user_pref",
                    Context.MODE_PRIVATE
                )

            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Konfirmasi Logout")
                .setMessage("Apakah Anda yakin ingin logout?")
                .setPositiveButton("Ya") { dialog, _ ->
                    sharedPref.edit { clear() }

                    dialog.dismiss()

                    startActivity(
                        Intent(requireContext(), AuthActivity::class.java)
                    )

                    requireActivity().finish()
                }
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}