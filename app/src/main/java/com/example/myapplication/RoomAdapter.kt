package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class RoomAdapter(
    private var rooms: MutableList<Room>,
    private val onEditClick: (Room, Int) -> Unit,
    private val onDeleteClick: (Room, Int) -> Unit
) : RecyclerView.Adapter<RoomAdapter.RoomViewHolder>() {

    class RoomViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvRoomName: TextView = view.findViewById(R.id.tvRoomName)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val layoutTenantInfo: LinearLayout = view.findViewById(R.id.layoutTenantInfo)
        val tvTenantName: TextView = view.findViewById(R.id.tvTenantName)
        val tvTenantPhone: TextView = view.findViewById(R.id.tvTenantPhone)
        val btnEdit: Button = view.findViewById(R.id.btnEdit)
        val btnDelete: Button = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoomViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_room, parent, false)
        return RoomViewHolder(view)
    }

    override fun onBindViewHolder(holder: RoomViewHolder, position: Int) {
        val room = rooms[position]
        holder.tvRoomName.text = "Phòng: ${room.name} (${room.id})"
        holder.tvPrice.text = "Giá thuê: ${room.price} VNĐ"

        if (room.isRented) {
            holder.tvStatus.text = "Đã thuê"
            holder.tvStatus.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, android.R.color.holo_red_dark))
            holder.layoutTenantInfo.visibility = View.VISIBLE
            holder.tvTenantName.text = "Người thuê: ${room.tenantName}"
            holder.tvTenantPhone.text = "SĐT: ${room.tenantPhone}"
        } else {
            holder.tvStatus.text = "Còn trống"
            holder.tvStatus.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, android.R.color.holo_green_dark))
            holder.layoutTenantInfo.visibility = View.GONE
        }

        holder.btnEdit.setOnClickListener { onEditClick(room, position) }
        holder.btnDelete.setOnClickListener { onDeleteClick(room, position) }
    }

    override fun getItemCount() = rooms.size

    fun updateData(newRooms: List<Room>) {
        rooms = newRooms.toMutableList()
        notifyDataSetChanged()
    }
}