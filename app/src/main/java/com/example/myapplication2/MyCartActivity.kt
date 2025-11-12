package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    private var quantity = 2
    private var price = 120 // Default price

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        val quantityTextView = findViewById<TextView>(R.id.quantity)
        val subtotalLabelTextView = findViewById<TextView>(R.id.subtotal_label)
        val totalAmountTextView = findViewById<TextView>(R.id.total_amount)
        val productPriceTextView = findViewById<TextView>(R.id.product_price)

        findViewById<ImageButton>(R.id.back_button).setOnClickListener {
            finish()
        }

        // Extract price from Intent extra
        val priceString = intent.getStringExtra("PRODUCT_PRICE")
        price = priceString?.toIntOrNull() ?: 120
        productPriceTextView.text = "$price$"


        findViewById<ImageButton>(R.id.minus_button).setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateTotals(quantityTextView, subtotalLabelTextView, totalAmountTextView)
            }
        }

        findViewById<ImageButton>(R.id.plus_button).setOnClickListener {
            quantity++
            updateTotals(quantityTextView, subtotalLabelTextView, totalAmountTextView)
        }

        findViewById<Button>(R.id.place_order_button).setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            startActivity(intent)
        }

        updateTotals(quantityTextView, subtotalLabelTextView, totalAmountTextView)
    }

    private fun updateTotals(quantityTextView: TextView, subtotalLabelTextView: TextView, totalAmountTextView: TextView) {
        quantityTextView.text = quantity.toString()
        val total = price * quantity
        subtotalLabelTextView.text = "Subtotal ($quantity items)"
        totalAmountTextView.text = "$total $"
    }


}
