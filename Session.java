package com.example.myapplication;

public class Session {

    int id;
    String titreLivre;
    String date;
    int duree;
    int pages;
    String notes;

    // Constructeur
    public Session(String titreLivre, String date,
                   int duree, int pages, String notes) {
        this.titreLivre = titreLivre;
        this.date       = date;
        this.duree      = duree;
        this.pages      = pages;
        this.notes      = notes;
    }

    // Getters
    public int getId()            { return id; }
    public String getTitreLivre() { return titreLivre; }
    public String getDate()       { return date; }
    public int getDuree()         { return duree; }
    public int getPages()         { return pages; }
    public String getNotes()      { return notes; }

    // Setter
    public void setId(int id) {
        this.id = id;
    }
}