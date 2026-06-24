package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BaseActivity extends AppCompatActivity {

    ImageView btnChat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    public void setupGlobalChatButton()
    {
        btnChat=findViewById(R.id.btnGlobalChat);

        btnChat.setOnClickListener(v->{
            Intent intent=new Intent(this, ChatActivity.class);
            startActivity(intent);
            finish();
        });
    }
}