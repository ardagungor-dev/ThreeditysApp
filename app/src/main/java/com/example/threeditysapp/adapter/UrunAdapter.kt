package com.example.threeditysapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.threeditysapp.R
import com.example.threeditysapp.model.Model

class UrunAdapter(
    private val urunListesi: ArrayList<Model>,
    private val tiklamaOlayi: (Model) -> Unit
) : RecyclerView.Adapter<UrunAdapter.UrunHolder>() {

    class UrunHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgResim: ImageView = itemView.findViewById(R.id.imgUrunResim)
        val txtAd: TextView = itemView.findViewById(R.id.txtUrunAd)
        val txtFiyat: TextView = itemView.findViewById(R.id.txtUrunFiyat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UrunHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_urun_kart, parent, false)
        return UrunHolder(view)
    }

    override fun onBindViewHolder(holder: UrunHolder, position: Int) {
        val model = urunListesi[position]

        // 1. Ürün Adı
        holder.txtAd.text = model.ad

        // 2. Fiyat Formatlama (150.0 -> 150)
        // DİKKAT: Model sınıfında 'fiyat' değişkeninin Double olduğunu varsayıyoruz.
        try {
            val fiyatDegeri = model.fiyat.toDouble()
            val duzgunFiyat = if (fiyatDegeri % 1 == 0.0) {
                fiyatDegeri.toInt().toString()
            } else {
                fiyatDegeri.toString()
            }
            holder.txtFiyat.text = "$duzgunFiyat TL"
        } catch (e: Exception) {
            // Eğer fiyat çevrilemezse olduğu gibi yaz
            holder.txtFiyat.text = "${model.fiyat} TL"
        }

        // 3. Resim Yükleme (Glide)
        Glide.with(holder.itemView.context)
            .load(model.resimUrl)
            .placeholder(R.drawable.ic_launcher_background) // Resim yüklenirken görünecek görsel (opsiyonel)
            .into(holder.imgResim)

        // 4. Tıklama Olayı
        holder.itemView.setOnClickListener {
            tiklamaOlayi(model)
        }
    }

    override fun getItemCount(): Int {
        return urunListesi.size
    }
}