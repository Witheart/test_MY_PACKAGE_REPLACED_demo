package com.example.my_package_replaced_demo
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.Toast

class MainActivity : Activity() {

    private val packageReplacedReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {}
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("broadcast_test", Context.MODE_PRIVATE)
        val ts = prefs.getLong("my_package_replaced_time", 0L) // 获取上次接收到广播的时间，获取不到则时间置0
        if (ts > 0L) { // 时间大于0，说明接收到了
            val msg = "检测到 MY_PACKAGE_REPLACED，应用进行了更新！时间=${java.util.Date(ts)}"
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
            Log.d("MainActivity", msg)
             prefs.edit().remove("my_package_replaced_time").apply() // 清除保存的时间戳，确保更新提示只在更新后出现一次
        } else {
            val msg = "未检测到 MY_PACKAGE_REPLACED，应用没有更新"
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
            Log.d("MainActivity", "尚未检测到 MY_PACKAGE_REPLACED")
        }
    }
}