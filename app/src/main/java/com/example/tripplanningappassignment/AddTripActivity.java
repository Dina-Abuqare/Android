package com.example.tripplanningappassignment;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;

public class AddTripActivity extends AppCompatActivity {

    private EditText editTextTitle, editTextDestination, editTextDate;
    private RadioGroup rgType;
    private Switch swPaid;

    private CheckBox cbVisa;
    private Button btnSave;

    private SharedPrefManager prefs;
    private ArrayList<TripItem> trips;
    private TripItem editingTrip = null;   // null = add mode

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_trip);

        prefs = new SharedPrefManager(this);
        trips = prefs.loadTrips();

        editTextTitle = findViewById(R.id.etTitle);
        editTextDestination = findViewById(R.id.etDestination);
        editTextDate = findViewById(R.id.etDate);

        rgType = findViewById(R.id.rgType);
        swPaid = findViewById(R.id.swPaid);
        cbVisa = findViewById(R.id.cbVisa);

        btnSave = findViewById(R.id.btnSave);


        int editId = getIntent().getIntExtra("edit_id", -1);

        if (editId != -1) {
            for (TripItem t : trips) {
                if (t.id == editId) {
                    editingTrip = t;
                    break;
                }
            }

            if (editingTrip != null) {
                fillFields(editingTrip);
            }
        }

        // DATE PICKER
        editTextDate.setOnClickListener(v -> openDatePicker());

        // SAVE BUTTON
        btnSave.setOnClickListener(v -> saveTrip());
    }

    private void fillFields(TripItem t) {
        editTextTitle.setText(t.title);
        editTextDestination.setText(t.destination);
        editTextDate.setText(t.date);

        if (t.tripType.equals("Adventure")) rgType.check(R.id.rbAdventure);
        else if (t.tripType.equals("Relax")) rgType.check(R.id.rbRelax);
        else rgType.check(R.id.rbBusiness);

        swPaid.setChecked(t.isPaid);
        cbVisa.setChecked(t.needVisa);

        btnSave.setText("Update Trip");
    }

    private void openDatePicker() {
        Calendar c = Calendar.getInstance();

        DatePickerDialog dp = new DatePickerDialog(this,
                (DatePicker view, int year, int month, int day) -> {
                    String m = String.format("%02d", month + 1);
                    String d = String.format("%02d", day);
                    editTextDate.setText(year + "-" + m + "-" + d);
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
        );

        dp.show();
    }

    private void saveTrip() {
        String title = editTextTitle.getText().toString().trim();
        String dest = editTextDestination.getText().toString().trim();
        String date = editTextDate.getText().toString().trim();

        if (title.isEmpty() || dest.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int checkedId = rgType.getCheckedRadioButtonId();
        String type =
                (checkedId == R.id.rbAdventure) ? "Adventure" :
                        (checkedId == R.id.rbRelax) ? "Relax" :
                                "Business";

        boolean paid = swPaid.isChecked();
        boolean visa = cbVisa.isChecked();


        if (editingTrip == null) {
            int newId = trips.size() == 0 ? 1 : trips.get(trips.size() - 1).id + 1;

            TripItem newTrip = new TripItem(newId, title, dest, date, type, paid, visa);

            trips.add(newTrip);
            prefs.saveTrips(trips);

            Toast.makeText(this, "Trip added!", Toast.LENGTH_SHORT).show();
            finish();
        }

        else {
            editingTrip.title = title;
            editingTrip.destination = dest;
            editingTrip.date = date;
            editingTrip.tripType = type;
            editingTrip.isPaid = paid;
            editingTrip.needVisa = visa;

            prefs.saveTrips(trips);

            Toast.makeText(this, "Trip updated!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
