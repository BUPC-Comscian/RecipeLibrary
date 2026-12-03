package com.example.recipelibrary;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // DATABASE INFORMATION
    private static final String DATABASE_NAME = "RecipeLibrary.db";
    private static final int DATABASE_VERSION = 1;

    // TABLE NAME
    private static final String TABLE_RECIPES = "recipes";

    // COLUMNS
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_CATEGORY = "category";
    private static final String COL_INGREDIENTS = "ingredients";
    private static final String COL_INSTRUCTIONS = "instructions";

    // CONSTRUCTOR
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // CREATE DATABASE TABLE
    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable =
                "CREATE TABLE " + TABLE_RECIPES + " (" +
                        COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_NAME + " TEXT, " +
                        COL_CATEGORY + " TEXT, " +
                        COL_INGREDIENTS + " TEXT, " +
                        COL_INSTRUCTIONS + " TEXT)";

        db.execSQL(createTable);
    }

    // UPDATE DATABASE STRUCTURE
    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion) {

        db.execSQL(
                "DROP TABLE IF EXISTS " + TABLE_RECIPES
        );

        onCreate(db);
    }


    // =============================================
    // ADD RECIPE
    // =============================================

    public boolean addRecipe(
            String name,
            String category,
            String ingredients,
            String instructions) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_NAME, name);
        values.put(COL_CATEGORY, category);
        values.put(COL_INGREDIENTS, ingredients);
        values.put(COL_INSTRUCTIONS, instructions);

        long result = db.insert(
                TABLE_RECIPES,
                null,
                values
        );

        return result != -1;
    }


    // =============================================
    // GET ALL DRINK RECIPES
    // =============================================

    public Cursor getDrinkRecipes() {

        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_RECIPES +
                        " WHERE " + COL_CATEGORY + " = ?",
                new String[]{"DRINK"}
        );
    }


    // =============================================
    // GET ALL SNACK RECIPES
    // =============================================

    public Cursor getSnackRecipes() {

        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_RECIPES +
                        " WHERE " + COL_CATEGORY + " = ?",
                new String[]{"SNACK"}
        );
    }


    // =============================================
    // UPDATE RECIPE
    // =============================================

    public boolean updateRecipe(
            int id,
            String name,
            String ingredients,
            String instructions) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_NAME, name);
        values.put(COL_INGREDIENTS, ingredients);
        values.put(COL_INSTRUCTIONS, instructions);

        int result = db.update(
                TABLE_RECIPES,
                values,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }


    // =============================================
    // DELETE RECIPE
    // =============================================

    public boolean deleteRecipe(int id) {

        SQLiteDatabase db = getWritableDatabase();

        int result = db.delete(
                TABLE_RECIPES,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }


    // =============================================
    // CHECK IF A RECIPE ALREADY EXISTS
    // =============================================

    public boolean recipeExists(String recipeName) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_RECIPES +
                        " WHERE " + COL_NAME + " = ?",
                new String[]{recipeName}
        );

        boolean exists =
                cursor.getCount() > 0;

        cursor.close();

        return exists;
    }


    // =============================================
    // ADD DEFAULT RECIPES
    // =============================================

    public void addDefaultRecipes() {

        // =========================================
        // DRINK RECIPES
        // =========================================

        if (!recipeExists("Spanish Latte")) {

            addRecipe(
                    "Spanish Latte",
                    "DRINK",
                    "Espresso\nMilk\nCondensed Milk",
                    "1. Prepare the espresso.\n" +
                            "2. Add condensed milk.\n" +
                            "3. Add milk.\n" +
                            "4. Mix well and serve."
            );
        }


        if (!recipeExists("Americano")) {

            addRecipe(
                    "Americano",
                    "DRINK",
                    "Espresso\nHot Water",
                    "1. Prepare the espresso.\n" +
                            "2. Add hot water.\n" +
                            "3. Mix and serve."
            );
        }


        if (!recipeExists("Cappuccino")) {

            addRecipe(
                    "Cappuccino",
                    "DRINK",
                    "Espresso\nSteamed Milk\nMilk Foam",
                    "1. Prepare the espresso.\n" +
                            "2. Add steamed milk.\n" +
                            "3. Finish with milk foam."
            );
        }


        if (!recipeExists("Cafe Latte")) {

            addRecipe(
                    "Cafe Latte",
                    "DRINK",
                    "Espresso\nSteamed Milk",
                    "1. Prepare the espresso.\n" +
                            "2. Add steamed milk.\n" +
                            "3. Mix gently and serve."
            );
        }


        if (!recipeExists("Caramel Latte")) {

            addRecipe(
                    "Caramel Latte",
                    "DRINK",
                    "Espresso\nMilk\nCaramel Syrup",
                    "1. Prepare the espresso.\n" +
                            "2. Add caramel syrup.\n" +
                            "3. Add milk.\n" +
                            "4. Mix and serve."
            );
        }


        if (!recipeExists("Mocha")) {

            addRecipe(
                    "Mocha",
                    "DRINK",
                    "Espresso\nMilk\nChocolate",
                    "1. Prepare the espresso.\n" +
                            "2. Add chocolate.\n" +
                            "3. Add milk.\n" +
                            "4. Mix well and serve."
            );
        }


        // =========================================
        // SNACK RECIPES
        // =========================================

        if (!recipeExists("Mozzarella Pizza")) {

            addRecipe(
                    "Mozzarella Pizza",
                    "SNACK",
                    "Pizza Dough\n" +
                            "Tomato Sauce\n" +
                            "Mozzarella Cheese\n" +
                            "Olive Oil",
                    "1. Prepare the pizza dough.\n" +
                            "2. Spread tomato sauce over the dough.\n" +
                            "3. Add mozzarella cheese.\n" +
                            "4. Bake until the crust is cooked and the cheese is melted."
            );
        }


        if (!recipeExists("Cheese Burger")) {

            addRecipe(
                    "Cheese Burger",
                    "SNACK",
                    "Burger Bun\n" +
                            "Beef Patty\n" +
                            "Cheese\n" +
                            "Lettuce\n" +
                            "Tomato\n" +
                            "Burger Sauce",
                    "1. Cook the beef patty.\n" +
                            "2. Place the patty on the burger bun.\n" +
                            "3. Add cheese, lettuce, and tomato.\n" +
                            "4. Add burger sauce.\n" +
                            "5. Close the burger and serve."
            );
        }


        if (!recipeExists(
                "Korean Cream Cheese Garlic Buns")) {

            addRecipe(
                    "Korean Cream Cheese Garlic Buns",
                    "SNACK",
                    "Bread Buns\n" +
                            "Cream Cheese\n" +
                            "Garlic\n" +
                            "Butter\n" +
                            "Milk\n" +
                            "Sugar",
                    "1. Slice the bread buns without cutting completely through.\n" +
                            "2. Fill the buns with cream cheese.\n" +
                            "3. Prepare the garlic butter mixture.\n" +
                            "4. Coat the buns with the garlic butter mixture.\n" +
                            "5. Bake until lightly golden."
            );
        }


        if (!recipeExists("Pepperoni Pizza")) {

            addRecipe(
                    "Pepperoni Pizza",
                    "SNACK",
                    "Pizza Dough\n" +
                            "Tomato Sauce\n" +
                            "Mozzarella Cheese\n" +
                            "Pepperoni",
                    "1. Prepare the pizza dough.\n" +
                            "2. Spread tomato sauce over the dough.\n" +
                            "3. Add mozzarella cheese.\n" +
                            "4. Add pepperoni slices.\n" +
                            "5. Bake until the crust is cooked and the cheese is melted."
            );
        }


        if (!recipeExists("French Fries")) {

            addRecipe(
                    "French Fries",
                    "SNACK",
                    "Potatoes\n" +
                            "Cooking Oil\n" +
                            "Salt\n" +
                            "Seasoning",
                    "1. Cut the potatoes into strips.\n" +
                            "2. Cook the potatoes in hot oil until golden.\n" +
                            "3. Remove excess oil.\n" +
                            "4. Add salt and seasoning.\n" +
                            "5. Serve while hot."
            );
        }


        if (!recipeExists("Chicken Burger")) {

            addRecipe(
                    "Chicken Burger",
                    "SNACK",
                    "Burger Bun\n" +
                            "Chicken Patty\n" +
                            "Cheese\n" +
                            "Lettuce\n" +
                            "Tomato\n" +
                            "Burger Sauce",
                    "1. Cook the chicken patty.\n" +
                            "2. Place the chicken patty on the bun.\n" +
                            "3. Add cheese, lettuce, and tomato.\n" +
                            "4. Add burger sauce.\n" +
                            "5. Close the burger and serve."
            );
        }
    }


    // =============================================
    // GET RECIPE ID USING RECIPE NAME
    // =============================================

    public int getRecipeId(String recipeName) {

        SQLiteDatabase db =
                getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT " + COL_ID +
                                " FROM " + TABLE_RECIPES +
                                " WHERE " + COL_NAME + " = ?",
                        new String[]{recipeName}
                );

        int recipeId = -1;

        if (cursor.moveToFirst()) {

            recipeId =
                    cursor.getInt(
                            cursor.getColumnIndexOrThrow(
                                    COL_ID
                            )
                    );
        }

        cursor.close();

        return recipeId;
    }
}