package com.ist.sallesport.model;

import java.io.Serializable;

public class Utilisateur implements Serializable {
    private int id;
    private String login;
    private String motDePasse;
    private String role;

    public Utilisateur(int id, String login, String motDePasse, String role) {
        this.id = id;
        this.login = login;
        this.motDePasse = motDePasse;
        this.role = role;
    }

   
    public boolean authentifier(String loginSaisi, String mdpSaisi) {
        if (this.login.equalsIgnoreCase(loginSaisi.trim()) && this.motDePasse.equals(mdpSaisi)) {
            return true;
        } else {
            return false;
        }
    }

    public int getId() {
         return id; 
        }
    public String getLogin() {
         return login; 
        }
    public String getMotDePasse() { 
        return motDePasse;
     }
    public String getRole() {
         return role; 
        }
}
