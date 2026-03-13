package com.example.myapplication

import android.app.DatePickerDialog
import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import java.util.Calendar

class Bai4FormActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var etDateOfBirth: EditText
    private lateinit var lvGroup: ListView
    private lateinit var llAdditionalInfo: LinearLayout
    private lateinit var spinnerMajor: Spinner
    private lateinit var etExpectedScore: EditText
    private lateinit var btnSubmit: Button
    private lateinit var tvResult: TextView
    private lateinit var toolbar: Toolbar

    private var selectedGroupPosition = ListView.INVALID_POSITION
    private var lastSelectedView: View? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.bai4_form)

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        etFullName = findViewById(R.id.etFullName)
        rgGender = findViewById(R.id.rgGender)
        etDateOfBirth = findViewById(R.id.etDateOfBirth)
        lvGroup = findViewById(R.id.lvGroup)
        llAdditionalInfo = findViewById(R.id.llAdditionalInfo)
        spinnerMajor = findViewById(R.id.spinnerMajor)
        etExpectedScore = findViewById(R.id.etExpectedScore)
        btnSubmit = findViewById(R.id.btnSubmit)
        tvResult = findViewById(R.id.tvResult)

        // Date of Birth Picker
        etDateOfBirth.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(this, {
                _, selectedYear, selectedMonth, selectedDay ->
                etDateOfBirth.setText("$selectedDay/${selectedMonth + 1}/$selectedYear")
            }, year, month, day).show()
        }

        // Group ListView
        val groups = arrayOf("8", "9", "10")
        val groupAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, groups)
        lvGroup.adapter = groupAdapter
        lvGroup.onItemClickListener = AdapterView.OnItemClickListener { _, view, position, _ ->
            // Reset last selected view's background
            lastSelectedView?.setBackgroundColor(Color.TRANSPARENT)

            // Set new selected view's background
            view.setBackgroundColor(ContextCompat.getColor(this, R.color.list_item_selected_color))

            // Update tracking variables
            selectedGroupPosition = position
            lastSelectedView = view
        }

        // Major Spinner
        val majors = arrayOf("Công nghệ thông tin", "Quản trị kinh doanh", "Ngôn ngữ Anh")
        val majorAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, majors)
        majorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerMajor.adapter = majorAdapter

        // Submit Button
        btnSubmit.setOnClickListener {
            val fullName = etFullName.text.toString()
            val selectedGenderId = rgGender.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) findViewById<RadioButton>(selectedGenderId).text.toString() else "Chưa chọn"
            val dob = etDateOfBirth.text.toString()

            val selectedGroup = if (selectedGroupPosition != ListView.INVALID_POSITION) lvGroup.getItemAtPosition(selectedGroupPosition).toString() else "Chưa chọn"

            var resultText = "--- Thông tin cơ bản ---\n"
            resultText += "Họ tên: $fullName\n"
            resultText += "Giới tính: $gender\n"
            resultText += "Ngày sinh: $dob\n"
            resultText += "Nhóm: $selectedGroup"

            if (llAdditionalInfo.visibility == View.VISIBLE) {
                val major = spinnerMajor.selectedItem.toString()
                val expectedScore = etExpectedScore.text.toString()
                resultText += "\n\n--- Thông tin thêm ---\n"
                resultText += "Ngành: $major\n"
                resultText += "Điểm kì vọng: $expectedScore"
            }

            tvResult.text = resultText
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.bai4_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_toggle_theme -> {
                showThemeSelectionDialog()
                true
            }
            R.id.menu_toggle_info -> {
                llAdditionalInfo.visibility = if (llAdditionalInfo.visibility == View.VISIBLE) View.GONE else View.VISIBLE
                true
            }
            R.id.menu_exit -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun showThemeSelectionDialog() {
        val themes = arrayOf("Sáng", "Tối")
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Chọn Theme")
        builder.setItems(themes) { _, which ->
            when (which) {
                0 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                1 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            }
        }
        val dialog = builder.create()
        dialog.show()
    }
}
