/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author stari
 */
public class Korisnik implements Serializable {
    
    private String username;
    private String pass;
    
    private boolean pokrenuoKviz;
    private int brojPoena;
    private int trenutnoPitanje;
    
    public Korisnik() {
    }

    public Korisnik(String username, String pass) {
        this.username = username;
        this.pass = pass;
        this.pokrenuoKviz = false;
        this.brojPoena = 0;
        this.trenutnoPitanje = -1;
    }

    public Korisnik(String username, String pass, boolean pokrenuoKviz, int brojPoena, int trenutnoPitanje) {
        this.username = username;
        this.pass = pass;
        this.pokrenuoKviz = pokrenuoKviz;
        this.brojPoena = brojPoena;
        this.trenutnoPitanje = trenutnoPitanje;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public boolean isPokrenuoKviz() {
        return pokrenuoKviz;
    }

    public void setPokrenuoKviz(boolean pokrenuoKviz) {
        this.pokrenuoKviz = pokrenuoKviz;
    }

    public int getBrojPoena() {
        return brojPoena;
    }

    public void setBrojPoena(int brojPoena) {
        this.brojPoena = brojPoena;
    }

    public int getTrenutnoPitanje() {
        return trenutnoPitanje;
    }

    public void setTrenutnoPitanje(int trenutnoPitanje) {
        this.trenutnoPitanje = trenutnoPitanje;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Korisnik other = (Korisnik) obj;
        if (!Objects.equals(this.username, other.username)) {
            return false;
        }
        return Objects.equals(this.pass, other.pass);
    }
    
    
    
}
