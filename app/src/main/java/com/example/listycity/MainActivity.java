package com.example.listycity;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    Button btnAddCity, btnDeleteCity, btnConfirm;
    EditText inputCity;

    int selectedPos = -1; // -1 means nothing selected

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        btnAddCity = findViewById(R.id.btn_add_city);
        btnDeleteCity = findViewById(R.id.btn_delete_city);
        btnConfirm = findViewById(R.id.btn_confirm);
        inputCity = findViewById(R.id.input_city);

        String[] cities = {
                "Edmonton",
                "Vancouver",
                "Moscow",
                "Sydney",
                "Berlin",
                "Vienna",
                "Tokyo",
                "Beijing",
                "Osaka",
                "New Delhi"
        };

        dataList = new ArrayList<>(Arrays.asList(cities));

        // IMPORTANT: use your content.xml (must contain ONE TextView)
        cityAdapter = new ArrayAdapter<>(
                this,
                R.layout.content,
                dataList
        );

        cityList.setAdapter(cityAdapter);

        // Tap to select (so delete button works like screenshot)
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedPos = position;
            cityList.setItemChecked(position, true);
        });

        // ADD CITY button just focuses the input (optional but matches “design”)
        btnAddCity.setOnClickListener(v -> inputCity.requestFocus());

        // CONFIRM adds city
        btnConfirm.setOnClickListener(v -> {
            String newCity = inputCity.getText().toString().trim();

            if (TextUtils.isEmpty(newCity)) {
                inputCity.setError("Enter a city");
                return;
            }

            dataList.add(newCity);
            cityAdapter.notifyDataSetChanged();
            inputCity.setText("");
        });

        // DELETE CITY deletes selected city
        btnDeleteCity.setOnClickListener(v -> {
            if (selectedPos == -1) {
                Toast.makeText(this, "Select a city to delete", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.remove(selectedPos);
            cityAdapter.notifyDataSetChanged();

            // clear selection
            selectedPos = -1;
            cityList.clearChoices();
        });
    }
}
