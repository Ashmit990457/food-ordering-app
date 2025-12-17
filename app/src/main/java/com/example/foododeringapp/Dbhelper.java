package com.example.foododeringapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.foododeringapp.models.recyler2model;

import java.util.ArrayList;

public class Dbhelper extends SQLiteOpenHelper {
   final static String dbname="mydatabase.db";
   final static int version=1;

    public Dbhelper(@Nullable Context context) {
        super(context, dbname, null, version);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(
                "create table orders"+
                        "(id integer primary key autoincrement,"+
                        "name text,"+
                        "phone text,"+
                        "price int,"+
                        "quantity,"+
                        "image int,"+
                        "description text,"+
                        "foodname text)"
        );

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
    sqLiteDatabase.execSQL("DROP table if exists orders");
    onCreate(sqLiteDatabase);
    }

    public boolean insertorder(String name,String phone,int price,int image,String desc,String foodname,int quantity){
        SQLiteDatabase database=getReadableDatabase();
        ContentValues values=new ContentValues();
        values.put("name",name);
        values.put("description",desc);
        values.put("phone",phone);
        values.put("price",price);
        values.put("image",image);
        values.put("foodname",foodname);
        values.put("quantity",quantity);
        long id=database.insert("orders",null,values);
        if(id<=0){
            return false;
        }else{
            return true;
        }

    }
    public ArrayList<recyler2model> getorders(){
        ArrayList<recyler2model> list=new ArrayList<>();
        SQLiteDatabase database=this.getWritableDatabase();
        Cursor cursor=database.rawQuery("select * from orders",null);
        if (cursor.moveToFirst()){
            while (cursor.moveToNext()){
                recyler2model model=new recyler2model();
                model.setOrderid(cursor.getInt(0)+"");
                model.setImage(cursor.getInt(5));
                model.setName(cursor.getString(1));
                model.setPrice(cursor.getInt(3)+"");
                list.add(model);
            }
        }
        cursor.close();
        database.close();
        return list;
    }
    public int deleteorder(String id){
        SQLiteDatabase database=this.getWritableDatabase();
        return database.delete("orders","id="+id,null);

    }
}
