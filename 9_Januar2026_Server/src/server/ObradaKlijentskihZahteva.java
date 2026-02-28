package server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Korisnik;
import model.Pitanje;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

public class ObradaKlijentskihZahteva extends Thread {
    private Socket s; 
    private Korisnik trenutni;
    
    // ОВО ЈЕ КЉУЧНО: Stream-ови морају бити овде, на нивоу класе!
    private ObjectInputStream ois;
    private ObjectOutputStream oos;

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
        try {
            // Stream-ови се отварају САМО ЈЕДНОМ када се клијент повеже
            oos = new ObjectOutputStream(s.getOutputStream());
            oos.flush(); // Ово спречава блокирање!
            ois = new ObjectInputStream(s.getInputStream());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void run() {
        while (true) {  
            try {
                KlijentskiZahtev kz = primiZahtev();
                if(kz == null) break; // Ако је null, веза је прекинута, излазимо из петље
                
                ServerskiOdgovor so = new ServerskiOdgovor();
                
                switch (kz.getOperacija()) {
                    case operacije.Operacije.LOGIN:
                        trenutni = (Korisnik) kz.getParam();
                        String poruka = controller.Controller.getInstance().login(trenutni, this);
                        so.setOdgovor(poruka);
                        posaljiOdgovor(so);
                        break;

                    case operacije.Operacije.LOGOUT:
                        trenutni = null;
                        controller.Controller.getInstance().logout((Korisnik)kz.getParam(), this);
                        break;
                    
                    case operacije.Operacije.POKRENI_KVIZ:
                        List<Pitanje> pitanjaZaSlanje = controller.Controller.getInstance().pitanjaZaKviz();
                        if(this.trenutni != null){
                            this.trenutni.setPokrenuoKviz(true);
                            this.trenutni.setTrenutnoPitanje(1);
                            controller.Controller.getInstance().osveziTabelu(); // Мењамо на "Да" и "1"
                        }
                        so.setOdgovor(pitanjaZaSlanje);
                        
                        posaljiOdgovor(so);
                        break;
                        
                    case operacije.Operacije.AZURIRAJ_STANJE:
                        Korisnik kStanje = (Korisnik) kz.getParam();
                        if(this.trenutni != null){
                            this.trenutni.setTrenutnoPitanje(kStanje.getTrenutnoPitanje());
                            this.trenutni.setBrojPoena(kStanje.getBrojPoena());
                            controller.Controller.getInstance().osveziTabelu(); // Освежавамо поене и питање
                        }
                        break;

                    default:
                        System.out.println("Непозната операција!");
                }
            } catch (Exception e) {
                // Ухватили смо грешку, прекидамо петљу
                break;
            } 
        }
        
        // ОВАЈ ДЕО СЕ ИЗВРШАВА ТЕК КАДА КЛИЈЕНТ СТВАРНО ОДЕ
        if (trenutni != null) {
            controller.Controller.getInstance().getUlogovani().remove(trenutni);
            controller.Controller.getInstance().osveziTabelu(); 
        }
        try { s.close(); } catch (IOException ex) { }
    }
    
    public void posaljiOdgovor(ServerskiOdgovor so){
        try {
            // НЕ ПРАВИМО НОВИ STREAM, КОРИСТИМО ПОСТОЈЕЋИ
            oos.writeObject(so);
            oos.reset(); // Чистимо кеш објеката (врло битно за листе!)
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public KlijentskiZahtev primiZahtev(){
        try {
            // НЕ ПРАВИМО НОВИ STREAM, КОРИСТИМО ПОСТОЈЕЋИ
            return (KlijentskiZahtev) ois.readObject();
        } catch (Exception ex) {
            // Ако пукне овде, значи да је клијент угасио апликацију
            return null;
        } 
    }
}