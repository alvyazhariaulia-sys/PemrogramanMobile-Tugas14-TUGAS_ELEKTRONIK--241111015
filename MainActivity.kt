package com.utama.elektronikapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: BarangAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadData()
    }

    private fun loadData() {

        RetrofitClient.instance.getBarang()
            .enqueue(object : Callback<ResponseBarang> {

                override fun onResponse(
                    call: Call<ResponseBarang>,
                    response: Response<ResponseBarang>
                ) {

                    Toast.makeText(
                        this@MainActivity,
                        "Code = ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()

                    if (response.isSuccessful) {

                        val listBarang = response.body()?.data ?: emptyList()

                        Toast.makeText(
                            this@MainActivity,
                            "Jumlah Data = ${listBarang.size}",
                            Toast.LENGTH_LONG
                        ).show()

                        adapter = BarangAdapter(listBarang)
                        recyclerView.adapter = adapter
                    }
                }

                override fun onFailure(
                    call: Call<ResponseBarang>,
                    t: Throwable
                ) {

                    Toast.makeText(
                        this@MainActivity,
                        "Gagal: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }
}