package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        // Botão 1 - Convidados
        findViewById<Button>(R.id.btnConvidados).setOnClickListener {
            startActivity(Intent(this, ConvidadosActivity::class.java))
        }

        // Botão 2 - Gastos
        findViewById<Button>(R.id.btnGastos).setOnClickListener {
            startActivity(Intent(this, GastosActivity::class.java))
        }

        // Botão 3 - Cálculo
        findViewById<Button>(R.id.btnCalculo).setOnClickListener {
            startActivity(Intent(this, CalculoActivity::class.java))
        }
    }
}