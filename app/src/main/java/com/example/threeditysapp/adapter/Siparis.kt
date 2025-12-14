package com.example.threeditysapp // Kendi paket adın neyse o kalsın

data class Siparis(
    val siparisId: String = "", // <-- BU SATIR EKSİK OLDUĞU İÇİN HATA VERİYOR
    val urunAdi: String = "",
    val aliciAdi: String = "",
    val telefon: String = "",
    val adres: String = "",
    val fiyat: String = "", // Fiyat String mi Double mı kontrol et, genelde String tutuyorsan böyle kalsın
    val durum: String = ""
)