package com.example.antifraudgit;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Adaptador para el RecyclerView de la pantalla de lista de clientes.
 * Soporta un listener opcional para detectar toques en cada tarjeta
 * (usado en modo MODIFICAR para abrir el formulario de edición).
 * La contraseña NO se muestra por seguridad.
 */
public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteViewHolder> {

    /** Interfaz de callback cuando el usuario toca una tarjeta de cliente. */
    public interface OnItemClickListener {
        void onItemClick(Cliente cliente);
    }

    private final List<Cliente> listaClientes;
    private OnItemClickListener onItemClickListener;

    public ClienteAdapter(List<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    /** Asigna el listener de clic. Si es null, los toques no hacen nada. */
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    @NonNull
    @Override
    public ClienteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cliente, parent, false);
        return new ClienteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteViewHolder holder, int position) {
        Cliente cliente = listaClientes.get(position);
        holder.tvNombreCliente.setText("Cliente: " + cliente.getNombreCliente());
        holder.tvUsuario.setText("Usuario: " + cliente.getUsuario());
        holder.tvUrl.setText("URL: " + cliente.getUrlMicroservicio());
        holder.tvTipo.setText("Tipo: " + cliente.getTipoMicroservicio());

        // Clic en la tarjeta (solo activo si hay listener asignado)
        holder.itemView.setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(cliente);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaClientes.size();
    }

    public static class ClienteViewHolder extends RecyclerView.ViewHolder {

        final TextView tvNombreCliente;
        final TextView tvUsuario;
        final TextView tvUrl;
        final TextView tvTipo;

        public ClienteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreCliente = itemView.findViewById(R.id.tvNombreCliente);
            tvUsuario       = itemView.findViewById(R.id.tvUsuario);
            tvUrl           = itemView.findViewById(R.id.tvUrl);
            tvTipo          = itemView.findViewById(R.id.tvTipo);
        }
    }
}
