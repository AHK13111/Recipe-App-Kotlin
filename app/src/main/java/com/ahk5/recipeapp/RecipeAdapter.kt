package com.ahk5.recipeapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// This class connects your data (List<Recipe>) to the RecyclerView
class RecipeAdapter(
    private val recipeList: List<Recipe>,       // The list of recipes to display
    private val onItemClick: (Recipe) -> Unit   // A function to handle clicks
) : RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    // 1. ViewHolder Class: Holds the views for ONE row (item_recipe.xml)
    class RecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.ivRecipeImage)
        val titleView: TextView = itemView.findViewById(R.id.tvRecipeName)
        val descView: TextView = itemView.findViewById(R.id.tvRecipeShortDesc)
    }

    // 2. onCreateViewHolder: Creates a new view for a row when needed
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recipe, parent, false)
        return RecipeViewHolder(view)
    }

    // 3. onBindViewHolder: Puts the actual data into the view for a specific row
    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        val recipe = recipeList[position]

        // Set text
        holder.titleView.text = recipe.title
        holder.descView.text = recipe.description

        // Set image (use a default if 0)
        if (recipe.imageResId != 0) {
            holder.imageView.setImageResource(recipe.imageResId)
        } else {
            holder.imageView.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        // Handle Click Event
        holder.itemView.setOnClickListener {
            onItemClick(recipe)
        }
    }

    // 4. getItemCount: Tells the RecyclerView how many items are in the list
    override fun getItemCount() = recipeList.size
}