package com.example.ruangbaca

import android.app.AlertDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class HapusMateriActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hapus_materi)

        val listView = findViewById<ListView>(R.id.listHapus)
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
                            "${materi.judul} (${materi.jenjang})"
                        )
                    }
                }

                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
            }
        })

        listView.setOnItemClickListener { _, _, position, _ ->

            AlertDialog.Builder(this)
                .setTitle("Hapus Materi")
                .setMessage("Yakin ingin menghapus materi ini?")
                .setPositiveButton("Ya") { _, _ ->

                    val materi = listMateri[position]

                    ref.child(materi.id)
                        .removeValue()
                        .addOnSuccessListener {

                            Toast.makeText(
                                this,
                                "Materi berhasil dihapus",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                }
                .setNegativeButton("Tidak", null)
                .show()
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }
}