package model;
import exceptions.DateInvalideException;
public class Vila extends Locuinta {
    private int nrCamere;
    private boolean piscina;

    public Vila(int id, String nume, String oras, double pretNoapte, int capacitate, int nrCamere, boolean piscina) throws DateInvalideException{
        super(id, nume, oras, pretNoapte, capacitate);
        if(nrCamere<=0){
            throw new DateInvalideException("Numarul de camere introdus trebuie sa fie cel puin 1.");
        }
        this.nrCamere=nrCamere;
        this.piscina=piscina;
    }

    public int getNrCamere(){
        return this.nrCamere;
    }

    public boolean getPiscina(){
        return this.piscina;
    }

    public void setNrCamere(int nrCamere) throws DateInvalideException{
        if(nrCamere<=0){
            throw new DateInvalideException("Numarul de camere introdus trebuie sa fie cel putin 1.");
        }
        this.nrCamere=nrCamere;
    }

    public void setPiscina(boolean piscina){
        this.piscina=piscina;
    }

    @Override
    public double calculeazaPretCazare(int nrNopti) {
        int arePiscina=0;
        if(piscina==true){
            arePiscina=150;
        }
        return getPretNoapte()*nrNopti + arePiscina*nrNopti ;
    }

    @Override
    public String getTip() {
        return "VILA";
    }

    @Override
    public String toCsv() {
        return getTip() + "," + getId() + "," + getNume() + "," + getOras() + "," + getPretNoapte() + "," + getCapacitate() + "," + getNrCamere() + "," +getPiscina();
    }

    @Override
    public String toString(){
        String arePiscina="nu are piscina";
        if(this.piscina==true){
            arePiscina="are piscina";
        }
        return "Vila cu " + super.toString() + " Are " + this.nrCamere + " camere si " + arePiscina;
    }
}
