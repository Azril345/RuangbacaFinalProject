package com.example.ruangbaca

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class EditMateriActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_materi)

        val etJudul =
            findViewById<EditText>(R.id.etEditJudul)

        val etDeskripsi =
            findViewById<EditText>(R.id.etEditDeskripsi)

        val btnUpdate =
            findViewById<Button>(R.id.btnUpdate)

        val btnKembali =
            findViewById<Button>(R.id.btnKembali)

        val id =
            intent.getStringExtra("id") ?: ""

        val pelajaran =
            intent.getStringExtra("pelajaran") ?: ""

        val jenjang =
            intent.getStringExtra("jenjang") ?: ""

        etJudul.setText(
            intent.getStringExtra("judul")
        )

        etDeskripsi.setText(
            intent.getStringExtra("deskripsi")
        )

        btnUpdate.setOnClickListener {

            val database = FirebaseDatabase.getInstance(
                "https://ruangbaca-5e5e5-default-rtdb.asia-southeast1.firebasedatabase.app"
            )

            val ref = database.getReference("materi")

            val materiBaru = Materi(
                id,
                pelajaran,
                etJudul.text.toString().trim(),
                etDeskripsi.text.toString().trim(),
                jenjang
            )

            ref.child(id)
                .setValue(materiBaru)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Materi berhasil diupdate",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Gagal update materi",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }
}