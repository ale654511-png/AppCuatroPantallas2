package com.example.appcuatropantallas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResumenActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumen)

        val tvResumen = findViewById<TextView>(R.id.tvResumen)
        val btnFinalizar = findViewById<Button>(R.id.btnFinalizar)

        val producto = intent.getStringExtra("producto") ?: ""
        val cantidadStr = intent.getStringExtra("cantidad") ?: "0"
        val cantidad = cantidadStr.toIntOrNull() ?: 0

        // Precios fijos simulados
        val precio = when(producto.lowercase()) {
            "laptop" -> 12000
            "celular" -> 6500
            "audífonos" -> 800
            else -> 0
        }

        val total = precio * cantidad

        tvResumen.text = """
            Producto: $producto
            Cantidad: $cantidad
            Precio unitario: $$precio
            -------------------------
            Total a pagar: $$total
        """.trimIndent()

        btnFinalizar.setOnClickListener {
            val intent = Intent(this, CompraExitosaActivity::class.java)
            startActivity(intent)
        }
    }
}
