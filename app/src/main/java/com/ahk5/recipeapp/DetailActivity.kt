package com.ahk5.recipeapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // 1. Get Views
        val ivImage: ImageView = findViewById(R.id.ivDetailIm)
        val tvTitle: TextView = findViewById(R.id.tvDetailTi)
        val tvDesc: TextView = findViewById(R.id.tvDetailDe)
        val tvRecipe: TextView = findViewById(R.id.tvDetailRe) // This is your recipe text view

        // 2. Get Data from Intent
        // Note: We use the Recipe class which now includes instructions
        val recipe = intent.getParcelableExtra<Recipe>("RECIPE_DATA")

        // 3. Set Data to Views
        if (recipe != null) {
            tvTitle.text = recipe.title
            tvDesc.text = recipe.description
            tvRecipe.text = recipe.instructions

            if (recipe.imageResId != 0) {
                ivImage.setImageResource(recipe.imageResId)
            } else {
                // Fallback image if one isn't found
                ivImage.setImageResource(android.R.drawable.ic_menu_gallery)
            }
        }
    }
}