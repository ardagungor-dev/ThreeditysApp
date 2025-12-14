package com.example.threeditysapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class AdminPanelActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_panel)

        val db = FirebaseFirestore.getInstance()


        val editAd = findViewById<EditText>(R.id.editUrunAdi)
        val editFiyat = findViewById<EditText>(R.id.editFiyat)
        val editGlobal = findViewById<EditText>(R.id.editGlobalFiyat)
        val editResim = findViewById<EditText>(R.id.editResimUrl)
        val editKategori = findViewById<EditText>(R.id.editKategori)
        val chk3D = findViewById<CheckBox>(R.id.chk3DBaski)
        val btnKaydet = findViewById<Button>(R.id.btnKaydet)


        val btnSiparisler = findViewById<Button>(R.id.btnSiparisleriGoster)


        btnSiparisler.setOnClickListener {

            val intent = Intent(this, AdminSiparisDetayActivity::class.java)
            startActivity(intent)
        }

        // ... Mevcut checkbox ve kaydet kodların aynen kalacak ...
        chk3D.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                editKategori.setText("3D Baskı Atölye")
                editKategori.isEnabled = false
            } else {
                editKategori.setText("")
                editKategori.hint = "Markayı Elle Girin (Örn: Hot Wheels)"
                editKategori.isEnabled = true
            }
        }

        btnKaydet.setOnClickListener {

            val ad = editAd.text.toString()
            val fiyat = editFiyat.text.toString()
            val globalFiyatStr = editGlobal.text.toString()
            val resimUrl = editResim.text.toString()
            val kategori = editKategori.text.toString()

            if (ad.isNotEmpty() && fiyat.isNotEmpty() && kategori.isNotEmpty()) {
                val globalFiyat = if (globalFiyatStr.isNotEmpty()) globalFiyatStr.toDouble() else 0.0

                val urunData = hashMapOf(
                    "ad" to ad,
                    "fiyat" to fiyat.toDouble(),
                    "globalFiyat" to globalFiyat,
                    "kategori" to kategori,
                    "resimUrl" to resimUrl,
                    "stok" to 50
                )

                db.collection("Urunler")
                    .add(urunData)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Ürün Eklendi: $ad", Toast.LENGTH_LONG).show()
                        // Alanları temizle
                        editAd.setText("")
                        editFiyat.setText("")
                        editGlobal.setText("")
                        editResim.setText("")
                        editKategori.setText("")
                        chk3D.isChecked = false
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "❌ Hata: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                    }
            } else {
                Toast.makeText(this, "Lütfen tüm alanları doldurun!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}