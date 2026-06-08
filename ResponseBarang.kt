package com.utama.elektronikapp

data class ResponseBarang(
    val success: Boolean,
    val message: String,
    val data: List<Barang>
)