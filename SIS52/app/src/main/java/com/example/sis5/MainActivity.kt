package com.example.sis5

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var imageView: ImageView
    private lateinit var errorText: TextView
    private lateinit var reloadButton: Button

    private lateinit var dao: DogDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        progressBar = findViewById(R.id.progressBar)
        imageView = findViewById(R.id.imageView)
        errorText = findViewById(R.id.errorText)
        reloadButton = findViewById(R.id.reloadButton)


        dao = AppModule.provideDatabase(applicationContext).dogDao()


        reloadButton.setOnClickListener { loadDog() }


        loadDog()
    }

    private fun loadDog() {


        progressBar.visibility = View.VISIBLE
        imageView.visibility = View.GONE
        errorText.visibility = View.GONE


        lifecycleScope.launch {
            try {


                val response: DogResponse = withContext(Dispatchers.IO) {
                    RetrofitInstance.api.getFoxImage()
                }




                withContext(Dispatchers.IO) {

                    dao.insertDog(DogEntity(imageUrl = response.imageUrl))
                }


                displayImage(response.imageUrl)

            } catch (e: Exception) {


                Log.e("MainActivity", "Network or processing error:", e)


                val cached = withContext(Dispatchers.IO) {
                    dao.getLastDog()
                }

                if (cached != null) {

                    displayImage(cached.imageUrl)
                    Toast.makeText(this@MainActivity, "Loaded data from cache (Offline Mode)", Toast.LENGTH_LONG).show()
                } else {

                    showError("No internet connection and no cached data available.")
                }
            }
        }
    }


    private fun displayImage(url: String) {

        Glide.with(this@MainActivity)
            .load(url)
            .into(imageView)

        progressBar.visibility = View.GONE
        imageView.visibility = View.VISIBLE
        errorText.visibility = View.GONE
    }


    private fun showError(message: String) {
        progressBar.visibility = View.GONE
        imageView.visibility = View.GONE
        errorText.visibility = View.VISIBLE
        errorText.text = message
    }
}