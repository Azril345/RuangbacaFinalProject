package com.example.ruangbaca

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import android.util.Log

class TambahMateriActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_materi)

        val etPelajaran = findViewById<EditText>(R.id.etPelajaran)
        val etJudul = findViewById<EditText>(R.id.etJudul)
        val etDeskripsi = findViewById<EditText>(R.id.etDeskripsi)
        val spinnerJenjang = findViewById<Spinner>(R.id.spinnerJenjang)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        val dataJenjang = arrayOf("SD", "SMP", "SMA")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            dataJenjang
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spinnerJenjang.adapter = adapter

        btnSimpan.setOnClickListener {

            val pelajaran = etPelajaran.text.toString().trim()
            val judul = etJudul.text.toString().trim()
            val deskripsi = etDeskripsi.text.toString().trim()
            val jenjang = spinnerJenjang.selectedItem.toString()

            if (pelajaran.isEmpty() ||
                judul.isEmpty() ||
                deskripsi.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Isi semua data",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val database = FirebaseDatabase.getInstance(
                "https://ruangbaca-5e5e5-default-rtdb.asia-southeast1.firebasedatabase.app"
            )
            val ref = database.getReference("materi")

            val id = ref.push().key!!

            val materi = Materi(
                id,
                pelajaran,
                judul,
                deskripsi,
                jenjang
            )

            ref.child(id).setValue(materi)
                .addOnSuccessListener {

                    Log.d("FIREBASE", "Data berhasil disimpan")

                    Toast.makeText(
                        this,
                        "Materi berhasil disimpan",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
                .addOnFailureListener { e ->

                    Log.e("FIREBASE", "Gagal", e)

                    Toast.makeText(
                        this,
                        e.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }
}