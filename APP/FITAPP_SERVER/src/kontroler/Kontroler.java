/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import operacija.planTreninga.SOUbaciPlanTreninga;
import bazapodataka.BrokerBP;
import domen.*;
import java.util.List;
import operacija.*;
import operacija.ciljKorisnika.SOPretraziCiljKorisnika;
import operacija.korisnik.*;
import operacija.plan.*;
import operacija.sesijaTreninga.SOPretraziSesijuTreninga;
import operacija.trener.*;

/**
 *
 * @author vuk
 */
public class Kontroler {
    private static Kontroler instanca;
    private BrokerBP broker;

    private Kontroler() {
        broker = new BrokerBP();
    }

    public static Kontroler getInstanca() {
        if (instanca == null) instanca = new Kontroler();
        return instanca;
    }

    public Trener prijava(Trener tr) throws Exception {
        SOPrijaviSe prijaviSe = new SOPrijaviSe();
        prijaviSe.izvrsiSO(tr);
        return prijaviSe.getTr();
    }
    
    public boolean zapamtiPlan(Plan p) throws Exception {
        SOKreirajPlan so = new SOKreirajPlan();
        return so.izvrsiSO(p);
    }

    public List<Korisnik> ucitajSveKorisnike() throws Exception {
        SOPretraziKorisnike so = new SOPretraziKorisnike();
        so.izvrsiSO(new Korisnik());
        return so.getLista();
    }
    public List<Korisnik> ucitajSveKorisnike(Korisnik k) throws Exception {
        SOPretraziKorisnike so = new SOPretraziKorisnike();
        so.izvrsiSO(k); 
        return so.getLista();
    }
    public List<Trener> ucitajSveTrenere() throws Exception {
        SOPretraziTrenera so = new SOPretraziTrenera();
        so.izvrsiSO(new Trener());
        return so.getLista();
    }
    public List<Plan> pretraziPlanove(Plan p) throws Exception {
        SOPretraziPlan so = new SOPretraziPlan();
        so.izvrsiSO(p);
        return so.getLista();
    }
    public boolean izmeniPlan(Plan p) throws Exception {
        SOPromeniPlan so = new SOPromeniPlan();
        so.izvrsiSO(p); 
        return true; 
    }
    public List<CiljKorisnika> ucitajCiljeve() throws Exception {
        SOPretraziCiljKorisnika so = new SOPretraziCiljKorisnika();
        so.izvrsiSO(new CiljKorisnika());
        return so.getLista();
    }

    public boolean zapamtiKorisnika(Korisnik k) throws Exception {
        SOKreirajKorisnika so = new SOKreirajKorisnika();
        return so.izvrsiSO(k);
    }
    public boolean izmeniKorisnika(Korisnik k) throws Exception {
        SOPromeniKorisnika so = new SOPromeniKorisnika();
        return so.izvrsiSO(k);
    }
     public boolean obrisiKorisnika(Korisnik k) throws Exception {
         SOObrisiKorisnika so = new SOObrisiKorisnika();
        return so.izvrsiSO(k);
    }
    public List<SesijaTreninga> pretraziSesije() throws Exception {
        SOPretraziSesijuTreninga so = new SOPretraziSesijuTreninga();
        so.izvrsiSO(new SesijaTreninga());
        return so.getLista();
    }
    public boolean ubaciPlanTreninga(PlanTreninga pt) throws Exception {
        SOUbaciPlanTreninga so = new SOUbaciPlanTreninga();
        return so.izvrsiSO(pt); 
    }
    
}
