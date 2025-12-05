package com.victor.sav

import android.content.Intent
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class Correoenviadoexitoso : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_correoenviadoexitoso)
        val email = intent.getStringExtra("correo")

        val textViewAtras: TextView = findViewById(R.id.textViewAtras)
        textViewAtras.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
        if (email != null) {
            val textViewMensaje = findViewById<TextView>(R.id.textViewMensaje)
            val mensajeCompleto = "Deberías haber recibido un correo electrónico a $email. " +
                    "Siga el enlace que recibió en ese correo electrónico para restablecer su contraseña."
            val spannableMensaje = SpannableString(mensajeCompleto)

            val inicioEmail = mensajeCompleto.indexOf(email)

            val colorStrong = ContextCompat.getColor(this, R.color.colorStrong)
            spannableMensaje.setSpan(
                ForegroundColorSpan(colorStrong),
                inicioEmail,
                inicioEmail + email.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            textViewMensaje.text = spannableMensaje
        }
    }
}

