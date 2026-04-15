package com.example.lekcja29;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.MultiAutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private AutoCompleteTextView autoCompleteNames;
    private MultiAutoCompleteTextView multiAutoCompleteCountries;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        autoCompleteNames = findViewById(R.id.autoCompleteNames);
        multiAutoCompleteCountries = findViewById(R.id.multiAutoCompleteCountries);
        btnConfirm = findViewById(R.id.btnConfirm);

        // 1 & 3:
        String[] names = getResources().getStringArray(R.array.names_array);
        ArrayAdapter<String> namesAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, names);
        autoCompleteNames.setAdapter(namesAdapter);

        // ZADANIE 5:
        autoCompleteNames.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this, "Wybrano imię: " + selected, Toast.LENGTH_SHORT).show();
            }
        });

        // ZADANIE 4
        String[] countries = {"Polska", "Niemcy", "Czechy", "Słowacja", "Francja", "Włochy", "Hiszpania"};

        ArrayAdapter<String> countriesAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, countries);

        multiAutoCompleteCountries.setAdapter(countriesAdapter);
        multiAutoCompleteCountries.setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer());


        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = autoCompleteNames.getText().toString();
                String selectedCountries = multiAutoCompleteCountries.getText().toString();

                String message = "Imię: " + name + "\nKraje: " + selectedCountries;
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
            }
        });
    }
}