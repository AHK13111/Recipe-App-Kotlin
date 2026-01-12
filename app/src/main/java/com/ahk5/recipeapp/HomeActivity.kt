package com.ahk5.recipeapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        setupButton(R.id.btnBreakfast, "Breakfast")
        setupButton(R.id.btnLunch, "Lunch")
        setupButton(R.id.btnDinner, "Dinner")
        setupButton(R.id.btnDessert, "Dessert")
        setupButton(R.id.btnDrinks, "Drinks")
    }

    private fun setupButton(btnId: Int, category: String) {
        findViewById<Button>(btnId).setOnClickListener {
            // GO TO SUB-CATEGORY ACTIVITY NOW
            val intent = Intent(this, SubCategoryActivity::class.java)
            intent.putExtra("CATEGORY", category)
            startActivity(intent)
        }
    }
}