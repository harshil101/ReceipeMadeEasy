package com.example.receipemadeeasy.data

import com.example.receipemadeeasy.model.Ingredient
import com.example.receipemadeeasy.model.InstructionStep
import com.example.receipemadeeasy.model.Recipe
import com.example.receipemadeeasy.model.RecipeCategory

class RecipeRepository {

    fun getRecipes(): List<Recipe> = sampleRecipes

    fun getRecipeById(id: String): Recipe? {
        return sampleRecipes.find { it.id == id }
    }

    companion object {
        val sampleRecipes = listOf(
            Recipe(
                id = "recipe_1",
                title = "Chocolate Lava Cake",
                description = "Decadent, rich chocolate cakes with a molten liquid center. Served warm with a dusting of powdered sugar and fresh berries.",
                category = RecipeCategory.CAKES,
                prepTimeMinutes = 15,
                cookTimeMinutes = 12,
                servings = 2,
                difficulty = "Medium",
                rating = 4.9,
                imageUrl = "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_1_1", "High-quality Bittersweet Chocolate", "100g"),
                    Ingredient("ing_1_2", "Unsalted Butter", "1/2 cup (115g)"),
                    Ingredient("ing_1_3", "Eggs", "2 large"),
                    Ingredient("ing_1_4", "Egg Yolks", "2 large"),
                    Ingredient("ing_1_5", "Granulated Sugar", "1/4 cup"),
                    Ingredient("ing_1_6", "All-purpose Flour", "2 tbsp"),
                    Ingredient("ing_1_7", "Pinch of Salt", "1/8 tsp"),
                    Ingredient("ing_1_8", "Powdered Sugar (for dusting)", "1 tbsp")
                ),
                instructions = listOf(
                    InstructionStep(1, "Preheat oven to 425°F (220°C). Grease two ramekins with butter and dust with cocoa powder."),
                    InstructionStep(2, "Melt chopped bittersweet chocolate and unsalted butter together in a heatproof bowl set over simmering water until smooth."),
                    InstructionStep(3, "In a medium bowl, whisk together whole eggs, egg yolks, granulated sugar, and salt until light and slightly thickened."),
                    InstructionStep(4, "Gently fold melted chocolate mixture and flour into the egg mixture until just combined."),
                    InstructionStep(5, "Divide batter evenly between prepared ramekins. Bake for 12 minutes until edges are firm but center is soft."),
                    InstructionStep(6, "Let cool for 1 minute, run a knife around edges, invert onto plates, dust with powdered sugar and serve immediately.")
                ),
                calories = 450
            ),
            Recipe(
                id = "recipe_2",
                title = "Classic Tiramisu",
                description = "An authentic Italian no-bake dessert made of espresso-soaked ladyfingers layered with velvety mascarpone cream and finished with cocoa.",
                category = RecipeCategory.PUDDINGS,
                prepTimeMinutes = 30,
                cookTimeMinutes = 0,
                servings = 8,
                difficulty = "Medium",
                rating = 4.8,
                imageUrl = "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_2_1", "Mascarpone Cheese", "475g (16 oz)"),
                    Ingredient("ing_2_2", "Heavy Whipping Cream", "1 cup"),
                    Ingredient("ing_2_3", "Ladyfinger Biscuits (Savoiardi)", "24-30 biscuits"),
                    Ingredient("ing_2_4", "Freshly Brewed Espresso (cooled)", "1.5 cups"),
                    Ingredient("ing_2_5", "Egg Yolks", "4 large"),
                    Ingredient("ing_2_6", "Granulated Sugar", "3/4 cup"),
                    Ingredient("ing_2_7", "Dark Rum or Kahlúa", "2 tbsp"),
                    Ingredient("ing_2_8", "Unsweetened Cocoa Powder", "2 tbsp")
                ),
                instructions = listOf(
                    InstructionStep(1, "Beat egg yolks and sugar over a double boiler until pale and double in volume (about 6 minutes). Allow to cool."),
                    InstructionStep(2, "Whisk mascarpone cheese into egg yolk mixture until smooth and creamy."),
                    InstructionStep(3, "In a separate bowl, whip heavy cream to stiff peaks, then gently fold into mascarpone mixture."),
                    InstructionStep(4, "Combine cooled espresso and rum in a shallow bowl. Quickly dip each ladyfinger into espresso (1 sec per side)."),
                    InstructionStep(5, "Arrange ladyfingers in a single layer at the bottom of an 8x8 inch dish. Spread half of mascarpone cream over cookies."),
                    InstructionStep(6, "Repeat with a second layer of dipped ladyfingers and remaining cream. Cover and chill for at least 6 hours or overnight."),
                    InstructionStep(7, "Dust generously with cocoa powder right before serving.")
                ),
                calories = 380
            ),
            Recipe(
                id = "recipe_3",
                title = "New York Cheesecake",
                description = "Ultra-creamy, smooth, and rich baked cheesecake over a buttery graham cracker crust with a touch of lemon zest.",
                category = RecipeCategory.CAKES,
                prepTimeMinutes = 25,
                cookTimeMinutes = 60,
                servings = 12,
                difficulty = "Hard",
                rating = 4.9,
                imageUrl = "https://images.unsplash.com/photo-1533134242443-d4fd215305ad?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_3_1", "Cream Cheese (room temp)", "900g (32 oz)"),
                    Ingredient("ing_3_2", "Graham Cracker Crumbs", "1.5 cups"),
                    Ingredient("ing_3_3", "Unsalted Butter (melted)", "5 tbsp"),
                    Ingredient("ing_3_4", "Granulated Sugar", "1.25 cups"),
                    Ingredient("ing_3_5", "Sour Cream", "1 cup"),
                    Ingredient("ing_3_6", "Vanilla Extract", "1 tbsp"),
                    Ingredient("ing_3_7", "Large Eggs", "4 room temp"),
                    Ingredient("ing_3_8", "Lemon Zest", "1 tsp")
                ),
                instructions = listOf(
                    InstructionStep(1, "Mix graham cracker crumbs and melted butter. Press firmly into bottom of 9-inch springform pan. Bake at 350°F for 10 min."),
                    InstructionStep(2, "Beat cream cheese and sugar on medium-low speed until completely smooth with no lumps."),
                    InstructionStep(3, "Add sour cream, vanilla extract, and lemon zest. Beat until combined."),
                    InstructionStep(4, "Add eggs one at a time, mixing on low speed just until blended. Do not overmix."),
                    InstructionStep(5, "Pour filling over crust. Place pan in water bath. Bake at 325°F for 55-65 minutes until center wobbles slightly."),
                    InstructionStep(6, "Turn off oven, prop door open, and let sit 1 hour. Cool completely then chill for 8 hours before slicing.")
                ),
                calories = 520
            ),
            Recipe(
                id = "recipe_4",
                title = "French Macarons",
                description = "Delicate French almond meringue cookies with crisp shells, chewy interiors, and rich vanilla bean buttercream.",
                category = RecipeCategory.PASTRIES,
                prepTimeMinutes = 45,
                cookTimeMinutes = 15,
                servings = 16,
                difficulty = "Hard",
                rating = 4.7,
                imageUrl = "https://images.unsplash.com/photo-1569864358642-9d1684040f43?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_4_1", "Almond Flour (superfine)", "100g"),
                    Ingredient("ing_4_2", "Powdered Sugar", "100g"),
                    Ingredient("ing_4_3", "Aged Egg Whites", "70g (approx 2 eggs)"),
                    Ingredient("ing_4_4", "Granulated Sugar", "50g"),
                    Ingredient("ing_4_5", "Gel Food Coloring", "Few drops"),
                    Ingredient("ing_4_6", "Vanilla Bean Buttercream", "1/2 cup")
                ),
                instructions = listOf(
                    InstructionStep(1, "Sift almond flour and powdered sugar together twice into a large bowl."),
                    InstructionStep(2, "Whip egg whites until foamy, then gradually add granulated sugar while whipping to stiff, glossy peaks."),
                    InstructionStep(3, "Fold dry ingredients into meringue using the macaronage technique until batter flows like lava in a figure 8."),
                    InstructionStep(4, "Pipe 1.5-inch rounds onto parchment-lined baking sheet. Tap pan to release air bubbles."),
                    InstructionStep(5, "Let rest at room temp for 30-45 minutes until a skin forms and surfaces are no longer sticky."),
                    InstructionStep(6, "Bake at 300°F (150°C) for 14-16 minutes. Cool completely before sandwiching with vanilla buttercream.")
                ),
                calories = 160
            ),
            Recipe(
                id = "recipe_5",
                title = "Strawberry Shortcake",
                description = "Tender, flaky buttermilk biscuits loaded with macerated fresh sweet strawberries and freshly whipped cream.",
                category = RecipeCategory.CAKES,
                prepTimeMinutes = 20,
                cookTimeMinutes = 15,
                servings = 6,
                difficulty = "Easy",
                rating = 4.6,
                imageUrl = "https://images.unsplash.com/photo-1464305795204-6f5bbfc7fb81?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_5_1", "Fresh Strawberries (sliced)", "4 cups"),
                    Ingredient("ing_5_2", "Granulated Sugar", "1/2 cup divided"),
                    Ingredient("ing_5_3", "All-Purpose Flour", "2 cups"),
                    Ingredient("ing_5_4", "Baking Powder", "1 tbsp"),
                    Ingredient("ing_5_5", "Cold Unsalted Butter (cubed)", "1/2 cup"),
                    Ingredient("ing_5_6", "Buttermilk", "3/4 cup"),
                    Ingredient("ing_5_7", "Heavy Whipping Cream", "1 cup"),
                    Ingredient("ing_5_8", "Vanilla Extract", "1 tsp")
                ),
                instructions = listOf(
                    InstructionStep(1, "Toss sliced strawberries with 1/4 cup sugar. Let macerate at room temperature for 30 minutes until juicy."),
                    InstructionStep(2, "Whisk flour, remaining sugar, and baking powder. Cut in cold butter until coarse crumbs form."),
                    InstructionStep(3, "Stir in buttermilk until just combined. Gently pat dough 3/4-inch thick and cut 6 biscuits."),
                    InstructionStep(4, "Bake at 425°F for 12-15 minutes until golden brown. Cool on wire rack."),
                    InstructionStep(5, "Whip heavy cream with vanilla until soft peaks form."),
                    InstructionStep(6, "Split biscuits, top bottom halves with macerated strawberries and whipped cream, then top with remaining biscuit halves.")
                ),
                calories = 310
            ),
            Recipe(
                id = "recipe_6",
                title = "Mango Sticky Rice",
                description = "Classic Thai dessert featuring sweet glutinous rice infused with rich coconut milk, served with ripe yellow mango slices.",
                category = RecipeCategory.PUDDINGS,
                prepTimeMinutes = 20,
                cookTimeMinutes = 25,
                servings = 4,
                difficulty = "Easy",
                rating = 4.8,
                imageUrl = "https://images.unsplash.com/photo-1590080875515-8a3a8dc5735e?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_6_1", "Sweet Glutinous Rice", "1.5 cups"),
                    Ingredient("ing_6_2", "Coconut Milk", "1.5 cups"),
                    Ingredient("ing_6_3", "Palm Sugar or White Sugar", "1/2 cup"),
                    Ingredient("ing_6_4", "Salt", "1/2 tsp"),
                    Ingredient("ing_6_5", "Ripe Rataul or Champagne Mangoes", "2 peeled & sliced"),
                    Ingredient("ing_6_6", "Toasted Mung Beans or Sesame Seeds", "1 tbsp")
                ),
                instructions = listOf(
                    InstructionStep(1, "Soak glutinous rice in water for at least 4 hours (or overnight), then drain."),
                    InstructionStep(2, "Steam sticky rice in a cheesecloth-lined steamer for 20-25 minutes until tender."),
                    InstructionStep(3, "In a small saucepan, heat coconut milk, sugar, and salt until sugar dissolves (do not boil)."),
                    InstructionStep(4, "Pour 3/4 of warm coconut sauce over cooked rice. Cover and let absorb for 20 minutes."),
                    InstructionStep(5, "Serve warm sticky rice alongside fresh mango slices. Drizzle remaining coconut sauce on top and sprinkle toasted seeds.")
                ),
                calories = 340
            ),
            Recipe(
                id = "recipe_7",
                title = "Crème Brûlée",
                description = "Silky smooth vanilla bean custard topped with a contrasting layer of hard caramelized sugar shell.",
                category = RecipeCategory.PUDDINGS,
                prepTimeMinutes = 15,
                cookTimeMinutes = 40,
                servings = 4,
                difficulty = "Medium",
                rating = 4.9,
                imageUrl = "https://images.unsplash.com/photo-1470124182917-cc6e71b22ecc?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_7_1", "Heavy Cream", "2 cups"),
                    Ingredient("ing_7_2", "Vanilla Bean (scraped)", "1 pod"),
                    Ingredient("ing_7_3", "Egg Yolks", "5 large"),
                    Ingredient("ing_7_4", "Granulated Sugar", "1/2 cup"),
                    Ingredient("ing_7_5", "Turbinado Raw Sugar (for caramelizing)", "4 tbsp")
                ),
                instructions = listOf(
                    InstructionStep(1, "Preheat oven to 325°F (160°C). Heat heavy cream and vanilla pod/seeds in a saucepan until scalding."),
                    InstructionStep(2, "Whisk egg yolks and granulated sugar together until pale. Slowly temper in warm cream while whisking continuously."),
                    InstructionStep(3, "Strain custard mixture through a fine-mesh sieve and divide among 4 ramekins."),
                    InstructionStep(4, "Place ramekins in a baking dish and pour hot water halfway up sides (water bath)."),
                    InstructionStep(5, "Bake for 35-40 minutes until edges are set but center jiggles slightly. Chill in fridge for at least 3 hours."),
                    InstructionStep(6, "Sprinkle 1 tbsp raw sugar evenly over each custard. Torch with kitchen torch until caramelized and glass-like.")
                ),
                calories = 410
            ),
            Recipe(
                id = "recipe_8",
                title = "Key Lime Pie",
                description = "Tangy, refreshing tart filled with real Florida key lime juice and sweetened condensed milk in a graham cracker crust.",
                category = RecipeCategory.PIES,
                prepTimeMinutes = 20,
                cookTimeMinutes = 15,
                servings = 8,
                difficulty = "Easy",
                rating = 4.7,
                imageUrl = "https://images.unsplash.com/photo-1519869325930-281384150729?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_8_1", "Graham Cracker Crust (baked)", "1 9-inch crust"),
                    Ingredient("ing_8_2", "Fresh Key Lime Juice", "1/2 cup"),
                    Ingredient("ing_8_3", "Key Lime Zest", "1 tbsp"),
                    Ingredient("ing_8_4", "Sweetened Condensed Milk", "2 cans (28 oz total)"),
                    Ingredient("ing_8_5", "Egg Yolks", "4 large"),
                    Ingredient("ing_8_6", "Whipped Cream & Lime Slices", "for garnish")
                ),
                instructions = listOf(
                    InstructionStep(1, "Preheat oven to 350°F (175°C). Whisk egg yolks and key lime zest together until fluffy (approx 2 min)."),
                    InstructionStep(2, "Whisk in sweetened condensed milk until well combined."),
                    InstructionStep(3, "Stir in key lime juice until smooth and thickened."),
                    InstructionStep(4, "Pour filling into pre-baked graham cracker crust. Bake for 15 minutes until filling is set."),
                    InstructionStep(5, "Cool completely at room temperature, then chill for at least 4 hours."),
                    InstructionStep(6, "Garnish with fresh whipped cream and thin key lime wheels before serving cold.")
                ),
                calories = 390
            ),
            Recipe(
                id = "recipe_9",
                title = "Classic Apple Pie",
                description = "Warm double-crust pie stuffed with spiced Honeycrisp apples, cinnamon, nutmeg, and a touch of brown sugar.",
                category = RecipeCategory.PIES,
                prepTimeMinutes = 30,
                cookTimeMinutes = 50,
                servings = 8,
                difficulty = "Medium",
                rating = 4.8,
                imageUrl = "https://images.unsplash.com/photo-1568571780765-9276ac8b75a2?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_9_1", "Honeycrisp or Granny Smith Apples", "7 cups peeled & sliced"),
                    Ingredient("ing_9_2", "Double Pie Crust Dough", "2 discs"),
                    Ingredient("ing_9_3", "Granulated Sugar", "1/2 cup"),
                    Ingredient("ing_9_4", "Light Brown Sugar", "1/4 cup"),
                    Ingredient("ing_9_5", "Ground Cinnamon", "1.5 tsp"),
                    Ingredient("ing_9_6", "Ground Nutmeg", "1/4 tsp"),
                    Ingredient("ing_9_7", "Lemon Juice", "1 tbsp"),
                    Ingredient("ing_9_8", "Unsalted Butter (diced)", "2 tbsp")
                ),
                instructions = listOf(
                    InstructionStep(1, "Toss sliced apples with lemon juice, sugars, cinnamon, nutmeg, and 2 tbsp flour. Let sit for 15 min."),
                    InstructionStep(2, "Roll out bottom pie crust into a 9-inch pie dish."),
                    InstructionStep(3, "Mound apple mixture into dish, dotting top with small pieces of butter."),
                    InstructionStep(4, "Cover with top crust or lattice, crimping edges to seal. Cut vents on top for steam."),
                    InstructionStep(5, "Brush top with egg wash and sprinkle coarse sugar. Bake at 400°F for 20 min, then lower to 375°F for 30-35 min."),
                    InstructionStep(6, "Allow pie to cool for at least 2 hours so juices thicken before slicing.")
                ),
                calories = 420
            ),
            Recipe(
                id = "recipe_10",
                title = "Matcha Green Tea Mousse",
                description = "Light, airy japanese-inspired mousse made with ceremonial grade matcha green tea and white chocolate.",
                category = RecipeCategory.FROZEN,
                prepTimeMinutes = 25,
                cookTimeMinutes = 0,
                servings = 4,
                difficulty = "Easy",
                rating = 4.7,
                imageUrl = "https://images.unsplash.com/photo-1536256263959-770b48d82b0a?auto=format&fit=crop&w=800&q=80",
                ingredients = listOf(
                    Ingredient("ing_10_1", "Ceremonial Matcha Powder", "2 tbsp"),
                    Ingredient("ing_10_2", "White Chocolate (chopped)", "100g"),
                    Ingredient("ing_10_3", "Whole Milk", "1/3 cup"),
                    Ingredient("ing_10_4", "Gelatin Powder", "1 tsp"),
                    Ingredient("ing_10_5", "Cold Water", "2 tbsp"),
                    Ingredient("ing_10_6", "Heavy Whipping Cream", "1 cup"),
                    Ingredient("ing_10_7", "Powdered Sugar", "2 tbsp")
                ),
                instructions = listOf(
                    InstructionStep(1, "Bloom gelatin in cold water for 5 minutes."),
                    InstructionStep(2, "Heat milk in a saucepan until warm, whisk in matcha powder and bloomed gelatin until dissolved."),
                    InstructionStep(3, "Pour warm matcha liquid over chopped white chocolate, let sit 1 min, then stir until melted and smooth."),
                    InstructionStep(4, "Whip heavy cream and powdered sugar in a bowl until medium peaks form."),
                    InstructionStep(5, "Gently fold matcha white chocolate mixture into whipped cream in three batches."),
                    InstructionStep(6, "Divide into serving glasses and chill in refrigerator for 4 hours until set. Garnish with dusted matcha.")
                ),
                calories = 280
            )
        )
    }
}
