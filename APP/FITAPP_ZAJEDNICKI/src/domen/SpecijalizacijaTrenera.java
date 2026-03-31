package domen;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author vuk
 */
public class SpecijalizacijaTrenera implements Serializable, ApstraktniDomenskiObjekat {

    private int id;
    private String NazivSpecijalizacije, Oblast;
    private Trener trener;

    public SpecijalizacijaTrenera() {
    }

    public SpecijalizacijaTrenera(int id, Trener trener, String NazivSpecijalizacije, String Oblast) {
        this.id = id;
        this.trener = trener;
        this.NazivSpecijalizacije = NazivSpecijalizacije;
        this.Oblast = Oblast;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Trener getTrener() {
        return trener;
    }

    public void setTrener(Trener trener) {
        this.trener = trener;
    }

    public String getNazivSpecijalizacije() {
        return NazivSpecijalizacije;
    }

    public void setNazivSpecijalizacije(String NazivSpecijalizacije) {
        this.NazivSpecijalizacije = NazivSpecijalizacije;
    }

    public String getOblast() {
        return Oblast;
    }

    public void setOblast(String Oblast) {
        this.Oblast = Oblast;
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
        final SpecijalizacijaTrenera other = (SpecijalizacijaTrenera) obj;
        return this.id == other.id;
    }

    @Override
    public String vratiNazivTabele() {
        return "SpecijalizacijaTrenera";
    }

    @Override
    public String vratiJoin() {
        return " JOIN Trener t ON SpecijalizacijaTrenera.idTrenera = t.idTrenera ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Trener t = new Trener();
            t.setId(rs.getInt("t.idTrenera"));
            t.setIme(rs.getString("t.Ime"));
            t.setPrezime(rs.getString("t.Prezime"));

            SpecijalizacijaTrenera st = new SpecijalizacijaTrenera();
            st.setId(rs.getInt("SpecijalizacijaTrenera.idSpecijalizacijaTrenera"));
            st.setTrener(t);
            st.setNazivSpecijalizacije(rs.getString("SpecijalizacijaTrenera.NazivSpecijalizacije"));
            st.setOblast(rs.getString("SpecijalizacijaTrenera.Oblast"));
            
            lista.add(st);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return "idTrenera, NazivSpecijalizacije, Oblast";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return trener.getId() + ", '" + NazivSpecijalizacije + "', '" + Oblast + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        return "idSpecijalizacijaTrenera";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            Trener t = new Trener();
            t.setId(rs.getInt("t.idTrenera"));
            t.setIme(rs.getString("t.Ime"));
            t.setPrezime(rs.getString("t.Prezime"));

            return new SpecijalizacijaTrenera(
                    rs.getInt("SpecijalizacijaTrenera.idSpecijalizacijaTrenera"),
                    t,
                    rs.getString("SpecijalizacijaTrenera.NazivSpecijalizacije"),
                    rs.getString("SpecijalizacijaTrenera.Oblast")
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " idTrenera = " + trener.getId() + ", NazivSpecijalizacije = '" + NazivSpecijalizacije + "', Oblast = '" + Oblast + "'";
    }

    @Override
    public String vratiUslov() {
        return "";
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, trener, NazivSpecijalizacije, Oblast};
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idSpecijalizacijaTrenera", "idTrenera", "NazivSpecijalizacije", "Oblast"};
    }

    @Override
    public String vratiUslovRB() {
       return " idSpecijalizacijaTrenera = " + id;
    }
}