package model;

import exceptions.DateInvalideException;

public class Gazda extends Utilizator
{
    private double ratingMediu;
    private int numarProprietari;

    public Gazda(int id, String nume, String email, String telefon) throws DateInvalideException
    {
        super(id, nume, email, telefon);
        this.ratingMediu = 0.0;
        this.numarProprietari = 0;
    }

    public double getRatingMediu() {
        return ratingMediu;
    }

    public void setRatingMediu(double ratingMediu) throws DateInvalideException
    {
        if(ratingMediu < 0 || ratingMediu > 5)
        {
            throw new DateInvalideException("Rating-ul trebuie sa fie intre 0 si 5!");
        }
        this.ratingMediu = ratingMediu;
    }

    public int getNumarProprietari() {
        return numarProprietari;
    }

    public void setNumarProprietari(int numarProprietari) throws DateInvalideException
    {
        if(numarProprietari < 0)
        {
            throw new DateInvalideException("Numarul de proprietari nu poate fi negativ!");
        }
        this.numarProprietari = numarProprietari;
    }

    public void incrementeazaProprietari()
    {
        this.numarProprietari++;
    }

    @Override
    public String getRol()
    {
        return "Gazda";
    }

    @Override
    public String toCsv()
    {
        return "Gazda," + getId() + "," + getNume() + "," + getEmail() + "," + getTelefon() + "," + this.ratingMediu + "," + this.numarProprietari;
    }

    @Override
    public String toString()
    {
        return super.toString() + " | Proprietari: " + this.numarProprietari + " | Rating: " + this.ratingMediu;
    }
}
