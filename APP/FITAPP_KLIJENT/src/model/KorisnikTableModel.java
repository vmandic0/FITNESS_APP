/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.Korisnik;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author vuk
 */
public class KorisnikTableModel extends AbstractTableModel {
    private List<Korisnik> lista;
    private String[] kolone = {"ID", "Ime", "Prezime", "Email", "Težina", "Visina", "BMI", "Cilj"};

    public KorisnikTableModel(List<Korisnik> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Korisnik k = lista.get(rowIndex);

        switch (columnIndex) {
            case 0: return k.getId();
            case 1: return k.getIme();
            case 2: return k.getPrezime();
            case 3: return k.getEmail();
            case 4: return k.getTezina();
            case 5: return k.getVisina();
            case 6: return k.getBMI();
            case 7: return k.getCiljKorisnika();
            default: return "N/A";
        }
    }

    public Korisnik getKorisnik(int row) {
        return lista.get(row);
    }

    public void setLista(List<Korisnik> novaLista) {
        this.lista = novaLista;
        fireTableDataChanged();
    }
    
    public void osvezi(List<Korisnik> novaLista) {
        this.lista = novaLista;
        fireTableDataChanged(); 
    }
}
