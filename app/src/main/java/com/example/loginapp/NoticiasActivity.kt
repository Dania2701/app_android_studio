package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loginapp.databinding.ActivityNoticiasBinding
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.auth.FirebaseAuth

class NoticiasActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoticiasBinding
    private lateinit var adapter: NoticiasAdapter
    private val listaNoticias = mutableListOf<Noticia>()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoticiasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // RecyclerView
        adapter = NoticiasAdapter(listaNoticias) { noticia ->
            val intent = Intent(this, DetalleNoticiaActivity::class.java)
            intent.putExtra("titulo", noticia.titulo)
            intent.putExtra("bajada", noticia.bajada)
            intent.putExtra("cuerpo", noticia.cuerpo)
            intent.putExtra("urlImagen", noticia.urlImagen)
            startActivity(intent)
        }
        binding.rvNoticias.layoutManager = LinearLayoutManager(this)
        binding.rvNoticias.adapter = adapter

        // Firestore realtime
        escucharNoticiasFirebase()

        // Botón agregar noticia
        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, CrearNoticiaActivity::class.java))
        }

        // ⬅️🔥 BOTÓN CERRAR SESIÓN
        binding.btnCerrarSesion.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    private fun escucharNoticiasFirebase() {
        db.collection("noticias")
            .orderBy("fecha")
            .addSnapshotListener { snapshots, error ->

                if (error != null || snapshots == null) return@addSnapshotListener

                val nuevasNoticias = snapshots.documents.mapNotNull { doc ->
                    doc.toObject(Noticia::class.java)
                }

                adapter.actualizarLista(nuevasNoticias)
            }
    }
}