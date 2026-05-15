package com.example.countryapplication.classes;

import java.io.Serializable;

public class User implements Serializable
{
    private int id;
    private String nume;
    private String prenume;
    private String email;
    private String parola;
    private String tipUtilizator;

    public User()
    {

    }

    public User(String nume, String prenume, String email, String parola, String tipUtilizator)
    {
        this.nume = nume;
        this.prenume = prenume;
        this.email = email;
        this.parola = parola;
        this.tipUtilizator = tipUtilizator;
    }


    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getNume()
    {
        return nume;
    }

    public void setNume(String nume)
    {
        this.nume = nume;
    }

    public String getPrenume()
    {
        return prenume;
    }

    public void setPrenume(String prenume)
    {
        this.prenume = prenume;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getParola()
    {
        return parola;
    }

    public void setParola(String parola)
    {
        this.parola = parola;
    }

    public String getTipUtilizator()
    {
        return tipUtilizator;
    }

    public void setTipUtilizator(String tipUtilizator)
    {
        this.tipUtilizator = tipUtilizator;
    }
}