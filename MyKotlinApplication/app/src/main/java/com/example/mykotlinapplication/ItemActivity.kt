package com.example.mykotlinapplication

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_item)

        val listView = findViewById<ListView>(R.id.listViewItems)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            MainActivity.itemsList
        )

        listView.adapter = adapter
    }
}
