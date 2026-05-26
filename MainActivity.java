package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listViewSessions;
    Button btnAjouter;
    DatabaseHelper db;
    ArrayList<Session> liste;
    SessionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewSessions = findViewById(R.id.listViewSessions);
        btnAjouter       = findViewById(R.id.btnAjouter);

        db      = new DatabaseHelper(this);
        liste   = db.getAllSessions();
        adapter = new SessionAdapter(this, liste);
        listViewSessions.setAdapter(adapter);

        listViewSessions.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent,
                                            View view,
                                            int position,
                                            long id) {
                        Session session = liste.get(position);
                        Intent intent = new Intent(MainActivity.this,
                                EditSessionActivity.class);
                        intent.putExtra("id",    session.getId());
                        intent.putExtra("titre", session.getTitreLivre());
                        intent.putExtra("date",  session.getDate());
                        intent.putExtra("duree", session.getDuree());
                        intent.putExtra("pages", session.getPages());
                        intent.putExtra("notes", session.getNotes());
                        startActivity(intent);
                    }
                }
        );

        btnAjouter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,
                        TimerActivity.class);
                startActivity(intent);
            }
        });
    }

    // onResume — DEHORS de onCreate ✅
    @Override
    protected void onResume() {
        super.onResume();
        liste.clear();
        liste.addAll(db.getAllSessions());
        adapter.notifyDataSetChanged();
    }
}