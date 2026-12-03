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

public class SnacksFragment extends Fragment {

    // SEARCH BOX
    private EditText edtSearchSnacks;

    // ADD BUTTON
    private Button btnAddSnack;

    // DEFAULT SNACK BUTTONS
    private Button btnMozzarellaPizza;
    private Button btnCheeseBurger;
    private Button btnKoreanGarlicBuns;
    private Button btnPepperoniPizza;
    private Button btnFrenchFries;
    private Button btnChickenBurger;

    // DEFAULT SNACK DESCRIPTIONS
    private TextView txtMozzarellaPizza;
    private TextView txtCheeseBurger;
    private TextView txtKoreanGarlicBuns;
    private TextView txtPepperoniPizza;
    private TextView txtFrenchFries;
    private TextView txtChickenBurger;

    // CUSTOM SNACK AREA
    private LinearLayout layoutAddedSnacks;
    private TextView txtNoAddedSnacks;

    // DATABASE
    private DatabaseHelper databaseHelper;

    public SnacksFragment() {
        // Required empty constructor
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_snacks,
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

        // SEARCH BOX
        edtSearchSnacks =
                view.findViewById(R.id.edtSearchSnacks);

        // ADD BUTTON
        btnAddSnack =
                view.findViewById(R.id.btnAddSnack);

        // DEFAULT BUTTONS
        btnMozzarellaPizza =
                view.findViewById(R.id.btnMozzarellaPizza);

        btnCheeseBurger =
                view.findViewById(R.id.btnCheeseBurger);

        btnKoreanGarlicBuns =
                view.findViewById(R.id.btnKoreanGarlicBuns);

        btnPepperoniPizza =
                view.findViewById(R.id.btnPepperoniPizza);

        btnFrenchFries =
                view.findViewById(R.id.btnFrenchFries);

        btnChickenBurger =
                view.findViewById(R.id.btnChickenBurger);

        // DEFAULT DESCRIPTIONS
        txtMozzarellaPizza =
                view.findViewById(R.id.txtMozzarellaPizza);

        txtCheeseBurger =
                view.findViewById(R.id.txtCheeseBurger);

        txtKoreanGarlicBuns =
                view.findViewById(R.id.txtKoreanGarlicBuns);

        txtPepperoniPizza =
                view.findViewById(R.id.txtPepperoniPizza);

        txtFrenchFries =
                view.findViewById(R.id.txtFrenchFries);

        txtChickenBurger =
                view.findViewById(R.id.txtChickenBurger);

        // CUSTOM SNACK AREA
        layoutAddedSnacks =
                view.findViewById(R.id.layoutAddedSnacks);

        txtNoAddedSnacks =
                view.findViewById(R.id.txtNoAddedSnacks);

        // DEFAULT RECIPE BUTTONS
        btnMozzarellaPizza.setOnClickListener(v ->
                showDefaultSnackRecipe("Mozzarella Pizza")
        );

        btnCheeseBurger.setOnClickListener(v ->
                showDefaultSnackRecipe("Cheese Burger")
        );

        btnKoreanGarlicBuns.setOnClickListener(v ->
                showDefaultSnackRecipe(
                        "Korean Cream Cheese Garlic Buns"
                )
        );

        btnPepperoniPizza.setOnClickListener(v ->
                showDefaultSnackRecipe("Pepperoni Pizza")
        );

        btnFrenchFries.setOnClickListener(v ->
                showDefaultSnackRecipe("French Fries")
        );

        btnChickenBurger.setOnClickListener(v ->
                showDefaultSnackRecipe("Chicken Burger")
        );

        // ADD NEW SNACK
        btnAddSnack.setOnClickListener(v ->
                showAddSnackDialog()
        );

        // SEARCH FUNCTION
        edtSearchSnacks.addTextChangedListener(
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

                        filterDefaultSnacks(search);
                        loadAddedSnacks(search);
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {
                    }
                }
        );

