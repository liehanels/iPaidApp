package com.example.ipaidapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var fines: Array<String>
    lateinit var finesAmount: Array<Int>
    lateinit var input: String
    lateinit var output: String
    var counter: Int = 0
    var found: Boolean = false
    lateinit var tvoutput: TextView
    lateinit var tvinput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }//ViewCompat
        tvoutput = findViewById(R.id.tvOutput)
        tvinput = findViewById(R.id.edtSearch)
        val button = findViewById<Button>(R.id.btnSearch)

        initialiseVariables()

        button.setOnClickListener {

            initialiseButton()

            output = searchFine(input)

            tvoutput.text = output
        }//button
    }//onCreate
    fun initialiseVariables(){
        fines = arrayOf("Speeding", "DUI", "Dangerous Driving", "Unlicensed Driving")
        finesAmount = arrayOf(100, 400, 300, 250)
        input = ""
        output = ""
    }

    fun initialiseButton(){
        input = tvinput.text.toString()
        counter = 0
        found = false
    }
    fun searchFine(inputSearch: String): String{
        counter = 0
        while (counter < fines.size) {
            if (fines[counter] == inputSearch) {
                found = true
                break
            }
            counter++
        }
        if (found) {
            return "Fine: ${fines[counter]} - Amount: R${finesAmount[counter]}"
        } else {
            return "No record found for '$input'."
        }
    }
}//MainActivity