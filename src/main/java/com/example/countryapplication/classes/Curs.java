package com.example.countryapplication.classes;

import java.io.Serializable;

public class Curs implements Serializable
{
    private int id;
    private String titlu;
    private String descriere;
    private String categorie;
    private int profesorId;

    private String numeProfesor;

    public Curs()
    {
    }

    public Curs(String titlu, String descriere, String categorie, int profesorId)
    {
        this.titlu = titlu;
        this.descriere = descriere;
        this.categorie = categorie;
        this.profesorId = profesorId;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getTitlu()
    {
        return titlu;
    }

    public void setTitlu(String titlu)
    {
        this.titlu = titlu;
    }

    public String getDescriere()
    {
        return descriere;
    }

    public void setDescriere(String descriere)
    {
        this.descriere = descriere;
    }

    public String getCategorie()
    {
        return categorie;
    }

    public void setCategorie(String categorie)
    {
        this.categorie = categorie;
    }

    public int getProfesorId()
    {
        return profesorId;
    }

    public void setProfesorId(int profesorId)
    {
        this.profesorId = profesorId;
    }

    public String getNumeProfesor()
    {
        return numeProfesor;
    }

    public void setNumeProfesor(String numeProfesor)
    {
        this.numeProfesor = numeProfesor;
    }
}