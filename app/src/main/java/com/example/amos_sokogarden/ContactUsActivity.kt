package com.example.amos_sokogarden

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContactUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here
        val sendsms: Button=findViewById(R.id.sms)
        val whatsapp: Button=findViewById(R.id.whatsapp)
        val callus: Button=findViewById(R.id.call)

        //set Onclick listener

        val calBtn : Button = findViewById(R.id.call)
        calBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0705339449"))
            startActivity(intent)
        }
//        end of btn
        val textBtn : Button = findViewById(R.id.sms)
        textBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("smsto:0705339449")
                putExtra("sms_body","Hello this is a text message")

            }
            startActivity(intent)
        }
//        end of code
        val whatsappBtn: Button = findViewById(R.id.whatsapp)
        whatsappBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/0705339449"))
            startActivity(intent)
        }

    }
}