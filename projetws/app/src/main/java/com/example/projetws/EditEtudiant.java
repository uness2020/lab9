package com.example.projetws;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.projetws.beans.Etudiant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EditEtudiant extends AppCompatActivity implements View.OnClickListener {

    private EditText nom, prenom;
    private Spinner ville;
    private RadioButton m, f;
    private Button update;
    private RequestQueue requestQueue;
    private Etudiant etudiant;

    private static final String updateUrl = "http://10.0.2.2/projet/ws/updateEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_etudiant);

        nom = findViewById(R.id.nom);
        prenom = findViewById(R.id.prenom);
        ville = findViewById(R.id.ville);
        m = findViewById(R.id.m);
        f = findViewById(R.id.f);
        update = findViewById(R.id.update);

        requestQueue = Volley.newRequestQueue(this);
        update.setOnClickListener(this);

        String json = getIntent().getStringExtra("etudiant");
        etudiant = new Gson().fromJson(json, Etudiant.class);

        nom.setText(etudiant.getNom());
        prenom.setText(etudiant.getPrenom());

        String[] villes = getResources().getStringArray(R.array.villes);
        for (int i = 0; i < villes.length; i++) {
            if (villes[i].equals(etudiant.getVille())) {
                ville.setSelection(i);
                break;
            }
        }

        if (etudiant.getSexe().equals("homme")) {
            m.setChecked(true);
        } else {
            f.setChecked(true);
        }
    }

    @Override
    public void onClick(View v) {
        if (v == update) {
            modifierEtudiant();
        }
    }

    private void modifierEtudiant() {
        StringRequest request = new StringRequest(Request.Method.POST, updateUrl,
                response -> {
                    Log.d("RESPONSE", response);
                    Toast.makeText(this, "Étudiant modifié avec succès", Toast.LENGTH_SHORT).show();
                    setResult(RESULT_OK);
                    finish();
                },
                error -> Log.e("VOLLEY", "Erreur : " + error.getMessage())) {

            @Override
            protected Map<String, String> getParams() {
                String sexe = m.isChecked() ? "homme" : "femme";
                Map<String, String> params = new HashMap<>();
                params.put("id", String.valueOf(etudiant.getId()));
                params.put("nom", nom.getText().toString());
                params.put("prenom", prenom.getText().toString());
                params.put("ville", ville.getSelectedItem().toString());
                params.put("sexe", sexe);
                return params;
            }
        };
        requestQueue.add(request);
    }
}
