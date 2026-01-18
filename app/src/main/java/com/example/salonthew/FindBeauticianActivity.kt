package com.example.salonthew

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FindBeauticianActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.find_beautician)

        val txtMrsJeshika: TextView = findViewById(R.id.tvBeautician1)
        val imgHome: ImageView = findViewById(R.id.navHome)
        val imgProfile: ImageView = findViewById(R.id.navProfile)
        val imgTools: ImageView = findViewById(R.id.navTools)

        txtMrsJeshika.setOnClickListener {
            startActivity(Intent(this, BeauticianProfileActivity::class.java))
        }

        imgHome.setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        imgProfile.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        imgTools.setOnClickListener { startActivity(Intent(this, ServicesActivity::class.java)) }
    }
}
