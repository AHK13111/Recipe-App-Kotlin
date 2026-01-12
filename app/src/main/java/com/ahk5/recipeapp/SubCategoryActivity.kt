package com.ahk5.recipeapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SubCategoryActivity : AppCompatActivity() {

    // Define the variables for our views
    private lateinit var btn1: Button
    private lateinit var btn2: Button
    private lateinit var btn3: Button
    private lateinit var header: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sub_category)

        // 1. Find the views by ID
        btn1 = findViewById(R.id.btnOptions1)
        btn2 = findViewById(R.id.btnOptions2)
        btn3 = findViewById(R.id.btnOptions3)
        header = findViewById(R.id.Tsh)

        // 2. Get the Main Category passed from HomeActivity (e.g., "Breakfast")
        val mainCategory = intent.getStringExtra("CATEGORY") ?: "Breakfast"

        // Set the header title
        header.text = "$mainCategory Options"

        // 3. Change Button Names based on the Main Category
        if (mainCategory == "Drinks") {
            // If user clicked Drinks, show drink types
            setupButtons(mainCategory, "Soda", "Energy Drink", "Juice")
        } else if (mainCategory == "Dessert") {
            // If user clicked Dessert, show dessert types
            setupButtons(mainCategory, "Ice Cream", "Cake", "Pudding")
        } else {
            // Default for Breakfast, Lunch, Dinner (Food types)
            setupButtons(mainCategory, "Meat/Poultry", "Seafood", "Vegan")
        }
    }

    // Helper function to set text and click listeners for all 3 buttons
    private fun setupButtons(mainCat: String, opt1: String, opt2: String, opt3: String) {
        // Set the text on the buttons
        btn1.text = opt1
        btn2.text = opt2
        btn3.text = opt3

        // When clicked, go to MainActivity (The List) and pass BOTH categories
        btn1.setOnClickListener { openList(mainCat, opt1) }
        btn2.setOnClickListener { openList(mainCat, opt2) }
        btn3.setOnClickListener { openList(mainCat, opt3) }
    }

    // Function to start the next activity
    private fun openList(mainCat: String, subCat: String) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("CATEGORY", mainCat)       // e.g. "Breakfast"
        intent.putExtra("SUBCATEGORY", subCat)     // e.g. "Meat"
        startActivity(intent)
    }
}