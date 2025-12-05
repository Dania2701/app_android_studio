package com.example.loginapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.loginapp.databinding.ActivityDetalleNoticiaBinding
import com.squareup.picasso.Picasso

class DetalleNoticiaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleNoticiaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleNoticiaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnVolver.setOnClickListener {
            finish()
        }

        // Recibir datos
        val titulo = intent.getStringExtra("titulo")
        val bajada = intent.getStringExtra("bajada")
        val cuerpo = intent.getStringExtra("cuerpo")
        val urlImagen = intent.getStringExtra("urlImagen")

        // Mostrar textos
        binding.tvTitulo.text = titulo
        binding.tvBajada.text = bajada
        binding.tvCuerpo.text = cuerpo

        // Mostrar imagen
        Picasso.get()
            .load(urlImagen)
            .placeholder(R.drawable.logo_noticias)
            .error(R.drawable.logo_noticias)
            .into(binding.imgNoticia)
    }
}