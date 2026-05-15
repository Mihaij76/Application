package com.example.countryapplication.classes;

import java.io.Serializable;

public class Material implements Serializable
{
    private int id;
    private String titlu;
    private String descriere;
    private int cursId;

    public Material()
    {
    }

    public Material(String titlu, String descriere, int cursId)
    {
        this.titlu = titlu;
        this.descriere = descriere;
        this.cursId = cursId;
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

    public int getCursId()
    {
        return cursId;
    }

    public void setCursId(int cursId)
    {
        this.cursId = cursId;
    }
}