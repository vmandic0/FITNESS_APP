package niti;

import domen.*;
import java.net.*;
import java.util.List;
import komunikacija.*;
import kontroler.Kontroler;

public class ObradaKlijenta extends Thread {

    private Socket s;
    private Primalac primalac;
    private Posiljalac posiljalac;
    private boolean kraj = false;

    public ObradaKlijenta(Socket s) {
        this.s = s;
        this.primalac = new Primalac(s);
        this.posiljalac = new Posiljalac(s);
    }

    @Override
    public void run() {
        while (!kraj && !s.isClosed()) {
            try {
                Zahtev zahtev = (Zahtev) primalac.primi();
                Odgovor odgovor = new Odgovor();

                switch (zahtev.getOperacija()) {
                    case PrijaviSe:
                        try {
                            Trener tr = (Trener) zahtev.getArgument();
                            tr = Kontroler.getInstanca().prijava(tr);
                            odgovor.setRezultat(tr);
                        } catch (Exception e) {
                            odgovor.setIzuzetak(e);
                        }
                        break;
                        case KreirajPlan:
                            try {
                                Plan p = (Plan) zahtev.getArgument();
                                boolean uspeh = Kontroler.getInstanca().zapamtiPlan(p);
                                odgovor.setRezultat(uspeh);
                            } catch (Exception e) {
                                odgovor.setIzuzetak(e);
                            }
                            break;

                        case PretraziKorisnika:
                            try {
                                Korisnik k = (Korisnik) zahtev.getArgument();
                                if(k == null){
                                    List<Korisnik> lista = Kontroler.getInstanca().ucitajSveKorisnike();
                                    odgovor.setRezultat(lista);
                                }
                                else {
                                    List<Korisnik> filtriranaLista = Kontroler.getInstanca().ucitajSveKorisnike(k);
                                    odgovor.setRezultat(filtriranaLista);
                                }
                            } catch (Exception e) {
                                odgovor.setIzuzetak(e);
                            }
                            break;
                            case PretraziTrenera:
                                try {
                                    Trener t = (Trener) zahtev.getArgument();
                                    if(t == null){
                                        List<Trener> lista = Kontroler.getInstanca().ucitajSveTrenere();
                                        odgovor.setRezultat(lista);
                                    }
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                }
                                break;
                            case PretraziPlan:
                                try {
                                    Plan p = (Plan) zahtev.getArgument();
                                    if(p == null){
                                        p = new Plan();
                                    }
                                    else{
                                    List<Plan> lista = Kontroler.getInstanca().pretraziPlanove(p);
                                    odgovor.setRezultat(lista);
                                    }
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                }
                                break;
                            case PromeniPlan:
                                try {
                                    Plan p = (Plan) zahtev.getArgument();
                                    boolean uspeh = Kontroler.getInstanca().izmeniPlan(p);
                                    odgovor.setRezultat(uspeh);
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                } 
                                break;
                            case PretraziCiljKorisnika:
                                try {
                                    odgovor.setRezultat(Kontroler.getInstanca().ucitajCiljeve());
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                }
                                break;

                            case KreirajKorisnika:
                                 try {
                                   Korisnik k = (Korisnik) zahtev.getArgument();
                                    odgovor.setRezultat(Kontroler.getInstanca().zapamtiKorisnika(k));
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                } 
                                break;
                            case PromeniKorisnika:
                                try {
                                   Korisnik kIzmena = (Korisnik) zahtev.getArgument();
                                   odgovor.setRezultat(Kontroler.getInstanca().izmeniKorisnika(kIzmena));
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                } 
                                break;
                            case ObrisiKorisnika:
                                 try {
                                   Korisnik obrisi = (Korisnik) zahtev.getArgument();
                                   odgovor.setRezultat(Kontroler.getInstanca().obrisiKorisnika(obrisi));
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                } 
                                break;
                            case PretraziSesijuTreninga:
                                try {
                                    List<SesijaTreninga> lista = Kontroler.getInstanca().pretraziSesije();
                                    odgovor.setRezultat(lista);
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                }
                                break;
                            case UbaciPlanTreninga: 
                                try {
                                    PlanTreninga pt = (PlanTreninga) zahtev.getArgument();
                                    boolean uspeh = Kontroler.getInstanca().ubaciPlanTreninga(pt);
                                    odgovor.setRezultat(uspeh);
                                } catch (Exception e) {
                                    odgovor.setIzuzetak(e);
                                }
                                break;
                }
                posiljalac.posalji(odgovor);

            } catch (Exception e) {
                System.out.println("Klijent je prekinuo vezu. Gasim nit.");
                kraj = true;
                break;
            }
        }
        zaustaviNit();
    }

    public void zaustaviNit() {
        kraj = true;
        try {
            if (s != null && !s.isClosed()) {
                s.close();
            }
        } catch (Exception e) {
        }
    }
}