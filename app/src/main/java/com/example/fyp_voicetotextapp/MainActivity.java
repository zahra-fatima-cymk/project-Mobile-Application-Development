package com.example.fyp_voicetotextapp;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText textOutput;
    private FloatingActionButton btnMic;
    private Button btnCopy, btnClear, btnHistory;

    private static final int REQUEST_CODE_SPEECH_INPUT = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML with Java
        textOutput = findViewById(R.id.text_output);
        btnMic = findViewById(R.id.btn_mic);
        btnCopy = findViewById(R.id.btn_copy);
        btnClear = findViewById(R.id.btn_clear);
        btnHistory = findViewById(R.id.btnHistory);

        // Mic Button
        btnMic.setOnClickListener(v -> speak());

        // Copy Button
        btnCopy.setOnClickListener(v -> {
            String text = textOutput.getText().toString();
            if (!text.isEmpty()) {
                ClipboardManager clipboard =
                        (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Copied Text", text);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, "Text copied!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No text to copy!", Toast.LENGTH_SHORT).show();
            }
        });

        // Clear Button
        btnClear.setOnClickListener(v -> textOutput.setText(""));

        // History Button
        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            startActivity(intent);
        });
    }

    // Voice recognition
    private void speak() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now...");

        try {
            startActivityForResult(intent, REQUEST_CODE_SPEECH_INPUT);
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Receive voice result
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_SPEECH_INPUT
                && resultCode == RESULT_OK
                && data != null) {

            ArrayList<String> result =
                    data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);

            String recognizedText = result.get(0);
            textOutput.setText(recognizedText);

            // Save history with time & date
            saveHistory(recognizedText);
        }
    }

    // 🔹 UPDATED History Save Method (Date + Time)
    private void saveHistory(String text) {
        SharedPreferences prefs =
                getSharedPreferences("voice_history", MODE_PRIVATE);

        String oldHistory = prefs.getString("history", "");

        String timeStamp = DateFormat
                .getDateTimeInstance()
                .format(new Date());

        String newEntry = timeStamp + "\n" + text + "\n\n";

        String newHistory = newEntry + oldHistory;

        prefs.edit().putString("history", newHistory).apply();
    }
}
