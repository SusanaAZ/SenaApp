package com.example.sena;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Quiz {

    private final String id;
    private final String title;
    private final String level;
    private final List<Question> questions;
    private final boolean premium;
    private final int pointsPerCorrect;

    public Quiz(String id, String title, String level, List<Question> questions) {
        this(id, title, level, questions, false, 10);
    }

    public Quiz(String id, String title, String level, List<Question> questions, boolean premium, int pointsPerCorrect) {
        this.id = limpiar(id);
        this.title = limpiar(title);
        this.level = limpiar(level);
        this.questions = questions == null ? new ArrayList<>() : new ArrayList<>(questions);
        this.premium = premium;
        this.pointsPerCorrect = Math.max(1, pointsPerCorrect);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getLevel() {
        return level;
    }

    public List<Question> getQuestions() {
        return Collections.unmodifiableList(questions);
    }

    public boolean isPremium() {
        return premium;
    }

    public int getPointsPerCorrect() {
        return pointsPerCorrect;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public int getMaxPoints() {
        return getTotalQuestions() * pointsPerCorrect;
    }

    public boolean isValid() {
        return !id.isEmpty()
                && !title.isEmpty()
                && !questions.isEmpty();
    }

    public Question getQuestionAt(int index) {
        if (index < 0 || index >= questions.size()) {
            return null;
        }

        return questions.get(index);
    }

    private String limpiar(String value) {
        if (value == null) {
            return "";
        }

        return value.trim();
    }
}