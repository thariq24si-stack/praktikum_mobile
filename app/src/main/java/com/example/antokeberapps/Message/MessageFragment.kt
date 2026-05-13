package com.example.antokeberapps.Message

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import android.widget.ListView
import com.example.antokeberapps.R
import com.example.spsapps.Message.MessageAdapter

class MessageFragment : Fragment() {

    private lateinit var listMessageItems: ListView

    private val messageList = listOf(
        MessageModel("Alya", "Halo! Apa kabar?", "https://randomuser.me/api/portraits/women/20.jpg"),
        MessageModel("Budi", "Sudah makan?", "https://randomuser.me/api/portraits/men/33.jpg"),
        MessageModel("Citra", "Jangan lupa tugasnya ya!", "https://randomuser.me/api/portraits/women/12.jpg"),
        MessageModel("Dika", "Besok kita rapat jam 9", "https://randomuser.me/api/portraits/men/32.jpg"),
        MessageModel("Eka", "Nice job kemarin!", "https://randomuser.me/api/portraits/men/35.jpg"),
        MessageModel("Fajar", "Lagi ngapain?", "https://randomuser.me/api/portraits/men/10.jpg"),
        MessageModel("Gita", "Boleh minta tolong?", "https://randomuser.me/api/portraits/women/13.jpg"),
        MessageModel("Hana", "Lihat email ya", "https://randomuser.me/api/portraits/women/30.jpg"),
        MessageModel("Irfan", "Oke noted", "https://randomuser.me/api/portraits/men/32.jpg"),
        MessageModel("Joko", "Sampai jumpa besok", "https://randomuser.me/api/portraits/women/16.jpg")
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {



        val view = inflater.inflate(
            R.layout.fragment_message,
            container,
            false
        )

        val toolbar = view.findViewById<Toolbar>(R.id.toolbar)
        toolbar.title = "Message Fragment"

        listMessageItems =
            view.findViewById(R.id.listMessageItems)

        val adapter = MessageAdapter(
            requireContext(),
            messageList
        )

        listMessageItems.adapter = adapter

        return view
    }
}