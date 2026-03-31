/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.plan;

import domen.ApstraktniDomenskiObjekat;
import domen.Plan;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOPromeniPlan extends SistemskaOperacija {

    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
      if (!(ado instanceof Plan)) {
            return false;
        }

        Plan p = (Plan) ado;

        
        if (p.getDatumPocetka()== null || p.getDatumZavrsetka()== null) {
            return false;
        }

        if (!p.getDatumZavrsetka().isAfter(p.getDatumPocetka())) {
            return false;
        }
        if (p.getAktivan() == 1) {
        try {
            List<ApstraktniDomenskiObjekat> svi = broker.vratiSve(new Plan());
            for (ApstraktniDomenskiObjekat obj : svi) {
                Plan postojeci = (Plan) obj;
                if (postojeci.getId() != p.getId() && 
                    postojeci.getKorisnik().getId() == p.getKorisnik().getId() && 
                    postojeci.getAktivan() == 1) {
                    return false; 
                }
            }
        } catch (Exception ex) {
            return false;
        }
    }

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
