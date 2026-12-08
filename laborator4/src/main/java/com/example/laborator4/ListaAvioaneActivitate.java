package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaAvioaneActivitate extends AppCompatActivity {

    private ListView lvAvioane;
    private ArrayList<Avion> listaAvioane;
    private int idModificat = 0;
    private AvionAdapter adapter = null;
    private ActivityResultLauncher<Intent> launcherModificare;
    private AvionDAO avionDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_avioane_activitate);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lvAvioane = findViewById(R.id.lvAvioane);

        avionDao = AvionDatabase.getInstance(getApplicationContext()).avionDao();

        listaAvioane = new ArrayList<>(avionDao.getAllAvioane());

        adapter = new AvionAdapter(listaAvioane, getApplicationContext(), R.layout.item_avion);
        lvAvioane.setAdapter(adapter);

        apeleazaAlteMetode();

        launcherModificare = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Avion avionModificat = result.getData().getParcelableExtra("avion_key");

                        if (avionModificat != null) {
                            avionModificat.setId(listaAvioane.get(idModificat).getId());
                            avionDao.update(avionModificat);

                            listaAvioane.set(idModificat, avionModificat);
                            adapter.notifyDataSetChanged();
                            trimiteListaInapoi();

                            Toast.makeText(this, "Avion modificat în baza de date!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

        lvAvioane.setOnItemClickListener((parent, view, i, id) -> {
            Intent intentModifica = new Intent(getApplicationContext(), AdaugareActivitate.class);
            intentModifica.putExtra("avion", listaAvioane.get(i));
            idModificat = i;
            launcherModificare.launch(intentModifica);
        });

        lvAvioane.setOnItemLongClickListener((parent, view, position, id) -> {
            Avion avionSters = listaAvioane.get(position);
            avionDao.delete(avionSters);

            listaAvioane.remove(position);
            adapter.notifyDataSetChanged();
            trimiteListaInapoi();

            Toast.makeText(this, "Avion șters din baza de date!", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void apeleazaAlteMetode() {
        List<Avion> avioaneBoeing = avionDao.getByProducator("Boeing");
        Log.d("BAZA_DATE", "Avioane Boeing: " + avioaneBoeing.size());
        for (Avion a : avioaneBoeing) {
            Log.d("BAZA_DATE", a.toString());
        }

        List<Avion> avioaneBune = avionDao.getByRatingMinim(4f);
        Log.d("BAZA_DATE", "Avioane cu rating >= 4: " + avioaneBune.size());

        int total = avionDao.count();
        Toast.makeText(this,
                "Total avioane: " + total + " | Boeing: " + avioaneBoeing.size(),
                Toast.LENGTH_LONG).show();
    }

    private void trimiteListaInapoi() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("lista_avioane", listaAvioane);
        setResult(RESULT_OK, intent);
    }
}