package model;

import exceptions.DateInvalideException;

public class PlataCard implements MetodaPlata
{
    private String numarCard;
    private String titular;

    public PlataCard(String numarCard, String titular) throws DateInvalideException
    {
        setNumarCard(numarCard);
        setTitular(titular);
    }

    public String getNumarCard()
    {
        return numarCard;
    }

    public void setNumarCard(String numarCard) throws DateInvalideException
    {
        if(numarCard == null || numarCard.isEmpty())
        {
            throw new DateInvalideException("Numarul cardului nu poate fi gol!");
        }
        this.numarCard = numarCard;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) throws DateInvalideException
    {
        if(titular == null || titular.isEmpty())
        {
            throw new DateInvalideException("Titularul cardului nu poate fi gol!");
        }
        this.titular = titular;
    }

    @Override
    public void proceseazaPlata(double suma) throws DateInvalideException
    {
        if(suma <= 0)
        {
            throw new DateInvalideException("Suma de plata trebuie sa fie pozitiva!");
        }
        System.out.println("Plata cu cardul [" + this.titular + "] in valorae de " + suma + " RON a fost procesata.");
    }

    @Override
    public String getTipPlata()
    {
        return "Card";
    }

    @Override
    public String toCsv()
    {
        return getTipPlata() + "," + this.numarCard + "," + this.titular;
    }

    @Override
    public String toString()
    {
        return "Plata cu cardul | Titular: " + this.titular + " | Card: " + this.numarCard;
    }
}
