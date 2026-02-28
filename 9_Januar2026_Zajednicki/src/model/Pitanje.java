/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author stari
 */
public class Pitanje implements Serializable {
    
    private String tekst;
    private List<String> odgovori;
    private int tacanOdgovor;
    private int vremeZaOdgovor;

    public Pitanje() {
    }

    public Pitanje(String tekst, List<String> odgovori, int tacanOdgovor, int vremeZaOdgovor) {
        this.tekst = tekst;
        this.odgovori = odgovori;
        this.tacanOdgovor = tacanOdgovor;
        this.vremeZaOdgovor = vremeZaOdgovor;
    }

    public int getVremeZaOdgovor() {
        return vremeZaOdgovor;
    }

    public void setVremeZaOdgovor(int vremeZaOdgovor) {
        this.vremeZaOdgovor = vremeZaOdgovor;
    }

    public String getTekst() {
        return tekst;
    }

    public void setTekst(String tekst) {
        this.tekst = tekst;
    }

    public List<String> getOdgovori() {
        return odgovori;
    }

    public void setOdgovori(List<String> odgovori) {
        this.odgovori = odgovori;
    }

    public int getTacanOdgovor() {
        return tacanOdgovor;
    }

    public void setTacanOdgovor(int tacanOdgovor) {
        this.tacanOdgovor = tacanOdgovor;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final Pitanje other = (Pitanje) obj;
        if (this.tacanOdgovor != other.tacanOdgovor) {
            return false;
        }
        if (this.vremeZaOdgovor != other.vremeZaOdgovor) {
            return false;
        }
        if (!Objects.equals(this.tekst, other.tekst)) {
            return false;
        }
        return Objects.equals(this.odgovori, other.odgovori);
    }
    
    
    
    
}
