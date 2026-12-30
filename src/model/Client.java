package model;

import exceptions.DateInvalideException;

public class Client extends Utilizator
{
    private int numarRezervari;

    public Client(int id, String name, String email, String telefon) throws DateInvalideException
    {
        super(id,name,email,telefon);
        this.numarRezervari = 0;
    }

    public int getNumarRezervari()
    {
        return this.numarRezervari;
    }

    public void setNumarRezervari(int numarRezervari) throws DateInvalideException
    {
        if(numarRezervari < 0)
        {
            throw new DateInvalideException("Numarul de rezervari nu poate fi negativ!");
        }
        this.numarRezervari = numarRezervari;
    }

    public void incrementeazaRezervari()
    {
        this.numarRezervari++;
    }

    @Override
    public String getRol()
    {
        return "Client";
    }

    @Override
    public String toCsv()
    {
        return "Client," + getId() + "," + getNume() + "," + getEmail() + "," + getTelefon() + "," + this.numarRezervari;
    }

    @Override
    public String toString()
    {
        return super.toString() + " | Rezervari: " + this.numarRezervari;
    }
}
