package com.example.appcuatropantallas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class CarritoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carrito)

        val etProducto = findViewById<EditText>(R.id.etProducto)
        val etCantidad = findViewById<EditText>(R.id.etCantidad)
        val btnConfirmar = findViewById<Button>(R.id.btnConfirmar)
        val btnVolver = findViewById<Button>(R.id.btnVolverInicio)

        btnConfirmar.setOnClickListener {
            val producto = etProducto.text.toString()
            val cantidad = etCantidad.text.toString()

            val intent = Intent(this, ResumenActivity::class.java)
            intent.putExtra("producto", producto)
            intent.putExtra("cantidad", cantidad)
            startActivity(intent)
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}
