package com.ahk5.recipeapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var recipeAdapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Get BOTH filters passed from SubCategoryActivity
        val mainCat = intent.getStringExtra("CATEGORY") ?: "All"
        val subCat = intent.getStringExtra("SUBCATEGORY") ?: "All"

        // Update the top bar title
        title = "$subCat $mainCat"

        // 2. Create Extensive Data with Instructions
        // format: Recipe(Title, Category, SubCat, Description, Image, INSTRUCTIONS)
        val allRecipes = listOf(
            // ================= BREAKFAST =================
            // Meat/Poultry
            Recipe(
                "Nihari", "Breakfast", "Meat/Poultry",
                "Spicy slow-cooked meat stew, best with Naan.",
                R.drawable.nihari,
                "1. Heat oil/ghee in a large pot. Fry sliced onions until golden brown.\n2. Add beef/mutton shank pieces, ginger-garlic paste, and fry well.\n3. Add Nihari masala packet or homemade spices (fennel, dry ginger, red chili).\n4. Pour 6-8 cups of water and cook on low heat for 4-6 hours until meat is tender.\n5. Dissolve flour (atta) in water and stir into gravy to thicken.\n6. Tarka: Fry onions in oil and pour over the stew.\n7. Garnish with ginger, coriander, green chilies, and lemon."
            ),
            Recipe(
                "Siri Paye", "Breakfast", "Meat/Poultry",
                "Traditional goat trotters stew, rich and sticky.",
                R.drawable.paye,
                "1. Clean trotters thoroughly. Boil with onions, garlic, and turmeric for 30 mins, then drain water.\n2. In fresh oil, fry onions, ginger-garlic paste, and trotters.\n3. Add yogurt, red chili, coriander powder, and salt. Bhunify (sauté) well.\n4. Add ample water and pressure cook for 45 mins (or slow cook 4 hours) until sticky and tender.\n5. Sprinkle Garam Masala and fresh coriander before serving with Naan."
            ),
            Recipe(
                "Chicken Keema", "Breakfast", "Meat/Poultry",
                "Minced chicken with spices and paratha.",
                R.drawable.qeema,
                "1. Heat oil, fry onions until translucent.\n2. Add minced chicken (keema) and ginger-garlic paste. Fry until color changes.\n3. Add chopped tomatoes, turmeric, red chili, and salt. Cook until tomatoes soften.\n4. Add green peas (optional) and a splash of water. Cover and cook for 15 mins.\n5. Garnish with green chilies and coriander. Serve with Paratha."
            ),

            // Seafood
            Recipe(
                "Prawn Omelette", "Breakfast", "Seafood",
                "Fluffy eggs with spicy prawns.",
                R.drawable.prawn,
                "1. Clean small prawns and sauté with turmeric and chili powder for 2 mins. Set aside.\n2. Whisk 3 eggs with chopped onions, green chilies, coriander, and salt.\n3. Heat butter in a pan. Pour egg mixture.\n4. Place cooked prawns on top before the egg sets.\n5. Flip carefully and cook until golden. Serve with toast."
            ),
            Recipe(
                "Fish Cutlets", "Breakfast", "Seafood",
                "Crispy fried fish cakes with mint chutney.",
                R.drawable.fish,
                "1. Boil fish fillets with salt and pepper. Drain and mash.\n2. Mix mashed fish with boiled potatoes, green chilies, coriander, and spices.\n3. Shape into round patties.\n4. Dip in beaten egg, coat with breadcrumbs.\n5. Shallow fry until golden brown. Serve with chai."
            ),
            Recipe(
                "Fish Soup", "Breakfast", "Seafood",
                "A Lightweight broth for morning meal.",
                R.drawable.soup,
                "1. Boil fish heads/bones with onion, garlic, and ginger to make stock. Strain.\n2. In a pan, sauté garlic in butter. Add fish cubes and stock.\n3. Season with black pepper, salt, and vinegar/soy sauce.\n4. Thicken with cornflour slurry if desired.\n5. Add whisked egg slowly for texture (egg drop style)."
            ),

            // Vegan
            Recipe(
                "Aloo Paratha", "Breakfast", "Vegan",
                "Stuffed potato flatbread with pickle.",
                R.drawable.aloo_paratha,
                "1. Boil and mash potatoes. Mix with salt, red chili, cumin, coriander, and green chilies.\n2. Make two small dough balls of wheat flour.\n3. Place potato mixture between the dough circles and seal edges.\n4. Roll out gently.\n5. Cook on a hot tawa with ghee/butter until crispy and golden."
            ),
            Recipe(
                "Chana Masala", "Breakfast", "Vegan",
                "Spicy chickpea curry with puri.",
                R.drawable.chany,
                "1. Soak chickpeas overnight and boil until soft.\n2. Heat oil, fry cumin seeds and onions.\n3. Add tomato puree, ginger-garlic, and spices (chole masala).\n4. Add boiled chickpeas and mash a few to thicken gravy.\n5. Simmer for 10 mins. Garnish with onion rings and lemon."
            ),
            Recipe(
                "Sooji Halwa", "Breakfast", "Vegan",
                "Sweet semolina pudding with nuts.",
                R.drawable.halwa,
                "1. Heat ghee in a pan. Add semolina (sooji) and roast on low heat until aromatic.\n2. In a separate pot, boil water with sugar and cardamom to make syrup.\n3. Slowly pour syrup into roasted sooji while stirring continuously.\n4. Cook until it leaves the sides of the pan.\n5. Add raisins, almonds, and pistachios."
            ),


            // ================= LUNCH =================
            // Meat/Poultry
            Recipe(
                "Chicken Karahi", "Lunch", "Meat/Poultry",
                "Tomato-based spicy chicken wok curry.",
                R.drawable.chicken_karahi,
                "1. Fry chicken in oil until white. Remove chicken.\n2. In same oil, fry tomatoes until soft. Remove skin.\n3. Add chicken back, add ginger-garlic paste, green chilies, and salt.\n4. Cook on high flame. Add crushed black pepper and yogurt.\n5. Cook until oil separates. Garnish with ginger julienne."
            ),
            Recipe(
                "Mutton Biryani", "Lunch", "Meat/Poultry",
                "Aromatic rice layered with spiced mutton.",
                R.drawable.mutton_biryani,
                "1. Marinate mutton with yogurt and spices. Cook until tender to make 'Qorma'.\n2. Boil Basmati rice with whole spices until 70% done.\n3. Layer: Rice, then Mutton Qorma, fresh mint, fried onions, saffron milk.\n4. Cover tightly and steam (Dum) for 20 mins on low heat.\n5. Mix gently and serve with Raita."
            ),
            Recipe(
                "Chapli Kebab", "Lunch", "Meat/Poultry",
                "Flat spicy beef patties from Peshawar.",
                R.drawable.chapli_kabab,
                "1. Mix minced beef (with fat) with crushed pomegranate seeds (anardana), coriander seeds, and chili flakes.\n2. Add chopped onions, tomatoes, green chilies, and maize flour (makai atta).\n3. Knead well. Shape into large flat patties.\n4. Shallow fry in animal fat or oil on high heat until charred and cooked.\n5. Serve with Naan."
            ),

            // Seafood
            Recipe(
                "Fish Curry", "Lunch", "Seafood",
                "Tangy and spicy fish curry with rice.",
                R.drawable.fish_curry,
                "1. Marinate fish with turmeric and salt.\n2. Fry onions, blend with tomatoes and coconut milk (optional).\n3. Cook the paste with mustard seeds, curry leaves, and spices.\n4. Add fish pieces and simmer gently for 10 mins.\n5. Do not stir with spoon (swirl the pan). Serve with rice."
            ),
            Recipe(
                "Prawn Masala", "Lunch", "Seafood",
                "Juicy prawns cooked in thick spicy gravy.",
                R.drawable.prawn_masala,
                "1. Heat oil, fry onions and ginger-garlic paste.\n2. Add tomatoes, red chili, turmeric, and cumin powder.\n3. Cook until oil separates.\n4. Add prawns and cook for 5-7 mins max (do not overcook).\n5. Finish with fresh coriander and lemon juice."
            ),
            Recipe(
                "Fried Rahu", "Lunch", "Seafood",
                "Deep fried crispy river fish with spices.",
                R.drawable.fried_rahu,
                "1. Make cuts on Rahu fish pieces.\n2. Paste: Mix lemon juice, ajwain (carom seeds), red chili, salt, and gram flour (besan).\n3. Rub paste onto fish. Marinate for 2 hours.\n4. Deep fry in hot oil until crispy.\n5. Sprinkle Chaat Masala."
            ),

            // Vegan
            Recipe(
                "Daal Chawal", "Lunch", "Vegan",
                "Lentil soup served with boiled rice.",
                R.drawable.daal_chawal,
                "1. Boil Masoor and Moong daal with turmeric and salt until soft.\n2. Tarka: Heat oil/ghee, add cumin seeds, garlic, and dried red chilies.\n3. Pour tarka over the daal.\n4. Serve with boiled white rice and pickle."
            ),
            Recipe(
                "Bhindi Masala", "Lunch", "Vegan",
                "Stir-fried okra with onions and tomatoes.",
                R.drawable.bhindi_masala,
                "1. Wash and dry okra (bhindi) completely. Cut into pieces.\n2. Fry okra in oil until slime disappears. Remove.\n3. In same pan, fry sliced onions until soft.\n4. Add tomatoes and spices. Add okra back.\n5. Cover and steam for 5 mins."
            ),
            Recipe(
                "Aloo Gobi", "Lunch", "Vegan",
                "Potatoes and cauliflower cooked in turmeric.",
                R.drawable.aloo_gobhi,
                "1. Heat oil, add cumin seeds.\n2. Add cubed potatoes and cauliflower florets.\n3. Add turmeric, red chili, coriander powder, and salt.\n4. Stir fry for 5 mins, then cover and cook on low heat in its own steam (add minimal water if needed).\n5. Garnish with coriander."
            ),


            // ================= DINNER =================
            // Meat/Poultry
            Recipe(
                "Seekh Kebab", "Dinner", "Meat/Poultry",
                "Grilled minced meat skewers.",
                R.drawable.seekh_kabab,
                "1. Process minced meat with onions, green chilies, and raw papaya paste (tenderizer).\n2. Add kebab masala and mix well. Let it rest for 1 hour.\n3. Mold meat onto metal skewers.\n4. Grill over charcoal or bake in oven.\n5. Brush with butter before serving."
            ),
            Recipe(
                "Chicken Handi", "Dinner", "Meat/Poultry",
                "Creamy boneless chicken curry.",
                R.drawable.chicken_handi,
                "1. Heat oil in a clay pot (Handi).\n2. Fry chicken cubes with ginger-garlic paste.\n3. Add tomato puree, salt, and white pepper.\n4. When cooked, add heavy cream and fenugreek leaves (kasuri methi).\n5. Simmer for 2 mins and serve."
            ),
            Recipe(
                "Haleem", "Dinner", "Meat/Poultry",
                "Slow-cooked stew of meat, lentils and wheat.",
                R.drawable.haleem,
                "1. Soak wheat, barley, and mixed lentils overnight.\n2. Make a beef korma separately.\n3. Boil grains/lentils until mushy, then blend them.\n4. Mix meat korma with blended grains. Mash everything together.\n5. Cook on low heat for hours, stirring constantly. Serve with fried onions and lemon."
            ),

            // Seafood
            Recipe(
                "Grilled Pomfret", "Dinner", "Seafood",
                "Whole fish marinated and grilled.",
                R.drawable.grilled_pomfret,
                "1. Clean whole Pomfret and make deep cuts.\n2. Marinate with yogurt, tandoori masala, lemon, and ginger-garlic.\n3. Grill on charcoal or in oven for 20 mins.\n4. Baste with butter halfway through.\n5. Serve with mint chutney."
            ),
            Recipe(
                "Shrimp Karahi", "Dinner", "Seafood",
                "Spicy shrimp cooked in a tomato base.",
                R.drawable.shrimp_karahi,
                "1. Prepare a tomato masala base with ginger, garlic, and green chilies.\n2. Add cleaned shrimps.\n3. Season with salt, crushed red pepper, and cumin.\n4. Cook on high heat for 5 mins (shrimps cook fast).\n5. Finish with lemon juice."
            ),
            Recipe(
                "Fish Tikka", "Dinner", "Seafood",
                "Boneless fish cubes marinated and grilled.",
                R.drawable.fish_tikka,
                "1. Cut boneless fish into cubes.\n2. Marinate with carom seeds (ajwain), lemon, red chili, and mustard oil.\n3. Thread onto skewers.\n4. BBQ or pan grill until charred.\n5. Sprinkle Chaat Masala."
            ),

            // Vegan
            Recipe(
                "Palak Paneer", "Dinner", "Vegan",
                "Spinach curry with tofu (or paneer substitute).",
                R.drawable.palak_paneer,
                "1. Blanch spinach leaves and blend into a paste.\n2. Fry paneer/tofu cubes until golden. Remove.\n3. Fry onions, ginger-garlic, and tomatoes.\n4. Add spinach paste and cook well.\n5. Add fried paneer and a splash of cream."
            ),
            Recipe(
                "Mixed Sabzi", "Dinner", "Vegan",
                "Seasonal mixed vegetables stir-fry.",
                R.drawable.mixed_sabzi,
                "1. Chop carrots, peas, potatoes, and beans.\n2. Heat oil, add cumin and mustard seeds.\n3. Add vegetables and spices (turmeric, coriander, chili).\n4. Cover and cook on low heat without adding water.\n5. Add dried fenugreek leaves (methi) for aroma."
            ),
            Recipe(
                "Baingan Bharta", "Dinner", "Vegan",
                "Roasted eggplant mash with spices.",
                R.drawable.kulfi,
                "1. Roast whole eggplant on open flame until skin is charred.\n2. Peel skin and mash the pulp.\n3. Fry onions, tomatoes, and green chilies.\n4. Add mashed eggplant and cook for 5 mins.\n5. Mix in fresh coriander."
            ),


            // ================= DRINKS =================
            // Soda
            Recipe(
                "Sprite", "Drinks", "Soda",
                "The classic green soda of Pakistan.",
                R.drawable.sprite,
                "1. Chill the bottle in the refrigerator.\n2. Pour into a glass filled with ice cubes.\n3. Optional: Add a pinch of salt and lemon for 'Fresh Lime'."
            ),
            Recipe(
                "Coca Cola", "Drinks", "Soda",
                "Chilled cola with ice.",
                R.drawable.coca_cola,
                "1. Chill thoroughly.\n2. Serve with ice."
            ),
            Recipe(
                "Lemon Soda", "Drinks", "Soda",
                "Sparkling lemon water with black salt.",
                R.drawable.lemon_soda,
                "1. Squeeze 2 fresh lemons into a glass.\n2. Add sugar syrup and a pinch of black salt.\n3. Top up with soda water or Sprite.\n4. Stir and add ice."
            ),

            // Energy Drink
            Recipe(
                "Sting", "Drinks", "Energy Drink",
                "Red berry energy drink.",
                R.drawable.sting,
                "1. Serve chilled directly from the bottle.\n2. Consume responsibly."
            ),
            Recipe(
                "Red Bull", "Drinks", "Energy Drink",
                "Classic energy boost.",
                R.drawable.redbull,
                "1. Serve ice cold."
            ),
            Recipe(
                "Monster", "Drinks", "Energy Drink",
                "High caffeine energy drink.",
                R.drawable.monster,
                "1. Serve chilled."
            ),

            // Juice / Traditional
            Recipe(
                "Lassi", "Drinks", "Juice",
                "Sweet or salty yogurt drink.",
                R.drawable.lassi,
                "1. In a blender, add 1 cup yogurt, 1/2 cup milk, and sugar (or salt).\n2. Blend until frothy.\n3. Add ice cubes and blend again.\n4. Top with cream (malai) if desired."
            ),
            Recipe(
                "Sugarcane Juice", "Drinks", "Juice",
                "Freshly pressed 'Gannay ka ras'.",
                R.drawable.sugarcane_juice,
                "1. Pass sugarcane sticks through a pressing machine.\n2. Add ginger and lemon while pressing.\n3. Serve immediately over ice."
            ),
            Recipe(
                "Falsay ka Sharbat", "Drinks", "Juice",
                "Tangy berry juice, perfect for summer.",
                R.drawable.falsa_juice,
                "1. Wash Falsa berries.\n2. Blend with water, sugar, and black salt.\n3. Strain through a sieve to remove seeds.\n4. Serve with crushed ice."
            ),


            // ================= DESSERTS =================
            // Ice Cream
            Recipe(
                "Kulfa", "Dessert", "Ice Cream",
                "Traditional dairy ice cream with nuts.",
                R.drawable.kulfa,
                "1. Simmer milk until reduced by half.\n2. Add sugar, khoya, cardamom, and chopped nuts.\n3. Pour into molds and freeze overnight.\n4. Slice and serve."
            ),
            Recipe(
                "Pista Ice Cream", "Dessert", "Ice Cream",
                "Pistachio flavored creamy scoop.",
                R.drawable.pista_icecream,
                "1. Blend pistachios with milk and cream.\n2. Add condensed milk and green food color (optional).\n3. Freeze, whip, and freeze again for creaminess."
            ),
            Recipe(
                "Khoya Kulfi", "Dessert", "Ice Cream",
                "Pistachio flavored creamy scoop.",
                R.drawable.kulfi,
                "1. Boil milk with sugar and cardamom.\n2. Add crumbled khoya and breadcrumbs (for texture).\n3. Cook until thick.\n4. Pour into kulfi molds and freeze."
            ),
            // Cake
            Recipe(
                "Honey Cake", "Dessert", "Cake",
                "Soft sponge cake soaked in honey syrup.",
                R.drawable.honey_cake,
                "1. Bake a basic vanilla sponge cake.\n2. Prepare syrup: Honey, water, and jam heated together.\n3. Poke holes in the cake and pour warm syrup over it.\n4. Coat with jam and sprinkle cake crumbs on top."
            ),
            Recipe(
                "Fruit Cake", "Dessert", "Cake",
                "Dry cake with candied fruits.",
                R.drawable.fruitcake,
                "1. Mix butter and sugar. Add eggs one by one.\n2. Fold in flour, baking powder, and tutti-frutti (candied fruit).\n3. Bake at 180°C for 45 mins.\n4. Slice when cool."
            ),
            Recipe(
                "Chocolate Lava", "Dessert", "Cake",
                "Molten chocolate center cake.",
                R.drawable.chocolate_lava_cake,
                "1. Melt dark chocolate and butter.\n2. Whisk eggs and sugar until pale.\n3. Fold in flour and chocolate mix.\n4. Pour into greased ramekins.\n5. Bake at 200°C for 10-12 mins (center should be jiggly)."
            ),

            // Pudding / Traditional
            Recipe(
                "Kheer", "Dessert", "Pudding",
                "Rice pudding with cardamom and nuts.",
                R.drawable.kheer,
                "1. Wash and soak rice. Crush them slightly.\n2. Boil milk and add rice. Cook on low heat stirring often.\n3. When rice is soft and milk thickens, add sugar and cardamom.\n4. Garnish with almonds and pistachios. Serve cold."
            ),
            Recipe(
                "Gajar ka Halwa", "Dessert", "Pudding",
                "Warm carrot pudding with khoya.",
                R.drawable.gajar_halwa,
                "1. Grate red carrots.\n2. Cook carrots in milk until milk dries up.\n3. Add ghee and fry (bhunify) for 10 mins.\n4. Add sugar, nuts, and khoya.\n5. Serve warm."
            ),
            Recipe(
                "Ras Malai", "Dessert", "Pudding",
                "Soft cheese patties in sweet milk.",
                R.drawable.rasmalai,
                "1. Milk Balls: Mix milk powder, egg, and baking powder. Form small balls.\n2. Milk Base: Boil milk with sugar and cardamom.\n3. Drop balls into boiling milk. They will expand.\n4. Chill before serving."
            )
        )

        // 3. Filter the list: Must match BOTH Category AND SubCategory
        val filteredList = allRecipes.filter {
            it.category == mainCat && it.subCategory == subCat
        }

        // 4. Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        recipeAdapter = RecipeAdapter(filteredList) { selectedRecipe ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("RECIPE_DATA", selectedRecipe)
            startActivity(intent)
        }

        recyclerView.adapter = recipeAdapter
    }
}