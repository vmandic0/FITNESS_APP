package domen;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author vuk
 */
public class Plan implements Serializable, ApstraktniDomenskiObjekat {

    private int id, Aktivan;
    private Trener trener;
    private Korisnik korisnik;
    private LocalDate DatumPocetka, DatumZavrsetka;

    public Plan() {
    }

    public Plan(int id, int Aktivan, Trener trener, Korisnik korisnik, LocalDate DatumPocetka, LocalDate DatumZavrsetka) {
        this.id = id;
        this.Aktivan = Aktivan;
        this.trener = trener;
        this.korisnik = korisnik;
        this.DatumPocetka = DatumPocetka;
        this.DatumZavrsetka = DatumZavrsetka;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAktivan() {
        return Aktivan;
    }

    public void setAktivan(int Aktivan) {
        this.Aktivan = Aktivan;
    }

    public Trener getTrener() {
        return trener;
    }

    public void setTrener(Trener trener) {
        this.trener = trener;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    public LocalDate getDatumPocetka() {
        return DatumPocetka;
    }

    public void setDatumPocetka(LocalDate DatumPocetka) {
        this.DatumPocetka = DatumPocetka;
    }

    public LocalDate getDatumZavrsetka() {
        return DatumZavrsetka;
    }

    public void setDatumZavrsetka(LocalDate DatumZavrsetka) {
        this.DatumZavrsetka = DatumZavrsetka;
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
        final Plan other = (Plan) obj;
        return this.id == other.id;
    }

    @Override
    public String vratiNazivTabele() {
        return "Plan";
    }

    @Override
    public String vratiJoin() {
        return " JOIN Trener t ON Plan.idTrenera = t.idTrenera " +
               " JOIN Korisnik k ON Plan.idKorisnika = k.idKorisnika ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Plan p = new Plan();
            p.setId(rs.getInt("idPlan"));
            p.setAktivan(rs.getInt("Aktivan"));
            Trener t = new Trener();
            t.setId(rs.getInt("idTrenera"));
            Korisnik k = new Korisnik();
            k.setId(rs.getInt("idKorisnika"));
            try {
                t.setIme(rs.getString("t.Ime"));
                t.setPrezime(rs.getString("t.Prezime"));
                k.setIme(rs.getString("k.Ime"));
                k.setPrezime(rs.getString("k.Prezime"));
            } catch (SQLException ex) {
                
            }

            p.setTrener(t);
            p.setKorisnik(k);

            Date d1 = rs.getDate("DatumPocetka");
            if (d1 != null) p.setDatumPocetka(d1.toLocalDate());
            Date d2 = rs.getDate("DatumZavrsetka");
            if (d2 != null) p.setDatumZavrsetka(d2.toLocalDate());

            lista.add(p);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return "Aktivan, idTrenera, idKorisnika, DatumPocetka, DatumZavrsetka";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return Aktivan + ", " + trener.getId() + ", " + korisnik.getId() + ", '" + Date.valueOf(DatumPocetka) + "', '" + Date.valueOf(DatumZavrsetka) + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        if (this.id > 0) {
        return " idPlan = " + this.id;
        }

        StringBuilder sb = new StringBuilder();
        if (korisnik != null && korisnik.getId() > 0) {
            sb.append(" idKorisnika = ").append(korisnik.getId());
        }

        if (this.Aktivan == 0) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Aktivan = 0 ");
        }

        if (sb.length() == 0) {
            return " 1=0 "; 
        }

        return sb.toString();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            Trener t = new Trener();
            t.setId(rs.getInt("t.idTrenera"));
            t.setIme(rs.getString("t.Ime"));
            t.setPrezime(rs.getString("t.Prezime"));

            Korisnik k = new Korisnik();
            k.setId(rs.getInt("k.idKorisnika"));
            k.setIme(rs.getString("k.Ime"));
            k.setPrezime(rs.getString("k.Prezime"));

            Plan p = new Plan();
            p.setId(rs.getInt("Plan.idPlan"));
            p.setAktivan(rs.getInt("Plan.Aktivan"));
            p.setTrener(t);
            p.setKorisnik(k);

            Date d1 = rs.getDate("Plan.DatumPocetka");
            if (d1 != null) p.setDatumPocetka(d1.toLocalDate());

            Date d2 = rs.getDate("Plan.DatumZavrsetka");
            if (d2 != null) p.setDatumZavrsetka(d2.toLocalDate());
            
            return p;
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " Aktivan = " + Aktivan + ", idTrenera = " + trener.getId() + ", idKorisnika = " + korisnik.getId() + ", DatumPocetka = '" + Date.valueOf(DatumPocetka) + "', DatumZavrsetka = '" + Date.valueOf(DatumZavrsetka) + "'";
    }

    @Override
    public String vratiUslov() {
        if (this.id > 0) {
        return " idPlan = " + this.id;
        }
        StringBuilder sb = new StringBuilder();
        if (Aktivan == 0 || Aktivan == 1) {
            sb.append(" Plan.Aktivan = ").append(Aktivan);
        }
        if (trener != null && trener.getId() > 0) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Plan.idTrenera = ").append(trener.getId());
        }
        if (korisnik != null && korisnik.getId() > 0) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Plan.idKorisnika = ").append(korisnik.getId());
        }
        if (DatumPocetka != null) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Plan.DatumPocetka = '").append(java.sql.Date.valueOf(DatumPocetka)).append("'");
        }
        if (DatumZavrsetka != null) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Plan.DatumZavrsetka = '").append(java.sql.Date.valueOf(DatumZavrsetka)).append("'");
        }
        return sb.toString();
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, Aktivan, trener, korisnik, DatumPocetka, DatumZavrsetka};
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idPlan", "Aktivan", "idTrenera", "idKorisnika", "DatumPocetka", "DatumZavrsetka"};
    }

    @Override
    public String vratiUslovRB() {
        return "Plan.idPlan = " + id;
    }
}