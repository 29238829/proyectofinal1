package com.victor.sav

import android.content.Intent
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class  RecordarPass : AppCompatActivity() {

    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recordar_pass)

        firebaseAuth = Firebase.auth

        val txtmail: EditText = findViewById(R.id.txtEmailCambio)
        val btnCambiar: TextView = findViewById(R.id.btnCambiar)
        val txtMessage: TextView = findViewById(R.id.txtNotFound)

        val textViewAtras: TextView = findViewById(R.id.textViewAtras)
        textViewAtras.setOnClickListener {
            finish()
        }

        val roundedDrawable = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = resources.getDimension(R.dimen.corner_radius)
            setColor(resources.getColor(R.color.colorHintText))
        }

        txtmail.background = roundedDrawable

        btnCambiar.setOnClickListener {
            val email = txtmail.text.toString().trim()
            if (email.isEmpty()) {
                txtMessage.visibility = View.VISIBLE
                txtMessage.text = "¡Algo falta !"
                return@setOnClickListener
            } else {

            }
            overcorrectionDeReestablishment(email, txtMessage)
        }
    }

    private fun overcorrectionDeReestablishment(email: String, txtMessage: TextView) {
                            firebaseAuth.sendPasswordResetEmail(email).addOnCompleteListener { resetTask ->
                        if (resetTask.isSuccessful) {
                            // Envío de correo electrónico exitoso
                            Toast.makeText(
                                baseContext,
                                "Correo electrónico de recuperación enviado!",
                                Toast.LENGTH_SHORT
                            ).show()
                            val i = Intent(this, Correoenviadoexitoso::class.java)
                            i.putExtra("correo", email) // Aquí se corrige la clave del extra
                            startActivity(i)
                            finish()
                        } else {
                            // Error al enviar el correo electrónico de recuperación
                            Log.e(
                                "ResetPassword",
                                "Error al enviar el correo electrónico de recuperación: ${resetTask.exception}"
                            )
                            txtMessage.visibility = View.VISIBLE
                            txtMessage.text =
                                "Error al enviar el correo electrónico de recuperación."
                        }
                    }
                }
            }

