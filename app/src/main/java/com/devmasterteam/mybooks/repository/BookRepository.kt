package com.devmasterteam.mybooks.repository

import android.content.Context
import com.devmasterteam.mybooks.entity.BookEntity

/**
 * Classe responsável por armazenar e manipular os livros.
 * Simula um banco de dados local usando uma lista mutável.
 */
class BookRepository private constructor(context: Context) {

    private var database = BookDatabaseHelper(context)

    // Lista mutável que armazena os livros
    private val books = mutableListOf<BookEntity>()

    init {
       database.readableDatabase
    }

    /**
     * O padrão Singleton garante que uma classe tenha apenas uma instância durante toda a execução do programa.
     * Ele fornece um ponto de acesso global para acessar essa instância de forma controlada e segura.
     *
     * Vantagens do Singleton:
     * - Garante que a classe tenha uma única instância.
     * - Oferece um ponto de acesso global para essa instância.
     * - Pode ser útil para recursos compartilhados, como conexões de banco de dados ou repositórios de dados.
     */
    companion object {
        private lateinit var instance: BookRepository

        /**
         * Fornece a única instância do BookRepository.
         * Esta é uma implementação thread-safe do padrão singleton.
         */
        fun getInstance(context: Context): BookRepository {
            synchronized(this) {
                if (!::instance.isInitialized) {
                    instance = BookRepository(context)
                }
            }
            return instance
        }
    }

    /**
     * Retorna todos os livros armazenados.
     */
    fun getAllBooks(): List<BookEntity> {
        return books
    }

    /**
     * Retorna todos os livros marcados como favoritos.
     */
    fun getFavoriteBooks(): List<BookEntity> {
        return books.filter { it.favorite }
    }

    /**
     * Busca um livro pelo ID.
     */
    fun getBookById(id: Int): BookEntity? {
        return books.find { it.id == id }
    }

    /**
     * Alterna entre true e false o atributo 'favorite'
     * */
    fun toggleFavoriteStatus(id: Int) {
        val book = books.find { it.id == id }
        if (book != null) {
            // Alterna entre true e false
            book.favorite = !book.favorite
        }
    }

    /**
     * Remove um livro pelo ID.
     */
    fun deleteBook(id: Int): Boolean {
        return books.removeIf { it.id == id }
    }
}
