package com.example.salonthew

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class PackageDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.package_details)

        val imgHome: ImageView = findViewById(R.id.navHome)
        val imgProfile: ImageView = findViewById(R.id.navProfile)
        val imgTools: ImageView = findViewById(R.id.navTools)
        val btnBeautician: Button = findViewById(R.id.btnBeautician)

        imgHome.setOnClickListener { startActivity(Intent(this, HomeActivity::class.java)) }
        imgProfile.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        imgTools.setOnClickListener { startActivity(Intent(this, ServicesActivity::class.java)) }

        btnBeautician.setOnClickListener {
            startActivity(Intent(this, FindBeauticianActivity::class.java))
        }
    }
}
