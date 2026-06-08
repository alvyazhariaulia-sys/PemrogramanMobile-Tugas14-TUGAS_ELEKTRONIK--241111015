package com.utama.elektronikapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_detail)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvKategori = findViewById<TextView>(R.id.tvKategori)
        val tvStok = findViewById<TextView>(R.id.tvStok)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)
        val tvDeskripsi = findViewById<TextView>(R.id.tvDeskripsi)

        tvNama.text = intent.getStringExtra("nama")
        tvKategori.text = "Kategori : ${intent.getStringExtra("kategori")}"
        tvStok.text = "Stok : ${intent.getIntExtra("stok",0)}"
        tvHarga.text = "Harga : Rp ${intent.getIntExtra("harga",0)}"
        tvDeskripsi.text = "Deskripsi : ${intent.getStringExtra("deskripsi")}"
    }
}