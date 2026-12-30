package model;

import exceptions.DateInvalideException;

public abstract class Utilizator
{
    private int id;
    private String nume;
    private String email;
    private String telefon;

    public Utilizator(int id, String nume, String email, String telefon) throws DateInvalideException
    {
        setId(id);
        setNume(nume);
        setEmail(email);
        setTelefon(telefon);
    }

    public int getId() {
        return id;
    }

    public String getNume()
    {
        return nume;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setId(int id) throws DateInvalideException
    {
        if(id <= 0)
        {
            throw new DateInvalideException("Id-ul trebuie sa fie pozitiv!");
        }
        this.id = id;
    }

    public void setNume(String nume) throws DateInvalideException
    {
        if(nume == null ||nume.isEmpty())
        {
            throw new DateInvalideException("Trebuie sa introduceti un nume!");
        }
        this.nume = nume;
    }

    public void setEmail(String email) throws DateInvalideException
    {
        if(email == null || email.isEmpty())
        {
            throw new DateInvalideException("Trebuie sa introduceti un email!");
        }
        this.email = email;
    }

    public void setTelefon(String telefon) throws DateInvalideException
    {
        if(telefon == null || telefon.isEmpty())
        {
            throw new DateInvalideException("Introduceti un numar de telefon!");
        }
        this.telefon = telefon;
    }

    public abstract String getRol();
    public abstract String toCsv();

    @Override
    public String toString()
    {
        return "[" + getRol() + "] Id: " + this.id + " | Nume: " + this.nume + " | Email: " + this.email + " | Telefon: " + this.telefon;
    }
}
