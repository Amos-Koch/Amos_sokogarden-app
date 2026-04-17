package com.example.amos_sokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here

        //create variables for the views
        val productNameTxt: TextView=findViewById(R.id.product_name)
        val productDescTxt: TextView=findViewById(R.id.product_description)
        val productCostTxt: TextView=findViewById(R.id.product_cost)
        val productImgView: ImageView=findViewById(R.id.product_photo)

        //retrive product info from intent

        val productName=intent.getStringExtra("product_name")
        val productCost=intent.getIntExtra("product_cost",0)
        val productDesc=intent.getStringExtra("product_description")
        val  productImg=intent.getStringExtra("product_image")


        productNameTxt.text=productName
        productCostTxt.text="ksh $productCost"
        productDescTxt.text=productDesc


        val imgUrl="https://amkoch128.alwaysdata.net/static/images/$productImg"


        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)

        //handle pay now
        val phoneEditText: EditText=findViewById(R.id.phonebtn)
        val payBtn : Button=findViewById(R.id.payBtn)


        payBtn.setOnClickListener {
            val data= RequestParams()


            val phone=phoneEditText.text.toString()

            if(phone.length!=12){
                Toast.makeText(applicationContext,"Enter a valid number", Toast.LENGTH_SHORT)

                data.put("phone", phone)
                data.put("amount", productCost)

                val api="https://amkoch128.alwaysdata.net/api/make_payment"

                val  helper= ApiHelper(applicationContext)
                helper.post(api,data)
            }
         }


    }
}