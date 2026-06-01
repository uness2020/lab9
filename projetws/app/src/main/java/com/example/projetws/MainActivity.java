package com.example.projetws;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.projetws.beans.Etudiant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EtudiantAdapter adapter;
    private List<Etudiant> etudiants = new ArrayList<>();
    private RequestQueue requestQueue;

    private static final String loadUrl = "http://10.0.2.2/projet/ws/loadEtudiant.php";
    private static final String deleteUrl = "http://10.0.2.2/projet/ws/deleteEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        requestQueue = Volley.newRequestQueue(this);

        adapter = new EtudiantAdapter(etudiants, new EtudiantAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(Etudiant etudiant) {
                Intent intent = new Intent(MainActivity.this, EditEtudiant.class);
                intent.putExtra("etudiant", new Gson().toJson(etudiant));
                startActivityForResult(intent, 1);
            }

            @Override
            public void onDeleteClick(Etudiant etudiant) {
                showDeleteConfirmation(etudiant);
            }
        });
        recyclerView.setAdapter(adapter);

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEtudiant.class);
            startActivityForResult(intent, 1);
        });

        loadEtudiants();
    }

    private void loadEtudiants() {
        StringRequest request = new StringRequest(Request.Method.GET, loadUrl,
                response -> {
                    Type type = new TypeToken<Collection<Etudiant>>(){}.getType();
                    Collection<Etudiant> list = new Gson().fromJson(response, type);
                    etudiants = new ArrayList<>(list);
                    adapter.updateList(etudiants);
                },
                error -> Log.e("VOLLEY", "Erreur : " + error.getMessage()));
        requestQueue.add(request);
    }

    private void showDeleteConfirmation(Etudiant e) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Voulez-vous vraiment supprimer " + e.getNom() + " " + e.getPrenom() + " ?")
                .setPositiveButton("Oui", (dialog, which) -> deleteEtudiant(e))
                .setNegativeButton("Non", null)
                .show();
    }

    private void deleteEtudiant(Etudiant e) {
        StringRequest request = new StringRequest(Request.Method.POST, deleteUrl,
                response -> {
                    Toast.makeText(this, "Étudiant supprimé", Toast.LENGTH_SHORT).show();
                    Type type = new TypeToken<Collection<Etudiant>>(){}.getType();
                    Collection<Etudiant> list = new Gson().fromJson(response, type);
                    etudiants = new ArrayList<>(list);
                    adapter.updateList(etudiants);
                },
                error -> Log.e("VOLLEY", "Erreur : " + error.getMessage())) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", String.valueOf(e.getId()));
                return params;
            }
        };
        requestQueue.add(request);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            loadEtudiants();
        }
    }
}
