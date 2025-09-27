package com.example.my_package_replaced_demo
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.Toast

class MainActivity : Activity() {  // 使用普通的 Activity 而不是 AppCompatActivity

    private val packageReplacedReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {}
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 你可以 setContentView(...) 如果需要 UI
        val prefs = getSharedPreferences("broadcast_test", Context.MODE_PRIVATE)
        val ts = prefs.getLong("my_package_replaced_time", 0L)
        if (ts > 0L) {
            val msg = "检测到 MY_PACKAGE_REPLACED，时间=${java.util.Date(ts)}"
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
            Log.d("MainActivity", msg)
            // 如果你想只检测一次，可在读取后清掉
            // prefs.edit().remove("my_package_replaced_time").apply()
        } else {
            Log.d("MainActivity", "尚未检测到 MY_PACKAGE_REPLACED")
        }
    }

    private fun checkBroadcastExistence() {
        try {
            val filter = IntentFilter("android.intent.action.MY_PACKAGE_REPLACED")
            registerReceiver(packageReplacedReceiver, filter)
            unregisterReceiver(packageReplacedReceiver)
            Toast.makeText(this, "广播存在且可注册", Toast.LENGTH_LONG).show()
            Log.d("BroadcastCheck", "验证成功")
        } catch (e: Exception) {
            Toast.makeText(this, "广播注册失败: ${e.message}", Toast.LENGTH_LONG).show()
            Log.e("BroadcastCheck", "验证失败", e)
        }
    }
}