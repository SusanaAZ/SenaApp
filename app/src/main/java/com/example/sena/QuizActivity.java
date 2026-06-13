package com.example.sena;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    private TextView tvTituloQuiz;
    private TextView tvProgresoQuiz;
    private TextView tvPregunta;
    private TextView tvPlaceholderImg;
    private RadioGroup rgOpciones;
    private Button btnSiguiente;
    private Button btnSalirQuiz;
    private ProgressBar progressQuizGeneral;

    private Quiz quiz;
    private int index = 0;
    private int puntos = 0;
    private int correctas = 0;
    private boolean respondiendo = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_quiz);

        inicializarVistas();
        cargarQuizDesdeIntent();

        if (quiz == null || !quiz.isValid()) {
            Toast.makeText(this, "Cuestionario no disponible", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        if (!validarAccesoPremium()) {
            return;
        }

        configurarEventos();
        cargarPregunta();
    }

    private void inicializarVistas() {
        tvTituloQuiz = findViewById(R.id.tvTituloQuiz);
        tvProgresoQuiz = findViewById(R.id.tvProgresoQuiz);
        tvPregunta = findViewById(R.id.tvPregunta);
        tvPlaceholderImg = findViewById(R.id.tvPlaceholderImg);
        rgOpciones = findViewById(R.id.rgOpciones);
        btnSiguiente = findViewById(R.id.btnSiguiente);
        btnSalirQuiz = findViewById(R.id.btnSalirQuiz);
        progressQuizGeneral = findViewById(R.id.progressQuizGeneral);
    }

    private void cargarQuizDesdeIntent() {
        String quizId = getIntent().getStringExtra("QUIZ_ID");

        if (TextUtils.isEmpty(quizId)) {
            quizId = "QUIZ_FACIL";
        }

        quiz = QuizRepository.getQuizById(quizId);
    }

    private boolean validarAccesoPremium() {
        if (quiz == null) return false;

        if (!quiz.isPremium()) {
            return true;
        }

        if (!AdminSesiones.isLoggedIn(this)) {
            Toast.makeText(this, "Inicia sesión para acceder a este cuestionario", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, InicioSesion.class));
            finish();
            return false;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Este cuestionario forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, PremiumActivity.class));
            finish();
            return false;
        }

        return true;
    }

    private void configurarEventos() {
        btnSiguiente.setOnClickListener(v -> verificar());

        if (btnSalirQuiz != null) {
            btnSalirQuiz.setOnClickListener(v -> mostrarConfirmacionSalida());
        }
    }

    private void cargarPregunta() {
        respondiendo = false;

        Question q = quiz.getQuestionAt(index);

        if (q == null || !q.isValid()) {
            Toast.makeText(this, "Pregunta no válida", Toast.LENGTH_SHORT).show();
            finalizarQuiz();
            return;
        }

        if (tvTituloQuiz != null) {
            tvTituloQuiz.setText(quiz.getTitle());
        }

        if (tvProgresoQuiz != null) {
            tvProgresoQuiz.setText("Pregunta " + (index + 1) + "/" + quiz.getTotalQuestions());
        }

        if (progressQuizGeneral != null) {
            progressQuizGeneral.setMax(quiz.getTotalQuestions());
            progressQuizGeneral.setProgress(index + 1);
        }

        tvPregunta.setText(q.getPrompt());

        if (tvPlaceholderImg != null) {
            if (q.hasImage()) {
                tvPlaceholderImg.setText(q.getImageLabel());
            } else {
                tvPlaceholderImg.setText("SENA · LSM");
            }
        }

        rgOpciones.removeAllViews();
        rgOpciones.clearCheck();

        for (int i = 0; i < q.getOptions().size(); i++) {
            RadioButton rb = crearRadioButton(q.getOptions().get(i), i);
            rgOpciones.addView(rb);
        }

        btnSiguiente.setText("Comprobar");
        btnSiguiente.setEnabled(true);
    }

    private RadioButton crearRadioButton(String texto, int indexOption) {
        RadioButton rb = new RadioButton(this);

        rb.setId(1000 + indexOption);
        rb.setText(texto);
        rb.setTextSize(16);
        rb.setTextColor(getTextColorByIndex(indexOption));
        rb.setTypeface(null, android.graphics.Typeface.BOLD);
        rb.setGravity(android.view.Gravity.CENTER_VERTICAL);
        rb.setPadding(dp(16), 0, dp(16), 0);
        rb.setButtonTintList(ColorStateList.valueOf(getRadioColorByIndex(indexOption)));
        rb.setBackgroundResource(getBackgroundByIndex(indexOption));

        RadioGroup.LayoutParams params = new RadioGroup.LayoutParams(
                RadioGroup.LayoutParams.MATCH_PARENT,
                dp(60)
        );
        params.setMargins(0, 0, 0, dp(12));
        rb.setLayoutParams(params);

        return rb;
    }

    private void verificar() {
        if (respondiendo) return;

        int selectedId = rgOpciones.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Selecciona una opción", Toast.LENGTH_SHORT).show();
            return;
        }

        respondiendo = true;
        btnSiguiente.setEnabled(false);

        Question q = quiz.getQuestionAt(index);

        if (q == null) {
            finalizarQuiz();
            return;
        }

        int selectedIndex = selectedId - 1000;
        int correctIndex = q.getCorrectIndex();

        RadioButton rbSeleccionado = rgOpciones.findViewById(selectedId);
        RadioButton rbCorrecto = rgOpciones.findViewById(1000 + correctIndex);

        if (selectedIndex == correctIndex) {
            correctas++;
            puntos += quiz.getPointsPerCorrect();
            marcarCorrecto(rbSeleccionado);
            Toast.makeText(this, "Correcto +" + quiz.getPointsPerCorrect() + " puntos", Toast.LENGTH_SHORT).show();
        } else {
            marcarIncorrecto(rbSeleccionado);
            marcarCorrecto(rbCorrecto);
            Toast.makeText(this, "Incorrecto", Toast.LENGTH_SHORT).show();
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            index++;

            if (index < quiz.getTotalQuestions()) {
                cargarPregunta();
            } else {
                finalizarQuiz();
            }
        }, 900);
    }

    private void marcarCorrecto(RadioButton rb) {
        if (rb == null) return;

        rb.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#16A34A")));
        rb.setTextColor(Color.WHITE);
        rb.setButtonTintList(ColorStateList.valueOf(Color.WHITE));
    }

    private void marcarIncorrecto(RadioButton rb) {
        if (rb == null) return;

        rb.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#DC2626")));
        rb.setTextColor(Color.WHITE);
        rb.setButtonTintList(ColorStateList.valueOf(Color.WHITE));
    }

    private void finalizarQuiz() {
        Administracion.sumarPuntosLogged(this, puntos);
        Administracion.registrarLeccionCompletadaLogged(this);

        HistorialManager.registrarActividad(
                this,
                quiz.isPremium() ? "Cuestionario Premium" : "Cuestionario",
                quiz.getTitle(),
                "Completaste " + quiz.getTitle() + " con " + correctas + " de " + quiz.getTotalQuestions() + " respuestas correctas.",
                puntos
        );

        new AlertDialog.Builder(this)
                .setTitle("Cuestionario terminado")
                .setMessage(
                        "Resultado: " + correctas + "/" + quiz.getTotalQuestions()
                                + "\nPuntos ganados: " + puntos
                                + "\n\nSe agregaron a tu progreso."
                )
                .setCancelable(false)
                .setPositiveButton("Reintentar", (dialog, which) -> reiniciarQuiz())
                .setNegativeButton("Salir", (dialog, which) -> finish())
                .show();
    }

    private void reiniciarQuiz() {
        index = 0;
        puntos = 0;
        correctas = 0;
        cargarPregunta();
    }

    private void mostrarConfirmacionSalida() {
        new AlertDialog.Builder(this)
                .setTitle("Salir del quiz")
                .setMessage("¿Seguro que quieres salir? Tu avance de este intento no se guardará.")
                .setPositiveButton("Sí, salir", (dialog, which) -> finish())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private int getBackgroundByIndex(int index) {
        switch (index % 4) {
            case 0:
                return R.drawable.bg_option_blue;
            case 1:
                return R.drawable.bg_option_purple;
            case 2:
                return R.drawable.bg_option_coral;
            default:
                return R.drawable.bg_topic_card_green;
        }
    }

    private int getTextColorByIndex(int index) {
        switch (index % 4) {
            case 0:
                return Color.parseColor("#075985");
            case 1:
                return Color.parseColor("#6B21A8");
            case 2:
                return Color.parseColor("#BE123C");
            default:
                return Color.parseColor("#14532D");
        }
    }

    private int getRadioColorByIndex(int index) {
        switch (index % 4) {
            case 0:
                return Color.parseColor("#0284C7");
            case 1:
                return Color.parseColor("#7E22CE");
            case 2:
                return Color.parseColor("#E11D48");
            default:
                return Color.parseColor("#16A34A");
        }
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }
}