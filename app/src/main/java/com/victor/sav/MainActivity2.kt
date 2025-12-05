package com.victor.sav

import android.content.Intent
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity2 : AppCompatActivity() {
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val btningresar: Button = findViewById(R.id.btnIngresar)
        val txtpassword: EditText = findViewById(R.id.edtPassword)
        val btnregistrarse: TextView = findViewById(R.id.btnRegis)
        val btnRecordar: TextView = findViewById(R.id.btnOlvidar)
        val txtemailredondo: EditText = findViewById(R.id.edtEmail)
        firebaseAuth = Firebase.auth

        val roundedDrawable = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = resources.getDimension(R.dimen.corner_radius)
            setColor(resources.getColor(R.color.colorHintText))
        }

        txtemailredondo.background = roundedDrawable
        txtpassword.background = roundedDrawable

        btnregistrarse.setOnClickListener() {
            val i = Intent(this, registrarse::class.java)
            startActivity(i)
        }

        btnRecordar.setOnClickListener() {
            val i = Intent(this, RecordarPass::class.java)
            startActivity(i)
        }

        btningresar.setOnClickListener() {
            val email = txtemailredondo.text.toString()
            val password = txtpassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    baseContext,
                    "Por favor, completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            signIn(email, password)
        }

    }
    private fun signIn(email: String, password: String) {
        firebaseAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(this) { task ->
            if (task.isSuccessful) {
                val user = firebaseAuth.currentUser
                Toast.makeText(baseContext, "Autenticación Exitosa", Toast.LENGTH_SHORT).show()
                // Aquí vamos a ir a la segunda activity
                val i = Intent(this, MainActivity::class.java)
                startActivity(i)
                finish() // Cierra la actividad actual
            } else {
                Toast.makeText(baseContext, "Error de Correo y/o Contraseña", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
