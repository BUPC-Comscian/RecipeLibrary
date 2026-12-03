package com.example.recipelibrary;

import android.app.AlertDialog;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DrinksFragment extends Fragment {

    // SEARCH BOX
    private EditText edtSearchDrinks;

    // ADD BUTTON
    private Button btnAddDrink;

    // DEFAULT DRINK BUTTONS
    private Button btnSpanishLatte;
    private Button btnAmericano;
    private Button btnCappuccino;
    private Button btnCafeLatte;
    private Button btnCaramelLatte;
    private Button btnMocha;

    // DEFAULT DRINK DESCRIPTIONS
    private TextView txtSpanishLatte;
    private TextView txtAmericano;
    private TextView txtCappuccino;
    private TextView txtCafeLatte;
    private TextView txtCaramelLatte;
    private TextView txtMocha;

    // CUSTOM DRINK AREA
    private LinearLayout layoutAddedDrinks;
    private TextView txtNoAddedDrinks;

    // DATABASE
    private DatabaseHelper databaseHelper;

    public DrinksFragment() {
        // Required empty constructor
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_drinks,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        // DATABASE
        databaseHelper =
                new DatabaseHelper(requireContext());

        databaseHelper.addDefaultRecipes();

        // SEARCH
        edtSearchDrinks =
                view.findViewById(R.id.edtSearchDrinks);

        // ADD BUTTON
        btnAddDrink =
                view.findViewById(R.id.btnAddDrink);

        // DEFAULT BUTTONS
        btnSpanishLatte =
                view.findViewById(R.id.btnSpanishLatte);

        btnAmericano =
                view.findViewById(R.id.btnAmericano);

        btnCappuccino =
                view.findViewById(R.id.btnCappuccino);

        btnCafeLatte =
                view.findViewById(R.id.btnCafeLatte);

        btnCaramelLatte =
                view.findViewById(R.id.btnCaramelLatte);

        btnMocha =
                view.findViewById(R.id.btnMocha);

        // DEFAULT DESCRIPTIONS
        txtSpanishLatte =
                view.findViewById(R.id.txtSpanishLatte);

        txtAmericano =
                view.findViewById(R.id.txtAmericano);

        txtCappuccino =
                view.findViewById(R.id.txtCappuccino);

        txtCafeLatte =
                view.findViewById(R.id.txtCafeLatte);

        txtCaramelLatte =
                view.findViewById(R.id.txtCaramelLatte);

        txtMocha =
                view.findViewById(R.id.txtMocha);

        // CUSTOM DRINK SECTION
        layoutAddedDrinks =
                view.findViewById(R.id.layoutAddedDrinks);

        txtNoAddedDrinks =
                view.findViewById(R.id.txtNoAddedDrinks);

        // DEFAULT RECIPE BUTTONS
        btnSpanishLatte.setOnClickListener(v ->
                showDefaultDrinkRecipe("Spanish Latte")
        );

        btnAmericano.setOnClickListener(v ->
                showDefaultDrinkRecipe("Americano")
        );

        btnCappuccino.setOnClickListener(v ->
                showDefaultDrinkRecipe("Cappuccino")
        );

        btnCafeLatte.setOnClickListener(v ->
                showDefaultDrinkRecipe("Cafe Latte")
        );

        btnCaramelLatte.setOnClickListener(v ->
                showDefaultDrinkRecipe("Caramel Latte")
        );

        btnMocha.setOnClickListener(v ->
                showDefaultDrinkRecipe("Mocha")
        );

        // ADD NEW DRINK
        btnAddDrink.setOnClickListener(v ->
                showAddDrinkDialog()
        );

        // SEARCH
        edtSearchDrinks.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count) {

                        String search =
                                s.toString()
                                        .toLowerCase()
                                        .trim();

                        filterDefaultDrinks(search);
                        loadAddedDrinks(search);
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {
                    }
                }
        );

        loadAddedDrinks("");
    }

    // =============================================
    // ADD NEW DRINK
    // =============================================

    private void showAddDrinkDialog() {

        LinearLayout form = createRecipeForm();

        EditText edtName =
                createSingleLineField("Recipe Name");

        EditText edtIngredients =
                createMultiLineField(
                        "Ingredients\nExample:\nEspresso\nMilk\nSyrup",
                        4
                );

        EditText edtInstructions =
                createMultiLineField(
                        "Instructions\nExample:\n1. Prepare espresso.\n2. Add milk.",
                        5
                );

        form.addView(edtName);
        form.addView(edtIngredients);
        form.addView(edtInstructions);

        new AlertDialog.Builder(requireContext())
                .setTitle("Add New Drink Recipe")
                .setView(form)

                .setPositiveButton(
                        "SAVE",
                        (dialog, which) -> {

                            String name =
                                    edtName.getText()
                                            .toString()
                                            .trim();

                            String ingredients =
                                    edtIngredients.getText()
                                            .toString()
                                            .trim();

                            String instructions =
                                    edtInstructions.getText()
                                            .toString()
                                            .trim();

                            if (name.isEmpty()
                                    ||
                                    ingredients.isEmpty()
                                    ||
                                    instructions.isEmpty()) {

                                Toast.makeText(
                                        requireContext(),
                                        "Please complete all fields!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                return;
                            }

                            if (databaseHelper.recipeExists(name)) {

                                Toast.makeText(
                                        requireContext(),
                                        "Recipe already exists!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                return;
                            }

                            boolean inserted =
                                    databaseHelper.addRecipe(
                                            name,
                                            "DRINK",
                                            ingredients,
                                            instructions
                                    );

                            if (inserted) {

                                Toast.makeText(
                                        requireContext(),
                                        "Drink recipe added!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                edtSearchDrinks.setText("");
                                loadAddedDrinks("");

                            } else {

                                Toast.makeText(
                                        requireContext(),
                                        "Unable to save recipe!",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }
                )

                .setNegativeButton(
                        "CANCEL",
                        null
                )

                .show();
    }

    // =============================================
    // LOAD CUSTOM DRINKS
    // =============================================

    private void loadAddedDrinks(String searchText) {

        layoutAddedDrinks.removeAllViews();

        Cursor cursor =
                databaseHelper.getDrinkRecipes();

        boolean hasCustomRecipes = false;

        while (cursor.moveToNext()) {

            int recipeId =
                    cursor.getInt(
                            cursor.getColumnIndexOrThrow("id")
                    );

            String name =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("name")
                    );

            String ingredients =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    "ingredients"
                            )
                    );

            String instructions =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    "instructions"
                            )
                    );

            // DON'T DISPLAY DEFAULT RECIPES HERE
            if (isDefaultDrink(name)) {
                continue;
            }

            // SEARCH CUSTOM RECIPES
            if (!name.toLowerCase().contains(searchText)) {
                continue;
            }

            hasCustomRecipes = true;

            Button recipeButton =
                    new Button(requireContext());

            recipeButton.setText(name);
            recipeButton.setTextColor(Color.WHITE);
            recipeButton.setTextSize(16);
            recipeButton.setAllCaps(false);

            recipeButton.setBackgroundTintList(
                    ColorStateList.valueOf(
                            Color.parseColor("#2E7D32")
                    )
            );

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(
                    0,
                    10,
                    0,
                    5
            );

            recipeButton.setLayoutParams(params);

            recipeButton.setOnClickListener(v ->
                    showCustomDrinkDialog(
                            recipeId,
                            name,
                            ingredients,
                            instructions
                    )
            );

            layoutAddedDrinks.addView(recipeButton);

            TextView description =
                    new TextView(requireContext());

            description.setText(
                    "Custom drink recipe • Tap to manage"
            );

            description.setTextColor(
                    Color.parseColor("#666666")
            );

            description.setTextSize(13);

            description.setPadding(
                    8,
                    0,
                    8,
                    8
            );

            layoutAddedDrinks.addView(description);
        }

        cursor.close();

        if (hasCustomRecipes) {

            txtNoAddedDrinks.setVisibility(View.GONE);

        } else {

            txtNoAddedDrinks.setVisibility(View.VISIBLE);
        }
    }

    // =============================================
    // DEFAULT DRINK
    // =============================================

    private void showDefaultDrinkRecipe(
            String drinkName) {

        Cursor cursor =
                databaseHelper.getDrinkRecipes();

        boolean found = false;

        while (cursor.moveToNext()) {

            String name =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("name")
                    );

            if (name.equals(drinkName)) {

                String ingredients =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        "ingredients"
                                )
                        );

                String instructions =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        "instructions"
                                )
                        );

                showDefaultRecipeDialog(
                        name,
                        ingredients,
                        instructions
                );

                found = true;
                break;
            }
        }

        cursor.close();

        if (!found) {

            Toast.makeText(
                    requireContext(),
                    "Recipe not found!",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // =============================================
    // NEW BEAUTIFUL DEFAULT RECIPE DIALOG
    // =============================================

    private void showDefaultRecipeDialog(
            String name,
            String ingredients,
            String instructions) {

        View dialogView =
                LayoutInflater.from(requireContext())
                        .inflate(
                                R.layout.dialog_recipe,
                                null
                        );

        TextView txtName =
                dialogView.findViewById(
                        R.id.txtDialogRecipeName
                );

        TextView txtIngredients =
                dialogView.findViewById(
                        R.id.txtDialogIngredients
                );

        TextView txtInstructions =
                dialogView.findViewById(
                        R.id.txtDialogInstructions
                );

        // FILL THE CUSTOM LAYOUT
        txtName.setText(name);

        txtIngredients.setText(
                formatIngredients(ingredients)
        );

        txtInstructions.setText(instructions);

        new AlertDialog.Builder(requireContext())
                .setView(dialogView)

                .setPositiveButton(
                        "CLOSE",
                        null
                )

                .show();
    }

    // =============================================
    // CUSTOM DRINK DIALOG
    // =============================================

    private void showCustomDrinkDialog(
            int recipeId,
            String name,
            String ingredients,
            String instructions) {

        View dialogView =
                LayoutInflater.from(requireContext())
                        .inflate(
                                R.layout.dialog_recipe,
                                null
                        );

        TextView txtName =
                dialogView.findViewById(
                        R.id.txtDialogRecipeName
                );

        TextView txtIngredients =
                dialogView.findViewById(
                        R.id.txtDialogIngredients
                );

        TextView txtInstructions =
                dialogView.findViewById(
                        R.id.txtDialogInstructions
                );

        txtName.setText(name);

        txtIngredients.setText(
                formatIngredients(ingredients)
        );

        txtInstructions.setText(instructions);

        new AlertDialog.Builder(requireContext())
                .setView(dialogView)

                .setPositiveButton(
                        "EDIT",
                        (dialog, which) ->
                                showEditDrinkDialog(
                                        recipeId,
                                        name,
                                        ingredients,
                                        instructions
                                )
                )

                .setNegativeButton(
                        "DELETE",
                        (dialog, which) ->
                                confirmDeleteDrink(
                                        recipeId,
                                        name
                                )
                )

                .setNeutralButton(
                        "CLOSE",
                        null
                )

                .show();
    }

    // =============================================
    // EDIT CUSTOM DRINK
    // =============================================

    private void showEditDrinkDialog(
            int recipeId,
            String oldName,
            String oldIngredients,
            String oldInstructions) {

        LinearLayout form = createRecipeForm();

        EditText edtName =
                createSingleLineField("Recipe Name");

        EditText edtIngredients =
                createMultiLineField(
                        "Ingredients",
                        4
                );

        EditText edtInstructions =
                createMultiLineField(
                        "Instructions",
                        5
                );

        // SHOW EXISTING VALUES
        edtName.setText(oldName);
        edtIngredients.setText(oldIngredients);
        edtInstructions.setText(oldInstructions);

        form.addView(edtName);
        form.addView(edtIngredients);
        form.addView(edtInstructions);

        new AlertDialog.Builder(requireContext())
                .setTitle("Edit Drink Recipe")
                .setView(form)

                .setPositiveButton(
                        "UPDATE",
                        (dialog, which) -> {

                            String newName =
                                    edtName.getText()
                                            .toString()
                                            .trim();

                            String newIngredients =
                                    edtIngredients.getText()
                                            .toString()
                                            .trim();

                            String newInstructions =
                                    edtInstructions.getText()
                                            .toString()
                                            .trim();

                            if (newName.isEmpty()
                                    ||
                                    newIngredients.isEmpty()
                                    ||
                                    newInstructions.isEmpty()) {

                                Toast.makeText(
                                        requireContext(),
                                        "Please complete all fields!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                return;
                            }

                            if (!newName.equals(oldName)
                                    &&
                                    databaseHelper.recipeExists(
                                            newName
                                    )) {

                                Toast.makeText(
                                        requireContext(),
                                        "Recipe name already exists!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                return;
                            }

                            boolean updated =
                                    databaseHelper.updateRecipe(
                                            recipeId,
                                            newName,
                                            newIngredients,
                                            newInstructions
                                    );

                            if (updated) {

                                Toast.makeText(
                                        requireContext(),
                                        "Drink recipe updated!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                refreshDrinkResults();

                            } else {

                                Toast.makeText(
                                        requireContext(),
                                        "Unable to update recipe!",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }
                )

                .setNegativeButton(
                        "CANCEL",
                        null
                )

                .show();
    }

    // =============================================
    // DELETE CUSTOM DRINK
    // =============================================

    private void confirmDeleteDrink(
            int recipeId,
            String recipeName) {

        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Drink Recipe")

                .setMessage(
                        "Are you sure you want to delete \"" +
                                recipeName +
                                "\"?"
                )

                .setPositiveButton(
                        "DELETE",
                        (dialog, which) -> {

                            boolean deleted =
                                    databaseHelper.deleteRecipe(
                                            recipeId
                                    );

                            if (deleted) {

                                Toast.makeText(
                                        requireContext(),
                                        "Drink recipe deleted!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                refreshDrinkResults();

                            } else {

                                Toast.makeText(
                                        requireContext(),
                                        "Unable to delete recipe!",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }
                )

                .setNegativeButton(
                        "CANCEL",
                        null
                )

                .show();
    }

    // =============================================
    // FORMAT INGREDIENTS WITH BULLETS
    // =============================================

    private String formatIngredients(
            String ingredients) {

        String[] items =
                ingredients.split("\\n");

        StringBuilder formatted =
                new StringBuilder();

        for (String item : items) {

            String cleanItem =
                    item.trim();

            if (!cleanItem.isEmpty()) {

                formatted.append("• ")
                        .append(cleanItem)
                        .append("\n");
            }
        }

        return formatted.toString().trim();
    }

    // =============================================
    // REFRESH DRINK RESULTS
    // =============================================

    private void refreshDrinkResults() {

        String search =
                edtSearchDrinks.getText()
                        .toString()
                        .toLowerCase()
                        .trim();

        filterDefaultDrinks(search);
        loadAddedDrinks(search);
    }

    // =============================================
    // CREATE RECIPE FORM
    // =============================================

    private LinearLayout createRecipeForm() {

        LinearLayout form =
                new LinearLayout(requireContext());

        form.setOrientation(
                LinearLayout.VERTICAL
        );

        form.setPadding(
                50,
                20,
                50,
                10
        );

        return form;
    }

    // =============================================
    // SINGLE LINE EDITTEXT
    // =============================================

    private EditText createSingleLineField(
            String hint) {

        EditText editText =
                new EditText(requireContext());

        editText.setHint(hint);
        editText.setSingleLine(true);

        return editText;
    }

    // =============================================
    // MULTI-LINE EDITTEXT
    // =============================================

    private EditText createMultiLineField(
            String hint,
            int minimumLines) {

        EditText editText =
                new EditText(requireContext());

        editText.setHint(hint);

        editText.setInputType(
                InputType.TYPE_CLASS_TEXT
                        |
                        InputType.TYPE_TEXT_FLAG_MULTI_LINE
        );

        editText.setMinLines(minimumLines);
        editText.setGravity(Gravity.TOP);

        return editText;
    }

    // =============================================
    // DEFAULT DRINK CHECK
    // =============================================

    private boolean isDefaultDrink(
            String name) {

        return name.equals("Spanish Latte")
                ||
                name.equals("Americano")
                ||
                name.equals("Cappuccino")
                ||
                name.equals("Cafe Latte")
                ||
                name.equals("Caramel Latte")
                ||
                name.equals("Mocha");
    }

    // =============================================
    // SEARCH DEFAULT DRINKS
    // =============================================

    private void filterDefaultDrinks(
            String search) {

        setRecipeVisibility(
                btnSpanishLatte,
                txtSpanishLatte,
                "spanish latte".contains(search)
        );

        setRecipeVisibility(
                btnAmericano,
                txtAmericano,
                "americano".contains(search)
        );

        setRecipeVisibility(
                btnCappuccino,
                txtCappuccino,
                "cappuccino".contains(search)
        );

        setRecipeVisibility(
                btnCafeLatte,
                txtCafeLatte,
                "cafe latte".contains(search)
        );

        setRecipeVisibility(
                btnCaramelLatte,
                txtCaramelLatte,
                "caramel latte".contains(search)
        );

        setRecipeVisibility(
                btnMocha,
                txtMocha,
                "mocha".contains(search)
        );
    }

    // =============================================
    // SHOW/HIDE SEARCH RESULTS
    // =============================================

    private void setRecipeVisibility(
            Button button,
            TextView description,
            boolean show) {

        if (show) {

            button.setVisibility(View.VISIBLE);
            description.setVisibility(View.VISIBLE);

        } else {

            button.setVisibility(View.GONE);
            description.setVisibility(View.GONE);
        }
    }
}