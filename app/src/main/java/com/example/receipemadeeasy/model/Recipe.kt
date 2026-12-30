package com.example.receipemadeeasy.model

data class Recipe(
    val id: String,
    val title: String,
    val description: String,
    val category: RecipeCategory,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val servings: Int,
    val difficulty: String,
    val rating: Double,
    val imageUrl: String,
    val ingredients: List<Ingredient>,
    val instructions: List<InstructionStep>,
    val calories: Int
)
