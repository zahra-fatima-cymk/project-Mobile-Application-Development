package com.example.fyp_voicetotextapp;

public class HistoryModel {
    private String dateTime;
    private String speechText;

    public HistoryModel(String dateTime, String speechText) {
        this.dateTime = dateTime;
        this.speechText = speechText;
    }

    public String getDateTime() { return dateTime; }
    public String getSpeechText() { return speechText; }
}
