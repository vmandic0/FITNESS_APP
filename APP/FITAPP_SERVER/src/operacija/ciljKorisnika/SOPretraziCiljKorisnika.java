/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ciljKorisnika;

import domen.ApstraktniDomenskiObjekat;
import domen.CiljKorisnika;
import java.util.ArrayList;
import java.util.List;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOPretraziCiljKorisnika extends SistemskaOperacija {
    private List<CiljKorisnika> lista;

    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        return ado instanceof CiljKorisnika;
    }

    @Override
    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
        try {
            List<ApstraktniDomenskiObjekat> baze = broker.vratiSve(ado);
            lista = new ArrayList<>();
            for (ApstraktniDomenskiObjekat objekat : baze) {
                lista.add((CiljKorisnika) objekat);
            }
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public List<CiljKorisnika> getLista() {
        return lista;
    }
}
