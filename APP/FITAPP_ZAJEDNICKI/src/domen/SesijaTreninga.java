package domen;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author vuk
 */
public class SesijaTreninga implements Serializable, ApstraktniDomenskiObjekat {

    private int id;
    private String Naziv, ListaVezbi;

    public SesijaTreninga() {
    }

    public SesijaTreninga(int id, String Naziv, String ListaVezbi) {
        this.id = id;
        this.Naziv = Naziv;
        this.ListaVezbi = ListaVezbi;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNaziv() {
        return Naziv;
    }

    public void setNaziv(String Naziv) {
        this.Naziv = Naziv;
    }

    public String getListaVezbi() {
        return ListaVezbi;
    }

    public void setListaVezbi(String ListaVezbi) {
        this.ListaVezbi = ListaVezbi;
    }

    @Override
    public String toString() {
        return Naziv;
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
        final SesijaTreninga other = (SesijaTreninga) obj;
        return this.id == other.id;
    }

    @Override
    public String vratiNazivTabele() {
        return "SesijaTreninga";
    }

    @Override
    public String vratiJoin() {
        return "";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            SesijaTreninga st = new SesijaTreninga();
            st.setId(rs.getInt("SesijaTreninga.idSesijaTreninga"));
            st.setNaziv(rs.getString("SesijaTreninga.Naziv"));
            st.setListaVezbi(rs.getString("SesijaTreninga.ListaVezbi"));
            lista.add(st);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return "Naziv, ListaVezbi";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return "'" + Naziv + "', '" + ListaVezbi + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        return "idSesijaTreninga";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            return new SesijaTreninga(
                    rs.getInt("SesijaTreninga.idSesijaTreninga"),
                    rs.getString("SesijaTreninga.Naziv"),
                    rs.getString("SesijaTreninga.ListaVezbi")
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " Naziv = '" + Naziv + "', ListaVezbi = '" + ListaVezbi + "'";
    }

    @Override
    public String vratiUslov() {
        return "";
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, Naziv, ListaVezbi};
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idSesijaTreninga", "Naziv", "ListaVezbi"};
    }

    @Override
    public String vratiUslovRB() {
       return " idSesijaTreninga = " + id;
    }
}