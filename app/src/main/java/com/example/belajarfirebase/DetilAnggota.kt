package com.example.belajar_firebase

data class DetilAnggota(
    val id: String,
    val alamat: String,
    val kodePos: String
) {
    constructor() : this("", "", "")
}
