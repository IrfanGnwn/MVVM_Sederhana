package com.example.readinglist.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.readinglist.R
import com.example.readinglist.viewmodel.BookViewModel

class AddBookActivity : AppCompatActivity() {

    private lateinit var viewModel: BookViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_book)

        // Inisialisasi ViewModel yang sama dengan yang ada di MainActivity
        viewModel = ViewModelProvider(this)[BookViewModel::class.java]

        val etBookTitle = findViewById<EditText>(R.id.etBookTitle)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        // Aksi Simpan
        btnSave.setOnClickListener {
            val title = etBookTitle.text.toString()
            if (title.isNotEmpty()) {
                viewModel.addBook(title)
                finish() // Kembali ke MainActivity setelah menyimpan
            } else {
                etBookTitle.error = "Judul buku tidak boleh kosong"
            }
        }

        // Aksi Batal
        btnCancel.setOnClickListener {
            finish() // Langsung kembali tanpa melakukan apapun
        }
    }
}