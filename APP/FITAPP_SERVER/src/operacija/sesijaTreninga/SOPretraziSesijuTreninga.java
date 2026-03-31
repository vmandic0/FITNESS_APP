/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.sesijaTreninga;

import domen.*;
import java.util.List;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOPretraziSesijuTreninga extends SistemskaOperacija {
    private List<SesijaTreninga> lista;

    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        return ado instanceof SesijaTreninga;
    }

    @Override
    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
        try {
            List<ApstraktniDomenskiObjekat> rez = broker.vratiSve(new SesijaTreninga());
            lista = (List<SesijaTreninga>)(List<?>) rez;
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public List<SesijaTreninga> getLista() {
        return lista;
    }
}
