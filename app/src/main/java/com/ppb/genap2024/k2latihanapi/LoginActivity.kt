package com.ppb.genap2024.k2latihanapi

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ppb.genap2024.k2latihanapi.api.ApiClient
import com.ppb.genap2024.k2latihanapi.auth.AuthViewModel
import com.ppb.genap2024.k2latihanapi.databinding.ActivityLoginBinding
import com.ppb.genap2024.k2latihanapi.session.SessionManager

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: AuthViewModel
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

/*        if (!sessionManager.getAuthToken().isNullOrEmpty()) {
            moveToMainActivity()
        }*/

        val apiService = ApiClient.getApiService(sessionManager)
        viewModel = AuthViewModel(apiService, sessionManager)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email dan Password tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.login(email, password)
            }
        }

        viewModel.isLoading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
            binding.btnLogin.isEnabled = !loading
        }

        viewModel.loginSuccess.observe(this) { isSuccess ->
            if (isSuccess == true) {
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                moveToMainActivity()
            }
        }

        viewModel.message.observe(this) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun moveToMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}