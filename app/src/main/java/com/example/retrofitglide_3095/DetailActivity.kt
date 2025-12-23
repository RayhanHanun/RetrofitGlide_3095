package com.example.retrofitglide_3095

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("EXTRA_NAME")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val avatarUrl = intent.getStringExtra("EXTRA_AVATAR_URL")

        val tvName: TextView = findViewById(R.id.tvNameDetail)
        val tvEmail: TextView = findViewById(R.id.tvEmailDetail)
        val imgAvatar: ImageView = findViewById(R.id.imgAvatarDetail)

        tvName.text = name
        tvEmail.text = email

        Glide.with(this)
            .load(avatarUrl)
            .into(imgAvatar)
    }
}
