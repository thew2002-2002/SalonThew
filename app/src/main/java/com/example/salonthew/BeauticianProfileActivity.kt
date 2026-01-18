package com.example.salonthew

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class BeauticianProfileActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.beautician_profile)

        // Back button
        val imgBack: ImageView = findViewById(R.id.imgBackArrow)
        // Book appointment button
        val btnBookAppointment: Button = findViewById(R.id.btnBookAppointment)
        // Bottom nav
        val imgHome: ImageView = findViewById(R.id.navHome)
        val imgProfile: ImageView = findViewById(R.id.navProfile)
        val imgTools: ImageView = findViewById(R.id.navTools)

        // Back → Find Beautician
        imgBack.setOnClickListener {
            startActivity(Intent(this, FindBeauticianActivity::class.java))
            finish()
        }

        // Book appointment → BookAppointmentActivity
        btnBookAppointment.setOnClickListener {
            startActivity(Intent(this, BookAppointmentActivity::class.java))
        }

        // Bottom navigation
        imgHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        imgProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        imgTools.setOnClickListener {
            startActivity(Intent(this, ServicesActivity::class.java))
        }
    }
}
