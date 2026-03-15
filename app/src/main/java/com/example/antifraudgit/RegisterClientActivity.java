package com.example.antifraudgit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

/**
 * Pantalla de formulario de clientes.
 * Opera en dos modos:
 *   - CREAR  : no se pasa EXTRA_CLIENTE_ID -> guarda un cliente nuevo.
 *   - EDITAR : se pasa EXTRA_CLIENTE_ID > 0 -> carga y actualiza el cliente existente.
 *
 * Incluye generador de contrasenas seguras aleatorias.
 */
public class RegisterClientActivity extends AppCompatActivity {

    /** Extra para activar el modo edicion. Valor: id (int) del cliente a editar. */
    public static final String EXTRA_CLIENTE_ID = "extra_cliente_id";

    private static final String[] TIPOS_MICROSERVICIO = {
            "Validacion de identidad",
            "Deteccion de fraude transaccional",
            "Scoring de riesgo",
            "Validacion biometrica",
            "Monitoreo de comportamiento sospechoso"
    };

    private TextView tvTituloFormulario;
    private EditText etNombreCliente;
    private EditText etUsuario;
    private EditText etContrasena;
    private TextView tvContrasenaGenerada;
    private EditText etUrl;
    private Spinner  spinnerTipo;
    private Button   btnGuardar;
    private Button   btnVerClientes;
    private Button   btnSugerirContrasena;

    private Button   btnVolver;

