package model;
import exceptions.DateInvalideException;
public abstract class Locuinta implements Comparable<Locuinta>{
    private int id;
    private String nume;
    private String oras;
    private double pretNoapte;
    private int capacitate;

    public Locuinta(int id, String nume, String oras, double pretNoapte, int capacitate) throws DateInvalideException{
        if(id<=0){
            throw new DateInvalideException("Id-ul trebuie sa fie pozitiv");
        }
        this.id=id;
        if(nume==null || nume.isEmpty()){
            throw new DateInvalideException("Trebuie sa introduceti un nume");
        }
        this.nume=nume;
        if(oras==null || oras.isEmpty()){
            throw new DateInvalideException("Trebuie sa introduceti un oras");
        }
        this.oras=oras;
        if(pretNoapte<=0){
            throw new DateInvalideException("Trebuie sa introduceti un pret pozitiv");
        }
        this.pretNoapte=pretNoapte;
        if(capacitate<=0){
            throw new DateInvalideException("Trebuie sa introduceti capacitatea care trebuie sa fie cel putin 1");
        }
        this.capacitate=capacitate;
    }
       public int getId(){
            return this.id;
       }

       public String getNume(){
            return this.nume;
       }

       public String getOras(){
            return this.oras;
       }

       public double getPretNoapte(){
            return this.pretNoapte;
       }

       public int getCapacitate(){
            return this.capacitate;
       }

        public void setId(int id) throws DateInvalideException{
            if(id<=0){
                throw new DateInvalideException("Id-ul trebuie sa fie pozitiv");
             }
            this.id=id;
        }
        public void setNume(String nume) throws DateInvalideException{
            if(nume==null || nume.isEmpty()){
            throw new DateInvalideException("Trebuie sa introduceti un nume");
            }
            this.nume=nume;
        }

        public void setOras(String oras) throws DateInvalideException{
            if(oras==null || oras.isEmpty()){
                throw new DateInvalideException("Trebuie sa introduceti un oras");
            }
            this.oras=oras;
        }

        public void setPretNoapte(double pretNoapte) throws DateInvalideException{
            if(pretNoapte<=0){
                throw new DateInvalideException("Pretul per noapte trebuie sa fie pozitiv");
            }
            this.pretNoapte=pretNoapte;
        }

        public void setCapacitate(int capacitate) throws DateInvalideException{
            if(capacitate<=0){
                throw new DateInvalideException("Capacitatea trebuie sa fie cel putin de 1 persoana");
            }
            this.capacitate=capacitate;
        }

        public abstract double calculeazaPretCazare(int nrNopti);
        public abstract String getTip();
        public abstract String toCsv();

        @Override
        public int compareTo(Locuinta alta){
            return Double.compare(this.pretNoapte, alta.pretNoapte);
        }

        @Override
        public String toString(){
            return "Id-ul: " + this.id + " are locuinta cu numele: " + this.nume + " in orasul: " + this.oras + " cu pretul/noapte(RON): " + this.pretNoapte + " si capacitatea de " + this.capacitate + " persoane.";
        }


}
