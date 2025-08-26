package com.example.selfdefense;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class EmergencyActivity extends AppCompatActivity {

    private static final int REQUEST_CALL_PERMISSION = 1;
    private MediaPlayer mediaPlayer;
    private List<Contact> contactList;
    private ArrayAdapter<String> contactAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Emergency Tools");
        }

        Button callButton = findViewById(R.id.callButton);
        Button alarmButton = findViewById(R.id.alarmButton);
        EditText contactName = findViewById(R.id.contactName);
        EditText contactNumber = findViewById(R.id.contactNumber);
        Button addContactButton = findViewById(R.id.addContactButton);
        ListView contactListView = findViewById(R.id.contactListView);

        // Initialize contact list
        contactList = loadContacts();
        List<String> contactDisplayList = new ArrayList<>();
        for (Contact contact : contactList) {
            contactDisplayList.add(contact.name + ": " + contact.number);
        }
        contactAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactDisplayList);
        contactListView.setAdapter(contactAdapter);

        // Call 911
        callButton.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CALL_PHONE},
                        REQUEST_CALL_PERMISSION);
            } else {
                makeCall("911");
            }
        });

        // Alarm with max volume
        alarmButton.setOnClickListener(v -> {
            if (mediaPlayer == null) {
                // Set volume to max
                AudioManager audioManager = (AudioManager) getSystemService(AUDIO_SERVICE);
                audioManager.setStreamVolume(AudioManager.STREAM_MUSIC,
                        audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC), 0);

                mediaPlayer = MediaPlayer.create(this, R.raw.alarm);
                mediaPlayer.start();
                alarmButton.setText("Stop Alarm");
            } else {
                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
                alarmButton.setText("Sound Alarm");
            }
        });

        // Add contact
        addContactButton.setOnClickListener(v -> {
            String name = contactName.getText().toString().trim();
            String number = contactNumber.getText().toString().trim();
            if (name.isEmpty() || number.isEmpty()) {
                Toast.makeText(this, "Please enter both name and number", Toast.LENGTH_SHORT).show();
            } else {
                contactList.add(new Contact(name, number));
                contactDisplayList.add(name + ": " + number);
                contactAdapter.notifyDataSetChanged();
                saveContacts();
                contactName.setText("");
                contactNumber.setText("");
                Toast.makeText(this, "Contact Added", Toast.LENGTH_SHORT).show();
            }
        });

        // Call or remove contact on click
        contactListView.setOnItemClickListener((parent, view, position, id) -> {
            Contact contact = contactList.get(position);
            makeCall(contact.number);
        });

        contactListView.setOnItemLongClickListener((parent, view, position, id) -> {
            contactList.remove(position);
            contactDisplayList.remove(position);
            contactAdapter.notifyDataSetChanged();
            saveContacts();
            Toast.makeText(this, "Contact Removed", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void makeCall(String phoneNumber) {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CALL_PHONE},
                    REQUEST_CALL_PERMISSION);
        } else {
            Intent callIntent = new Intent(Intent.ACTION_CALL);
            callIntent.setData(Uri.parse("tel:" + phoneNumber));
            startActivity(callIntent);
        }
    }

    private void saveContacts() {
        SharedPreferences prefs = getSharedPreferences("EmergencyPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(contactList);
        editor.putString("contacts", json);
        editor.apply();
    }

    private List<Contact> loadContacts() {
        SharedPreferences prefs = getSharedPreferences("EmergencyPrefs", MODE_PRIVATE);
        String json = prefs.getString("contacts", null);
        Gson gson = new Gson();
        Type type = new TypeToken<List<Contact>>(){}.getType();
        List<Contact> contacts = gson.fromJson(json, type);
        return contacts != null ? contacts : new ArrayList<>();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CALL_PERMISSION && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            makeCall("911"); // Default to 911 if permission was for callButton
        } else {
            Toast.makeText(this, "Permission denied. Cannot make call.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    private static class Contact {
        String name;
        String number;

        Contact(String name, String number) {
            this.name = name;
            this.number = number;
        }
    }
}