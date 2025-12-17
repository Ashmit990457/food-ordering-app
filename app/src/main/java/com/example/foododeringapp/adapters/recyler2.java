package com.example.foododeringapp.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foododeringapp.Dbhelper;
import com.example.foododeringapp.R;
import com.example.foododeringapp.models.recyler2model;

import java.util.ArrayList;

public class recyler2 extends RecyclerView.Adapter<recyler2.viewholder>{
    ArrayList<recyler2model>list;

    public recyler2(ArrayList<recyler2model> list, Context context) {
        this.list = list;
        this.context = context;
    }

    Context context;


    @NonNull
    @Override
    public viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.sample2,parent,false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewholder holder, int position) {
        recyler2model model=list.get(position);
        holder.imageView.setImageResource(model.getImage());
        holder.orderid.setText(model.getOrderid());
        holder.name.setText(model.getName());
        holder.price.setText(model.getPrice());
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                new AlertDialog.Builder(context).
                        setTitle("Delete item").
                        setMessage("Are you sure ? you want to delete this item").
                        setPositiveButton("yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                Dbhelper dbhelper=new Dbhelper(context);
                                if(dbhelper.deleteorder(model.getOrderid())>0){
                                    Toast.makeText(context,"Deleted",Toast.LENGTH_SHORT).show();
                                }
                                else {
                                    Toast.makeText(context,"Error",Toast.LENGTH_SHORT).show();
                                }
                            }
                        }).setNegativeButton("No", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {

                            }
                        }).show();

                return false;
            }
        });


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{
        ImageView imageView;
        TextView name,price,orderid;

        public viewholder(@NonNull View itemView) {
            super(itemView);
            imageView=itemView.findViewById(R.id.image1);
            name=itemView.findViewById(R.id.name1);
            price=itemView.findViewById(R.id.price1);
            orderid=itemView.findViewById(R.id.order);
        }
    }
}
