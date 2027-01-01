package service;
import model.Locuinta;
import model.Recenzie;
import exceptions.DateInvalideException;
import exceptions.EntitateNegasitaException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CazareService {
    private List<Locuinta> locuinte;
    private List<Recenzie> recenzii;

    public CazareService(){
        this.locuinte=new ArrayList<>();
        this.recenzii=new ArrayList<>();
    }

    public void adaugaLocuinta(Locuinta l) throws DateInvalideException{
        if(l==null){
            throw new DateInvalideException("Locuinta nu exista!");
        }
        for(Locuinta i:locuinte){
            if(i.getId()==l.getId()){
                throw new DateInvalideException("Exista deja aceasta locuinta cu id-ul " + l.getId() + " in lista");
            }
        }
        locuinte.add(l);
    }

    public Locuinta cautaLocuintaDupaId(int id) throws EntitateNegasitaException{
        for(Locuinta i:locuinte){
            if(i.getId()==id){
                return i;
            }
        }
        throw new EntitateNegasitaException("Locuinta cu id-ul " + id + " nu a fost gasita");
    }

    public void stergeLocuintaDupaId(int id) throws EntitateNegasitaException{
        Locuinta l=cautaLocuintaDupaId(id);
        locuinte.remove(l);
        recenzii.removeIf(r->r.getIdLocuinta()==id);
    }

    public List<Locuinta> getLocuinte() {
        return this.locuinte;
    }

    public List<Recenzie> getRecenzii(){
        return this.recenzii;
    }

    public void adaugaRecenzie(Recenzie r) throws DateInvalideException, EntitateNegasitaException{
        if(r==null){
            throw new DateInvalideException("Recenzia nu exista!");
        }
        for(Recenzie i:recenzii){
            if(i.getId()==r.getId()){
                throw new DateInvalideException("Recenzia cu id-ul " + r.getId() + " exista deja");
            }
        }
        cautaLocuintaDupaId(r.getIdLocuinta());
        recenzii.add(r);
    }

    public List<Recenzie> getRecenziiLocuintaId(int idLocuinta){
        List<Recenzie> recenziiLocuinta=new ArrayList<>();
        for(Recenzie i:recenzii){
            if(idLocuinta==i.getIdLocuinta()){
                recenziiLocuinta.add(i);
            }
        }
        return recenziiLocuinta;
    }

    public double calculeazaRatingMediu(int idLocuinta){
        int suma=0;
        int cnt=0;
        List<Recenzie> recenzii1=getRecenziiLocuintaId(idLocuinta);
        for(Recenzie i:recenzii1 ){
            suma+=i.getNota();
            cnt++;
        }
        if(recenzii1.isEmpty()){
            return 0.0;
        }
         return (double)suma/cnt;
    }

    public List<Locuinta> filterByTown(String oras){
        List<Locuinta> l=new ArrayList<>();
        for(Locuinta i:locuinte){
            if(i.getOras().equalsIgnoreCase(oras)){
                l.add(i);
            }
        }
        return l;
    }

    public List<Locuinta> filterByMaxPrice(double price){
        List<Locuinta> l=new ArrayList<>();
        for(Locuinta i:locuinte){
            if(i.getPretNoapte()<=price){
                l.add(i);
            }
        }
        return l;
    }

    public List<Locuinta> filterByMinPrice(double price){
        List<Locuinta> l=new ArrayList<>();
        for(Locuinta i:locuinte){
            if(i.getPretNoapte()>=price){
                l.add(i);
            }
        }
        return l;
    }

    public List<Locuinta> filterByTip(String tip){
        List<Locuinta> l=new ArrayList<>();
        for(Locuinta i:locuinte){
            if(i.getTip().equalsIgnoreCase(tip)){
                l.add(i);
            }
        }
        return l;
    }

    public List<Locuinta> filterByMinCapacity(int capacity){
        List<Locuinta> l=new ArrayList<>();
        for(Locuinta i:locuinte){
            if(i.getCapacitate()>=capacity){
                l.add(i);
            }
        }
        return l;
    }

    public int generareIdLocuinta(){
        int max=0;
        for(Locuinta i:locuinte){
            if(i.getId()>max){
                max=i.getId();
            }
        }
        return max+1;
    }

    public int generareIdRecenzie(){
        int max=0;
        for(Recenzie i:recenzii){
            if(i.getId()>max){
                max=i.getId();
            }
        }
        return max+1;
    }

}
