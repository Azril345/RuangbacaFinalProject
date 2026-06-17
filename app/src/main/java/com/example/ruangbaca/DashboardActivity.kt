package com.example.ruangbaca

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitty_dashboard)

        val btnSD = findViewById<Button>(R.id.btnSD)
        val btnSMP = findViewById<Button>(R.id.btnSMP)
        val btnSMA = findViewById<Button>(R.id.btnSMA)
        val btnTambah = findViewById<Button>(R.id.btnTambah)
        val btnHapus = findViewById<Button>(R.id.btnHapus)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)

        btnTambah.setOnClickListener {
            startActivity(
                Intent(this, TambahMateriActivity::class.java)
            )
        }

        btnHapus.setOnClickListener {
            startActivity(
                Intent(this, HapusMateriActivity::class.java)
            )
        }

        btnUpdate.setOnClickListener {
            startActivity(
                Intent(this, ListMateriEditActivity::class.java)
            )
        }
        btnSD.setOnClickListener {

            val intent =
                Intent(this, ListMateriActivity::class.java)

            intent.putExtra("jenjang", "SD")

            startActivity(intent)
        }

        btnSMP.setOnClickListener {

            val intent =
                Intent(this, ListMateriActivity::class.java)

            intent.putExtra("jenjang", "SMP")

            startActivity(intent)
        }

        btnSMA.setOnClickListener {

            val intent =
                Intent(this, ListMateriActivity::class.java)

            intent.putExtra("jenjang", "SMA")

            startActivity(intent)
        }
    }
}