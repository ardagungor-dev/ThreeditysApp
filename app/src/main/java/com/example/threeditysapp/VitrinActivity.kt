package com.example.threeditysapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.threeditysapp.adapter.UrunAdapter
import com.example.threeditysapp.model.Model
import com.google.firebase.firestore.FirebaseFirestore

class VitrinActivity : AppCompatActivity() {

    private lateinit var firestore: FirebaseFirestore
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: UrunAdapter
    private var modelListesi = ArrayList<Model>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vitrin)


        firestore = FirebaseFirestore.getInstance()
        recycler = findViewById(R.id.recyclerUrunler)
        recycler.layoutManager = GridLayoutManager(this, 2)

        firestore.collection("Urunler").get().addOnSuccessListener { documents ->
            modelListesi.clear()
            for (document in documents) {
                val model = document.toObject(Model::class.java)
                model.id = document.id
                modelListesi.add(model)
            }

            adapter = UrunAdapter(modelListesi) { secilenModel ->
                val intent = Intent(this, DetayActivity::class.java)
                intent.putExtra("secilenModel", secilenModel)
                startActivity(intent)
            }
            recycler.adapter = adapter
        }.addOnFailureListener {
            Toast.makeText(this, "Hata oluştu", Toast.LENGTH_SHORT).show()
        }


        
    }
}