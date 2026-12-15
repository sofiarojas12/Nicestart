package com.sofia.nicestart

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load //importamte: esta es la extension de coil
import coil.imageLoader
class Splash : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)

        val mBack = findViewById<ImageView>(R.id.backView)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        mBack.load("https://images.unsplash.com/photo-1441974231531-c6227db76b6e") {
            crossfade(true)
            crossfade(1000)

            error(android.R.drawable.stat_notify_error)

            // placeholder(R.drawable.girl)
        }
        //abrir login
            openApp()

        val thunder : ImageView? = findViewById(R.id.logoSplash)
        val myanim: Animation = AnimationUtils.loadAnimation(this, R.anim.fadein, )
        thunder?.startAnimation(myanim)
    }
    private fun openApp(){
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this@Splash, Login::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
            }
            startActivity(intent)
        }, 5000)
    }
}