package com.example.myapplication

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.widget.Toast

class MyService : Service() {

    private val handler = Handler(Looper.getMainLooper())
    private lateinit var runnable: Runnable

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Toast.makeText(this, "Service Started", Toast.LENGTH_SHORT).show()
        
        runnable = object : Runnable {
            override fun run() {
                Toast.makeText(applicationContext, "Service is running...", Toast.LENGTH_SHORT).show()
                handler.postDelayed(this, 5000)
            }
        }
        
        handler.post(runnable)
        
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(runnable)
        Toast.makeText(this, "Service Stopped", Toast.LENGTH_SHORT).show()
    }
}
