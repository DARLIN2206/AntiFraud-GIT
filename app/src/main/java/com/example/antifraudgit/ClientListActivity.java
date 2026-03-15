package com.example.antifraudgit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Pantalla 3 - Lista de clientes registrados.
 * Opera en dos modos según el extra EXTRA_MODO:
 *   MODO_VER        → solo visualización (sin clic en tarjetas)
 *   MODO_MODIFICAR  → al tocar una tarjeta abre el formulario de edición
 *
 * La lista se recarga en onResume para reflejar cambios recién guardados.
 */
public class ClientListActivity extends AppCompatActivity {

    public static final String EXTRA_MODO     = "extra_modo";
    public static final String MODO_MODIFICAR = "modificar";
    public static final String MODO_VER       = "ver";

    private RecyclerView recyclerViewClientes;
    private Button       btnRegresar;
    private TextView     tvSubtituloCabecera;
    private AppDatabase  db;
    private String       modo = MODO_VER;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_list);

        db                  = AppDatabase.getInstance(this);
        recyclerViewClientes = findViewById(R.id.recyclerViewClientes);
        btnRegresar          = findViewById(R.id.btnRegresar);
        tvSubtituloCabecera  = findViewById(R.id.tvSubtituloCabecera);

        recyclerViewClientes.setLayoutManager(new LinearLayoutManager(this));

        // Leer el modo de operación enviado desde MenuActivity
        String modoExtra = getIntent().getStringExtra(EXTRA_MODO);
        modo = (modoExtra != null) ? modoExtra : MODO_VER;

        if (MODO_MODIFICAR.equals(modo)) {
            tvSubtituloCabecera.setText("Toca un cliente para modificarlo");
        } else {
            tvSubtituloCabecera.setText("Microservicios antifraude activos");
        }

        btnRegresar.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recarga la lista cada vez que la pantalla se vuelve visible
        // (útil después de crear o editar un cliente)
        cargarClientes();
    }

    /**
     * Carga todos los clientes de BD y configura el adaptador.
     * En MODO_MODIFICAR, asigna el listener de clic para abrir edición.
     */
    private void cargarClientes() {
        List<Cliente> listaClientes = db.clienteDao().obtenerTodos();
        ClienteAdapter adapter = new ClienteAdapter(listaClientes);

        if (MODO_MODIFICAR.equals(modo)) {
            adapter.setOnItemClickListener(cliente -> {
                Intent intent = new Intent(ClientListActivity.this, RegisterClientActivity.class);
                intent.putExtra(RegisterClientActivity.EXTRA_CLIENTE_ID, cliente.getId());
                startActivity(intent);
            });
        }

        recyclerViewClientes.setAdapter(adapter);
    }
}

