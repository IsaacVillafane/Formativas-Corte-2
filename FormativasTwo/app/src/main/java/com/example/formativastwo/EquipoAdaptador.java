package com.example.formativastwo;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Picasso;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.formativastwo.DetalleActivity;
import com.example.formativastwo.R;
import com.example.formativastwo.Equipo;

import java.util.List;

public class EquipoAdaptador extends RecyclerView.Adapter<EquipoAdaptador.ViewHolder> {

    private List<Equipo> lista;
    private Context context;

    public EquipoAdaptador(List<Equipo> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_equipo, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Equipo equipo = lista.get(position);
        holder.txtNombre.setText(equipo.getNombre());
        holder.txtEstadio.setText("Estadio: " + equipo.getEstadio());
        Picasso.get().load(equipo.getImagen()).into(holder.imgEquipo);

        holder.btnDetalle.setOnClickListener(v -> {
            Intent i = new Intent(context, DetalleActivity.class);
            i.putExtra("nombre", equipo.getNombre());
            i.putExtra("descripcion", equipo.getDescripcion());
            i.putExtra("imagen", equipo.getImagen());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgEquipo;
        TextView txtNombre, txtEstadio;
        Button btnDetalle;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgEquipo = itemView.findViewById(R.id.img_equipo);
            txtNombre = itemView.findViewById(R.id.txt_nombre_equipo);
            txtEstadio = itemView.findViewById(R.id.txt_estadio_equipo);
            btnDetalle = itemView.findViewById(R.id.btn_detalle);
        }
    }
}

