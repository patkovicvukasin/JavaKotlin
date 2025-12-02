package com.example.myjavaapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editText;
    private Spinner spinner;
    private CheckBox checkBox;
    private Button btnExample;
    public static ArrayList<Item> itemsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        spinner = findViewById(R.id.spinnerExample);
        checkBox = findViewById(R.id.checkBox);
        btnExample = findViewById(R.id.btnExample);


        String[] items = {"Item 1", "Item 2", "Item 3"};
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, items);
        spinner.setAdapter(adapter);

        btnExample.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String text = editText.getText().toString();
                String selected = spinner.getSelectedItem().toString();
                boolean checked = checkBox.isChecked();

                Item item = new Item(text, selected, checked);
                itemsList.add(item);

                Log.d("MyJavaApplication", "Saved item: " + item.toString());

                editText.setText("");
                checkBox.setChecked(false);
                spinner.setSelection(0);
            }
        });

        Button btnItems = findViewById(R.id.btnItems);

        btnItems.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ItemActivity.class));
        });


    }
}
