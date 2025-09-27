package com.example.my_package_replaced_demo

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class MyPackageReplacedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val tag = "MyPackageReplacedRcvr"
        Log.d(tag, "Received MY_PACKAGE_REPLACED. intent=$intent")
        // 写入 SharedPreferences，记录收到了广播
        context?.let {
            try {
                val prefs = it.getSharedPreferences("broadcast_test", Context.MODE_PRIVATE)
                prefs.edit().putLong("my_package_replaced_time", System.currentTimeMillis()).apply()
            } catch (e: Exception) {
                Log.e(tag, "Failed to save pref", e)
            }
            Toast.makeText(it, "MY_PACKAGE_REPLACED 收到", Toast.LENGTH_SHORT).show()
        }
    }
}