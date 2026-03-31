package domen;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class CiljKorisnika implements Serializable, ApstraktniDomenskiObjekat {

    private int id;
    private String NazivCilja, OpisCilja;

    public CiljKorisnika() {
    }

    public CiljKorisnika(int id, String NazivCilja, String OpisCilja) {
        this.id = id;
        this.NazivCilja = NazivCilja;
        this.OpisCilja = OpisCilja;
    }

    public int getId() {
        return id;
    }

    public String getNazivCilja() {
        return NazivCilja;
    }

    public String getOpisCilja() {
        return OpisCilja;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNazivCilja(String NazivCilja) {
        this.NazivCilja = NazivCilja;
    }

    public void setOpisCilja(String OpisCilja) {
        this.OpisCilja = OpisCilja;
    }
    
    @Override
    public String toString() {
        return NazivCilja;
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
        final CiljKorisnika other = (CiljKorisnika) obj;
        return this.id == other.id;
    }

    @Override
    public String vratiNazivTabele() {
        return "CiljKorisnika";
    }

    @Override
    public String vratiJoin() {
        return "";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            CiljKorisnika ck = new CiljKorisnika();
            ck.setId(rs.getInt("CiljKorisnika.idCiljKorisnika"));
            ck.setNazivCilja(rs.getString("CiljKorisnika.NazivCilja"));
            ck.setOpisCilja(rs.getString("CiljKorisnika.OpisCilja"));
            lista.add(ck);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return "NazivCilja, OpisCilja";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return "'" + NazivCilja + "', '" + OpisCilja + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        return "idCiljKorisnika";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            return new CiljKorisnika(
                rs.getInt("CiljKorisnika.idCiljKorisnika"), 
                rs.getString("CiljKorisnika.NazivCilja"), 
                rs.getString("CiljKorisnika.OpisCilja")
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " NazivCilja = '" + NazivCilja + "', OpisCilja = '" + OpisCilja + "'";
    }

    @Override
    public String vratiUslov() {
        return "";
    }

    @Override
    public String vratiUslovRB() {
        return " idCiljKorisnika = " + id;
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, NazivCilja, OpisCilja};
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idCiljKorisnika", "NazivCilja", "OpisCilja"};
    }
}