package com.example.hudson_wellnessapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OurServicesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_our_services)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        code comes here
        var some_text = findViewById<TextView>(R.id.servicesHeadline)
        some_text.setOnClickListener { some_text.text = "Test one" }
        val playGameBtn : Button = findViewById<Button>(R.id.gamebtn)
        val gameText : TextView = findViewById(R.id.gametext)
        playGameBtn.setOnClickListener {
            gameText.text = "Lets game on"
        }
        val arrayText  : Array<String> = arrayOf("Modcom","Out of class","You should get some sleep")
        val view : TextView = findViewById(R.id.servicesHeadline)
        fun iterateThruArray(view : TextView , array : Array<String>){
            var index : Int = 0
            view.
            setOnClickListener {
                if ( index < array.size){
                    view.text = array[index]
                }
                if (index == array.size - 1 ){
                    index=-1
                }
                    index++
            }

        }

        iterateThruArray(gameText,arrayText)
        val myShittyArray : Array<String> = arrayOf("Here's a list of things i dont have..","Good sleep","Sleep(bare minimm)","Sleep at the smallest ounce")
        iterateThruArray(view , myShittyArray)
        val prankArray : Array<String> = arrayOf("YOu do not listaen uhh🎉","And yet you drae to click again","dont find a job","maybe youll look for one if i told you that")
        val prankText : TextView = findViewById<TextView>(R.id.pranktext)
        iterateThruArray(prankText,prankArray)



    }



}