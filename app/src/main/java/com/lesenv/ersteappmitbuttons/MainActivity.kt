package com.lesenv.ersteappmitbuttons

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform
import com.lesenv.ersteappmitbuttons.databinding.ActivityMainBinding

import android.widget.TextView
import android.widget.Toast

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
        val newTask = py.getModule("tasks").callAttr("choose_task")
        val newTaskString = newTask.callAttr("string").toString()
// bei Arnd
        // finding the textView
        val textView: TextView = findViewById(R.id.tw_task)
        //// Set an onClickListener to show a Toast message
        textView.setText(newTaskString)
        //textView.setOnClickListener {
        //    Toast.makeText(this, "COMPUTER SCIENCE PORTAL", Toast.LENGTH_SHORT).show()
        //}
    }
}