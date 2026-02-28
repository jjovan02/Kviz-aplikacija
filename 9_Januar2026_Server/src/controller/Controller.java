/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;
import model.Korisnik;
import model.Pitanje;
import server.ObradaKlijentskihZahteva;
import java.util.Arrays;
/**
 *
 * @author stari
 */
public class Controller {
    private AbstractTableModel model;
    private static Controller instance;
    private int limit;
    private List<Korisnik> korisnici;
    private Map<Korisnik, ObradaKlijentskihZahteva> ulogovani;
    private List<Pitanje> pitanja;
    private List<String> odgovori = new ArrayList<>();
    
    
    
    
    public static Controller getInstance() {
        if(instance==null) instance= new Controller();
        return instance;
    }
    
    private Controller(){
        korisnici= new ArrayList<>();
        ulogovani = new HashMap<>();
        pitanja = new ArrayList<>();
        korisnici.add(new Korisnik("pera", "pera"));
        korisnici.add(new Korisnik("ana", "ana"));
        korisnici.add(new Korisnik("zika", "zika"));
        korisnici.add(new Korisnik("jana", "jana"));
        korisnici.add(new Korisnik("laza", "laza"));
        
        pitanja.add(new Pitanje("Koliko je 5+2?",Arrays.asList("2","4","7"), 2, 5));
        pitanja.add(new Pitanje("Koliko je 5+3?",Arrays.asList("2","8","7"), 1, 10));
        pitanja.add(new Pitanje("Koliko je 5-1?",Arrays.asList("1","4","9"), 1, 5));
        pitanja.add(new Pitanje("Koliko je 5*2?",Arrays.asList("10","2","5"), 0, 10));
        pitanja.add(new Pitanje("Koliko je 8+1?",Arrays.asList("9","5","3"), 0, 5));
        pitanja.add(new Pitanje("Koliko je 2+2?",Arrays.asList("2","4","7"), 1, 10));
        pitanja.add(new Pitanje("Koliko je 3+3?",Arrays.asList("9","7","6"), 2, 5));
        pitanja.add(new Pitanje("Koliko je 2-1?",Arrays.asList("2","1","6"), 1, 10));
        pitanja.add(new Pitanje("Koliko je 9/3?",Arrays.asList("3","2","9"), 0, 10));
        pitanja.add(new Pitanje("Koliko je 8/2?",Arrays.asList("1","2","4"), 2, 5));
        pitanja.add(new Pitanje("Koliko je 2*3?",Arrays.asList("6","7","9"), 0, 5));
        
        
        
        
    }

    public String login(Korisnik trenutni, ObradaKlijentskihZahteva aThis) {
        Korisnik nadjeni=null;
        if(ulogovani.size()>=limit) return "Server full";
        if(!korisnici.contains(trenutni)) return "Nepostojeci korisnik";
        if(ulogovani.containsKey(trenutni)) return "Korisnik je vec ulogovan";
        ulogovani.put(trenutni, aThis);
        osveziTabelu();
        return "uspeh";
        
        
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public List<Korisnik> getKorisnici() {
        return korisnici;
    }

    public void setKorisnici(List<Korisnik> korisnici) {
        this.korisnici = korisnici;
    }

    public Map<Korisnik, ObradaKlijentskihZahteva> getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Map<Korisnik, ObradaKlijentskihZahteva> ulogovani) {
        this.ulogovani = ulogovani;
    }

    public AbstractTableModel getModel() {
        return model;
    }

    public void setModel(AbstractTableModel model) {
        this.model = model;
    }
    
    

    public void logout(Korisnik korisnik, ObradaKlijentskihZahteva aThis) {
       
        ulogovani.remove(this, aThis);
        osveziTabelu();
        
    
    
    }

  public void osveziTabelu() {
        if (model != null) {
            // Узимамо све кључеве из мапе (то су наши улоговани корисници)
            List<Korisnik> lista = new ArrayList<>(ulogovani.keySet());
            
            // Прослеђујемо их моделу да их нацрта
            ((forme.ModelTabele) model).osvezi(lista);
        }
    }
    
    public List<Pitanje> pitanjaZaKviz(){
        List<Pitanje> kopija = new ArrayList<>(pitanja);
        Collections.shuffle(kopija);
        return new ArrayList<>(kopija.subList(0, 5));
    }
    
}
