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
        checkBroadcastExistence()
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