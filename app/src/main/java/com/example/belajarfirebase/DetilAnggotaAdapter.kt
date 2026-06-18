package com.example.belajar_firebase

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.belajarfirebase.databinding.ActivityItemDetilBinding


class DetilAnggotaAdapter(
    val detilContext: Context,
    layoutResId: Int,
    val detillist: List<DetilAnggota>
) : ArrayAdapter<DetilAnggota>(detilContext, layoutResId, detillist) {

    private lateinit var binding: ActivityItemDetilBinding

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val layoutInflater: LayoutInflater = LayoutInflater.from(detilContext)
        binding = ActivityItemDetilBinding.inflate(layoutInflater)
        val view = binding.root

        val detil = detillist[position]

        binding.ouAlamat.text = detil.alamat
        binding.ouKodePos.text = detil.kodePos

        return view
    }
}