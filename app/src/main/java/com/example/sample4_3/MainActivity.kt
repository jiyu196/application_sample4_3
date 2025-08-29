package com.example.sample4_3

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun movePage2(view: View) {
        val intent = Intent(this, page2::class.java)
        startActivity(intent)
    // page1까지만 그냥쓰면 변수로 인식할 수 있기 때문에  ::class.java로 자바라는걸 알려줘야함.
    }
    fun movePage1(view: View) {
        val intent = Intent(this, page1::class.java)
    }


}