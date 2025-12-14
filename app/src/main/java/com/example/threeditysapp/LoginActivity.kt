package com.example.threeditysapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        val editEmail = findViewById<EditText>(R.id.editGirisEmail)
        val editSifre = findViewById<EditText>(R.id.editGirisSifre)
        val btnGiris = findViewById<Button>(R.id.btnGirisYap)
        val txtKayit = findViewById<TextView>(R.id.txtKayitOlSayfasinaGit)

        btnGiris.setOnClickListener {
            val email = editEmail.text.toString()
            val sifre = editSifre.text.toString()

            if (email.isNotEmpty() && sifre.isNotEmpty()) {
                auth.signInWithEmailAndPassword(email, sifre)
                    .addOnSuccessListener {
                        val uid = it.user!!.uid
                        rolKontrolVeYonlendir(uid)
                    }
                    .addOnFailureListener {
                        Toast.makeText(this@LoginActivity, "Hata: ${it.localizedMessage}", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(this@LoginActivity, "Lütfen alanları doldurun.", Toast.LENGTH_SHORT).show()
            }
        }

        txtKayit.setOnClickListener {
            startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
        }
    }

    private fun rolKontrolVeYonlendir(uid: String) {
        val currentEmail = auth.currentUser?.email

        firestore.collection("Users").document(uid).get()
            .addOnSuccessListener { document ->

                val rol = document.getString("rol") ?: ""


                val benimAdminMailim = "ardagungor88@gmail.com"


                if (rol == "admin" || currentEmail == benimAdminMailim) {
                    Toast.makeText(this@LoginActivity, "Admin Girişi Yapıldı", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this@LoginActivity, AdminPanelActivity::class.java)
                    startActivity(intent)
                } else {

                    val intent = Intent(this@LoginActivity, VitrinActivity::class.java)
                    startActivity(intent)
                }
                finish()
            }
            .addOnFailureListener {

                if (currentEmail == "BURAYA_KENDI_MAILINI_YAZ@gmail.com") {
                    val intent = Intent(this@LoginActivity, AdminPanelActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@LoginActivity, "Veri hatası: ${it.localizedMessage}", Toast.LENGTH_SHORT).show()
                }
            }
    }
}