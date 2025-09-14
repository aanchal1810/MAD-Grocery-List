package com.example.c016grocerylist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;


import java.util.List;


public class FruitAdapter extends ArrayAdapter<Fruit> {
    private Context context;
    private List<Fruit> fruitList;


    public FruitAdapter(Context context, List<Fruit> fruitList) {
        super(context, 0, fruitList);
        this.context = context;
        this.fruitList = fruitList;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.grocery_item, parent, false);
        }


        Fruit fruit = fruitList.get(position);


        ImageView imageView = convertView.findViewById(R.id.imageView);
        TextView nameText = convertView.findViewById(R.id.nameText);


        imageView.setImageResource(fruit.getImageResId());
        nameText.setText(fruit.getName());


        return convertView;
    }
}

