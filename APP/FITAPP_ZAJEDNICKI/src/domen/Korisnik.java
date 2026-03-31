package domen;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import java.util.Objects;

public class Korisnik implements Serializable, ApstraktniDomenskiObjekat {

    private int id, Visina;
    private CiljKorisnika ciljKorisnika;
    private String Ime, Prezime, Email, Password;
    private double Tezina, BMI;
    private LocalDate DatumRodjenja;

    public Korisnik() {
    }

    public Korisnik(int id, int Visina, CiljKorisnika ciljKorisnika, String Ime, String Prezime, String Email, String Password, double Tezina, double BMI, LocalDate DatumRodjenja) {
        this.id = id;
        this.Visina = Visina;
        this.ciljKorisnika = ciljKorisnika;
        this.Ime = Ime;
        this.Prezime = Prezime;
        this.Email = Email;
        this.Password = Password;
        this.Tezina = Tezina;
        this.BMI = BMI;
        this.DatumRodjenja = DatumRodjenja;
    }

    public Korisnik(String Email, String Password) {
        this.Email = Email;
        this.Password = Password;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getVisina() { return Visina; }
    public void setVisina(int Visina) { this.Visina = Visina; }
    public CiljKorisnika getCiljKorisnika() { return ciljKorisnika; }
    public void setCiljKorisnika(CiljKorisnika ciljKorisnika) { this.ciljKorisnika = ciljKorisnika; }
    public String getIme() { return Ime; }
    public void setIme(String Ime) { this.Ime = Ime; }
    public String getPrezime() { return Prezime; }
    public void setPrezime(String Prezime) { this.Prezime = Prezime; }
    public double getTezina() { return Tezina; }
    public void setTezina(double Tezina) { this.Tezina = Tezina; }
    public double getBMI() { return BMI; }
    public void setBMI(double BMI) { this.BMI = BMI; }
    public LocalDate getDatumRodjenja() { return DatumRodjenja; }
    public void setDatumRodjenja(LocalDate DatumRodjenja) { this.DatumRodjenja = DatumRodjenja; }
    public String getEmail() { return Email; }
    public void setEmail(String Email) { this.Email = Email; }
    public String getPassword() { return Password; }
    public void setPassword(String Password) { this.Password = Password; }

    @Override
    public int hashCode() { return 3; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final Korisnik other = (Korisnik) obj;
        return Objects.equals(this.Email, other.Email) && Objects.equals(this.Password, other.Password);
    }

    @Override
    public String toString() { return Ime + " " + Prezime; }

    @Override
    public String vratiNazivTabele() { return "Korisnik"; }

    @Override
    public String vratiJoin() {
        return " JOIN CiljKorisnika ck ON Korisnik.idCiljKorisnika = ck.idCiljKorisnika ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            CiljKorisnika ck = new CiljKorisnika();
            ck.setId(rs.getInt("idCiljKorisnika"));
            ck.setNazivCilja(rs.getString("NazivCilja"));

            Korisnik k = new Korisnik();
            k.setId(rs.getInt("idKorisnika"));
            k.setIme(rs.getString("Ime"));
            k.setPrezime(rs.getString("Prezime"));
            k.setTezina(rs.getDouble("Tezina"));
            k.setVisina(rs.getInt("Visina"));
            k.setBMI(rs.getDouble("BMI"));
            k.setDatumRodjenja(rs.getDate("DatumRodjenja").toLocalDate());
            k.setCiljKorisnika(ck);
            k.setEmail(rs.getString("Email"));
            k.setPassword(rs.getString("Password"));
            lista.add(k);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return "Ime, Prezime, Tezina, Visina, BMI, DatumRodjenja, idCiljKorisnika, Email, Password";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return "'" + Ime + "', '" + Prezime + "', " + Tezina + ", " + Visina + ", " + BMI + ", '" + Date.valueOf(DatumRodjenja) + "', " + ciljKorisnika.getId() + ", '" + Email + "', '" + Password + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() { 
        return "idKorisnika = " + id; 
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            CiljKorisnika ck = new CiljKorisnika();
            ck.setId(rs.getInt("idCiljKorisnika"));
            ck.setNazivCilja(rs.getString("NazivCilja"));

            return new Korisnik(
                    rs.getInt("idKorisnika"),
                    rs.getInt("Visina"),
                    ck,
                    rs.getString("Ime"),
                    rs.getString("Prezime"),
                    rs.getString("Email"),
                    rs.getString("Password"),
                    rs.getDouble("Tezina"),
                    rs.getDouble("BMI"),
                    rs.getDate("DatumRodjenja").toLocalDate()
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " Ime = '" + Ime + "', Prezime = '" + Prezime + "', Tezina = " + Tezina + ", Visina = " + Visina + ", BMI = " + BMI + ", DatumRodjenja = '" + Date.valueOf(DatumRodjenja) + "', idCiljKorisnika = " + ciljKorisnika.getId() + ", Email = '" + Email + "', Password = '" + Password + "'";
    }

    @Override
    public String vratiUslov() {
        if (Email != null && !Email.isEmpty() && Password != null && !Password.isEmpty()) {
            return " Email = '" + Email + "' AND Password = '" + Password + "'";
        }

        StringBuilder sb = new StringBuilder();
        if (Ime != null && !Ime.isEmpty()) {
            sb.append(" Ime LIKE '%").append(Ime).append("%'");
        }
        if (Prezime != null && !Prezime.isEmpty()) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Prezime LIKE '%").append(Prezime).append("%'");
        }
        if (Email != null && !Email.isEmpty()) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Email LIKE '%").append(Email).append("%'");
        }
        if (Password != null && !Password.isEmpty()) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Password = '").append(Password).append("'");
        }
        if (Visina > 0) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Visina = ").append(Visina);
        }
        if (Tezina > 0) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Tezina = ").append(Tezina);
        }
        if (BMI > 0) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" BMI = ").append(BMI);
        }
        if (ciljKorisnika != null && ciljKorisnika.getId() > 0) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" Korisnik.idCiljKorisnika = ").append(ciljKorisnika.getId());
        }
        if (DatumRodjenja != null) {
            if (sb.length() > 0) sb.append(" AND ");
            sb.append(" DatumRodjenja = '").append(java.sql.Date.valueOf(DatumRodjenja)).append("'");
        }
        return sb.toString();
    }
    
    @Override
    public String vratiUslovRB() { 
        return " idKorisnika = " + id; 
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, Ime, Prezime, Tezina, Visina, BMI, DatumRodjenja, ciljKorisnika, Email, Password};
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idKorisnika", "Ime", "Prezime", "Tezina", "Visina", "BMI", "DatumRodjenja", "idCiljKorisnika", "Email", "Password"};
    }
}