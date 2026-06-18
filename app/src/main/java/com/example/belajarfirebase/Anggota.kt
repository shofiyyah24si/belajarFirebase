package com.example.belajarfirebase

data class Anggota(
    val id: String,
    val nama: String,
    val kota: String,
    val usia: String,
    val hp: String,
) {
    constructor() : this(id = "", nama = "", kota = "", usia = "", hp = "")
}