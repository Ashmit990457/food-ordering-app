package com.example.foododeringapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.foododeringapp.databinding.ActivityDetailBinding;

public class detail extends AppCompatActivity {
ActivityDetailBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        int image= getIntent().getIntExtra("image",0);
        int price=Integer.parseInt(getIntent().getStringExtra("price"));
        String name=getIntent().getStringExtra("name");
        String desc=getIntent().getStringExtra("desc");
        binding.bigimage.setImageResource(image);
        binding.price.setText(String.format("%d",price));
        binding.name.setText(name);
        binding.description.setText(desc);
        binding.add.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                int q=Integer.parseInt(binding.quantity.getText().toString());
                q=++q;
                binding.quantity.setText(String.format("%d",q));
                int p=Integer.parseInt(binding.price.getText().toString());
                p=p+price;
                binding.price.setText(String.format("%d",p));
            }
        });
        binding.sub.setOnClickListener(new View.OnClickListener() {


            @Override
            public void onClick(View view) {
                int q=Integer.parseInt(binding.quantity.getText().toString());
                if(q==1){
                    return;
                }
                q=q-1;
                int temp=Integer.parseInt(binding.price.getText().toString());
                binding.quantity.setText(String.format("%d",q));
                temp=temp-price;
                binding.price.setText(String.format("%d",temp));
            }
        });
        int quaantity=Integer.parseInt(binding.quantity.getText().toString());
        Dbhelper dbhelper=new Dbhelper(this);
        binding.orderbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
           boolean inserted=     dbhelper.insertorder(binding.nameedittext.getText().toString(),binding.phone.getText().toString(), Integer.parseInt(binding.price.getText().toString()),image,desc,name,quaantity);
         if (inserted){
             Toast.makeText(detail.this,"Data sucess",Toast.LENGTH_SHORT).show();

         }else {
             Toast.makeText(detail.this,"Data not sucess",Toast.LENGTH_SHORT).show();
         }
            }
        });

    }
}