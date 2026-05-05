package com.example.recipes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.ImageView
import android.net.Uri
import android.content.Intent
import androidx.core.content.edit
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AddRecipeActivity : AppCompatActivity() {

    private var imageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_recipe)

        val name = findViewById<EditText>(R.id.etName)
        val desc = findViewById<EditText>(R.id.etDescription)
        val save = findViewById<Button>(R.id.btnSave)
        val pickImage = findViewById<Button>(R.id.btnPickImage)
        val imageView = findViewById<ImageView>(R.id.imagePreview)

        pickImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, 1)
        }

        save.setOnClickListener {

            val prefs = getSharedPreferences("recipes", MODE_PRIVATE)
            val gson = Gson()

            val json = prefs.getString("recipes_list", null)

            val type = object : TypeToken<ArrayList<Recipe>>() {}.type
            val list: ArrayList<Recipe> = if (json != null) {
                gson.fromJson(json, type)
            } else {
                ArrayList()
            }

            val recipe = Recipe(
                name.text.toString(),
                desc.text.toString(),
                imageUri.toString()
            )

            list.add(recipe)

            prefs.edit {
                putString("recipes_list", gson.toJson(list))
            }

            Toast.makeText(this, "Recipe saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 1 && resultCode == RESULT_OK) {
            imageUri = data?.data
            val imageView = findViewById<ImageView>(R.id.imagePreview)
            imageView.setImageURI(imageUri)
        }
    }
}