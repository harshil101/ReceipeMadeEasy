package com.example.receipemadeeasy.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.receipemadeeasy.model.Recipe
import com.example.receipemadeeasy.model.RecipeCategory
import com.example.receipemadeeasy.ui.RecipeUiState
import com.example.receipemadeeasy.ui.components.RecipeCard
import com.example.receipemadeeasy.ui.theme.ReceipeMadeEasyTheme

@Composable
fun RecipeCatalogScreen(
    recipes: List<Recipe>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedCategory: RecipeCategory,
    onCategorySelected: (RecipeCategory) -> Unit,
    favoriteRecipeIds: Set<String>,
    onToggleFavorite: (String) -> Unit,
    onRecipeSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    selectedRecipeId: String? = null
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        // Search bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Search dessert recipes...") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear search"
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                focusedBorderColor = MaterialTheme.colorScheme.primary
            )
        )

        // Horizontal scrolling Category Filter Chips
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(RecipeCategory.entries.toTypedArray()) { category ->
                val isSelected = category == selectedCategory
                FilterChip(
                    selected = isSelected,
                    onClick = { onCategorySelected(category) },
                    label = { Text(category.displayName) },
                    leadingIcon = if (isSelected) {
                        {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                modifier = Modifier.size(FilterChipDefaults.IconSize)
                            )
                        }
                    } else null,
                    shape = RoundedCornerShape(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Grid of RecipeCards or Empty State
        if (recipes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.SearchOff,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No recipes found",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "We couldn't find any recipes matching \"$searchQuery\". Try checking your spelling or clearing your filter.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    OutlinedButton(
                        onClick = {
                            onSearchQueryChange("")
                            onCategorySelected(RecipeCategory.ALL)
                        }
                    ) {
                        Text("Reset Filters")
                    }
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 220.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(recipes, key = { it.id }) { recipe ->
                    RecipeCard(
                        recipe = recipe,
                        isFavorite = recipe.id in favoriteRecipeIds,
                        isSelected = recipe.id == selectedRecipeId,
                        onRecipeClick = onRecipeSelect,
                        onToggleFavorite = onToggleFavorite
                    )
                }
            }
        }
    }
}

@Composable
fun RecipeCatalogScreen(
    uiState: RecipeUiState,
    onSearchQueryChange: (String) -> Unit,
    onCategorySelected: (RecipeCategory) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onRecipeSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    RecipeCatalogScreen(
        recipes = uiState.filteredRecipes,
        searchQuery = uiState.searchQuery,
        onSearchQueryChange = onSearchQueryChange,
        selectedCategory = uiState.selectedCategory,
        onCategorySelected = onCategorySelected,
        favoriteRecipeIds = uiState.favoriteRecipeIds,
        onToggleFavorite = onToggleFavorite,
        onRecipeSelect = onRecipeSelect,
        selectedRecipeId = uiState.selectedRecipeId,
        modifier = modifier
    )
}

@Preview(name = "Recipe Catalog Catalog Screen")
@Composable
fun RecipeCatalogScreenPreview() {
    val sampleRecipes = listOf(
        Recipe(
            id = "1",
            title = "Chocolate Lava Cake",
            description = "Decadent warm chocolate cake with a molten center.",
            category = RecipeCategory.CAKES,
            prepTimeMinutes = 20,
            cookTimeMinutes = 15,
            servings = 4,
            difficulty = "Medium",
            rating = 4.8,
            imageUrl = "https://images.unsplash.com/photo-1606313564200-e75d5e30476c",
            ingredients = emptyList(),
            instructions = emptyList(),
            calories = 450
        ),
        Recipe(
            id = "2",
            title = "Classic Lemon Pie",
            description = "Zesty lemon custard topped with fluffy meringue.",
            category = RecipeCategory.PIES,
            prepTimeMinutes = 30,
            cookTimeMinutes = 25,
            servings = 8,
            difficulty = "Hard",
            rating = 4.9,
            imageUrl = "https://images.unsplash.com/photo-1519869325930-281384150729",
            ingredients = emptyList(),
            instructions = emptyList(),
            calories = 380
        )
    )

    ReceipeMadeEasyTheme {
        RecipeCatalogScreen(
            recipes = sampleRecipes,
            searchQuery = "",
            onSearchQueryChange = {},
            selectedCategory = RecipeCategory.ALL,
            onCategorySelected = {},
            favoriteRecipeIds = setOf("1"),
            onToggleFavorite = {},
            onRecipeSelect = {}
        )
    }
}

@Preview(name = "Recipe Catalog Empty State")
@Composable
fun RecipeCatalogEmptyStatePreview() {
    ReceipeMadeEasyTheme {
        RecipeCatalogScreen(
            recipes = emptyList(),
            searchQuery = "Souffle",
            onSearchQueryChange = {},
            selectedCategory = RecipeCategory.FROZEN,
            onCategorySelected = {},
            favoriteRecipeIds = emptySet(),
            onToggleFavorite = {},
            onRecipeSelect = {}
        )
    }
}