        // LOAD CUSTOM SNACKS
        loadAddedSnacks("");
    }

    // =============================================
    // ADD NEW SNACK
    // =============================================

    private void showAddSnackDialog() {

        LinearLayout form =
                createRecipeForm();

        EditText edtName =
                createSingleLineField(
                        "Recipe Name"
                );

        EditText edtIngredients =
                createMultiLineField(
                        "Ingredients\nExample:\nBread\nCheese\nSauce",
                        4
                );

        EditText edtInstructions =
                createMultiLineField(
                        "Instructions\nExample:\n1. Prepare ingredients.\n2. Cook and serve.",
                        5
                );

        form.addView(edtName);
        form.addView(edtIngredients);
        form.addView(edtInstructions);

        new AlertDialog.Builder(requireContext())
                .setTitle("Add New Snack Recipe")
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
                                    || ingredients.isEmpty()
                                    || instructions.isEmpty()) {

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
                                            "SNACK",
                                            ingredients,
                                            instructions
                                    );

                            if (inserted) {

                                Toast.makeText(
                                        requireContext(),
                                        "Snack recipe added!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                edtSearchSnacks.setText("");
                                loadAddedSnacks("");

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
    // LOAD CUSTOM SNACKS
    // =============================================

    private void loadAddedSnacks(String searchText) {

        layoutAddedSnacks.removeAllViews();

        Cursor cursor =
                databaseHelper.getSnackRecipes();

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

            // SKIP DEFAULT SNACKS
            if (isDefaultSnack(name)) {
                continue;
            }

            // SEARCH CUSTOM SNACKS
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
                            Color.parseColor("#D84315")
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
                    showCustomSnackDialog(
                            recipeId,
                            name,
                            ingredients,
                            instructions
                    )
            );

            layoutAddedSnacks.addView(recipeButton);

            TextView description =
                    new TextView(requireContext());

            description.setText(
                    "Custom snack recipe • Tap to manage"
            );

            description.setTextColor(
                    Color.parseColor("#555555")
            );

            description.setTextSize(13);

            description.setPadding(
                    8,
                    0,
                    8,
                    8
            );

            layoutAddedSnacks.addView(description);
        }

        cursor.close();

        if (hasCustomRecipes) {

            txtNoAddedSnacks.setVisibility(View.GONE);

        } else {

            txtNoAddedSnacks.setVisibility(View.VISIBLE);
        }
    }

    // =============================================
    // FIND DEFAULT SNACK FROM SQLITE
    // =============================================

    private void showDefaultSnackRecipe(
            String snackName) {

        Cursor cursor =
                databaseHelper.getSnackRecipes();

        boolean found = false;

        while (cursor.moveToNext()) {

            String name =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("name")
                    );

            if (name.equals(snackName)) {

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
    // POLISHED DEFAULT RECIPE POPUP
    // =============================================

    private void showDefaultRecipeDialog(
            String name,
            String ingredients,
            String instructions) {

        View dialogView =
                createRecipeDialogView(
                        name,
                        ingredients,
                        instructions
                );

        new AlertDialog.Builder(requireContext())
                .setView(dialogView)

                .setPositiveButton(
                        "CLOSE",
                        null
                )

                .show();
    }

    // =============================================
    // POLISHED CUSTOM SNACK POPUP
    // =============================================

    private void showCustomSnackDialog(
            int recipeId,
            String name,
            String ingredients,
            String instructions) {

        View dialogView =
                createRecipeDialogView(
                        name,
                        ingredients,
                        instructions
                );

        new AlertDialog.Builder(requireContext())
                .setView(dialogView)

                .setPositiveButton(
                        "EDIT",
                        (dialog, which) ->
                                showEditSnackDialog(
                                        recipeId,
                                        name,
                                        ingredients,
                                        instructions
                                )
                )

                .setNegativeButton(
                        "DELETE",
                        (dialog, which) ->
                                confirmDeleteSnack(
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
    // CREATE THE POLISHED RECIPE VIEW
    // =============================================

    private View createRecipeDialogView(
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

        return dialogView;
    }

    // =============================================
    // EDIT CUSTOM SNACK
    // =============================================

    private void showEditSnackDialog(
            int recipeId,
            String oldName,
            String oldIngredients,
            String oldInstructions) {

        LinearLayout form =
                createRecipeForm();

        EditText edtName =
                createSingleLineField(
                        "Recipe Name"
                );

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

        edtName.setText(oldName);
        edtIngredients.setText(oldIngredients);
        edtInstructions.setText(oldInstructions);

        form.addView(edtName);
        form.addView(edtIngredients);
        form.addView(edtInstructions);

        new AlertDialog.Builder(requireContext())
                .setTitle("Edit Snack Recipe")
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
                                    || newIngredients.isEmpty()
                                    || newInstructions.isEmpty()) {

                                Toast.makeText(
                                        requireContext(),
                                        "Please complete all fields!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                return;
                            }

                            if (!newName.equals(oldName)
                                    && databaseHelper.recipeExists(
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
                                        "Snack recipe updated!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                refreshSnackResults();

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
    // DELETE CUSTOM SNACK
    // =============================================

    private void confirmDeleteSnack(
            int recipeId,
            String recipeName) {

        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Snack Recipe")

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
                                        "Snack recipe deleted!",
                                        Toast.LENGTH_SHORT
                                ).show();

                                refreshSnackResults();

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
    // REFRESH CURRENT SEARCH RESULTS
    // =============================================

    private void refreshSnackResults() {

        String search =
                edtSearchSnacks.getText()
                        .toString()
                        .toLowerCase()
                        .trim();

        filterDefaultSnacks(search);
        loadAddedSnacks(search);
    }

    // =============================================
    // CREATE INPUT FORM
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
    // CREATE SINGLE-LINE FIELD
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
    // CREATE MULTI-LINE FIELD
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
    // CHECK DEFAULT SNACK
    // =============================================

    private boolean isDefaultSnack(
            String name) {

        return name.equals("Mozzarella Pizza")
                || name.equals("Cheese Burger")
                || name.equals(
                "Korean Cream Cheese Garlic Buns"
        )
                || name.equals("Pepperoni Pizza")
                || name.equals("French Fries")
                || name.equals("Chicken Burger");
    }

    // =============================================
    // FILTER DEFAULT SNACKS
    // =============================================

    private void filterDefaultSnacks(
            String search) {

        setRecipeVisibility(
                btnMozzarellaPizza,
                txtMozzarellaPizza,
                "mozzarella pizza".contains(search)
        );

        setRecipeVisibility(
                btnCheeseBurger,
                txtCheeseBurger,
                "cheese burger".contains(search)
        );

        setRecipeVisibility(
                btnKoreanGarlicBuns,
                txtKoreanGarlicBuns,
                "korean cream cheese garlic buns"
                        .contains(search)
        );

        setRecipeVisibility(
                btnPepperoniPizza,
                txtPepperoniPizza,
                "pepperoni pizza".contains(search)
        );

        setRecipeVisibility(
                btnFrenchFries,
                txtFrenchFries,
                "french fries".contains(search)
        );

        setRecipeVisibility(
                btnChickenBurger,
                txtChickenBurger,
                "chicken burger".contains(search)
        );
    }

    // =============================================
    // SHOW OR HIDE DEFAULT RESULT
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