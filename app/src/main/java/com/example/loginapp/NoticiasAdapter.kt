package com.example.loginapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso

class NoticiasAdapter(
    private var listaNoticias: List<Noticia>,
    private val onItemClick: (Noticia) -> Unit
) : RecyclerView.Adapter<NoticiasAdapter.NoticiaViewHolder>() {

    class NoticiaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgThumb: ImageView = itemView.findViewById(R.id.imgThumb)
        val txtTitulo: TextView = itemView.findViewById(R.id.tvTitle)
        val tvSnippet: TextView = itemView.findViewById(R.id.tvSnippet)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_noticia, parent, false)
        return NoticiaViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticia = listaNoticias[position]

        holder.txtTitulo.text = noticia.titulo
        holder.tvSnippet.text = noticia.bajada

        // Mostrar imagen en la tarjeta
        Picasso.get()
            .load(noticia.urlImagen)
            .placeholder(R.drawable.logo_noticias)
            .error(R.drawable.logo_noticias)
            .into(holder.imgThumb)

        // CLICK en tarjeta → abrir detalle
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetalleNoticiaActivity::class.java)

            intent.putExtra("titulo", noticia.titulo)
            intent.putExtra("bajada", noticia.bajada)
            intent.putExtra("cuerpo", noticia.cuerpo)
            intent.putExtra("urlImagen", noticia.urlImagen)

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listaNoticias.size

    fun actualizarLista(nuevasNoticias: List<Noticia>) {
        listaNoticias = nuevasNoticias
        notifyDataSetChanged()
    }
}