    private AppDatabase db;
    private boolean     modoEdicion = false;
    private int         clienteId   = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_client);

        db = AppDatabase.getInstance(this);

        tvTituloFormulario   = findViewById(R.id.tvTituloFormulario);
        etNombreCliente      = findViewById(R.id.etNombreCliente);
        etUsuario            = findViewById(R.id.etUsuario);
        etContrasena         = findViewById(R.id.etContrasena);
        tvContrasenaGenerada = findViewById(R.id.tvContrasenaGenerada);
        etUrl                = findViewById(R.id.etUrl);
        spinnerTipo          = findViewById(R.id.spinnerTipo);
        btnGuardar           = findViewById(R.id.btnGuardar);
        btnVerClientes       = findViewById(R.id.btnVerClientes);
        btnSugerirContrasena = findViewById(R.id.btnSugerirContrasena);
        btnVolver            = findViewById(R.id.btnVolver);

        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, TIPOS_MICROSERVICIO);
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipo.setAdapter(adapterSpinner);

        clienteId = getIntent().getIntExtra(EXTRA_CLIENTE_ID, -1);
        if (clienteId != -1) {
            modoEdicion = true;
            tvTituloFormulario.setText("Modificar Cliente");
            btnGuardar.setText("Actualizar Cliente");
            btnVerClientes.setText("<- Cancelar");
            cargarDatosCliente(clienteId);
        }

        btnVolver.setOnClickListener(v -> finish());

        btnGuardar.setOnClickListener(v -> {
            if (modoEdicion) actualizarCliente();
            else guardarCliente();
        });

        btnVerClientes.setOnClickListener(v -> {
            if (modoEdicion) {
                finish();
            } else {
                Intent intent = new Intent(RegisterClientActivity.this, ClientListActivity.class);
                intent.putExtra(ClientListActivity.EXTRA_MODO, ClientListActivity.MODO_VER);
                startActivity(intent);
            }
        });

        btnSugerirContrasena.setOnClickListener(v -> {
            String nueva = generarContrasenaSegura();
            etContrasena.setText(nueva);
            tvContrasenaGenerada.setText(
                    "Contrasena sugerida: " + nueva +
                    "\n(ya fue ingresada en el campo. Guardala en un lugar seguro)");
        });
    }

    private void cargarDatosCliente(int id) {
        Cliente cliente = db.clienteDao().obtenerPorId(id);
        if (cliente == null) return;

        etNombreCliente.setText(cliente.getNombreCliente());
        etUsuario.setText(cliente.getUsuario());
        etContrasena.setText(cliente.getContrasena());
        etUrl.setText(cliente.getUrlMicroservicio());

        for (int i = 0; i < TIPOS_MICROSERVICIO.length; i++) {
            if (TIPOS_MICROSERVICIO[i].equals(cliente.getTipoMicroservicio())) {
                spinnerTipo.setSelection(i);
                break;
            }
        }
    }

    private void guardarCliente() {
        if (!validarCampos()) return;

        Cliente cliente = new Cliente();
        cliente.setNombreCliente(etNombreCliente.getText().toString().trim());
        cliente.setUsuario(etUsuario.getText().toString().trim());
        cliente.setContrasena(etContrasena.getText().toString().trim());
        cliente.setUrlMicroservicio(etUrl.getText().toString().trim());
        cliente.setTipoMicroservicio(spinnerTipo.getSelectedItem().toString());

        db.clienteDao().insertar(cliente);
        Toast.makeText(this, "Cliente guardado correctamente.", Toast.LENGTH_SHORT).show();
        limpiarFormulario();
    }

    private void actualizarCliente() {
        if (!validarCampos()) return;

        Cliente cliente = new Cliente();
        cliente.setId(clienteId);
        cliente.setNombreCliente(etNombreCliente.getText().toString().trim());
        cliente.setUsuario(etUsuario.getText().toString().trim());
        cliente.setContrasena(etContrasena.getText().toString().trim());
        cliente.setUrlMicroservicio(etUrl.getText().toString().trim());
        cliente.setTipoMicroservicio(spinnerTipo.getSelectedItem().toString());

        db.clienteDao().actualizar(cliente);
        Toast.makeText(this, "Cliente actualizado correctamente.", Toast.LENGTH_SHORT).show();
        finish();
    }

    private boolean validarCampos() {
        String nombre   = etNombreCliente.getText().toString().trim();
        String usuario  = etUsuario.getText().toString().trim();
        String password = etContrasena.getText().toString().trim();
        String url      = etUrl.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "El nombre del cliente no puede estar vacio.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (usuario.isEmpty()) {
            Toast.makeText(this, "El usuario no puede estar vacio.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (password.isEmpty()) {
            Toast.makeText(this, "La contrasena no puede estar vacia.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (password.length() < 6) {
            Toast.makeText(this, "La contrasena debe tener al menos 6 caracteres.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (url.isEmpty()) {
            Toast.makeText(this, "La URL del microservicio no puede estar vacia.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            Toast.makeText(this, "La URL debe comenzar con http:// o https://", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void limpiarFormulario() {
        etNombreCliente.setText("");
        etUsuario.setText("");
        etContrasena.setText("");
        etUrl.setText("");
        spinnerTipo.setSelection(0);
        tvContrasenaGenerada.setText("");
    }

    /**
     * Genera una contrasena aleatoria de 12 caracteres con mayusculas,
     * minusculas, digitos y caracteres especiales.
     * Usa mezcla Fisher-Yates para distribuir los tipos uniformemente.
     */
    private String generarContrasenaSegura() {
        final String mayus    = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        final String minus    = "abcdefghijklmnopqrstuvwxyz";
        final String digitos  = "0123456789";
        final String especial = "@#$%&!*";
        final String todos    = mayus + minus + digitos + especial;

        Random rng = new Random();
        char[] pass = new char[12];

        pass[0] = mayus.charAt(rng.nextInt(mayus.length()));
        pass[1] = minus.charAt(rng.nextInt(minus.length()));
        pass[2] = digitos.charAt(rng.nextInt(digitos.length()));
        pass[3] = especial.charAt(rng.nextInt(especial.length()));

        for (int i = 4; i < 12; i++) {
            pass[i] = todos.charAt(rng.nextInt(todos.length()));
        }

        for (int i = 11; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            char tmp = pass[j];
            pass[j]  = pass[i];
            pass[i]  = tmp;
        }

        return new String(pass);
    }
}