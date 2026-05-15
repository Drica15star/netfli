package com.example.netflix;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- PERFIL DA MARI ---
        View btnMari = findViewById(R.id.profileMari);
        if (btnMari != null) {
            btnMari.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, InterfaceActivity.class);
                    startActivity(intent);
                }
            });
        }

        // --- PERFIL DO VINI ---
        // 1. Referencia o perfil do Vini pelo ID que está no seu XML
        View btnVini = findViewById(R.id.profileVini);

        // 2. Configura o clique (mesma lógica, leva para a mesma tela)
        if (btnVini != null) {
            btnVini.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, InterfaceActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
}