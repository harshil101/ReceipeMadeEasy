package com.example.receipemadeeasy

import com.example.receipemadeeasy.data.RecipeRepository
import com.example.receipemadeeasy.model.RecipeCategory
import com.example.receipemadeeasy.ui.RecipeViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class RecipeViewModelTest {

    private lateinit var viewModel: RecipeViewModel

    @Before
    fun setUp() {
        viewModel = RecipeViewModel(RecipeRepository())
    }

    @Test
    fun initialUiState_hasAllRecipesLoaded() {
        val state = viewModel.uiState.value
        assertEquals(10, state.recipes.size)
        assertEquals(10, state.filteredRecipes.size)
        assertNull(state.selectedRecipeId)
        assertEquals("", state.searchQuery)
        assertEquals(RecipeCategory.ALL, state.selectedCategory)
        assertTrue(state.favoriteRecipeIds.isEmpty())
        assertTrue(state.checkedIngredientIds.isEmpty())
    }

    @Test
    fun selectRecipe_updatesSelectedRecipeIdAndObject() {
        viewModel.selectRecipe("recipe_1")
        val state = viewModel.uiState.value
        assertEquals("recipe_1", state.selectedRecipeId)
        assertNotNull(state.selectedRecipe)
        assertEquals("Chocolate Lava Cake", state.selectedRecipe?.title)

        viewModel.selectRecipe(null)
        assertNull(viewModel.uiState.value.selectedRecipeId)
        assertNull(viewModel.uiState.value.selectedRecipe)
    }

    @Test
    fun toggleFavorite_addsAndRemovesFavoriteId() {
        viewModel.toggleFavorite("recipe_1")
        assertTrue(viewModel.uiState.value.favoriteRecipeIds.contains("recipe_1"))

        viewModel.toggleFavorite("recipe_1")
        assertFalse(viewModel.uiState.value.favoriteRecipeIds.contains("recipe_1"))
    }

    @Test
    fun filterByCategory_filtersRecipesCorrectly() {
        viewModel.filterByCategory(RecipeCategory.PIES)
        val state = viewModel.uiState.value
        assertEquals(RecipeCategory.PIES, state.selectedCategory)
        assertTrue(state.filteredRecipes.all { it.category == RecipeCategory.PIES })
        assertEquals(2, state.filteredRecipes.size)
    }

    @Test
    fun filterBySearchText_filtersRecipesByTitleOrIngredient() {
        viewModel.filterBySearchText("Chocolate")
        val state = viewModel.uiState.value
        assertEquals("Chocolate", state.searchQuery)
        assertTrue(state.filteredRecipes.isNotEmpty())
        assertTrue(state.filteredRecipes.any { it.title.contains("Chocolate", ignoreCase = true) })
    }

    @Test
    fun toggleIngredientChecked_togglesCheckedState() {
        viewModel.toggleIngredientChecked("ing_1_1")
        assertTrue(viewModel.uiState.value.checkedIngredientIds.contains("ing_1_1"))

        viewModel.toggleIngredientChecked("ing_1_1")
        assertFalse(viewModel.uiState.value.checkedIngredientIds.contains("ing_1_1"))
    }
}
