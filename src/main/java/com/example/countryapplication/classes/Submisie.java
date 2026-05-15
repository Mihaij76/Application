package com.example.countryapplication.classes;

import java.io.Serializable;

public class Submisie implements Serializable {

    private int id;
    private String titlu;
    private String descriere;
    private String deadline;
    private int cursId;

    public Submisie() {
    }

    public Submisie(String titlu, String descriere, String deadline, int cursId) {
        this.titlu = titlu;
        this.descriere = descriere;
        this.deadline = deadline;
        this.cursId = cursId;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }


    public int getCursId() {
        return cursId;
    }

    public void setCursId(int cursId) {
        this.cursId = cursId;
    }
}