package com.example.emanladadwah_1220719_ass1;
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
import java.util.Random;

public class AddEditTripActivity extends AppCompatActivity {

    EditText edtName, edtDestination, edtBudget, edtNotes;
    DatePicker datePicker;
    RadioGroup rgType;
    CheckBox chkPacked;
    Switch switchReminder;
    Button btnSave;
    ArrayList<Trip> trips;
    String editingId = null;
    private final int[] availableImages = {
            R.drawable.android1,

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_trip);

        edtName = findViewById(R.id.edtName);
        edtDestination = findViewById(R.id.edtDestination);
        edtBudget = findViewById(R.id.edtBudget);
        edtNotes = findViewById(R.id.edtNotes);
        datePicker = findViewById(R.id.datePicker);
        rgType = findViewById(R.id.rgType);
        chkPacked = findViewById(R.id.chkPacked);
        switchReminder = findViewById(R.id.switchReminder);
        btnSave = findViewById(R.id.btnSave);

        trips = TripStorage.loadTrips(this);

        setupDatePicker();

        if(getIntent().hasExtra("tripId")){
            editingId = getIntent().getStringExtra("tripId");
            loadTripForEditing();
        }

        btnSave.setOnClickListener(v -> saveTrip());
    }

    private void setupDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        datePicker.init(year, month, day, null);

        datePicker.setMinDate(System.currentTimeMillis());
    }

    private void loadTripForEditing() {
        for(Trip t: trips){
            if(t.getId().equals(editingId)){
                edtName.setText(t.getName());
                edtDestination.setText(t.getDestination());
                edtBudget.setText(String.valueOf(t.getBudget()));
                edtNotes.setText(t.getNotes());
                chkPacked.setChecked(t.isPacked());
                switchReminder.setChecked(t.isReminder());

                loadDateFromTrip(t.getDate());

                if("Business".equals(t.getType()))
                    rgType.check(R.id.rbBusiness);
                else if("Adventure".equals(t.getType()))
                    rgType.check(R.id.rbAdventure);
                else
                    rgType.check(R.id.rbLeisure);
                break;
            }
        }
    }


    private void loadDateFromTrip(String dateString) {
        try {

            String[] parts = dateString.split("/");
            if(parts.length == 3) {
                int day = Integer.parseInt(parts[0]);
                int month = Integer.parseInt(parts[1]) - 1;
                int year = Integer.parseInt(parts[2]);
                datePicker.updateDate(year, month, day);
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    private String getDateFromPicker() {
        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth() + 1;
        int year = datePicker.getYear();

        return String.format("%02d/%02d/%d", day, month, year);
    }

    private void saveTrip() {
        String name = edtName.getText().toString().trim();
        String dest = edtDestination.getText().toString().trim();

        if (name.isEmpty()) {
            edtName.setError("Trip name is required");
            edtName.requestFocus();
            return;
        }
        if (dest.isEmpty()) {
            edtDestination.setError("Destination is required");
            edtDestination.requestFocus();
            return;
        }

        double budget = 0;
        try {
            String budgetText = edtBudget.getText().toString().trim();
            if (!budgetText.isEmpty()) {
                budget = Double.parseDouble(budgetText);
                if (budget < 0) {
                    Toast.makeText(this, "Budget cannot be negative", Toast.LENGTH_SHORT).show();
                    return;
                }
            }
        } catch(NumberFormatException e) {
            Toast.makeText(this, "Invalid budget ", Toast.LENGTH_SHORT).show();
            return;
        }

        String date = getDateFromPicker();

        int checked = rgType.getCheckedRadioButtonId();
        String type = "Leisure";
        if(checked==R.id.rbBusiness) type = "Business";
        else if(checked==R.id.rbAdventure) type = "Adventure";

        boolean packed = chkPacked.isChecked();
        boolean reminder = switchReminder.isChecked();
        String notes = edtNotes.getText().toString();

        Random random = new Random();
        int randomImageResId = availableImages[random.nextInt(availableImages.length)];

        if(editingId == null){

            Trip t = new Trip(name, dest, date, budget, type, packed, reminder, notes, randomImageResId);
            trips.add(t);
            Toast.makeText(this, " Trip added successfully!", Toast.LENGTH_SHORT).show();
        } else {

            for(int i=0;i<trips.size();i++){
                if(trips.get(i).getId().equals(editingId)){
                    Trip t = new Trip(name, dest, date, budget, type, packed, reminder, notes, trips.get(i).getImageResId());
                    trips.set(i, t);
                    break;
                }
            }
            Toast.makeText(this, " Trip updated successfully!", Toast.LENGTH_SHORT).show();
        }

        TripStorage.saveTrips(this, trips);
        finish();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState){
        super.onSaveInstanceState(outState);
        outState.putString("NAME", edtName.getText().toString());
        outState.putString("DEST", edtDestination.getText().toString());
        outState.putString("NOTES", edtNotes.getText().toString());
        outState.putBoolean("PACKED", chkPacked.isChecked());
        outState.putBoolean("REM", switchReminder.isChecked());
        outState.putInt("TYPE", rgType.getCheckedRadioButtonId());

        outState.putInt("DAY", datePicker.getDayOfMonth());
        outState.putInt("MONTH", datePicker.getMonth());
        outState.putInt("YEAR", datePicker.getYear());
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState){
        super.onRestoreInstanceState(savedInstanceState);
        if(savedInstanceState!=null){
            edtName.setText(savedInstanceState.getString("NAME"));
            edtDestination.setText(savedInstanceState.getString("DEST"));
            edtNotes.setText(savedInstanceState.getString("NOTES"));
            chkPacked.setChecked(savedInstanceState.getBoolean("PACKED"));
            switchReminder.setChecked(savedInstanceState.getBoolean("REM"));
            rgType.check(savedInstanceState.getInt("TYPE"));

            datePicker.updateDate(
                    savedInstanceState.getInt("YEAR"),
                    savedInstanceState.getInt("MONTH"),
                    savedInstanceState.getInt("DAY")
            );
        }
    }
}