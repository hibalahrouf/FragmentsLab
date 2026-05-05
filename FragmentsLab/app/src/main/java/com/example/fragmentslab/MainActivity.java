package com.example.fragmentslab;

import android.os.Bundle;
// 1. Missing UI import
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// 2. Missing Fragment imports
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private Button firstBtn, secondBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // Handle window insets (standard for modern Android templates)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bindViews();

        // Default fragment: load FirstFragment when app starts
        if (savedInstanceState == null) {
            openFragment(new FirstFragment(), false);
        }

        firstBtn.setOnClickListener(v -> openFragment(new FirstFragment(), true));
        secondBtn.setOnClickListener(v -> openFragment(new SecondFragment(), true));
    }

    private void bindViews() {
        firstBtn = findViewById(R.id.btnShowFirst);
        secondBtn = findViewById(R.id.btnShowSecond);
    }

    private void openFragment(Fragment fragment, boolean addToBackStack) {
        FragmentTransaction transaction =
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.containerFragment, fragment);

        if (addToBackStack) {
            transaction.addToBackStack("nav_stack");
        }

        transaction.commit();
    }
}