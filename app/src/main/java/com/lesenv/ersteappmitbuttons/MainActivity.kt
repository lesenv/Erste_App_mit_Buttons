package com.lesenv.ersteappmitbuttons

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.lesenv.ersteappmitbuttons.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var btn: Button
    private lateinit var evEditText: EditText

    private var result: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //*****don't know what that does
        // enableEdgeToEdge()
        //**** here too, I don't      vvvvvvvvvvvvvvvvvvvvvv
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (!Python.isStarted())
            Python.start(AndroidPlatform(this))

        val py = Python.getInstance()
        val absPath = py.getModule("app.py").callAttr("main").toString()
    }
}