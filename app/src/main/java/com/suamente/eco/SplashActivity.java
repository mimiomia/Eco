package com.suamente.eco;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Define qual layout XML que esta atividade vai usar
        setContentView(R.layout.activity_splash);

        // Encontra o ImageButton pelo seu ID no layout
        ImageButton btnAbrirUniverso = findViewById(R.id.btn_abrir_universo);

        // Define a ação quando o botão é clicado
        btnAbrirUniverso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Cria uma "intenção" (Intent) para ir para a tela principal
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);

                // Inicia a nova tela
                startActivity(intent);

                // Finaliza a tela atual para que o usuário não volte pro splash
                finish();
            }
        });
    }
}
