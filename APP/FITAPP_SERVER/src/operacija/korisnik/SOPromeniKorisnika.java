/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.korisnik;

import domen.ApstraktniDomenskiObjekat;
import domen.Korisnik;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOPromeniKorisnika extends SistemskaOperacija {
    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        if (!(ado instanceof Korisnik)) {
            return false;
        }
        Korisnik k = (Korisnik) ado;
        if (k.getIme() == null || k.getIme().isEmpty()) return false;
        if (k.getPrezime() == null || k.getPrezime().isEmpty()) return false;
        if (k.getTezina() <= 0 || k.getTezina() >= 300) return false;
        if (k.getVisina() <= 0 || k.getVisina() >= 250) return false;
        if (k.getCiljKorisnika() == null) return false;

        return true;
    }

    @Override
    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
       try {
            return broker.izmeni(ado);
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
