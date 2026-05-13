package com.example.antokeberapps.More

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import com.example.antokeberapps.R

class MoreFragment : Fragment() {

    private lateinit var listViewItems: ListView

    private val dataListWithDesc = listOf(

        mapOf(
            "title" to "Kotlin",
            "desc" to "Bahasa Android modern"
        ),

        mapOf(
            "title" to "Java",
            "desc" to "Bahasa OOP populer"
        ),

        mapOf(
            "title" to "Python",
            "desc" to "Bahasa serbaguna"
        ),

        mapOf(
            "title" to "Dart",
            "desc" to "Bahasa Flutter"
        ),

        mapOf(
            "title" to "JavaScript",
            "desc" to "Bahasa Web"
        )

    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_more,
            container,
            false
        )

        val toolbar = view.findViewById<Toolbar>(R.id.toolbar)
        toolbar.title = "Simple Adapter"

        listViewItems = view.findViewById(R.id.listViewItems)

        val adapter = SimpleAdapter(
            requireContext(),
            dataListWithDesc,
            android.R.layout.simple_list_item_2,
            arrayOf("title", "desc"),
            intArrayOf(android.R.id.text1, android.R.id.text2)
        )

        listViewItems.adapter = adapter

        listViewItems.setOnItemClickListener { _, _, position, _ ->

            val selectedItem =
                dataListWithDesc[position]["title"]

            Toast.makeText(
                requireContext(),
                "Kamu memilih: $selectedItem",
                Toast.LENGTH_SHORT
            ).show()
        }

        return view
    }
}