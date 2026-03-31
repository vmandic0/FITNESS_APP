/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.korisnik;

import domen.*;
import java.util.ArrayList;
import java.util.List;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOPretraziKorisnike extends SistemskaOperacija {
    private List<Korisnik> lista;

    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        return ado instanceof Korisnik;
    }

    @Override
    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
        lista = new ArrayList<>();
        try {
            List<ApstraktniDomenskiObjekat> rezultati = broker.vratiSveSaJoinom(ado);
            for (ApstraktniDomenskiObjekat obj : rezultati) {
                lista.add((Korisnik) obj);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Korisnik> getLista() {
        return lista;
    }
}
