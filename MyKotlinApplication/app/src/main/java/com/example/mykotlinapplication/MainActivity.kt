package com.example.mykotlinapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        val itemsList = ArrayList<Item>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val editText = findViewById<EditText>(R.id.editText)
        val spinner = findViewById<Spinner>(R.id.spinnerExample)
        val checkBox = findViewById<CheckBox>(R.id.checkBox)
        val btnExample = findViewById<Button>(R.id.btnExample)
        val btnItems = findViewById<Button>(R.id.btnItems)

        val items = listOf("Item 1", "Item 2", "Item 3")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, items)
        spinner.adapter = adapter

        btnExample.setOnClickListener {
            val text = editText.text.toString()
            val selected = spinner.selectedItem.toString()
            val checked = checkBox.isChecked

            val item = Item(text, selected, checked)
            itemsList.add(item)

            Log.d("MyKotlinApplication", "Saved item: $item")

            editText.setText("")
            checkBox.isChecked = false
            spinner.setSelection(0)
        }

        btnItems.setOnClickListener {
            startActivity(Intent(this, ItemActivity::class.java))
        }
    }
}
