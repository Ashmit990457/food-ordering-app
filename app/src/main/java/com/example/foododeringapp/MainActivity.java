package com.example.foododeringapp;

import static android.R.*;
import static android.R.layout.*;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.foododeringapp.adapters.recyler1;
import com.example.foododeringapp.databinding.ActivityMainBinding;
import com.example.foododeringapp.models.recyler1model;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ActivityMainBinding binding;
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ArrayList<recyler1model>list=new ArrayList<recyler1model>();

      list.add(new recyler1model(R.drawable.burger, "Burger", "10", "Best cheese burger in affordable price"));
        list.add(new recyler1model(R.drawable.pizza, "Pizza", "20", "Best cheese burger in affordable price"));
        list.add(new recyler1model(R.drawable.biryani, "Biryani", "40", "Best cheese burger in affordable price"));
        list.add(new recyler1model(R.drawable.vegthali, "Thali", "30", "Best cheese burger in affordable price"));
        list.add(new recyler1model(R.drawable.burger, "Burger", "10", "Best cheese burger in affordable price"));
        list.add(new recyler1model(R.drawable.pizza, "pizza", "20", "Best cheese burger in affordable price"));
        recyler1 recyler1=new recyler1(list,this);
 binding.Recylerview1.setAdapter(recyler1);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(this);
        binding.Recylerview1.setLayoutManager(linearLayoutManager);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarmenu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
      if(item.getItemId()==R.id.ordermenu){
          Intent intent=new Intent(this, oderActivity.class);
          startActivity(intent);
      }

        return super.onOptionsItemSelected(item);
    }
}