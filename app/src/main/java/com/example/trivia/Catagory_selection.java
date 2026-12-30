package com.example.trivia;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;

public class Catagory_selection extends AppCompatActivity {
    private ArrayList<Item> items;
    private RecyclerView recyclerView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_catagory_selection);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        items = new ArrayList<Item>();
        recyclerView = findViewById(R.id.recycler);
        MyAdapter adapter = new MyAdapter(items);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Item Math = new Item("Math", R.drawable.img_1);
        items.add(Math);
        Item Books = new Item("Books", R.drawable.img);
        items.add(Books);
        Item Geography = new Item("Geography", R.drawable.img_2);
        items.add(Geography);
        Item Hadag_Nahash = new Item("Hadag Nahash", R.drawable.img_3);
        items.add(Hadag_Nahash);
        Item Food = new Item("Food", R.drawable.img_4);
        items.add(Food);
        adapter.notifyDataSetChanged();





    }
}