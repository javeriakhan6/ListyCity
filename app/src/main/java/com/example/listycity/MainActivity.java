package com.example.listycity;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    Button btnAdd, btnDelete;
    TextView txtSelected;

    // Tracks selected city index
    int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Find views
        cityList = findViewById(R.id.city_list);
        btnAdd = findViewById(R.id.btn_add_city);
        btnDelete = findViewById(R.id.btn_delete_city);
        txtSelected = findViewById(R.id.txt_selected);

        // Initial city data
        String[] cities = {
                "Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin",
                "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"
        };

        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        // Adapter
        cityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        cityList.setAdapter(cityAdapter);

        // Select a city
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
            txtSelected.setText("Selected: " + dataList.get(position));
        });

        // Add city
        btnAdd.setOnClickListener(v -> showAddCityDialog());

        // Delete city
        btnDelete.setOnClickListener(v -> deleteSelectedCity());
    }

    private void showAddCityDialog() {
        EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setHint("Enter city name");

        new AlertDialog.Builder(this)
                .setTitle("Add City")
                .setView(input)
                .setPositiveButton("CONFIRM", (dialog, which) -> {
                    String newCity = input.getText().toString().trim();

                    if (newCity.isEmpty()) {
                        Toast.makeText(this, "City name cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    dataList.add(newCity);
                    cityAdapter.notifyDataSetChanged();
                })
                .setNegativeButton("CANCEL", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void deleteSelectedCity() {
        if (selectedIndex < 0 || selectedIndex >= dataList.size()) {
            Toast.makeText(this, "Select a city first", Toast.LENGTH_SHORT).show();
            return;
        }

        dataList.remove(selectedIndex);
        cityAdapter.notifyDataSetChanged();

        selectedIndex = -1;
        txtSelected.setText("Selected: (none)");
    }
}
