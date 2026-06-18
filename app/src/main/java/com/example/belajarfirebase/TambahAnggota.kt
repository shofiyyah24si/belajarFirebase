package com.example.belajarfirebase

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.belajar_firebase.DetilAnggota
import com.example.belajar_firebase.DetilAnggotaAdapter
import com.google.firebase.database.*
import com.example.belajarfirebase.databinding.ActivityTambahDetilBinding

class TambahAnggota : AppCompatActivity() {
    private lateinit var detillist: MutableList<DetilAnggota>
    private lateinit var ref: DatabaseReference
    private lateinit var binding: ActivityTambahDetilBinding

    companion object {
        const val EXTRA_ID = "extra_id"
        const val EXTRA_NAMA = "extra_name"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahDetilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val id = intent.getStringExtra(EXTRA_ID)
        val nama = intent.getStringExtra(EXTRA_NAMA)

        detillist = mutableListOf()
        ref = FirebaseDatabase.getInstance().getReference("detil anggota")
            .child(id!!)

        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    detillist.clear()
                    for (a in snapshot.children) {
                        val detil = a.getValue(DetilAnggota::class.java)
                        if (detil != null) {
                            detillist.add(detil)
                        }
                    }

                    val adapter = DetilAnggotaAdapter(
                        this@TambahAnggota,
                        R.layout.activity_item_detil, detillist
                    )
                    binding.lvTambahDetil.adapter = adapter

                    println("Output : " + detillist)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })

        binding.btnTambahDetil.setOnClickListener {
            simpanDetil()
        }
    }

    private fun simpanDetil() {
        val alamat = binding.edtAlamat.text.toString().trim()
        val kodePos = binding.edtKodePos.text.toString()

        if (alamat.isEmpty()) {
            binding.edtAlamat.error = "Isi alamat terlebih dahulu"
            return
        }

        if (kodePos.isEmpty()) {
            binding.edtKodePos.error = "Isi kode pos terlebih dahulu"
            return
        }

        val detilId = ref.push().key

        val detil = DetilAnggota(detilId!!, alamat, kodePos)

        ref.child(detilId).setValue(detil).addOnCompleteListener {
            Toast.makeText(applicationContext, "Informasi tambahan berhasil ditambahkan", Toast.LENGTH_SHORT).show()
        }
    }
}
