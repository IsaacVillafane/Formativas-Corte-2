package com.example.formativastwo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Picasso;

public class DetalleActivity extends AppCompatActivity {

    ImageView imgEquipo;
    TextView txtNombre, txtDescripcion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        imgEquipo = findViewById(R.id.img_equipo_detalle);
        txtNombre = findViewById(R.id.txt_nombre_detalle);
        txtDescripcion = findViewById(R.id.txt_descripcion_detalle);

        String nombre = getIntent().getStringExtra("nombre");
        String descripcion = getIntent().getStringExtra("descripcion");
        int imagen = getIntent().getIntExtra("imagen", 0);

        txtNombre.setText(nombre);
        txtDescripcion.setText(descripcion);
        imgEquipo.setImageResource(imagen);
        //Picasso.get().load(imagen).into(imgEquipo);
    }
}
