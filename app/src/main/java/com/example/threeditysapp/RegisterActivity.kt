package com.example.threeditysapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        val editAd = findViewById<EditText>(R.id.editKayitAd)
        val editEmail = findViewById<EditText>(R.id.editKayitEmail)
        val editSifre = findViewById<EditText>(R.id.editKayitSifre)
        val btnKayit = findViewById<Button>(R.id.btnKayitOl)

        btnKayit.setOnClickListener {
            val ad = editAd.text.toString()
            val email = editEmail.text.toString()
            val sifre = editSifre.text.toString()

            if (ad.isNotEmpty() && email.isNotEmpty() && sifre.isNotEmpty()) {


                auth.createUserWithEmailAndPassword(email, sifre)
                    .addOnSuccessListener { result ->
                        val uid = result.user!!.uid


                        val kullaniciMap = hashMapOf(
                            "adSoyad" to ad,
                            "email" to email,
                            "rol" to "user"
                        )

                        firestore.collection("Users").document(uid).set(kullaniciMap)
                            .addOnSuccessListener {
                                Toast.makeText(this, "Kayıt Başarılı!", Toast.LENGTH_SHORT).show()
                                finish() // Sayfayı kapat, girişe dön
                            }
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Hata: ${it.localizedMessage}", Toast.LENGTH_LONG).show()
                    }
            } else {
                Toast.makeText(this, "Lütfen boş alan bırakmayın.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}