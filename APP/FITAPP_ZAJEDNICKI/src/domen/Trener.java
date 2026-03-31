package domen;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import java.util.Objects;

public class Trener implements Serializable, ApstraktniDomenskiObjekat {

    private int id, GodineIskustva;
    private String Ime, Prezime, Licenca, Email, Password;

    public Trener() {
    }

    public Trener(int id, int GodineIskustva, String Ime, String Prezime, String Licenca, String Email, String Password) {
        this.id = id;
        this.GodineIskustva = GodineIskustva;
        this.Ime = Ime;
        this.Prezime = Prezime;
        this.Licenca = Licenca;
        this.Email = Email;
        this.Password = Password;
    }

    public Trener(String Email, String Password) {
        this.Email = Email;
        this.Password = Password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getGodineIskustva() {
        return GodineIskustva;
    }

    public void setGodineIskustva(int GodineIskustva) {
        this.GodineIskustva = GodineIskustva;
    }

    public String getIme() {
        return Ime;
    }

    public void setIme(String Ime) {
        this.Ime = Ime;
    }

    public String getPrezime() {
        return Prezime;
    }

    public void setPrezime(String Prezime) {
        this.Prezime = Prezime;
    }

    public String getLicenca() {
        return Licenca;
    }

    public void setLicenca(String Licenca) {
        this.Licenca = Licenca;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }
    
    @Override
    public String toString() {
        return Ime + " " + Prezime;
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
        final Trener other = (Trener) obj;
        if (!Objects.equals(this.Email, other.Email)) {
            return false;
        }
        return Objects.equals(this.Password, other.Password);
    }

    @Override
    public String vratiNazivTabele() {
        return "Trener";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Trener t = new Trener();
            t.setId(rs.getInt("idTrenera"));
            t.setIme(rs.getString("Ime"));
            t.setPrezime(rs.getString("Prezime"));
            t.setGodineIskustva(rs.getInt("GodineIskustva"));
            t.setLicenca(rs.getString("Licenca"));
            t.setEmail(rs.getString("Email"));
            t.setPassword(rs.getString("Password"));
            lista.add(t);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return " (Ime, Prezime, GodineIskustva, Licenca, Email, Password) ";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return "'" + Ime + "', '" + Prezime + "', " + GodineIskustva + ", '" + Licenca + "', '" + Email + "', '" + Password + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        return "idTrenera";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            return new Trener(
                    rs.getInt("idTrenera"),
                    rs.getInt("GodineIskustva"),
                    rs.getString("Ime"),
                    rs.getString("Prezime"),
                    rs.getString("Licenca"),
                    rs.getString("Email"),
                    rs.getString("Password")
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " Ime = '" + Ime + "', Prezime = '" + Prezime + "', GodineIskustva = " + GodineIskustva + ", Licenca = '" + Licenca + "', Email = '" + Email + "', Password = '" + Password + "'";
    }

    @Override
    public String vratiUslov() {
        if (Email != null && !Email.isEmpty() && Password != null && !Password.isEmpty()) {
            return " Email = '" + Email + "' AND Password = '" + Password + "'";
        }
        return "";
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, Ime, Prezime, GodineIskustva, Licenca, Email, Password};
    }

    @Override
    public String vratiJoin() {
        return "";
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idTrenera", "Ime", "Prezime", "GodineIskustva", "Licenca", "Email", "Password"};
    }

    @Override
    public String vratiUslovRB() {
        return " idTrenera = " + id;
    }
}