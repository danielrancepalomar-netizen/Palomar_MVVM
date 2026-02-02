package com.example.mvvm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class FoodViewModel extends ViewModel {

    private final MutableLiveData<List<FoodItems>> foodList = new MutableLiveData<>();

    public FoodViewModel() {
        loadFoods();
    }

    private void loadFoods() {
        List<FoodItems> items = new ArrayList<>();


        items.add(new FoodItems(R.drawable.burger, "Classic Burger", "4.6", "(1.4k)"));
        items.add(new FoodItems(R.drawable.pizza, "Pepperoni Pizza", "4.8", "(1.1k)"));
        items.add(new FoodItems(R.drawable.fries, "Curly Fries", "4.5", "(980)"));


        items.add(new FoodItems(R.drawable.hotdog, "Hotdog Sandwich", "4.2", "(720)"));
        items.add(new FoodItems(R.drawable.taco, "Beef Taco", "4.7", "(860)"));
        items.add(new FoodItems(R.drawable.burrito, "Chicken Burrito", "4.6", "(690)"));
        items.add(new FoodItems(R.drawable.nachos, "Loaded Nachos", "4.4", "(540)"));
        items.add(new FoodItems(R.drawable.quesadilla, "Grilled Quesadilla", "4.5", "(610)"));

        foodList.setValue(items);
    }

    public LiveData<List<FoodItems>> getFoodList() {
        return foodList;
    }
}
