package com.ist.sallesport.model;
import java.io.Serializable;

public abstract class Personne implements Serializable {
    protected int id;
    protected String nom;
    protected String prenom;
    protected String telephone;

    public Personne(int id, String nom,String prenom, String telephone){
        this.id=id;
        this.nom=nom;
        this.prenom=prenom;
        this.telephone=telephone;

    }

    public int getId(){
   return id;
    }
    public String getNom(){
    return  nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public String getTelephone(){
        return telephone;
    }


    public void  setId(int id){
        this.id=id;

    }
public void  setNom(String nom){
        this.nom=nom;

    }
    public void  setPrenom(String prenom){
        this.prenom=prenom;

    }

  public void  setTelephone(String telephone){
        this.telephone=telephone;

    }  

     public String getNomComplet() {
        return prenom + " " + nom.toUpperCase();
    }


    
}
