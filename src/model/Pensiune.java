package model;
import exceptions.DateInvalideException;

public class Pensiune extends Locuinta{
    private int nrStele;
    private boolean micDeJun;
    private boolean locDeParcare;

    public Pensiune(int id, String nume, String oras, double pretNoapte, int capacitate, int nrStele, boolean micDeJun, boolean locDeParcare) throws DateInvalideException{
        super(id, nume, oras, pretNoapte, capacitate);
        if(nrStele<1 || nrStele>5){
            throw new DateInvalideException("Introduceti un numar de stele cuprins intre 1 si 5");
        }
        this.nrStele=nrStele;
        this.micDeJun=micDeJun;
        this.locDeParcare=locDeParcare;
    }

    public int getNrStele(){
        return this.nrStele;
    }

    public boolean getMicDeJun(){
        return this.micDeJun;
    }

    public boolean getLocDeParcare(){
        return this.locDeParcare;
    }

    public void setNrStele(int nrStele) throws DateInvalideException{
        if(nrStele<1 || nrStele>5){
            throw new DateInvalideException("Introduceti un numar de stele cuprins intre 1 si 5");
        }
        this.nrStele=nrStele;
    }

    public void setMicDeJun(boolean micDeJun){
        this.micDeJun=micDeJun;
    }

    public void setLocDeParcare(boolean  locDeParcare){
        this.locDeParcare=locDeParcare;
    }


    @Override
    public double calculeazaPretCazare(int nrNopti) {
        int pretMicDeJun=0;
        if(this.micDeJun==true){
            pretMicDeJun=20*this.nrStele;
        }

        int pretLocDeParcare =0;
        if(this.locDeParcare==true){
            pretLocDeParcare =25*nrNopti;
        }
        return getPretNoapte()*nrNopti + nrNopti*pretMicDeJun + pretLocDeParcare;
    }

    @Override
    public String getTip() {
        return "PENSIUNE";
    }

    @Override
    public String toCsv() {
        return getTip() + "," + getId() + "," + getNume() + "," + getOras() + "," + getPretNoapte() + "," + getCapacitate() + "," + getNrStele() + "," + getMicDeJun() + "," + getLocDeParcare();
    }

    @Override
    public String toString(){
        String m="nu are mic dejun";
        if(this.micDeJun==true){
            m="are mic dejun";
        }

        String p="nu are loc de parcare";
        if(this.locDeParcare==true){
            p="are loc de parcare";
        }
        return "Pensiunea cu " + super.toString() + " Care are " + this.nrStele + " stele" + ", " + m + " si " + p;
    }
}
