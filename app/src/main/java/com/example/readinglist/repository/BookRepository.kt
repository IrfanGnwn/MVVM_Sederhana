package com.example.readinglist.repository

import com.example.readinglist.model.Book

class BookRepository {
    // Companion object membuat list ini menjadi statis (terbagi ke semua instance)
    companion object {
        private val bookList = mutableListOf<Book>()
    }

    fun addBook(book: Book) {
        bookList.add(book)
    }

    fun getBooks(): List<Book> {
        return bookList
    }
}