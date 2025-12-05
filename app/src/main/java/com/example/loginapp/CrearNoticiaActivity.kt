package com.example.loginapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.loginapp.databinding.ActivityCrearNoticiaBinding
import com.google.firebase.firestore.FirebaseFirestore
import java.util.*

class CrearNoticiaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCrearNoticiaBinding
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCrearNoticiaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGuardar.setOnClickListener {
            guardarNoticia()
        }

        binding.btnVolver.setOnClickListener {
            finish()
        }

    }

    private fun guardarNoticia() {
        val titulo = binding.etTitulo.text.toString().trim()
        val bajada = binding.etBajada.text.toString().trim()
        val cuerpo = binding.etCuerpo.text.toString().trim()
        val urlImagen = binding.etUrlImagen.text.toString().trim()

        if (titulo.isEmpty() || bajada.isEmpty() || cuerpo.isEmpty()) {
            Toast.makeText(this, "Completa los campos obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val noticia = mapOf(
            "titulo" to titulo,
            "bajada" to bajada,
            "cuerpo" to cuerpo,
            "fecha" to Date(),
            "urlImagen" to urlImagen
        )

        db.collection("noticias")
            .add(noticia)
            .addOnSuccessListener {
                Toast.makeText(this, "Noticia creada", Toast.LENGTH_SHORT).show()
                finish() // vuelve a NoticiasActivity
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al guardar: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }
}