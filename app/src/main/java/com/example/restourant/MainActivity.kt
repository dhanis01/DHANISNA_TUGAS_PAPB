package com.example.restourant

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun openMenu1(view: View) {
        startActivity(Intent(this, Menu1Activity::class.java))
    }

    fun openMenu2(view: View) {
        startActivity(Intent(this, Menu2Activity::class.java))
    }

    fun openMenu3(view: View) {
        startActivity(Intent(this, Menu3Activity::class.java))
    }

    fun openMenu4(view: View) {
        startActivity(Intent(this, Menu4Activity::class.java))
    }

    fun openMenu5(view: View) {
        startActivity(Intent(this, Menu5Activity::class.java))
    }

    fun openMenu6(view: View) {
        startActivity(Intent(this, Menu6Activity::class.java))
    }

    fun openMenu7(view: View) {
        startActivity(Intent(this, Menu7Activity::class.java))
    }

    fun openMenu8(view: View) {
        startActivity(Intent(this, Menu8Activity::class.java))
    }

    fun openMenu9(view: View) {
        startActivity(Intent(this, Menu9Activity::class.java))
    }

    fun openMenu10(view: View) {
        startActivity(Intent(this, Menu10Activity::class.java))
    }

    fun openMenu11(view: View) {
        startActivity(Intent(this, Menu11Activity::class.java))
    }
    fun openMenu12(view: View) {
        startActivity(Intent(this, Menu12Activity::class.java))
    }
}