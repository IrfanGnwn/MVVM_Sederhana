package com.example.readinglist.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.readinglist.model.Book
import com.example.readinglist.repository.BookRepository

class BookViewModel : ViewModel() {
    private val repository = BookRepository()

    private val _books = MutableLiveData<List<Book>>(repository.getBooks())
    val books: LiveData<List<Book>> get() = _books

    fun addBook(title: String) {
        val newBook = Book(title)
        repository.addBook(newBook)

        _books.value = repository.getBooks()
    }
}