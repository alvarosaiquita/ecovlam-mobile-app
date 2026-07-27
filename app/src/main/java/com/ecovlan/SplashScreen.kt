package com.ecovlan

import android.app.ActivityOptions
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.view.WindowManager
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.android.synthetic.main.activity_splash_screen.*


class SplashScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN)
        supportActionBar?.hide()
        setContentView(R.layout.activity_splash_screen)

        //Animaciones
        var animacion:Animation = AnimationUtils.loadAnimation(this,R.anim.desplazamiento_arriba)
        var ecovlam:ImageView = findViewById(R.id.imgEcovlam)
        var reciclaygana:ImageView = findViewById(R.id.imgReciclaYGana)

        ecovlam.setAnimation(animacion)
        reciclaygana.setAnimation(animacion)

        Handler().postDelayed({
            val i = Intent(applicationContext, Login::class.java)
            //val pairs: Array<Pair?> = arrayOfNulls<Pair>(2)
            var pairs = android.util.Pair<View, String>(imgEcovlam, "logoImageTrans")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                //val options = ActivityOptions.makeSceneTransitionAnimation(this@SplashScreen, pairs)
                //val options = ActivityOptions.makeSceneTransitionAnimation(applicationContext as SplashScreen,Pair<View, String>(imgEcovlam, "logoImageTrans"))
                val options:ActivityOptions = ActivityOptions.makeSceneTransitionAnimation(this,pairs)
                startActivity(i, options.toBundle())
                finish()
            } else {
                startActivity(i)
                finish()
            }
        }, 1000) //2500
    }
}

