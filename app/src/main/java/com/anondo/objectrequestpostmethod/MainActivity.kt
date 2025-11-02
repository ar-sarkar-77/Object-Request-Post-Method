package com.anondo.objectrequestpostmethod

import android.os.Bundle
import android.util.Log
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.anondo.objectrequestpostmethod.databinding.ActivityMainBinding
import org.json.JSONObject

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)



        binding.btn.setOnClickListener {

            var queue = Volley.newRequestQueue(this)

            var url = "https://arsarkar.xyz/SMR_practices/object_post.php"

            var jsonObject = JSONObject()

            jsonObject.put("name" , binding.edName.text.toString())
            jsonObject.put("number" , binding.edNumber.text.toString())
            jsonObject.put("email" , binding.edEmail.text.toString())


            var objectRequest = JsonObjectRequest(Request.Method.POST , url ,jsonObject , {response->

                binding.textView.text = response.toString()

            },{error ->

            })

            queue.add(objectRequest)

        }

    }

}