package com.example.antifraudgit;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmacionActivity extends AppCompatActivity {

    private TextView tvNombre, tvCorreo, tvTipoCliente, tvServicios, tvMensaje;
    private Button btnFinalizar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmacion);

        tvNombre = findViewById(R.id.tvNombre);
        tvCorreo = findViewById(R.id.tvCorreo);
        tvTipoCliente = findViewById(R.id.tvTipoCliente);
        tvServicios = findViewById(R.id.tvServicios);
        tvMensaje = findViewById(R.id.tvMensaje);
        btnFinalizar = findViewById(R.id.btnFinalizar);

        String nombre = getIntent().getStringExtra("nombre");
        String correo = getIntent().getStringExtra("correo");
        String tipoCliente = getIntent().getStringExtra("tipoCliente");
        String servicios = getIntent().getStringExtra("servicios");

        tvNombre.setText("Cliente: " + nombre);
        tvCorreo.setText("Correo: " + correo);
        tvTipoCliente.setText("Tipo de cliente: " + tipoCliente);
        tvServicios.setText("Servicios habilitados: " + servicios);
        tvMensaje.setText("Cliente registrado correctamente");

        btnFinalizar.setOnClickListener(v -> finishAffinity());
    }
}