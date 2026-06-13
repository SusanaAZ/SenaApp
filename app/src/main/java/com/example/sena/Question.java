package com.example.sena;

import java.util.ArrayList;
import java.util.List;

public class Question {

    private final String prompt;
    private final List<String> options;
    private final int correctIndex;
    private final String imageLabel;

    public Question(String prompt, List<String> options, int correctIndex, String imageLabel) {
        this.prompt = limpiar(prompt);
        this.options = options != null ? options : new ArrayList<>();
        this.correctIndex = correctIndex;
        this.imageLabel = limpiar(imageLabel);
    }

    public String getPrompt() {
        return prompt;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getImageLabel() {
        return imageLabel;
    }

    public boolean hasImage() {
        return imageLabel != null && !imageLabel.trim().isEmpty();
    }

    public boolean isValid() {
        return !prompt.isEmpty()
                && options != null
                && options.size() > 1
                && correctIndex >= 0
                && correctIndex < options.size();
    }

    public String getCorrectAnswer() {
        if (options == null || correctIndex < 0 || correctIndex >= options.size()) {
            return "";
        }

        return options.get(correctIndex);
    }

    private String limpiar(String value) {
        if (value == null) {
            return "";
        }

        return value.trim();
    }
}