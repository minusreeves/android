package com.example.bai8



import android.os.Bundle

import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.JsonParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL


class MainActivity : AppCompatActivity() {
    lateinit var rcv : RecyclerView
    lateinit var adapter: ForcastAdapter
    lateinit var txtTemp: TextView   // [MỚI THÊM] ô hiện nhiệt độ hiện tại
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        txtTemp = findViewById(R.id.txtTemp)   // [MỚI THÊM] lấy TextView nhiệt độ hiện tại
        // [SỬA] thêm "&current=temperature_2m" vào cuối URL để API trả về nhiệt độ hiện tại
        connectToServer("https://api.open-meteo.com/v1/forecast?latitude=21.5942&longitude=105.8482&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_max&timezone=Asia%2FBangkok&forecast_days=7&current=temperature_2m")
    }

    fun connectToServer(url: String){
        lifecycleScope.launch(Dispatchers.IO) {
            val url = URL(url)
            val connect = url.openConnection() as HttpURLConnection
            connect.requestMethod = "GET"
            connect.setRequestProperty("Content-Type","application/json")
            val inputStream = connect.inputStream
            val reader = InputStreamReader(inputStream)
            val buffer = BufferedReader(reader)
            val result = buffer.readText()
            inputStream.close()
            connect.disconnect()
            val json = JsonParser.parseString(result).asJsonObject
            val daily = json.getAsJsonObject("daily")
            val date = daily.getAsJsonArray("time")
            val tempmax = daily.getAsJsonArray("temperature_2m_max")
            val tempmin = daily.getAsJsonArray("temperature_2m_min")
            val pro = daily.getAsJsonArray("precipitation_probability_max")

            // ===== [MỚI THÊM] Đọc nhiệt độ hiện tại từ mục "current" =====
            val current = json.getAsJsonObject("current")
            val tempNow = current.get("temperature_2m").asString
            // ===== [HẾT PHẦN MỚI THÊM] =====

            for (i in 0..6) {
                var icon = R.drawable.comay
                when (pro[i].asInt) {
                    in 0..30 -> icon = R.drawable.nang
                    in 31..59 -> icon = R.drawable.comay
                    else -> icon = R.drawable.mua
                }
                val item = ForcastClass(
                    icon,
                    date[i].asString,
                    tempmax[i].asString,
                    tempmin[i].asString
                )
                forcastList.add(item)
            }
            withContext(Dispatchers.Main){
                rcv = findViewById(R.id.recyclerView)
                adapter = ForcastAdapter(applicationContext)
                rcv.layoutManager = LinearLayoutManager(applicationContext)
                rcv.adapter = adapter
                txtTemp.text = tempNow + "°C"   // [MỚI THÊM] hiện nhiệt độ hiện tại lên màn hình
            }
        }

    }
}