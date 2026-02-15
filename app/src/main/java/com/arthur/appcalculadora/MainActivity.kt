package com.arthur.appcalculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        setContentView(R.layout.activity_main)

        val edtNumero01 = findViewById<EditText>(R.id.edt_Number01)
        val edtNumero02 = findViewById<EditText>(R.id.edt_Number02)

        val txtResultado = findViewById<TextView>(R.id.txt_Resultado)
        val btnCalcular = findViewById<Button>(R.id.btn_Calcular)

        val btnSoma = findViewById<Button>(R.id.btn_Somar)
        val btnSubtrair = findViewById<Button>(R.id.btn_Subtrair)
        val btnDividir = findViewById<Button>(R.id.btn_Dividir)
        val btnMultiplicar = findViewById<Button>(R.id.btn_Multiplicar)

        var operacaoSelecionada = ""

        btnSoma.setOnClickListener { operacaoSelecionada = "+" }
        btnSubtrair.setOnClickListener { operacaoSelecionada = "-" }
        btnMultiplicar.setOnClickListener { operacaoSelecionada = "*" }
        btnDividir.setOnClickListener { operacaoSelecionada = "/" }


        btnCalcular.setOnClickListener {

            val numero1 = edtNumero01.text.toString().toDouble()
            val numero2 = edtNumero02.text.toString().toDouble()

            var resultado = 0.0

            when(operacaoSelecionada){

                "+" -> resultado = numero1 + numero2
                "-" -> resultado = numero1 - numero2
                "*" -> resultado = numero1 * numero2
                "/" -> resultado = numero1 / numero2
            }
            txtResultado.text = resultado.toString()





        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}