package com.example.salonthew

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)




        val txtServices: TextView = findViewById(R.id.txtServices)
        val txtProfile: TextView = findViewById(R.id.txtProfile)
        val imgHome: ImageView = findViewById(R.id.navHome)
        val imgProfile: ImageView = findViewById(R.id.navProfile)
        val imgTools: ImageView = findViewById(R.id.navTools)

        // Top navigation
        txtServices.setOnClickListener {
            startActivity(Intent(this, ServicesActivity::class.java))
        }
        txtProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Bottom navigation
        imgHome.setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        imgProfile.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        imgTools.setOnClickListener { startActivity(Intent(this, ServicesActivity::class.java)) }






    }
}
