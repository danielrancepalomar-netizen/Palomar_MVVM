package com.example.mvvm;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        FoodAdapter adapter = new FoodAdapter(this);
        recyclerView.setAdapter(adapter);

        FoodViewModel viewModel = new ViewModelProvider(this)
                .get(FoodViewModel.class);

        viewModel.getFoodList().observe(this, adapter::setFoodList);
    }
}
