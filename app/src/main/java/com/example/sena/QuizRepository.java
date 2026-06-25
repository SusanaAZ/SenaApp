package com.example.sena;

import java.util.Arrays;

public class QuizRepository {

    public static final String QUIZ_FACIL = "QUIZ_FACIL";
    public static final String QUIZ_INTERMEDIO = "QUIZ_INTERMEDIO";
    public static final String QUIZ_DIFICIL = "QUIZ_DIFICIL";

    private QuizRepository() {
    }

    public static Quiz getQuizById(String quizId) {
        String id = quizId == null ? "" : quizId.trim().toUpperCase();

        switch (id) {
            case QUIZ_INTERMEDIO:
                return getQuizIntermedio();

            case QUIZ_DIFICIL:
                return getQuizDificil();

            case QUIZ_FACIL:
            default:
                return getQuizFacil();
        }
    }

    private static Quiz getQuizFacil() {
        return new Quiz(
                QUIZ_FACIL,
                "Cuestionario Fácil",
                "Fácil",
                Arrays.asList(
                        new Question(
                                "¿Qué significa LSM?",
                                Arrays.asList("Lengua de Señas Mexicana", "Lenguaje Sonoro Manual", "Lengua Social Moderna"),
                                0,
                                "SENA · LSM"
                        ),
                        new Question(
                                "¿La Lengua de Señas Mexicana es un idioma?",
                                Arrays.asList("Sí, es un idioma completo", "No, solo son gestos", "Solo es apoyo visual"),
                                0,
                                "SENA · LSM"
                        ),
                        new Question(
                                "¿Con qué parte del cuerpo se realizan las señas?",
                                Arrays.asList("Con las manos", "Con los pies", "Con objetos"),
                                0,
                                "SENA · LSM"
                        )
                ),
                false,
                10
        );
    }

    private static Quiz getQuizIntermedio() {
        return new Quiz(
                QUIZ_INTERMEDIO,
                "Cuestionario Intermedio",
                "Intermedio",
                Arrays.asList(
                        new Question(
                                "¿Qué palabra representa esta seña?",
                                Arrays.asList("Amor", "Perro", "Amigo"),
                                1,
                                "Perro"
                        ),
                        new Question(
                                "¿Qué letra se muestra en este signo?",
                                Arrays.asList("A", "B", "C"),
                                0,
                                "Letra A"
                        ),
                        new Question(
                                "¿Cuál opción coincide con la seña?",
                                Arrays.asList("Desayuno", "Cena", "Comida"),
                                2,
                                "Comida"
                        )
                ),
                true,
                10
        );
    }

    private static Quiz getQuizDificil() {
        return new Quiz(
                QUIZ_DIFICIL,
                "Cuestionario Difícil",
                "Difícil",
                Arrays.asList(
                        new Question(
                                "¿Qué seña representa esta palabra?",
                                Arrays.asList("Comida", "Cena", "Desayuno"),
                                0,
                                "Comida"
                        ),
                        new Question(
                                "Observa la imagen, ¿qué letra es?",
                                Arrays.asList("B", "C", "D"),
                                1,
                                "Letra C"
                        ),
                        new Question(
                                "Selecciona la palabra correcta.",
                                Arrays.asList("Familia", "Amor", "Caballo"),
                                2,
                                "Caballo"
                        )
                ),
                true,
                15
        );
    }
}