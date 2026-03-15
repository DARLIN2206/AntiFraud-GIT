package com.example.antifraudgit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla 1 - Bienvenida.
 * Muestra el título, descripción de la aplicación y el botón "Comenzar"
 * que navega a la pantalla de registro de clientes.
 */
public class MainActivity extends AppCompatActivity {

    private Button btnComenzar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnComenzar = findViewById(R.id.btnComenzar);

        btnComenzar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterClientActivity.class);
            startActivity(intent);
        });
    }
}
