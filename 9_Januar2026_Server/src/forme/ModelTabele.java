package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Korisnik;

public class ModelTabele extends AbstractTableModel {
    // Држимо само листу оних који су тренутно улоговани
    private List<Korisnik> ulogovaniKorisnici = new ArrayList<>();
    private String[] kolone = {"Korisnik", "Pokrenuo kviz", "Trenutno pitanje", "Broj poena"};

    // Ова метода прима нову листу и тера табелу да се поново исцрта
    public void osvezi(List<Korisnik> lista) {
        this.ulogovaniKorisnici = lista;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return ulogovaniKorisnici.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Korisnik k = ulogovaniKorisnici.get(rowIndex);
        switch (columnIndex) {
            case 0: return k.getUsername();
            case 1: return k.isPokrenuoKviz() ? "Da" : "Ne";
            case 2: return k.getTrenutnoPitanje();
            case 3: return k.getBrojPoena();
            default: return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
}