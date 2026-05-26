package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditSessionActivity extends AppCompatActivity {

    Button btnRetour, btnUpdate, btnDelete;
    EditText editTitre, editDuree, editPages, editNotes, editDate;
    DatabaseHelper db;
    int sessionId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_session);

        btnRetour  = findViewById(R.id.btnRetour);
        btnUpdate  = findViewById(R.id.btnUpdate);
        btnDelete  = findViewById(R.id.btnDelete);
        editTitre  = findViewById(R.id.editTitre);
        editDuree  = findViewById(R.id.editDuree);
        editPages  = findViewById(R.id.editPages);
        editNotes  = findViewById(R.id.editNotes);
        editDate   = findViewById(R.id.editDate);

        db = new DatabaseHelper(this);

        // Récupérer les données depuis MainActivity
        sessionId    = getIntent().getIntExtra("id", 0);
        String titre = getIntent().getStringExtra("titre");
        String date  = getIntent().getStringExtra("date");
        int duree    = getIntent().getIntExtra("duree", 0);
        int pages    = getIntent().getIntExtra("pages", 0);
        String notes = getIntent().getStringExtra("notes");

        // Remplir les champs
        editTitre.setText(titre);
        editDate.setText(date);
        editDuree.setText(String.valueOf(duree));
        editPages.setText(String.valueOf(pages));
        editNotes.setText(notes);

        // Bouton Retour
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Bouton Update
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String titre = editTitre.getText().toString().trim();
                String date  = editDate.getText().toString().trim();
                String duree = editDuree.getText().toString().trim();
                String pages = editPages.getText().toString().trim();
                String notes = editNotes.getText().toString().trim();

                if (titre.isEmpty() || duree.isEmpty() || pages.isEmpty()) {
                    Toast.makeText(EditSessionActivity.this,
                            "Veuillez remplir tous les champs!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                Session sessionModifiee = new Session(
                        titre,
                        date,
                        Integer.parseInt(duree),
                        Integer.parseInt(pages),
                        notes
                );

                sessionModifiee.setId(sessionId);
                db.updateSession(sessionModifiee);

                Toast.makeText(EditSessionActivity.this,
                        "Session modifiée!",
                        Toast.LENGTH_SHORT).show();

                finish();
            }
        });

        // Bouton Delete
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new android.app.AlertDialog.Builder(EditSessionActivity.this)
                        .setTitle("Suppression")
                        .setMessage("Voulez-vous supprimer cette session?")
                        .setPositiveButton("Oui", (dialog, which) -> {
                            db.supprimerSession(sessionId);
                            Toast.makeText(EditSessionActivity.this,
                                    "Session supprimée!",
                                    Toast.LENGTH_SHORT).show();
                            finish();
                        })
                        .setNegativeButton("Non", null)
                        .show();
            }
        });
    }
}