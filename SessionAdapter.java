package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class SessionAdapter extends ArrayAdapter<Session> {

    private final Context context;
    private final List<Session> sessions;

    // Constructeur
    public SessionAdapter(Context context, List<Session> sessions) {
        super(context, 0, sessions);
        this.context = context;
        this.sessions = sessions;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // Optimisation
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item, parent, false);
        }

        // Récupérer la session courante
        Session session = sessions.get(position);

        // Récupérer les TextViews depuis item.xml
        TextView txtNomLivre = convertView.findViewById(R.id.idLivre);
        TextView txtDate     = convertView.findViewById(R.id.idDate);
        TextView txtDuree    = convertView.findViewById(R.id.idDuree);

        // Remplir les TextViews avec les données
        txtNomLivre.setText(session.getTitreLivre());
        txtDate.setText(session.getDate() + " • " + session.getPages() + " pages");
        txtDuree.setText(session.getDuree() + " min");

        return convertView;
    }
}