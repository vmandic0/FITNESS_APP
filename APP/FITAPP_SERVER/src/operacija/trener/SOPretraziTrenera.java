/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.trener;

import domen.ApstraktniDomenskiObjekat;
import domen.Trener;
import java.util.ArrayList;
import java.util.List;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOPretraziTrenera extends SistemskaOperacija {

    private List<Trener> lista;

    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        return ado instanceof Trener;
    }

    @Override
    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
        try {
            
            List<ApstraktniDomenskiObjekat> rezultati = broker.vratiSve(new Trener());
            lista = new ArrayList<>();
            for (ApstraktniDomenskiObjekat obj : rezultati) {
                lista.add((Trener) obj);
            }
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public List<Trener> getLista() {
        return lista;
    }
    
}
