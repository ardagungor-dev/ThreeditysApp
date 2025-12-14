package com.example.threeditysapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class AdminSiparisDetayActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_siparis_detay)

        // Görünümleri tanımla
        val txtAd = findViewById<TextView>(R.id.txtDetayAd)
        val txtTutar = findViewById<TextView>(R.id.txtDetayTutar)
        val txtAdres = findViewById<TextView>(R.id.txtDetayAdres)
        val btnTamamla = findViewById<Button>(R.id.btnSiparisiTamamla)

        // Listeden gelen verileri al
        val siparisId = intent.getStringExtra("siparisId")
        val musteriAdi = intent.getStringExtra("musteriAdi")
        val tutar = intent.getDoubleExtra("tutar", 0.0)
        val adres = intent.getStringExtra("adres")

        // Ekrana yaz
        txtAd.text = "Müşteri: $musteriAdi"
        txtTutar.text = "Tutar: $tutar TL"
        txtAdres.text = adres

        // Butona basınca durumu güncelle
        btnTamamla.setOnClickListener {
            if (siparisId != null) {
                FirebaseFirestore.getInstance().collection("Siparisler")
                    .document(siparisId)
                    .update("durum", "Kargolandı") // Durumu değiştiriyoruz
                    .addOnSuccessListener {
                        Toast.makeText(this, "Sipariş Kargolandı olarak işaretlendi!", Toast.LENGTH_SHORT).show()
                        finish() // Sayfayı kapat
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Hata oluştu!", Toast.LENGTH_SHORT).show()
                    }
            }
        }
    }
}