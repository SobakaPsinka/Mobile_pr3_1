package com.example.pr3_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CorporateActivity extends AppCompatActivity {

    LinearLayout container;
    EditText editText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_corporate);

        container = findViewById(R.id.corporateContainer);
        editText = findViewById(R.id.editCorporate);
        Button btnAdd = findViewById(R.id.btnAddCorporate);

        btnAdd.setOnClickListener(v -> {
            String text = editText.getText().toString().trim();
            if (!text.isEmpty()) {
                TextView newItem = new TextView(CorporateActivity.this);
                newItem.setText(text);
                newItem.setTextSize(18);
                newItem.setPadding(0, 8, 0, 8);
                container.addView(newItem);
                editText.setText("");
            }
        });
    }
}