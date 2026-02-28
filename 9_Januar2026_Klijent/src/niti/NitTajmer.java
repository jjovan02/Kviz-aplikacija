package niti;

import forme.KlijentskaForma;

public class NitTajmer extends Thread {
    private KlijentskaForma forma;
    private int vreme;

    public NitTajmer(KlijentskaForma forma, int vreme) {
        this.forma = forma;
        this.vreme = vreme;
    }

    @Override
    public void run() {
        try {
            while (vreme > 0) {
                // Шаљемо форми тренутно време да га испише на лабели
                forma.osveziVreme(vreme);
                Thread.sleep(1000); // Чекамо 1 секунду
                vreme--;
            }
            
            // Кад изађе из петље, значи да је дошло до 0
            forma.osveziVreme(0);
            forma.vremeIsteklo(); // Јављамо форми да пређе даље
            
        } catch (InterruptedException ex) {
            // Ово се дешава када корисник кликне на одговор ПРЕ него што истекне време.
            // Тада насилно прекидамо тајмер (interrupt) да не би наставио да куца.
        }
    }
}
    
    
    
    
    
    

