package com.example.flashcardsystem.model;

public class Stats {
    private final int correct;
    private final int incorrect;
    private final double accuracy;

    public Stats(int correct, int incorrect, double accuracy) {
        this.correct = correct;
        this.incorrect = incorrect;
        this.accuracy = accuracy;
    }

    public int getCorrect() {
        return correct;
    }

    public int getIncorrect() {
        return incorrect;
    }

    public double getAccuracy() {
        return accuracy;
    }
}