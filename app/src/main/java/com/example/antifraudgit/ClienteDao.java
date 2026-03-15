package com.example.antifraudgit;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * DAO (Data Access Object) para la entidad Cliente.
 * Define las operaciones disponibles sobre la tabla "clientes".
 */
@Dao
public interface ClienteDao {

    /** Inserta un nuevo cliente en la base de datos. */
    @Insert
    void insertar(Cliente cliente);

    /** Actualiza los datos de un cliente existente (requiere que el ID esté asignado). */
    @Update
    void actualizar(Cliente cliente);

    /** Recupera todos los clientes, ordenados por id descendente. */
    @Query("SELECT * FROM clientes ORDER BY id DESC")
    List<Cliente> obtenerTodos();

    /** Recupera un cliente por su ID. */
    @Query("SELECT * FROM clientes WHERE id = :id LIMIT 1")
    Cliente obtenerPorId(int id);
}
