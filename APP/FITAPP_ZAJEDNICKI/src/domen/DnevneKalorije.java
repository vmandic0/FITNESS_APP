/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
/**
 *
 * @author vuk
 */
public class DnevneKalorije implements Serializable, ApstraktniDomenskiObjekat{
    private int id, PreporuceniUnos;
    private String Makronutijenti;

    public DnevneKalorije() {
    }

    public DnevneKalorije(int id, int PreporuceniUnos, String Makronutijenti) {
        this.id = id;
        this.PreporuceniUnos = PreporuceniUnos;
        this.Makronutijenti = Makronutijenti;
    }

    public int getId() {
        return id;
    }

    public int getPreporuceniUnos() {
        return PreporuceniUnos;
    }

    public String getMakronutijenti() {
        return Makronutijenti;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPreporuceniUnos(int PreporuceniUnos) {
        this.PreporuceniUnos = PreporuceniUnos;
    }

    public void setMakronutijenti(String Makronutijenti) {
        this.Makronutijenti = Makronutijenti;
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
        final DnevneKalorije other = (DnevneKalorije) obj;
        return this.id == other.id;
    }
    
    @Override
    public String vratiNazivTabele() {
        return "DnevneKalorije";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            DnevneKalorije dk = new DnevneKalorije();
            dk.setId(rs.getInt("idDnevneKalorije"));
            dk.setPreporuceniUnos(rs.getInt("PreporuceniUnos"));
            dk.setMakronutijenti(rs.getString("Makronutijenti"));
            lista.add(dk);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return " (PreporuceniUnos, Makronutijenti) ";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return PreporuceniUnos + ", '" + Makronutijenti + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        return "idDnevneKalorije";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            return new DnevneKalorije(
                    rs.getInt("idDnevneKalorije"),
                    rs.getInt("PreporuceniUnos"),
                    rs.getString("Makronutijenti")
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " PreporuceniUnos = " + PreporuceniUnos + ", Makronutijenti = '" + Makronutijenti + "'";
    }

    @Override
    public String vratiUslov() {
        return "idDnevneKalorije = " + id;
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, PreporuceniUnos, Makronutijenti};
    }

    @Override
    public String vratiJoin() {
        return "";
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idDnevneKalorije", "PreporuceniUnos", "Makronutijenti"};
    }

    @Override
    public String vratiUslovRB() {
        return "";
    }
    
    
}
