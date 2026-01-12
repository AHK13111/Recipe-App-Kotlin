package com.ahk5.recipeapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Recipe(
    val title: String,
    val category: String,    // e.g. "Breakfast"
    val subCategory: String, // e.g. "Meat"
    val description: String,
    val imageResId: Int,
    val instructions: String
) : Parcelable