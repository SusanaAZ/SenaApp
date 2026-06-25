package com.example.sena;

import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChatActivity extends AppCompatActivity {

    private EditText mensajeInput;
    private ImageView btnEnviar, btnSalir;

    private LinearLayout chatLayersContainer;
    private ScrollView scrollViewChat;
    ChatApi chat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chat);

        mensajeInput=findViewById(R.id.etMensajeInput);
        btnEnviar=findViewById(R.id.btnEnviarMensaje);
        btnSalir = findViewById(R.id.btnSalirChat);
        chatLayersContainer = findViewById(R.id.chatLayersContainer);
        scrollViewChat = findViewById(R.id.scrollViewChat);

        chat=RetrofitClient.getInstance().create(ChatApi.class);

        cargarHistorial();
        btnSalir.setOnClickListener(v->{
            finish();
        });

        btnEnviar.setOnClickListener(v-> enviarMensaje());

        chatLayersContainer.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int left, int top, int right, int bottom,
                                       int oldLeft, int oldTop, int oldRight, int oldBottom) {
                if (bottom < oldBottom) {
                    scrollAbajo();
                }
            }
        });
    }

    private void enviarMensaje()
    {
        String mensaje=mensajeInput.getText().toString().trim();
        if (mensaje.isEmpty())
            return;
        mensajeInput.setText("");
        ChatMemory.historial.add(new Mensaje(mensaje, true));
        agregarMensajeUser(mensaje);
        ChatRequest request=new ChatRequest(mensaje);

        chat.sendMessage(request).enqueue(new Callback<ChatResponse>() {
            @Override
            public void onResponse(Call<ChatResponse> call, Response<ChatResponse> response) {
                if(response.isSuccessful() && response.body()!=null)
                {
                    String respuesta=response.body().getResponse();
                    ChatMemory.historial.add(new Mensaje(respuesta, false));
                    agregarMensajeBot(respuesta);
                }
                else {
                    agregarMensajeBot("Error del servidor");
                }
            }
            @Override
            public void onFailure(Call<ChatResponse> call, Throwable throwable) {
                    agregarMensajeBot("No fue posible conectar con el servidor");
                Log.e("CHAT_ERROR", "ERROR: "+ throwable.getMessage());
                Log.d("CHAT_REQUEST", "URL "+call.request().url());
            }
        });
    }

    private void cargarHistorial()
    {
        for (Mensaje msg : ChatMemory.historial)
        {
            if(msg.isUser())
            {
                agregarMensajeUser(msg.getTexto());
            }
            else {
                agregarMensajeBot(msg.getTexto());
            }
        }
        scrollAbajo();
    }

    private void agregarMensajeUser(String texto)
    {
        TextView tv=new TextView(this);
        tv.setText(texto);
        tv.setPadding(24, 16, 21, 16);
        tv.setBackgroundResource(R.drawable.bg_burbuja_usuario);

        LinearLayout.LayoutParams params=new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.gravity= Gravity.END;
        params.topMargin=16;
        tv.setLayoutParams(params);
        chatLayersContainer.addView(tv);
        scrollAbajo();
    }
    private void agregarMensajeBot(String texto)
    {
        TextView tv=new TextView(this);
        tv.setText(texto);
        tv.setPadding(24, 16, 21, 16);
        tv.setBackgroundResource(R.drawable.bg_burbuja_bot);

        LinearLayout.LayoutParams params=new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.gravity= Gravity.START;
        params.topMargin=16;
        tv.setLayoutParams(params);
        chatLayersContainer.addView(tv);
        scrollAbajo();
    }

    private void scrollAbajo()
    {
        scrollViewChat.postDelayed(() -> scrollViewChat.fullScroll(View.FOCUS_DOWN), 100);    }
}