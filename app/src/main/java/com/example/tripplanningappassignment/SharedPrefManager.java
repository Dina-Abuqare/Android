package com.example.tripplanningappassignment;

import android.content.Context;
import android.content.SharedPreferences;


import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;

public class SharedPrefManager {
    private static final String PREF_NAME = "trip_prefs";
    private static final String KEY_TRIPS = "trips_json";
    private final SharedPreferences prefs;

    public SharedPrefManager(Context context) {

        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
    public ArrayList<TripItem> loadTrips() {
        ArrayList<TripItem> list = new ArrayList<>();
        String json = prefs.getString(KEY_TRIPS, "");
        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                list.add(TripItem.fromJson(arr.getJSONObject(i)));
            }
        } catch (JSONException e) {
            e.printStackTrace();

        }
        return list;
    }

    public void saveTrips(ArrayList<TripItem> trips) {

        JSONArray arr = new JSONArray();

        for (TripItem t : trips) {
            try { arr.put(t.toJson()); }

            catch (JSONException e) { e.printStackTrace(); }
        }

        prefs.edit().putString(KEY_TRIPS, arr.toString()).apply();
    }
}








