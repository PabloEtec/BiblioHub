package com.example.appbiblioteca

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy

class BookAdapter(
    private var books: List<Book>,
    private val onItemClicked: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val coverImageView: ImageView = itemView.findViewById(R.id.imageViewCover)
        val titleTextView: TextView = itemView.findViewById(R.id.textViewTitle)
        val authorTextView: TextView = itemView.findViewById(R.id.textViewAuthor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.livro_item, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]

        // Define os textos
        holder.titleTextView.text = book.title
        holder.authorTextView.text = book.author

        // Carrega a imagem da capa usando Glide
        if (book.coverUrl.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(book.coverUrl)
                .placeholder(android.R.drawable.ic_menu_gallery) // Enquanto carrega
                .error(android.R.drawable.ic_menu_report_image) // Se der erro
                .diskCacheStrategy(DiskCacheStrategy.ALL) // Cache de imagens
                .centerCrop()
                .into(holder.coverImageView)
        } else {
            // Se não houver URL, usa o placeholder padrão
            holder.coverImageView.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        // Configura o clique no item
        holder.itemView.setOnClickListener {
            onItemClicked(book)
        }
    }

    override fun getItemCount(): Int {
        return books.size
    }

    fun updateBooks(newBooks: List<Book>) {
        books = newBooks
        notifyDataSetChanged()
    }
}