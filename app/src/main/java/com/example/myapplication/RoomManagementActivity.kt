package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class RoomManagementActivity : AppCompatActivity() {

    private lateinit var adapter: RoomAdapter
    private val roomList = mutableListOf<Room>()
    private var editingPosition: Int = -1

    private val editRoomLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val room = result.data?.getSerializableExtra("ROOM") as? Room
            if (room != null) {
                if (editingPosition != -1) {
                    // Update
                    roomList[editingPosition] = room
                    editingPosition = -1
                    Toast.makeText(this, "Đã cập nhật phòng", Toast.LENGTH_SHORT).show()
                } else {
                    // Create
                    roomList.add(room)
                    Toast.makeText(this, "Đã thêm phòng mới", Toast.LENGTH_SHORT).show()
                }
                adapter.notifyDataSetChanged()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_room_management)

        // Mock data
        if (roomList.isEmpty()) {
            roomList.add(Room("P101", "Phòng 101", 1500000.0, false))
            roomList.add(Room("P102", "Phòng 102", 2000000.0, true, "Nguyễn Văn A", "0987654321"))
        }

        val rvRooms = findViewById<RecyclerView>(R.id.rvRooms)
        val fabAddRoom = findViewById<FloatingActionButton>(R.id.fabAddRoom)

        adapter = RoomAdapter(
            roomList,
            onEditClick = { room, position ->
                editingPosition = position
                val intent = Intent(this, EditRoomActivity::class.java)
                intent.putExtra("ROOM", room)
                editRoomLauncher.launch(intent)
            },
            onDeleteClick = { room, position ->
                showDeleteConfirmation(position)
            }
        )

        rvRooms.layoutManager = LinearLayoutManager(this)
        rvRooms.adapter = adapter

        fabAddRoom.setOnClickListener {
            editingPosition = -1
            val intent = Intent(this, EditRoomActivity::class.java)
            editRoomLauncher.launch(intent)
        }
    }

    private fun showDeleteConfirmation(position: Int) {
        AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc chắn muốn xóa phòng này không?")
            .setPositiveButton("Xóa") { _, _ ->
                roomList.removeAt(position)
                adapter.notifyDataSetChanged()
                Toast.makeText(this, "Đã xóa phòng", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}