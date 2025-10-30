package com.example.appbiblioteca

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.widget.SearchView

class HomeActivity : AppCompatActivity() {

    private lateinit var searchView: SearchView
    private lateinit var recyclerViewBooks: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var bookAdapter: BookAdapter
    private lateinit var textViewInitial: TextView

    // Lista mestra mocada com URLs de capas de livros
    private val MOCK_LIBRARY = listOf(
        Book(
            "O Senhor dos Anéis",
            "J.R.R. Tolkien",
            "Aventura épica em Terra Média.",
            "https://m.media-amazon.com/images/I/71j5d6A8JnL._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "O Guia do Mochileiro das Galáxias",
            "Douglas Adams",
            "Comédia de ficção científica sobre o fim do mundo.",
            "https://m.media-amazon.com/images/I/81XQX+BmbBL._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "Fundação",
            "Isaac Asimov",
            "Saga galáctica sobre o declínio e renascimento de um império.",
            "https://m.media-amazon.com/images/I/81Vm+OSEs2L._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "1984",
            "George Orwell",
            "Distopia sobre vigilância total e manipulação da verdade.",
            "https://m.media-amazon.com/images/I/61ZewDE3beL._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "A Revolução dos Bichos",
            "George Orwell",
            "Fábula política sobre a corrupção do poder.",
            "https://m.media-amazon.com/images/I/91Opes8polyL._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "Cem Anos de Solidão",
            "Gabriel García Márquez",
            "Uma obra-prima do realismo mágico.",
            "https://m.media-amazon.com/images/I/91TvVQS7loL._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "Harry Potter e a Pedra Filosofal",
            "J.K. Rowling",
            "A primeira aventura do jovem bruxo.",
            "https://m.media-amazon.com/images/I/81ibfYk4qmL._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "O Código Da Vinci",
            "Dan Brown",
            "Um thriller de mistério e conspiração.",
            "https://m.media-amazon.com/images/I/91Q5dCjc2KL._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "Dom Casmurro",
            "Machado de Assis",
            "Clássico da literatura brasileira sobre ciúmes e dúvida.",
            "https://m.media-amazon.com/images/I/71dzcYz4SjL._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "Viagem ao Centro da Terra",
            "Júlio Verne",
            "Uma expedição científica a cavidades vulcânicas.",
            "https://m.media-amazon.com/images/I/81Y3TvI5-5L._AC_UF1000,1000_QL80_.jpg"
        ),
        Book(
            "As Viagens de Gulliver",
            "Jonathan Swift",
            "Sátira social sobre as aventuras de um cirurgião naval.",
            "https://m.media-amazon.com/images/I/71f8yt+qLzL._AC_UF1000,1000_QL80_.jpg"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Inicialização de Views
        searchView = findViewById(R.id.searchView)
        recyclerViewBooks = findViewById(R.id.recyclerViewBooks)
        progressBar = findViewById(R.id.progressBar)
        textViewInitial = findViewById(R.id.textViewInitial)

        // Configuração do RecyclerView
        bookAdapter = BookAdapter(emptyList()) { bookClicado ->
            showSynopsisDialog(bookClicado)
        }

        recyclerViewBooks.adapter = bookAdapter
        recyclerViewBooks.layoutManager = LinearLayoutManager(this)

        setupSearchView()

        // Estado Inicial
        showInitialUI()
    }

    private fun setupSearchView() {
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                query?.let {
                    performSearch(it)
                }
                searchView.clearFocus()
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                // Se o campo de busca for limpo, volta ao estado inicial
                if (newText.isNullOrBlank()) {
                    showInitialUI()
                }
                return false
            }
        })
    }

    // Lógica de busca e filtro mocado
    private fun performSearch(query: String) {
        // Se a busca estiver vazia, retorna ao estado inicial
        if (query.isBlank()) {
            showInitialUI()
            return
        }

        // Mostrar estado de carregamento
        recyclerViewBooks.visibility = View.GONE
        textViewInitial.visibility = View.GONE
        progressBar.visibility = View.VISIBLE

        // A consulta é convertida para minúsculas
        val lowercaseQuery = query.trim().lowercase()

        // Filtra os dados mocados
        val filteredResults = MOCK_LIBRARY.filter { book ->
            // Busca por título OU autor
            book.title.lowercase().contains(lowercaseQuery) ||
                    book.author.lowercase().contains(lowercaseQuery)
        }

        // Simula o tempo de espera da rede (1.5 segundos)
        Handler(Looper.getMainLooper()).postDelayed({

            progressBar.visibility = View.GONE

            if (filteredResults.isEmpty()) {
                // Caso não encontre resultados
                bookAdapter.updateBooks(emptyList())
                textViewInitial.text = "Nenhum resultado encontrado para \"$query\"."
                textViewInitial.visibility = View.VISIBLE
            } else {
                // Caso encontre resultados
                bookAdapter.updateBooks(filteredResults)
                recyclerViewBooks.visibility = View.VISIBLE
            }

        }, 1500) // 1.5 segundos
    }

    // Funções de controle de UI
    private fun showInitialUI() {
        textViewInitial.text = "Olá User\n\nSeja Bem-Vindo ao\nBiblioHub!\n\nConsulte os livros\ndisponíveis na Biblioteca\nda Etec SEBRAE"
        textViewInitial.visibility = View.VISIBLE
        recyclerViewBooks.visibility = View.GONE
        progressBar.visibility = View.GONE
        bookAdapter.updateBooks(emptyList())
    }

    private fun showSynopsisDialog(book: Book) {
        // Função para mostrar o Pop-up (AlertDialog)
        AlertDialog.Builder(this)
            .setTitle(book.title)
            .setMessage("Autor: ${book.author}\n\n${book.synopsis}")
            .setPositiveButton("Fechar") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
            .show()
    }
}