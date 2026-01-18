package com.example.salonthew

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ServicesActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_services)

        // Gold Facial button
        findViewById<Button>(R.id.btnGoldFacial).setOnClickListener {
            startActivity(Intent(this, GoldFacialActivity::class.java))
        }

        // Bottom nav
        findViewById<ImageView>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
        findViewById<ImageView>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        findViewById<ImageView>(R.id.navTools).setOnClickListener {
            startActivity(Intent(this, ServicesActivity::class.java))
        }
    }
}
