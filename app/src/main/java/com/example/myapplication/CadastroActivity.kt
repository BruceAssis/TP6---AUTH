package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class CadastroActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        auth = FirebaseAuth.getInstance()

        val email = findViewById<EditText>(R.id.editEmailCadastro)
        val senha = findViewById<EditText>(R.id.editSenhaCadastro)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrarUsuario)

        btnCadastrar.setOnClickListener {

            val txtEmail = email.text.toString()
            val txtSenha = senha.text.toString()

            auth.createUserWithEmailAndPassword(txtEmail, txtSenha)
                .addOnCompleteListener { task ->

                    if(task.isSuccessful){

                        Toast.makeText(this,
                            "Usuário cadastrado!",
                            Toast.LENGTH_SHORT).show()

                        finish()

                    } else {

                        Toast.makeText(this,
                            "Erro: ${task.exception?.message}",
                            Toast.LENGTH_LONG).show()
                    }
                }
        }
    }
}