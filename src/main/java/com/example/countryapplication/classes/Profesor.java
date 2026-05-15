package com.example.countryapplication.classes;

public class Profesor extends User
{
    private String gradDidactic;
    private String departament;

    public Profesor()
    {
        super();
        setTipUtilizator("PROFESOR");
    }

    public Profesor(String nume, String prenume, String email, String parola, String gradDidactic, String departament)
    {
        super(nume, prenume, email, parola, "PROFESOR");
        this.gradDidactic = gradDidactic;
        this.departament = departament;
    }

    public String getGradDidactic()
    {
        return gradDidactic;
    }

    public void setGradDidactic(String gradDidactic)
    {
        this.gradDidactic = gradDidactic;
    }

    public String getDepartament()
    {
        return departament;
    }

    public void setDepartament(String departament)
    {
        this.departament = departament;
    }
}