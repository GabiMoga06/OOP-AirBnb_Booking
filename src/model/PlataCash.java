package model;

import exceptions.DateInvalideException;

public class PlataCash implements MetodaPlata
{
    private String moneda;

    public PlataCash(String moneda) throws DateInvalideException
    {
        setMoneda(moneda);
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) throws DateInvalideException
    {
        if(moneda == null || moneda.isEmpty())
        {
            throw new DateInvalideException("Moneda nu poate fi goala!");
        }
        this.moneda = moneda;
    }

    @Override
    public void proceseazaPlata(double suma) throws DateInvalideException
    {
        if(suma <= 0)
        {
            throw new DateInvalideException("Suma de plata trebuie sa fie pozitiva!");
        }
        System.out.println("Plata Cash in valoare de " + suma + " " + this.moneda + " va fi achitata la check-in.");
    }

    @Override
    public String getTipPlata()
    {
        return "Cash";
    }

    @Override
    public String toCsv()
    {
        return getTipPlata() + "," + this.moneda;
    }

    @Override
    public String toString()
    {
        return "Plata cash | Moneda: " + this.moneda;
    }
}
