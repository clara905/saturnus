package com.app.saturnus.v1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.saturnus.v1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Deklarasi variabel binding untuk mengakses komponen UI dari layout activity_main.xml
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi binding dengan layout inflater
        binding = ActivityMainBinding.inflate(layoutInflater)

        // Menentukan tampilan utama activity menggunakan root dari binding
        setContentView(binding.root)

        // Teks sambutan aplikasi Saturnus
        binding.tvGreeting.text = "Selamat Datang di Saturnus 🍽️"

        // Lokasi restoran
        binding.tvLocation.text = "Satu Rasa Nusantara"

        // Hint pencarian makanan
        binding.etSearch.hint = "Cari makanan nusantara favoritmu..."
    }
}