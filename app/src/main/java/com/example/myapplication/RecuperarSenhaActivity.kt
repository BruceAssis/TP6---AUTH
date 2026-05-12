package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class RecuperarSenhaActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recuperar_senha)

        auth = FirebaseAuth.getInstance()

        val email = findViewById<EditText>(R.id.editEmailRecuperacao)
        val btnEnviar = findViewById<Button>(R.id.btnEnviarEmail)

        btnEnviar.setOnClickListener {

            val txtEmail = email.text.toString()

            auth.sendPasswordResetEmail(txtEmail)
                .addOnCompleteListener { task ->

                    if(task.isSuccessful){

                        Toast.makeText(this,
                            "Email enviado!",
                            Toast.LENGTH_LONG).show()

                        finish()

                    } else {

                        Toast.makeText(this,
                            "Erro ao enviar email",
                            Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}