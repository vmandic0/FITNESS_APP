/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bazapodataka;

import domen.ApstraktniDomenskiObjekat;
import java.sql.*;
import java.util.List;
import konfiguracija.Konfiguracija;


/**
 *
 * @author vuk
 */
public class BrokerBP {

    private Connection konekcija;

    public void poveziSe() throws SQLException {
        String url = Konfiguracija.getInstanca().getProperty("url");
        String korisnik = Konfiguracija.getInstanca().getProperty("korisnik");
        String lozinka = Konfiguracija.getInstanca().getProperty("lozinka");

        if (konekcija == null || konekcija.isClosed()) {
            konekcija = DriverManager.getConnection(url, korisnik, lozinka);
            konekcija.setAutoCommit(false);
        }
    }

    public void odveziSe() throws SQLException {
        if (konekcija != null && !konekcija.isClosed()) {
            konekcija.close();
        }
    }

    public void commit() throws SQLException {
        konekcija.commit();
    }

    public void rollback() throws SQLException {
        konekcija.rollback();
    }

    public List<ApstraktniDomenskiObjekat> vratiSve(ApstraktniDomenskiObjekat ado) throws Exception {
        String uslov = ado.vratiUslov();
        String upit = "SELECT * FROM " + ado.vratiNazivTabele();

        if (uslov != null && !uslov.isEmpty()) {
            upit += " WHERE " + uslov;
        }

        Statement st = konekcija.createStatement();
        ResultSet rs = st.executeQuery(upit);
        return ado.vratiListu(rs);
    }

   public List<ApstraktniDomenskiObjekat> vratiSveSaJoinom(ApstraktniDomenskiObjekat ado) throws Exception {
        String uslov = ado.vratiUslov();
        String upit = "SELECT * FROM " + ado.vratiNazivTabele() + " " + ado.vratiJoin();
        if (uslov != null && !uslov.trim().isEmpty()) {
            upit += " WHERE " + uslov;
        }
        System.out.println("IZVRŠAVAM UPIT: " + upit);

        Statement st = konekcija.createStatement();
        ResultSet rs = st.executeQuery(upit);
        return ado.vratiListu(rs);
    }

    public Long dodaj(ApstraktniDomenskiObjekat ado) throws Exception {
        String upit = "INSERT INTO " + ado.vratiNazivTabele() + " (" + ado.vratiKoloneZaInsert() + ") VALUES (" + ado.vratiVrednostiZaInsert() + ")";
        Statement st = konekcija.createStatement();
        st.executeUpdate(upit, Statement.RETURN_GENERATED_KEYS);
        ResultSet rs = st.getGeneratedKeys();
        if (rs.next()) {
            return rs.getLong(1);
        }
        return 0L;
    }

    public boolean izmeni(ApstraktniDomenskiObjekat ado) throws Exception {
        String upit = "UPDATE " + ado.vratiNazivTabele() + " SET " + ado.vratiVrednostiZaUpdate() + " WHERE " + ado.vratiUslov();
        PreparedStatement ps = konekcija.prepareStatement(upit);
        int rezultat = ps.executeUpdate();
        return rezultat > 0;
    }

    public boolean obrisi(ApstraktniDomenskiObjekat ado) throws Exception {
        String upit = "DELETE FROM " + ado.vratiNazivTabele() + " WHERE " + ado.vratiGenerisaniKljuc();
        PreparedStatement ps = konekcija.prepareStatement(upit);
        int rezultat = ps.executeUpdate();
        return rezultat > 0;
    }

    public ApstraktniDomenskiObjekat vratiJedan(ApstraktniDomenskiObjekat ado) throws Exception {
        String upit = "SELECT * FROM " + ado.vratiNazivTabele() + " " + ado.vratiJoin() + " " + ado.vratiUslovRB();
        Statement st = konekcija.createStatement();
        ResultSet rs = st.executeQuery(upit);
        return ado.vratiObjekat(rs);
    }
}