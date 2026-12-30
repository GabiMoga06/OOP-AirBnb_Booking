package model;
import exceptions.DateInvalideException;

public class Recenzie {
    private int id;
    private int idLocuinta;
    private int idClient;
    private int nota;
    private String comentariu;
    private String data; //format an-luna-zi

    public Recenzie(int id, int idLocuinta, int idClient, int nota, String comentariu, String data) throws DateInvalideException{
        if(id<=0){
            throw new DateInvalideException("Id-ul din Recenzie nu este valid!");
        }
        this.id=id;

        if(idLocuinta<=0){
            throw new DateInvalideException("Id-ul locuintei din Recenzie nu este valid!");
        }
        this.idLocuinta=idLocuinta;

        if(idClient<=0){
            throw new DateInvalideException("Id-ul clientului din Recenzie nu este valid!");
        }
        this.idClient=idClient;

        if(nota<1 || nota >5){
            throw new DateInvalideException("Nota trebuie reintrodusa!");
        }
        this.nota=nota;

        if(comentariu==null){
            comentariu="";
        }
        this.comentariu=comentariu;

        if(data==null){
            data="";
        }
        this.data=data;
    }

    public int getId(){
        return this.id;
    }

    public int getIdLocuinta(){
        return this.idLocuinta;
    }

    public int getIdClient(){
        return this.idClient;
    }

    public int getNota(){
        return this.nota;
    }

    public String getComentariu(){
        return this.comentariu;
    }

    public String getData(){
        return this.data;
    }

    public void setId(int id) throws DateInvalideException{
        if(id<=0){
            throw new DateInvalideException("Id-ul din Recenzie nu este valid!");
        }
        this.id=id;
    }

    public void setIdLocuinta(int idLocuinta) throws DateInvalideException{
        if(idLocuinta<=0){
            throw new DateInvalideException("Id-ul locuintei din Recenzie nu este valid!");
        }
        this.idLocuinta=idLocuinta;
    }

    public void setIdClient(int idClient) throws DateInvalideException{
        if(idClient<=0){
            throw new DateInvalideException("Id-ul clientului din Recenzie nu este valid!");
        }
        this.idClient=idClient;
    }

    public void setNota(int nota) throws DateInvalideException{
        if(nota<1 || nota >5){
            throw new DateInvalideException("Nota trebuie reintrodusa!");
        }
        this.nota=nota;
    }

    public void setComentariu(String comentariu){
        if(comentariu==null){
            comentariu="";
        }
        this.comentariu=comentariu;
    }

    public void setData(String data){
        if(data==null){
            data="";
        }
        this.data=data;
    }

    public String toCsv(){
        return getId() + "," + getIdLocuinta() + "," + getIdClient() + "," + getNota() + "," + getData() + "," + getComentariu().replace(",",";");
    }

    @Override
    public String toString(){
        String review=comentariu;
        if(comentariu.isEmpty()){
            review="nu exista";
        }
        return "Recenzia cu id-ul " + getId() + ", care are id-ul locuintei " + getIdLocuinta() + " al carei client are id-ul " + getIdClient() +
                " are nota " + getNota() + " la data de " + getData() + ", review: " + review + ".";
    }
}
