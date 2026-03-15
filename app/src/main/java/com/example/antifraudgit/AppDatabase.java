package com.example.antifraudgit;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * Clase principal de la base de datos Room.
 *
 * NOTA ACADÉMICA: Se usa allowMainThreadQueries() para simplificar el proyecto.
 * En una aplicación de producción se deben usar hilos de fondo (AsyncTask, Executor,
 * LiveData, o Coroutines) para no bloquear el hilo principal de la UI.
 */
@Database(entities = {Cliente.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    // Instancia única (patrón Singleton)
    private static volatile AppDatabase instancia;

    /**
     * Retorna el DAO para operar sobre la tabla de clientes.
     */
    public abstract ClienteDao clienteDao();

    /**
     * Obtiene la instancia única de la base de datos.
     * Thread-safe gracias a synchronized.
     *
     * @param context contexto de la aplicación
     * @return instancia singleton de AppDatabase
     */
    public static synchronized AppDatabase getInstance(Context context) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "antifraud_db"
                    )
                    // Permite consultas en el hilo principal (solo para proyectos universitarios)
                    .allowMainThreadQueries()
                    .build();
        }
        return instancia;
    }
}
