package com.example.threeditysapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SatinAlActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_satin_al)

        // 1. Önceki sayfadan (DetayActivity) gelen verileri alıyoruz
        val gelenAd = intent.getStringExtra("gonderilenAd") ?: "Ürün Adı Yok"
        val gelenFiyat = intent.getStringExtra("gonderilenFiyat") ?: "0 TL"
        val gelenResim = intent.getStringExtra("gonderilenResim") ?: ""

        // 2. Tasarımdaki elemanları buluyoruz
        val txtUrunAdi = findViewById<TextView>(R.id.txtSatinAlUrunAdi)
        val txtFiyat = findViewById<TextView>(R.id.txtSatinAlFiyat)
        val editAdSoyad = findViewById<EditText>(R.id.editAdSoyad)
        val editTelefon = findViewById<EditText>(R.id.editTelefon)
        val editAdres = findViewById<EditText>(R.id.editAdres)
        val btnOnayla = findViewById<Button>(R.id.btnSiparisiOnayla)

        // Verileri ekrana yaz
        txtUrunAdi.text = gelenAd
        txtFiyat.text = gelenFiyat

        // 3. Siparişi Onayla Butonu
        btnOnayla.setOnClickListener {
            val adSoyad = editAdSoyad.text.toString()
            val telefon = editTelefon.text.toString()
            val adres = editAdres.text.toString()

            if (adSoyad.isNotEmpty() && telefon.isNotEmpty() && adres.isNotEmpty()) {

                // Firestore'a kaydedilecek veriyi hazırla
                val siparisMap = hashMapOf(
                    "urunAdi" to gelenAd,
                    "fiyat" to gelenFiyat,
                    "resimUrl" to gelenResim,
                    "musteriAd" to adSoyad,
                    "musteriTel" to telefon,
                    "adres" to adres,
                    "kullaniciUid" to FirebaseAuth.getInstance().currentUser?.uid,
                    "tarih" to SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date()),
                    "durum" to "Bekliyor" // Admin panelinde "Bekliyor" olarak görünecek
                )

                // Veritabanına gönder
                FirebaseFirestore.getInstance().collection("Siparisler")
                    .add(siparisMap)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Siparişiniz Alındı! Teşekkürler 🎉", Toast.LENGTH_LONG).show()
                        finish() // Sayfayı kapat
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Hata oluştu: ${it.message}", Toast.LENGTH_SHORT).show()
                    }

            } else {
                Toast.makeText(this, "Lütfen tüm adres bilgilerini doldurun.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}