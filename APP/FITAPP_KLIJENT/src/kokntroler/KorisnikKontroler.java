/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kokntroler;

import domen.CiljKorisnika;
import domen.Korisnik;
import java.util.List;
import komunikacija.Operacija;

/**
 *
 * @author vuk
 */
public class KorisnikKontroler extends KlijentKontroler {
    private static KorisnikKontroler instanca;

    private KorisnikKontroler() {
    }
    
    public static KorisnikKontroler getInstanca(){
        if(instanca==null) return new KorisnikKontroler();
        return instanca;               
    }
    
     public List<Korisnik> ucitajSveKorisnike() throws Exception {
        return (List<Korisnik>) posaljiZahtev(Operacija.PretraziKorisnika, null);
    }
    
    public List<CiljKorisnika> ucitajCiljeve() throws Exception {
        return (List<CiljKorisnika>) posaljiZahtev(Operacija.PretraziCiljKorisnika, new CiljKorisnika());
    }
    public boolean zapamtiKorisnika(Korisnik k) throws Exception {
        return (boolean) posaljiZahtev(Operacija.KreirajKorisnika, k);
    }
    public boolean izmeniKorisnika(Korisnik k) throws Exception {
        return (boolean) posaljiZahtev(Operacija.PromeniKorisnika, k);
    }
    public List<Korisnik> pretraziKorisnike(Korisnik k) throws Exception {
        return (List<Korisnik>) posaljiZahtev(Operacija.PretraziKorisnika, k);
    }
    public boolean obrisiKorisnika(Korisnik k) throws Exception {
        return (boolean) posaljiZahtev(Operacija.ObrisiKorisnika, k);
    }
}
