/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package operacija.korisnik;

import domen.ApstraktniDomenskiObjekat;
import domen.Korisnik;
import domen.Plan;
import domen.PlanTreninga;
import java.util.ArrayList;
import java.util.List;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOObrisiKorisnika extends SistemskaOperacija {

    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        Korisnik k = (Korisnik) ado;
        try {
            Plan pomocniPlan = new Plan();
            pomocniPlan.setKorisnik(k);
            pomocniPlan.setAktivan(1); 

            List<ApstraktniDomenskiObjekat> aktivni = broker.vratiSve(pomocniPlan);

            if (aktivni != null && !aktivni.isEmpty()) {
                return false; 
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
        return true;
    }

    @Override
    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
        Korisnik k = (Korisnik) ado;
        try {
            List<ApstraktniDomenskiObjekat> sviPlanovi = broker.vratiSve(new Plan());
            List<Plan> planoviZaBrisanje = new ArrayList<>();
            System.out.println("--- PROVERA ZA KORISNIKA: " + k.getIme() + " (ID: " + k.getId() + ") ---");
            for (ApstraktniDomenskiObjekat obj : sviPlanovi) {
                Plan p = (Plan) obj;
                System.out.println("Plan ID: " + p.getId() + " | KorisnikID: " + p.getKorisnik().getId() 
                        + " | Aktivan: " + p.getAktivan());

                if (p.getKorisnik().getId() == k.getId() && p.getAktivan() == 0) {
                    planoviZaBrisanje.add(p);
                    System.out.println(">>> DODATO ZA BRISANJE: ID " + p.getId());
                }
            }

            for (Plan pZaBrisanje : planoviZaBrisanje) {
                PlanTreninga ptPomocni = new PlanTreninga();
                ptPomocni.setPlan(pZaBrisanje); 
                broker.obrisi(ptPomocni);
                broker.obrisi(pZaBrisanje);
            }

            

            System.out.println("ZAVRŠIO BRISANJE PLANOVA. KORISNIKA NISAM DIRAO.");
            return broker.obrisi(k); 

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }   
    }
}
