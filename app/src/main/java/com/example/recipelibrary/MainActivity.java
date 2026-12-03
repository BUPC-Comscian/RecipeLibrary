package com.example.recipelibrary;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Find the bottom navigation
        BottomNavigationView bottomNavigation =
                findViewById(R.id.bottomNavigation);

        // Find the NavHostFragment
        NavHostFragment navHostFragment =
                (NavHostFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.nav_host_fragment);

        // Get the NavController directly from the NavHostFragment
        NavController navController =
                navHostFragment.getNavController();

        // Connect the bottom navigation to the NavController
        NavigationUI.setupWithNavController(
                bottomNavigation,
                navController
        );
    }
}