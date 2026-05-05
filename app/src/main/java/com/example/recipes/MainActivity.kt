package com.example.recipes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import android.content.Intent
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {

    private val recipes = ArrayList<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewRecipes)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, recipes)
        listView.adapter = adapter

        val prefs = getSharedPreferences("recipes", MODE_PRIVATE)
        val gson = Gson()

        val json = prefs.getString("recipes_list", null)

        if (json != null) {
            val type = object : TypeToken<ArrayList<Recipe>>() {}.type
            val list: ArrayList<Recipe> = gson.fromJson(json, type)

            recipes.clear()
            for (r in list) {
                recipes.add(r.name)
            }
            adapter.notifyDataSetChanged()
        }

        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddRecipeActivity::class.java))
        }
    }
}