/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.planTreninga;

import domen.*;
import java.util.List;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOUbaciPlanTreninga extends SistemskaOperacija {
    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        return ado instanceof PlanTreninga;
    }


    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
       try {
            PlanTreninga noviPT = (PlanTreninga) ado;
            List<ApstraktniDomenskiObjekat> listaIzBaze = broker.vratiSve(new PlanTreninga());
            for (ApstraktniDomenskiObjekat dzo : listaIzBaze) {
                PlanTreninga postojeci = (PlanTreninga) dzo;
                if (postojeci.getPlan().getId() == noviPT.getPlan().getId() && 
                    postojeci.getNaziv().equalsIgnoreCase(noviPT.getNaziv().trim())) {
                    System.out.println("GRESKA: Vec postoji trening sa nazivom '" + noviPT.getNaziv() + "' u ovom planu!");
                    return false; 
                }
            }
            broker.dodaj(noviPT);
            return true;
            
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
