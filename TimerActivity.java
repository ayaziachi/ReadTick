package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TimerActivity extends AppCompatActivity {

    ImageButton btnStart, btnPause, btnStop;
    Button btnSauvegarder, btnRetour;
    EditText editTitre, editPages;
    TextView txtTimer;
    DatabaseHelper db;

    long tempsDepart = 0;
    long tempsPause  = 0;
    boolean enCours  = false;

    Handler handler = new Handler();
    Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        btnStart       = findViewById(R.id.btnStart);
        btnPause       = findViewById(R.id.btnPause);
        btnStop        = findViewById(R.id.btnStop);
        btnSauvegarder = findViewById(R.id.btnSauvegarder);
        btnRetour      = findViewById(R.id.idBtnRetour);
        editTitre      = findViewById(R.id.idEditTitre);
        editPages      = findViewById(R.id.idEditPages);
        txtTimer       = findViewById(R.id.txtTimer);

        db = new DatabaseHelper(this);

        // Runnable — met à jour le timer chaque seconde
        runnable = new Runnable() {
            @Override
            public void run() {
                if (enCours) {
                    long temps   = SystemClock.elapsedRealtime() - tempsDepart;
                    int heures   = (int)(temps / 3600000);
                    int minutes  = (int)(temps % 3600000) / 60000;
                    int secondes = (int)(temps % 60000) / 1000;
                    txtTimer.setText(String.format("%02d:%02d:%02d",
                            heures, minutes, secondes));
                }
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(runnable);

        // Bouton Retour
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handler.removeCallbacks(runnable);
                finish();
            }
        });

        // Bouton Start
        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!enCours) {
                    tempsDepart = SystemClock.elapsedRealtime() - tempsPause;
                    enCours = true;
                }
            }
        });

        // Bouton Pause
        btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (enCours) {
                    tempsPause = SystemClock.elapsedRealtime() - tempsDepart;
                    enCours = false;
                }
            }
        });

        // Bouton Stop
        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (enCours || tempsPause > 0) {
                    enCours     = false;
                    tempsPause  = 0;
                    tempsDepart = 0;
                    txtTimer.setText("00:00:00");
                    Toast.makeText(TimerActivity.this,
                            "Timer arrêté!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Bouton Sauvegarder
        btnSauvegarder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String titre = editTitre.getText().toString().trim();
                String pages = editPages.getText().toString().trim();

                if (titre.isEmpty() || pages.isEmpty()) {
                    Toast.makeText(TimerActivity.this,
                            "Veuillez remplir tous les champs!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                long dureeMs = tempsPause > 0 ? tempsPause :
                        SystemClock.elapsedRealtime() - tempsDepart;
                int dureeMinutes = (int)(dureeMs / 1000 / 60);

                String date = new SimpleDateFormat(
                        "dd/MM/yyyy", Locale.getDefault())
                        .format(new Date());

                Session session = new Session(
                        titre,
                        date,
                        dureeMinutes,
                        Integer.parseInt(pages),
                        ""
                );

                db.insertSession(session);

                Toast.makeText(TimerActivity.this,
                        "Session sauvegardée!",
                        Toast.LENGTH_SHORT).show();

                handler.removeCallbacks(runnable);
                finish();
            }
        });
    }
}