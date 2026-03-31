package domen;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class Napredak implements Serializable, ApstraktniDomenskiObjekat {

    private Trener trener;
    private SpecijalizacijaTrenera specijalizacijaTrenera;
    private LocalDate DatumSticanja;
    private String Nivo;

    public Napredak() {
    }

    public Napredak(Trener trener, SpecijalizacijaTrenera specijalizacijaTrenera, LocalDate DatumSticanja, String Nivo) {
        this.trener = trener;
        this.specijalizacijaTrenera = specijalizacijaTrenera;
        this.DatumSticanja = DatumSticanja;
        this.Nivo = Nivo;
    }

    public Trener getTrener() {
        return trener;
    }

    public void setTrener(Trener trener) {
        this.trener = trener;
    }

    public SpecijalizacijaTrenera getSpecijalizacijaTrenera() {
        return specijalizacijaTrenera;
    }

    public void setSpecijalizacijaTrenera(SpecijalizacijaTrenera specijalizacijaTrenera) {
        this.specijalizacijaTrenera = specijalizacijaTrenera;
    }

    public LocalDate getDatumSticanja() {
        return DatumSticanja;
    }

    public void setDatumSticanja(LocalDate DatumSticanja) {
        this.DatumSticanja = DatumSticanja;
    }

    public String getNivo() {
        return Nivo;
    }

    public void setNivo(String Nivo) {
        this.Nivo = Nivo;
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
        final Napredak other = (Napredak) obj;
        if (!Objects.equals(this.Nivo, other.Nivo)) {
            return false;
        }
        return Objects.equals(this.DatumSticanja, other.DatumSticanja);
    }

    @Override
    public String vratiNazivTabele() {
        return "Napredak";
    }

    @Override
    public String vratiJoin() {
        return " JOIN Trener t ON Napredak.idTrenera = t.idTrenera JOIN SpecijalizacijaTrenera st ON Napredak.idSpecijalizacijeTrenera = st.idSpecijalizacijaTrenera ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Trener t = new Trener();
            t.setId(rs.getInt("t.idTrenera"));
            t.setIme(rs.getString("t.Ime"));
            t.setPrezime(rs.getString("t.Prezime"));

            SpecijalizacijaTrenera spec = new SpecijalizacijaTrenera();
            spec.setId(rs.getInt("st.idSpecijalizacijaTrenera"));
            spec.setNazivSpecijalizacije(rs.getString("st.NazivSpecijalizacije"));

            Napredak n = new Napredak();
            n.setTrener(t);
            n.setSpecijalizacijaTrenera(spec);
            n.setDatumSticanja(rs.getDate("Napredak.DatumSticanja").toLocalDate());
            n.setNivo(rs.getString("Napredak.Nivo"));
            lista.add(n);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return "idTrenera, idSpecijalizacijeTrenera, DatumSticanja, Nivo";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return trener.getId() + ", " + specijalizacijaTrenera.getId() + ", '" + Date.valueOf(DatumSticanja) + "', '" + Nivo + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        return "";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            Trener t = new Trener();
            t.setId(rs.getInt("t.idTrenera"));
            
            SpecijalizacijaTrenera spec = new SpecijalizacijaTrenera();
            spec.setId(rs.getInt("st.idSpecijalizacijaTrenera"));

            return new Napredak(
                    t,
                    spec,
                    rs.getDate("Napredak.DatumSticanja").toLocalDate(),
                    rs.getString("Napredak.Nivo")
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " DatumSticanja = '" + Date.valueOf(DatumSticanja) + "', Nivo = '" + Nivo + "'";
    }

    @Override
    public String vratiUslov() {
        return "";
    }

    @Override
    public String vratiUslovRB() {
        return " idTrenera = " + trener.getId() + " AND idSpecijalizacijeTrenera = " + specijalizacijaTrenera.getId();
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{trener, specijalizacijaTrenera, DatumSticanja, Nivo};
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idTrenera", "idSpecijalizacijeTrenera", "DatumSticanja", "Nivo"};
    }
}