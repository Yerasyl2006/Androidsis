package com.example.sis4

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var imageView: ImageView
    private lateinit var errorText: TextView
    private lateinit var reloadButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        progressBar = findViewById(R.id.progressBar)
        imageView = findViewById(R.id.imageView)
        errorText = findViewById(R.id.errorText)
        reloadButton = findViewById(R.id.reloadButton)

        reloadButton.setOnClickListener {
            loadDog()
        }

        loadDog()
    }

    private fun loadDog() {
        progressBar.visibility = ProgressBar.VISIBLE
        imageView.visibility = ImageView.GONE
        errorText.visibility = TextView.GONE

        lifecycleScope.launch {
            try {
                val response = RetrofitInstance.api.getRandomDog()
                Glide.with(this@MainActivity)
                    .load(response.message)
                    .into(imageView)

                progressBar.visibility = ProgressBar.GONE
                imageView.visibility = ImageView.VISIBLE
            } catch (e: Exception) {
                progressBar.visibility = ProgressBar.GONE
                errorText.visibility = TextView.VISIBLE
                errorText.text = "Failed: ${e.message}"
            }
        }
    }
}
