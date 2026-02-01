package com.example.fyp_voicetotextapp;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    RecyclerView recyclerHistory;
    HistoryAdapter adapter;
    List<HistoryModel> historyList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerHistory = findViewById(R.id.recyclerHistory);
        recyclerHistory.setLayoutManager(new LinearLayoutManager(this));

        // Load history from SharedPreferences
        SharedPreferences prefs = getSharedPreferences("voice_history", MODE_PRIVATE);
        String history = prefs.getString("history", "");

        // Split entries (assuming you saved with \n\n separator)
        if (!history.isEmpty()) {
            String[] entries = history.split("\n\n");
            for (String entry : entries) {
                // For now using a fixed timestamp, later you can save actual time
                historyList.add(new HistoryModel("01-Feb-2026 12:58:22", entry));
            }
        }

        adapter = new HistoryAdapter(historyList);
        recyclerHistory.setAdapter(adapter);
    }
}
