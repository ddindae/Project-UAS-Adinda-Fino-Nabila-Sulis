package com.example.project260.activity

import android.os.Bundle
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.project260.Helper.ChangeNumberItemsListener
import com.example.project260.Helper.ManagmentCart
import com.example.project260.adapter.CartAdapter
import com.example.project260.databinding.ActivityCardBinding

class CartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCardBinding
    private lateinit var managmentCart: ManagmentCart
    private var tax: Double=0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityCardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart= ManagmentCart(this)

        window.setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )

        setVariable()
        initCartLits()
        calculatorCart()


    }

    private fun initCartLits() {
        binding.apply {
            viewCart.layoutManager=
                LinearLayoutManager(this@CartActivity, LinearLayoutManager.VERTICAL,false)
            viewCart.adapter=
                CartAdapter(managmentCart.getListCart(), this@CartActivity, object : ChangeNumberItemsListener {
                    override fun onChanged() {
                        calculatorCart()
                    }
                })
        }
    }

    private fun setVariable() {
        binding.backBtn.setOnClickListener { finish() }
    }

    private fun calculatorCart(){
        val percentTax=0.03
        val delivery=10.0
        tax= Math.round((managmentCart.getTotalFee() * percentTax) * 100) / 100.0
        val total=Math.round((managmentCart.getTotalFee() + tax + delivery) * 100) / 100.0
        val itemTotal= Math.round(managmentCart.getTotalFee() * 100) / 100.0


        with(binding){
            totalFeeTxt.text="$$itemTotal"
            taxTxt.text="$$tax"
            deliveryTxt.text="$$delivery"
            totalTxt.text="$$total"
        }
    }
}