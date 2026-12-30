package model;

import exceptions.DateInvalideException;

public interface MetodaPlata
{
    void proceseazaPlata(double suma) throws DateInvalideException;
        String getTipPlata();
        String toCsv();
}
