package com.example.pr3_1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class WeddingActivity extends AppCompatActivity {

    ArrayList<WeddingItem> items = new ArrayList<>();
    WeddingRecyclerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wedding);

        items.add(new WeddingItem("Классическая свадьба", R.drawable.sva1));
        items.add(new WeddingItem("Выездная свадьба", R.drawable.sva2));
        items.add(new WeddingItem("Тематическая свадьба", R.drawable.sva3));

        RecyclerView recyclerView = findViewById(R.id.weddingRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new WeddingRecyclerAdapter(items, position -> {
            Toast.makeText(this, "Выбрано: " + items.get(position).getName(), Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(adapter);

        EditText editText = findViewById(R.id.editWedding);
        Button btnAdd = findViewById(R.id.btnAddWedding);
        Button btnRemove = findViewById(R.id.btnRemoveWedding);

        btnAdd.setOnClickListener(v -> {
            String newName = editText.getText().toString().trim();
            if (!newName.isEmpty()) {
                items.add(new WeddingItem(newName, android.R.drawable.ic_menu_myplaces));
                adapter.notifyItemInserted(items.size() - 1);
                editText.setText("");
            }
        });

        btnRemove.setOnClickListener(v -> {
            if (!items.isEmpty()) {
                items.remove(items.size() - 1);
                adapter.notifyItemRemoved(items.size());
            } else {
                Toast.makeText(WeddingActivity.this, "Список пуст", Toast.LENGTH_SHORT).show();
            }
        });
    }
}