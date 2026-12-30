package com.example.receipemadeeasy.ui

import androidx.lifecycle.ViewModel
import com.example.receipemadeeasy.data.RecipeRepository
import com.example.receipemadeeasy.model.Recipe
import com.example.receipemadeeasy.model.RecipeCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RecipeUiState(
    val recipes: List<Recipe> = emptyList(),
    val filteredRecipes: List<Recipe> = emptyList(),
    val selectedRecipeId: String? = null,
    val searchQuery: String = "",
    val selectedCategory: RecipeCategory = RecipeCategory.ALL,
    val favoriteRecipeIds: Set<String> = emptySet(),
    val checkedIngredientIds: Set<String> = emptySet()
) {
    val selectedRecipe: Recipe?
        get() = recipes.find { it.id == selectedRecipeId }
}

class RecipeViewModel(
    private val repository: RecipeRepository = RecipeRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(RecipeUiState())
    val uiState: StateFlow<RecipeUiState> = _uiState.asStateFlow()

    init {
        loadRecipes()
    }

    private fun loadRecipes() {
        val allRecipes = repository.getRecipes()
        _uiState.update { currentState ->
            val filtered = filterRecipes(allRecipes, currentState.searchQuery, currentState.selectedCategory)
            currentState.copy(
                recipes = allRecipes,
                filteredRecipes = filtered
            )
        }
    }

    fun selectRecipe(recipeId: String?) {
        _uiState.update { it.copy(selectedRecipeId = recipeId) }
    }

    fun toggleFavorite(recipeId: String) {
        _uiState.update { currentState ->
            val updatedFavorites = currentState.favoriteRecipeIds.toMutableSet().apply {
                if (contains(recipeId)) remove(recipeId) else add(recipeId)
            }
            currentState.copy(favoriteRecipeIds = updatedFavorites)
        }
    }

    fun filterByCategory(category: RecipeCategory) {
        _uiState.update { currentState ->
            val filtered = filterRecipes(currentState.recipes, currentState.searchQuery, category)
            currentState.copy(
                selectedCategory = category,
                filteredRecipes = filtered
            )
        }
    }

    fun filterBySearchText(query: String) {
        _uiState.update { currentState ->
            val filtered = filterRecipes(currentState.recipes, query, currentState.selectedCategory)
            currentState.copy(
                searchQuery = query,
                filteredRecipes = filtered
            )
        }
    }

    fun setSearchQuery(query: String) = filterBySearchText(query)

    fun setSelectedCategory(category: RecipeCategory) = filterByCategory(category)

    fun toggleIngredientChecked(ingredientId: String) {
        _uiState.update { currentState ->
            val updatedChecked = currentState.checkedIngredientIds.toMutableSet().apply {
                if (contains(ingredientId)) remove(ingredientId) else add(ingredientId)
            }
            currentState.copy(checkedIngredientIds = updatedChecked)
        }
    }

    fun clearCheckedIngredients() {
        _uiState.update { it.copy(checkedIngredientIds = emptySet()) }
    }

    private fun filterRecipes(
        recipes: List<Recipe>,
        query: String,
        category: RecipeCategory
    ): List<Recipe> {
        val trimmedQuery = query.trim()
        return recipes.filter { recipe ->
            val matchesCategory = (category == RecipeCategory.ALL || recipe.category == category)
            val matchesQuery = trimmedQuery.isEmpty() ||
                recipe.title.contains(trimmedQuery, ignoreCase = true) ||
                recipe.description.contains(trimmedQuery, ignoreCase = true) ||
                recipe.ingredients.any { it.name.contains(trimmedQuery, ignoreCase = true) }
            matchesCategory && matchesQuery
        }
    }
}
