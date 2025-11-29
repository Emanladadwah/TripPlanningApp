package com.example.emanladadwah_1220719_ass1;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class TripStorage {
    private static final String PREF = "trip_prefs";
    private static final String KEY_TRIPS = "trips_json";

    public static void saveTrips(Context ctx, ArrayList<Trip> trips){
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        Gson gson = new Gson();
        String json = gson.toJson(trips);
        editor.putString(KEY_TRIPS, json);
        editor.apply();
    }

    public static ArrayList<Trip> loadTrips(Context ctx){
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        String json = sp.getString(KEY_TRIPS, null);
        if(json == null) return new ArrayList<>();
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Trip>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public static void deleteTripById(Context ctx, String id){
        ArrayList<Trip> list = loadTrips(ctx);
        for(int i=0;i<list.size();i++){
            if(list.get(i).getId().equals(id)){
                list.remove(i);
                break;
            }
        }
        saveTrips(ctx, list);
    }
}
