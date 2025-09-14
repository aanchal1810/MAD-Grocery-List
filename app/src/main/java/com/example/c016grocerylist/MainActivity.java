package com.example.c016grocerylist;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;


import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;


public class MainActivity extends AppCompatActivity {


    private TextView dateText;
    private ListView listView;
    private FruitAdapter adapter;


    // master store: date (yyyy-MM-dd) -> veggies for that date
    private final Map<String, List<Fruit>> vegByDate = new HashMap<>();


    // the list backing the adapter; we mutate this when date changes
    private final List<Fruit> currentList = new ArrayList<>();


    private final SimpleDateFormat keyFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    private final SimpleDateFormat displayFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        dateText = findViewById(R.id.availableThings);
        listView = findViewById(R.id.groceryList);
        Button btnPickDate = findViewById(R.id.button);





        seedSampleData(); // TODO: replace with API/db in real app


        adapter = new FruitAdapter(this, currentList);
        listView.setAdapter(adapter);


        // default: today
        Calendar today = Calendar.getInstance();
        updateForDate(today);


        btnPickDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            DatePickerDialog dlg = new DatePickerDialog(
                    MainActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        Calendar picked = Calendar.getInstance();
                        picked.set(Calendar.YEAR, year);
                        picked.set(Calendar.MONTH, month);      // month is 0-indexed
                        picked.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                        updateForDate(picked);
                    },
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            );
            dlg.show();
        });
    }


    private void updateForDate(Calendar cal) {
        String key = keyFormat.format(cal.getTime());         // e.g., 2025-08-14
        String pretty = displayFormat.format(cal.getTime());  // e.g., 14 Aug 2025
        dateText.setText("Available Fruits for " + pretty);


        List<Fruit> list = vegByDate.getOrDefault(key, new ArrayList<>());
        currentList.clear();
        currentList.addAll(list);
        adapter.notifyDataSetChanged();
    }


    private void seedSampleData() {
        String[] fruitNames = {"Kiwi", "Starwberry", "Dragon Fruit", "Cherry", "Chiku"};
        int[] fruitImages = {R.drawable.kiwi, R.drawable.strawberry, R.drawable.dragon_fruit,
                R.drawable.cherry, R.drawable.chiku};


        Calendar cal = Calendar.getInstance();


        for (int i = 0; i < 30; i++) {
            List<Fruit> list = new ArrayList<>();
            int count = 1 + (int) (Math.random() * fruitNames.length);


            java.util.Set<Integer> usedIndices = new java.util.HashSet<>();


            while (usedIndices.size() < count) {
                int idx = (int) (Math.random() * fruitNames.length);
                if (usedIndices.add(idx)) {
                    list.add(new Fruit(fruitNames[idx], fruitImages[idx]));
                }
            }


            String key = keyFormat.format(cal.getTime());
            vegByDate.put(key, list);
            cal.add(Calendar.DAY_OF_MONTH, 1);
        }


    }
}
