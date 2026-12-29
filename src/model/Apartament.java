package model;
import exceptions.DateInvalideException;
public class Apartament extends Locuinta{

    private int etaj;
    private double taxaCuratenie;

    public Apartament(int id, String nume, String oras, double pretNoapte, int capacitate, int etaj, double taxaCuratenie) throws DateInvalideException{
        super(id, nume, oras, pretNoapte, capacitate);
        if(etaj<0){
            throw new DateInvalideException("Introduceti un etaj valid(>=0)");
        }
        this.etaj=etaj;
        if(taxaCuratenie<0){
            throw new DateInvalideException("Introduceti o taxa valida(>=0)");
        }
        this.taxaCuratenie=taxaCuratenie;
    }

    public int getEtaj(){
        return this.etaj;
    }

    public double getTaxaCuratenie(){
        return this.taxaCuratenie;
    }

    public void setEtaj(int etaj) throws DateInvalideException{
        if(etaj<0){
            throw new DateInvalideException("Introduceti un etaj valid(>=0)");
        }
        this.etaj=etaj;
    }

    public void setTaxaCuratenie(double taxaCuratenie) throws DateInvalideException{
        if(taxaCuratenie<0){
            throw new DateInvalideException("Introduceti o taxa valida(>=0)");
        }
        this.taxaCuratenie=taxaCuratenie;
    }

    @Override
    public double calculeazaPretCazare(int nrNopti){
        return getPretNoapte()*nrNopti + taxaCuratenie;
    }

    @Override
    public String getTip(){
        return "APARTAMENT";
    }

    @Override
    public String toCsv(){
        return getTip() + "," + getId() + "," + getNume() + "," + getOras() + "," + getPretNoapte() + "," + getCapacitate() + "," + getEtaj() + "," + getTaxaCuratenie();
    }

    @Override
    public String toString(){
        return "Apartamentul cu " + super.toString() + " Este la etajul " + this.etaj + " si are taxa de curatenie " + this.taxaCuratenie + " RON";
    }
}
