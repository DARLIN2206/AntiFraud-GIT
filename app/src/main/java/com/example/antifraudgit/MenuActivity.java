package com.example.antifraudgit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla inicial de la aplicación.
 * Muestra la mascota "AntiFraud Chan" y tres opciones de navegación:
 *   - Crear cliente nuevo
 *   - Modificar cliente existente (selecciona de la lista)
 *   - Ver lista de usuarios registrados
 */
public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnCrear     = findViewById(R.id.btnCrear);
        Button btnModificar = findViewById(R.id.btnModificar);
        Button btnVerLista  = findViewById(R.id.btnVerLista);

        // Crear: abre el formulario en modo CREAR (sin extra de ID)
        btnCrear.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegisterClientActivity.class);
            startActivity(intent);
        });

        // Modificar: abre la lista para que el usuario seleccione un cliente a editar
        btnModificar.setOnClickListener(v -> {
            Intent intent = new Intent(this, ClientListActivity.class);
            intent.putExtra(ClientListActivity.EXTRA_MODO, ClientListActivity.MODO_MODIFICAR);
            startActivity(intent);
        });

        // Ver lista: abre la lista en modo solo lectura
        btnVerLista.setOnClickListener(v -> {
            Intent intent = new Intent(this, ClientListActivity.class);
            intent.putExtra(ClientListActivity.EXTRA_MODO, ClientListActivity.MODO_VER);
            startActivity(intent);
        });
    }
}
