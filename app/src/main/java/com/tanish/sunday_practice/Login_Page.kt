package com.tanish.sunday_practice

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class Login_Page : AppCompatActivity() {
    lateinit var etlogin: EditText
    lateinit var etbutton: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        etbutton = findViewById(R.id.button)

        etlogin = findViewById(R.id.text)

        etbutton.setOnClickListener {

            val username = etlogin.text.toString().trim()

            if (username.isEmpty()) {
                etlogin.error = "No username"
                return@setOnClickListener
            }

            if (username.equals( "tanish")) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()

                val intent = Intent(this@Login_Page, Data_Shows::class.java).apply {


                    putExtra("username", username)

                }
                startActivity(intent)
                finish()


            } else {
                Toast.makeText(this, "Wrong username", Toast.LENGTH_SHORT).show()
            }
        }
    }
    }