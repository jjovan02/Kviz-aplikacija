/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

public class Komunikacija {
    
    private Socket s;
    private static Komunikacija instance;
    
    // 1. ДОДАЈЕМО STREAM-ОВЕ КАО ПОЉА КЛАСЕ
    private ObjectOutputStream oos;
    private ObjectInputStream ois;

    public static Komunikacija getInstance() {
        if(instance==null) instance= new Komunikacija();
        return instance;
    }
    
    private Komunikacija(){
        try {
            s = new Socket("localhost", 9000);
            
            // 2. ИНИЦИЈАЛИЗУЈЕМО ИХ САМО ЈЕДНОМ У КОНСТРУКТОРУ!
            // Редослед је критичан: Прво OutputStream, онда flush, па InputStream
            oos = new ObjectOutputStream(s.getOutputStream());
            oos.flush();
            ois = new ObjectInputStream(s.getInputStream());
            
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void posaljiZahtev(KlijentskiZahtev kz){
        try {
            // 3. НЕ ПРАВИМО НОВИ STREAM, КОРИСТИМО ПОСТОЈЕЋИ (oos)
            oos.writeObject(kz);
            oos.reset(); // Ово је битно да би се листе правилно слале (брише кеш)
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public ServerskiOdgovor primiOdgovor(){
        try {
            // 4. НЕ ПРАВИМО НОВИ STREAM, КОРИСТИМО ПОСТОЈЕЋИ (ois)
            return (ServerskiOdgovor) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public void logout() {
        if(s != null && !s.isClosed()){
            try {
                s.close();
            } catch (IOException ex) {
                Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}