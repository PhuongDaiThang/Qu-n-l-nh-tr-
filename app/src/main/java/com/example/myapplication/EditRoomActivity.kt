package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditRoomActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_room)

        val etRoomId = findViewById<EditText>(R.id.etRoomId)
        val etRoomName = findViewById<EditText>(R.id.etRoomName)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val cbIsRented = findViewById<CheckBox>(R.id.cbIsRented)
        val layoutTenantInput = findViewById<LinearLayout>(R.id.layoutTenantInput)
        val etTenantName = findViewById<EditText>(R.id.etTenantName)
        val etTenantPhone = findViewById<EditText>(R.id.etTenantPhone)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val roomToEdit = intent.getSerializableExtra("ROOM") as? Room

        if (roomToEdit != null) {
            title = "Sửa thông tin phòng"
            etRoomId.setText(roomToEdit.id)
            etRoomId.isEnabled = false // Don't allow changing ID
            etRoomName.setText(roomToEdit.name)
            etPrice.setText(roomToEdit.price.toString())
            cbIsRented.isChecked = roomToEdit.isRented
            if (roomToEdit.isRented) {
                layoutTenantInput.visibility = View.VISIBLE
                etTenantName.setText(roomToEdit.tenantName)
                etTenantPhone.setText(roomToEdit.tenantPhone)
            }
        } else {
            title = "Thêm phòng mới"
        }

        cbIsRented.setOnCheckedChangeListener { _, isChecked ->
            layoutTenantInput.visibility = if (isChecked) View.VISIBLE else View.GONE
        }

        btnSave.setOnClickListener {
            val id = etRoomId.text.toString()
            val name = etRoomName.text.toString()
            val priceStr = etPrice.text.toString()
            val isRented = cbIsRented.isChecked
            val tenantName = etTenantName.text.toString()
            val tenantPhone = etTenantPhone.text.toString()

            if (id.isEmpty() || name.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (isRented && (tenantName.isEmpty() || tenantPhone.isEmpty())) {
                Toast.makeText(this, "Vui lòng nhập thông tin người thuê", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val price = priceStr.toDoubleOrNull() ?: 0.0
            val room = Room(id, name, price, isRented, if (isRented) tenantName else null, if (isRented) tenantPhone else null)

            val resultIntent = Intent()
            resultIntent.putExtra("ROOM", room)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}