package com.example.threeditysapp

import android.content.Intent // Intent kütüphanesi eklendi
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.threeditysapp.model.Model
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL

class DetayActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detay)

        val model = intent.getSerializableExtra("secilenModel") as? Model

        if (model == null) {
            Toast.makeText(this, "Ürün verisi alınamadı!", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // View Tanımlamaları
        val imgGeri = findViewById<ImageView>(R.id.imgGeriDon)
        val imgResim = findViewById<ImageView>(R.id.imgDetayResim)
        val txtBaslik = findViewById<TextView>(R.id.txtDetayBaslik)
        val txtFiyat = findViewById<TextView>(R.id.txtDetayFiyat)
        val txtAnaliz = findViewById<TextView>(R.id.txtAnaliz)
        val txtKar = findViewById<TextView>(R.id.txtKar)
        val btnSatinAl = findViewById<Button>(R.id.btnSepeteEkle) // İsmi btnSatinAl olarak kullanabiliriz artık


        imgGeri.setOnClickListener {
            finish()
        }

        txtBaslik.text = model.ad
        txtFiyat.text = "${model.fiyat} TL"
        Glide.with(this).load(model.resimUrl).into(imgResim)

        // --- Dolar Kuru ve Analiz İşlemleri ---
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // API Anahtarım
                val apiKey = "09a96f49ebd091fdba55ee9c"
                val url = "https://v6.exchangerate-api.com/v6/$apiKey/latest/USD"

                val jsonVerisi = URL(url).readText()
                val jsonObject = JSONObject(jsonVerisi)
                val dolarKuru = jsonObject.getJSONObject("conversion_rates").getDouble("TRY")

                val globalFiyat = model.globalFiyat

                if (globalFiyat > 0) {
                    val baseFiyatTL = globalFiyat * dolarKuru

                    val ithalMaliyet = if (globalFiyat >= 20) {
                        (baseFiyatTL * 2.30) + 750 + 100
                    } else {
                        (baseFiyatTL * 1.30) + 750 + 100
                    }

                    val kar = ithalMaliyet - model.fiyat

                    withContext(Dispatchers.Main) {
                        val vergiMesaji = if (globalFiyat >= 20)
                            "⚠️ 20$ üzeri olduğu için EKSTRA GÜMRÜK VERGİSİ eklendi!"
                        else
                            "Standart Gümrük Vergisi (%30) uygulandı."

                        txtAnaliz.text = """
                            Dolar Kuru: ${String.format("%.2f", dolarKuru)} TL
                            Global Fiyat: $${globalFiyat}
                            
                            $vergiMesaji
                            
                            Yurt dışı maliyeti (Vergi+Kargo):
                            TOPLAM: ${String.format("%.0f", ithalMaliyet)} TL tutacaktı.
                        """.trimIndent()

                        txtKar.text = "🎉 BİZİMLE KÂRINIZ: ${String.format("%.0f", kar)} TL!"
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        txtAnaliz.text = "Bu ürün için global fiyat verisi girilmemiş."
                    }
                }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    txtAnaliz.text = "Piyasa verilerine ulaşılamadı."
                }
            }
        }
        // --------------------------------------

        // SATIN AL BUTONU (Eski Sepet kodu silindi, yönlendirme eklendi)
        btnSatinAl.setOnClickListener {
            // SatinAlActivity sayfasına geçiş yapıyoruz
            val intent = Intent(this, SatinAlActivity::class.java)

            // Diğer sayfaya verileri gönderiyoruz
            intent.putExtra("gonderilenAd", model.ad)
            intent.putExtra("gonderilenFiyat", model.fiyat.toString())
            intent.putExtra("gonderilenResim", model.resimUrl)

            startActivity(intent)
        }
    }
}