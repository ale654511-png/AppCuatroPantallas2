package com.example.appcuatropantallas

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProductosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_productos)

        val btnVolver = findViewById<Button>(R.id.btnVolverInicio)

        btnVolver.setOnClickListener {
            finish()
        }
    }
}
