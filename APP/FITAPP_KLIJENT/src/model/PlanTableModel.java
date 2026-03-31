/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.Plan;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class PlanTableModel extends AbstractTableModel {
    private List<Plan> lista;
    private final String[] kolone = {"ID", "Datum Poćetka", "Datum Završetka", "Aktivan", "Trener", "Korisnik"};

    public PlanTableModel(List<Plan> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() { 
        return lista == null ? 0 : lista.size(); 
    }
    
    @Override
    public int getColumnCount() { 
        return kolone.length; 
    }
    
    @Override
    public String getColumnName(int col) { 
        return kolone[col]; 
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Plan p = lista.get(rowIndex);
        switch (columnIndex) {
            case 0: return p.getId();
            case 1: return p.getDatumPocetka();
            case 2: return p.getDatumZavrsetka();
            case 3: return p.getAktivan() == 1 ? "Da" : "Ne";
            case 4: return p.getTrener().getIme() + " " + p.getTrener().getPrezime();
            case 5: return p.getKorisnik().getIme() + " " + p.getKorisnik().getPrezime();
            default: return "N/A";
        }
    }

    public void osvezi(List<Plan> novaLista) {
        this.lista = novaLista;
        fireTableDataChanged();
    }

    public Plan getPlan(int row) {
        return lista.get(row); 
    }
}
