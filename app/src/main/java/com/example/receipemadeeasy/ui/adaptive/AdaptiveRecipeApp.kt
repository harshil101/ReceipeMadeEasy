package com.example.receipemadeeasy.ui.adaptive

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.layout.PaneAdaptedValue
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.receipemadeeasy.data.RecipeRepository
import com.example.receipemadeeasy.model.RecipeCategory
import com.example.receipemadeeasy.ui.RecipeUiState
import com.example.receipemadeeasy.ui.RecipeViewModel
import com.example.receipemadeeasy.ui.screens.RecipeCatalogScreen
import com.example.receipemadeeasy.ui.screens.RecipeDetailScreen
import com.example.receipemadeeasy.ui.theme.ReceipeMadeEasyTheme
import kotlinx.coroutines.launch

@Composable
fun AdaptiveRecipeApp(
    modifier: Modifier = Modifier,
    viewModel: RecipeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    AdaptiveRecipeContent(
        uiState = uiState,
        onSearchQueryChange = viewModel::setSearchQuery,
        onCategorySelected = viewModel::setSelectedCategory,
        onToggleFavorite = viewModel::toggleFavorite,
        onRecipeSelect = viewModel::selectRecipe,
        onToggleIngredientChecked = viewModel::toggleIngredientChecked,
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AdaptiveRecipeContent(
    uiState: RecipeUiState,
    onSearchQueryChange: (String) -> Unit,
    onCategorySelected: (RecipeCategory) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onRecipeSelect: (String?) -> Unit,
    onToggleIngredientChecked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val navigator = rememberListDetailPaneScaffoldNavigator<String>()
    val coroutineScope = rememberCoroutineScope()

    val isDualPane = navigator.scaffoldValue[ListDetailPaneScaffoldRole.Detail] == PaneAdaptedValue.Expanded &&
            navigator.scaffoldValue[ListDetailPaneScaffoldRole.List] == PaneAdaptedValue.Expanded

    // Dual-pane layout auto-selection requirement:
    // Automatically select the first recipe in the list if no recipe is selected or current selection is invalid
    LaunchedEffect(isDualPane, uiState.filteredRecipes, uiState.selectedRecipeId) {
        if (isDualPane) {
            if (uiState.selectedRecipeId == null && uiState.filteredRecipes.isNotEmpty()) {
                onRecipeSelect(uiState.filteredRecipes.first().id)
            } else if (uiState.selectedRecipeId != null && uiState.filteredRecipes.none { it.id == uiState.selectedRecipeId }) {
                if (uiState.filteredRecipes.isNotEmpty()) {
                    onRecipeSelect(uiState.filteredRecipes.first().id)
                }
            }
        }
    }

    // Handle back navigation in single-pane mode
    val canNavigateBack = navigator.canNavigateBack()
    BackHandler(enabled = canNavigateBack) {
        onRecipeSelect(null)
        coroutineScope.launch {
            navigator.navigateBack()
        }
    }

    ListDetailPaneScaffold(
        directive = navigator.scaffoldDirective,
        value = navigator.scaffoldValue,
        listPane = {
            AnimatedPane {
                RecipeCatalogScreen(
                    uiState = uiState,
                    onSearchQueryChange = onSearchQueryChange,
                    onCategorySelected = onCategorySelected,
                    onToggleFavorite = onToggleFavorite,
                    onRecipeSelect = { id ->
                        onRecipeSelect(id)
                        coroutineScope.launch {
                            navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, id)
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        },
        detailPane = {
            AnimatedPane {
                RecipeDetailScreen(
                    uiState = uiState,
                    onToggleFavorite = onToggleFavorite,
                    onToggleIngredientChecked = onToggleIngredientChecked,
                    onBackClick = if (!isDualPane && canNavigateBack) {
                        {
                            onRecipeSelect(null)
                            coroutineScope.launch {
                                navigator.navigateBack()
                            }
                        }
                    } else null,
                    modifier = Modifier.fillMaxSize()
                )
            }
        },
        modifier = modifier
    )
}

@Preview(name = "Phone Single-Pane", device = Devices.PHONE)
@Composable
fun AdaptiveRecipeAppPhonePreview() {
    val repo = RecipeRepository()
    val recipes = repo.getRecipes()
    ReceipeMadeEasyTheme {
        AdaptiveRecipeContent(
            uiState = RecipeUiState(
                recipes = recipes,
                filteredRecipes = recipes,
                selectedRecipeId = null
            ),
            onSearchQueryChange = {},
            onCategorySelected = {},
            onToggleFavorite = {},
            onRecipeSelect = {},
            onToggleIngredientChecked = {}
        )
    }
}

@Preview(name = "Tablet Dual-Pane", device = Devices.TABLET)
@Composable
fun AdaptiveRecipeAppTabletPreview() {
    val repo = RecipeRepository()
    val recipes = repo.getRecipes()
    ReceipeMadeEasyTheme {
        AdaptiveRecipeContent(
            uiState = RecipeUiState(
                recipes = recipes,
                filteredRecipes = recipes,
                selectedRecipeId = recipes.firstOrNull()?.id
            ),
            onSearchQueryChange = {},
            onCategorySelected = {},
            onToggleFavorite = {},
            onRecipeSelect = {},
            onToggleIngredientChecked = {}
        )
    }
}
