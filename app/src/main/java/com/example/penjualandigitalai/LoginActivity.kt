package com.example.penjualandigitalai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            loginUser(username, password)

        }
    }

    private fun loginUser(
        username: String,
        password: String
    ) {

        val url =
            "http://10.0.2.2/penjualan_digital_api/login.php"

        val request =
            object : StringRequest(
                Method.POST,
                url,
                { response ->

                    val json =
                        JSONObject(response)

                    val status =
                        json.getString("status")

                    val message =
                        json.getString("message")

                    Toast.makeText(
                        this,
                        message,
                        Toast.LENGTH_SHORT
                    ).show()

                    if (status == "success") {

                        startActivity(
                            Intent(
                                this,
                                DashboardActivity::class.java
                            )
                        )

                        finish()
                    }

                },
                { error ->

                    Toast.makeText(
                        this,
                        error.message,
                        Toast.LENGTH_LONG
                    ).show()

                }
            ) {

                override fun getParams():
                        MutableMap<String, String> {

                    val params =
                        HashMap<String, String>()

                    params["username"] = username
                    params["password"] = password

                    return params
                }

            }

        Volley.newRequestQueue(this)
            .add(request)

    }

}