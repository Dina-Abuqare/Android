package com.example.tripplanningappassignment;


import org.json.JSONException;
import org.json.JSONObject;

public class TripItem {
    public int id;
    public String title;
    public String destination;
    public String date;
    public String tripType;
    public boolean isPaid;
    public boolean needVisa;

    public TripItem(int id, String title, String destination, String date,
                    String tripType, boolean isPaid, boolean needVisa) {
        this.id = id;
        this.title = title;
        this.destination = destination;
        this.date = date;
        this.tripType = tripType;
        this.isPaid = isPaid;
        this.needVisa = needVisa;

    }

    public JSONObject toJson() throws JSONException {

        JSONObject jsonObject = new JSONObject();

        jsonObject.put("id", id);
        jsonObject.put("title", title);
        jsonObject.put("destination", destination);
        jsonObject.put("date", date);
        jsonObject.put("tripType", tripType);
        jsonObject.put("isPaid", isPaid);
        jsonObject.put("needVisa", needVisa);


        return jsonObject;
    }

    public static TripItem fromJson(JSONObject jsonObject) throws JSONException {

        return new TripItem(

                jsonObject.getInt("id"),
                jsonObject.getString("title"),
                jsonObject.getString("destination"),
                jsonObject.getString("date"),
                jsonObject.getString("tripType"),
                jsonObject.getBoolean("isPaid"),
                jsonObject.getBoolean("needVisa")


        );
    }
}
