package com.example.ruangbaca

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class ListMateriActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_materi)

        val listView = findViewById<ListView>(R.id.listMateri)
        val tvJudul = findViewById<TextView>(R.id.tvTitle)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        val jenjang =
            intent.getStringExtra("jenjang") ?: ""

        tvJudul.text = "Materi $jenjang"

        val data = ArrayList<String>()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            data
        )

        listView.adapter = adapter

        val database = FirebaseDatabase.getInstance(
            "https://ruangbaca-5e5e5-default-rtdb.asia-southeast1.firebasedatabase.app"
        )

        val ref = database.getReference("materi")

        ref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                data.clear()

                for (child in snapshot.children) {

                    val materi =
                        child.getValue(Materi::class.java)

                    if (
                        materi != null &&
                        materi.jenjang == jenjang
                    ) {

                        data.add(
                            "Pelajaran : ${materi.pelajaran}" +
                                    "\nJudul Materi : ${materi.judul}" +
                                    "\n\nRingkasan : ${materi.deskripsi}"
                        )
                    }
                }

                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
            }
        })

        btnKembali.setOnClickListener {
            finish()
        }
    }
}