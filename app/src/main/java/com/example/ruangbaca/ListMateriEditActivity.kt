package com.example.ruangbaca

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class ListMateriEditActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_materi_edit)

        val listView = findViewById<ListView>(R.id.listEdit)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        val data = ArrayList<String>()
        val listMateri = ArrayList<Materi>()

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
                listMateri.clear()

                for (child in snapshot.children) {

                    val materi =
                        child.getValue(Materi::class.java)

                    if (materi != null) {

                        listMateri.add(materi)

                        data.add(
                            "Pelajaran : ${materi.pelajaran}\n" +
                                    "Judul Materi : ${materi.judul}\n\n" +
                                    "Ringkasan : ${materi.deskripsi}"
                        )
                    }
                }

                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
            }
        })

        listView.setOnItemClickListener { _, _, position, _ ->

            val materi = listMateri[position]

            val intent = Intent(
                this,
                EditMateriActivity::class.java
            )

            intent.putExtra("id", materi.id)
            intent.putExtra("pelajaran", materi.pelajaran)
            intent.putExtra("judul", materi.judul)
            intent.putExtra("deskripsi", materi.deskripsi)
            intent.putExtra("jenjang", materi.jenjang)

            startActivity(intent)
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }
}