package com.example.pr3_1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BirthdayActivity extends AppCompatActivity {

    String[] types = {"Детский", "Взрослый", "Юбилей", "Сюрприз"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_birthday);

        Spinner spinner = findViewById(R.id.birthdaySpinner);
        TextView selectedText = findViewById(R.id.selectedBirthday);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedText.setText("Выбрано: " + types[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedText.setText("Ничего не выбрано");
            }
        });
    }
}