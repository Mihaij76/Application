package com.example.countryapplication.classes;

public class Student extends User
{
    private String grupa;
    private String numarMatricol;
    private int anStudiu;

    public Student()
    {
        super();
        setTipUtilizator("STUDENT");
    }

    public Student(String nume, String prenume, String email, String parola, String grupa, String numarMatricol, int anStudiu)
    {
        super(nume, prenume, email, parola, "STUDENT");
        this.grupa = grupa;
        this.numarMatricol = numarMatricol;
        this.anStudiu = anStudiu;
    }

    public String getGrupa()
    {
        return grupa;
    }

    public void setGrupa(String grupa)
    {
        this.grupa = grupa;
    }

    public String getNumarMatricol()
    {
        return numarMatricol;
    }

    public void setNumarMatricol(String numarMatricol)
    {
        this.numarMatricol = numarMatricol;
    }

    public int getAnStudiu()
    {
        return anStudiu;
    }

    public void setAnStudiu(int anStudiu)
    {
        this.anStudiu = anStudiu;
    }
}