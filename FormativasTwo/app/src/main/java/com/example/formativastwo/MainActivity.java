package com.example.formativastwo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.formativastwo.EquipoAdaptador;
import com.example.formativastwo.Equipo;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rcvEquipos;
    List<Equipo> listaEquipos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rcvEquipos = findViewById(R.id.rcv_equipos);

        listaEquipos = new ArrayList<>();

        listaEquipos.add(new Equipo("Manchester City",
                "Etihad Stadium",
                R.drawable.manchester_city,
                "Campeón de la Premier League 2024. Dirigido por Pep Guardiola."));
        listaEquipos.add(new Equipo("Liverpool",
                "Anfield",
                R.drawable.liverpool,
                "Club histórico con 19 títulos de liga y 6 Champions."));
        listaEquipos.add(new Equipo("Arsenal",
                "Emirates Stadium",
                R.drawable.arsenal,
                "Famoso por su estilo ofensivo y su academia juvenil."));
        listaEquipos.add(new Equipo("Chelsea",
                "Stamford Bridge",
                R.drawable.chelsea,
                "Club londinense con múltiples títulos europeos."));
        listaEquipos.add(new Equipo("Manchester United",
                "Old Trafford",
                R.drawable.manchester_united,
                "El club más laureado de Inglaterra."));
        listaEquipos.add(new Equipo("Tottenham Hotspur",
                "Tottenham Hotspur Stadium",
                R.drawable.tottenham_hotspur,
                "Club londinense reconocido por su moderno estadio."));


        rcvEquipos.setLayoutManager(new LinearLayoutManager(this));
        rcvEquipos.setAdapter(new EquipoAdaptador(listaEquipos, this));
    }
}
