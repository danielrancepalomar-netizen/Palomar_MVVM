package com.example.mvvm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodViewHolder> {

    private final Context context;
    private final List<FoodItems> items = new ArrayList<>();

    public FoodAdapter(Context context) {
        this.context = context;
    }

    public void setFoodList(List<FoodItems> foodItems) {
        items.clear();
        items.addAll(foodItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new FoodViewHolder(
                LayoutInflater.from(context).inflate(R.layout.item_food, parent, false)
        );
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        FoodItems item = items.get(position);

        holder.image.setImageResource(item.getImage());
        holder.name.setText(item.getName());
        holder.rating.setText(item.getRating());
        holder.count.setText(item.getCount());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
