package com.example.myapplication

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class L42EventHandlerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.l4_2eventhandler)

        val checkBoxIphone = findViewById<CheckBox>(R.id.checkBoxIphone)
        val checkBoxAndroid = findViewById<CheckBox>(R.id.checkBoxAndroid)
        val checkBoxWindowMobile = findViewById<CheckBox>(R.id.checkBoxWindowMobile)
        val radioGroupGender = findViewById<RadioGroup>(R.id.radioGroupGender)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val spinnerCountry = findViewById<Spinner>(R.id.spinnerCountry)
        val spinnerUniversity = findViewById<Spinner>(R.id.spinnerUniversity)
        val buttonSubmit = findViewById<Button>(R.id.buttonSubmit)
        val textViewResult = findViewById<TextView>(R.id.textViewResult)

        val countries = arrayOf("Vietnam", "USA", "UK", "Japan")
        val countryAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, countries)
        countryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCountry.adapter = countryAdapter

        val universities = arrayOf("PTIT", "HUST", "VNU", "FPT")
        val universityAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, universities)
        universityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerUniversity.adapter = universityAdapter

        buttonSubmit.setOnClickListener {
            var result = "Selected Phone: "
            if (checkBoxIphone.isChecked) {
                result += "iPhone "
            }
            if (checkBoxAndroid.isChecked) {
                result += "Android "
            }
            if (checkBoxWindowMobile.isChecked) {
                result += "Window Mobile"
            }

            val selectedGenderId = radioGroupGender.checkedRadioButtonId
            if (selectedGenderId != -1) {
                val selectedRadioButton = findViewById<RadioButton>(selectedGenderId)
                result += "\nGender: ${selectedRadioButton.text}"
            }

            result += "\nRomance: ${ratingBar.rating}"
            result += "\nCountry: ${spinnerCountry.selectedItem}"
            result += "\nUniversity: ${spinnerUniversity.selectedItem}"

            textViewResult.text = "Result:\n$result"
        }
    }
}
