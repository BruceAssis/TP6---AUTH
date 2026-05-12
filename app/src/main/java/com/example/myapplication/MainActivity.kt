package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth
import android.content.Intent
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.GoogleAuthProvider

class MainActivity : AppCompatActivity() {

    private lateinit var googleSignInClient: GoogleSignInClient
    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        auth = FirebaseAuth.getInstance()

        val gso = GoogleSignInOptions.Builder(
            GoogleSignInOptions.DEFAULT_SIGN_IN
        )
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        binding.btnGoogle.setOnClickListener {

            val signInIntent = googleSignInClient.signInIntent
            startActivityForResult(signInIntent, 100)
        }


        val usuarioAtual = auth.currentUser

        if(usuarioAtual != null){

            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)

            finish()
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.BtLogin.setOnClickListener{
            val email = binding.EdtEmail.text.toString()
            val senha = binding.EdtSenha.text.toString()
            auth.signInWithEmailAndPassword(email, senha)
                .addOnCompleteListener { task ->
                    if(task.isSuccessful) {

                        Toast.makeText(
                            this,
                            "Acesso Liberado",
                            Toast.LENGTH_SHORT
                        ).show()

                        val intent = Intent(
                            this,
                            HomeActivity::class.java
                        )

                        startActivity(intent)
                    }
                    else{
                            Toast.makeText(this, "Acesso Negado", Toast.LENGTH_SHORT).show()
                        }
                    }

        }
        binding.TxvCadastrar.setOnClickListener{

            val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)

        }

        binding.TxvRedefinir.setOnClickListener {

            val intent = Intent(this,
                RecuperarSenhaActivity::class.java)

            startActivity(intent)
        }
    }
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100) {

            val task = GoogleSignIn.getSignedInAccountFromIntent(data)

            if(task.isSuccessful){

                val account = task.result

                val credential = GoogleAuthProvider.getCredential(
                    account.idToken,
                    null
                )

                auth.signInWithCredential(credential)
                    .addOnCompleteListener {

                        if(it.isSuccessful){

                            val intent = Intent(this,
                                HomeActivity::class.java)

                            startActivity(intent)

                            finish()
                        }
                    }
            }
        }
    }
}