package com.victor.sav

import android.content.Intent
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.inputmethod.EditorInfo
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class registrarse : AppCompatActivity() {
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registrarse)

        val textViewAtras: TextView = findViewById(R.id.textViewAtras)
        textViewAtras.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish() // Cierra esta actividad
        }

        val txtnombre_nuevo: TextView = findViewById(R.id.txtNombreLayout)
        val txtemail_nuevo: TextView = findViewById(R.id.edtCorreoNuevoLayout)
        val txtpassword_nuevo: TextView = findViewById(R.id.edtContraseñaNuevaLayout)
        val txtconfirmarpassword_nuevo: TextView = findViewById(R.id.edtConfirmarContraseñaNuevoLayout)
        val btnregistarsenuevo: TextView = findViewById(R.id.btnRegistrarseNuevo)

        val roundedDrawable = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = resources.getDimension(R.dimen.corner_radius)
            setColor(resources.getColor(R.color.colorHintText))
        }
        txtnombre_nuevo.background = roundedDrawable
        txtemail_nuevo.background = roundedDrawable
        txtpassword_nuevo.background = roundedDrawable
        txtconfirmarpassword_nuevo.background = roundedDrawable


        val emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.[a-z]{3,}"

        btnregistarsenuevo.setOnClickListener() {
            var pass1 = txtpassword_nuevo.text.toString()
            var pass2 = txtconfirmarpassword_nuevo.text.toString()
            val email = txtemail_nuevo.text.toString()
            val nombre = txtnombre_nuevo.text.toString()

            if (nombre.isEmpty()) {
                Toast.makeText(baseContext, "Por favor, introduce tu nombre", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            if (!email.matches(emailPattern.toRegex())) {
                Toast.makeText(
                    baseContext,
                    "Por favor, introduce un correo electrónico válido",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (pass1.isEmpty() || pass2.isEmpty()) {
                Toast.makeText(
                    baseContext,
                    "Por favor, introduce una contraseña",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (pass1 == pass2) {
                createAccount(email, pass1, nombre)
            } else {
                Toast.makeText(
                    baseContext,
                    "Las contraseñas no coinciden. Por favor, inténtalo de nuevo.",
                    Toast.LENGTH_SHORT
                ).show()
                txtconfirmarpassword_nuevo.requestFocus()
            }
        }

        txtpassword_nuevo.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                updatePasswordStrength(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }
        })

        txtnombre_nuevo.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                txtemail_nuevo.requestFocus()
                true
            } else {
                false
            }
        }

        txtemail_nuevo.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                txtpassword_nuevo.requestFocus()
                true
            } else {
                false
            }
        }

        txtpassword_nuevo.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                txtconfirmarpassword_nuevo.requestFocus()
                true
            } else {
                false
            }
        }

        txtconfirmarpassword_nuevo.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {

                true
            } else {
                false
            }
        }

        firebaseAuth = FirebaseAuth.getInstance()
    }
    private fun createAccount(email: String, password: String, nombre: String) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    sendEmailVerification()
                    Toast.makeText(baseContext, "Válide su correo en Gmail. ", Toast.LENGTH_SHORT)
                        .show()
                    val intent = Intent(this, MainActivity2::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(
                        baseContext,
                        "Ha ocurrido un error. Correo ya existente",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
    }

    private fun sendEmailVerification() {
        val user = firebaseAuth.currentUser!!
        user.sendEmailVerification().addOnCompleteListener(this) { task ->
            if (task.isSuccessful) {

            } else {

            }
        }
    }


    private fun updatePasswordStrength(password: String) {
        var strength = 0

        if (password.length >= 8) {
            strength++
        }
        if (password.any { it.isDigit() }) {
            strength++
        }
        if (password.any { it.isUpperCase() }) {
            strength++
        }
        if (password.any { it.isLowerCase() }) {
            strength++
        }
        if (password.contains(Regex("[^a-zA-Z0-9]"))) {
            strength++
        }
    }
}

