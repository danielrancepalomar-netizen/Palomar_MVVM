package com.example.mvvm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class FoodViewHolder extends RecyclerView.ViewHolder {

    ImageView image;
    TextView name, rating, count;

    public FoodViewHolder(@NonNull View itemView) {
        super(itemView);

        image = itemView.findViewById(R.id.foodImage);
        name = itemView.findViewById(R.id.foodName);
        rating = itemView.findViewById(R.id.foodRating);
        count = itemView.findViewById(R.id.foodCount);
    }
}
