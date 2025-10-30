package com.example.appbiblioteca

data class Book(
    val title: String,
    val author: String,
    val synopsis: String,
    val coverUrl: String = "" // URL da imagem da capa (vazio = placeholder padrão)
)