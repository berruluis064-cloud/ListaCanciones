package com.example.listacanciones

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CancionAdapter
    private lateinit var database: DatabaseReference
    private val listaCanciones = mutableListOf<Cancion>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = CancionAdapter(listaCanciones)
        recyclerView.adapter = adapter

        // 🔹 Datos de prueba para verificar RecyclerView
        listaCanciones.add(Cancion("Shape of You", "Ed Sheeran"))
        listaCanciones.add(Cancion("Blinding Lights", "The Weeknd"))
        listaCanciones.add(Cancion("Someone Like You", "Adele"))
        listaCanciones.add(Cancion("Uptown Funk", "Mark Ronson ft. Bruno Mars"))
        listaCanciones.add(Cancion("Rolling in the Deep", "Adele"))
        listaCanciones.add(Cancion("Perfect", "Ed Sheeran"))
        listaCanciones.add(Cancion("Havana", "Camila Cabello ft. Young Thug"))
        listaCanciones.add(Cancion("Señorita", "Shawn Mendes & Camila Cabello"))
        listaCanciones.add(Cancion("Despacito", "Luis Fonsi ft. Daddy Yankee"))
        listaCanciones.add(Cancion("Believer", "Imagine Dragons"))
        listaCanciones.add(Cancion("Dance Monkey", "Tones and I"))

        adapter.notifyDataSetChanged()

        // 🔹 Conexión a Firebase
        database = FirebaseDatabase.getInstance().getReference("canciones")
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                listaCanciones.clear()
                for (cancionSnapshot in snapshot.children) {
                    val cancion = cancionSnapshot.getValue(Cancion::class.java)
                    if (cancion != null) {
                        listaCanciones.add(cancion)
                    }
                }
                Log.d("MainActivity", "Canciones recibidas: ${listaCanciones.size}")
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(
                    this@MainActivity,
                    "Error al leer datos: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }
}
