package operacija.plan;

import domen.*;
import java.time.LocalDate;
import java.util.List;
import operacija.SistemskaOperacija;

public class SOKreirajPlan extends SistemskaOperacija {

    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        if (!(ado instanceof Plan)) {
            return false;
        }

        Plan p = (Plan) ado;

        
        if (p.getDatumPocetka()== null || p.getDatumZavrsetka()== null) {
            return false;
        }

        if (p.getDatumPocetka().isBefore(LocalDate.now())) {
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
                    if (postojeci.getKorisnik().getId() == p.getKorisnik().getId() && postojeci.getAktivan() == 1) {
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
            Long id = broker.dodaj(ado);
            return id > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
}