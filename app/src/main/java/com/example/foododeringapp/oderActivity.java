package com.example.foododeringapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.foododeringapp.adapters.recyler2;
import com.example.foododeringapp.databinding.ActivityOderBinding;
import com.example.foododeringapp.models.recyler1model;
import com.example.foododeringapp.models.recyler2model;

import java.util.ArrayList;

public class oderActivity extends AppCompatActivity {
    ActivityOderBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityOderBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


       Dbhelper dbhelper=new Dbhelper(this);
       ArrayList<recyler2model>list=dbhelper.getorders();


        recyler2 recyler2=new recyler2(list,this);
        binding.recyclerView1.setAdapter(recyler2);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(this);
        binding.recyclerView1.setLayoutManager(linearLayoutManager);

    }



}