/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kokntroler;

import domen.Trener;
import java.util.List;
import komunikacija.*;

/**
 *
 * @author vuk
 */
public class TrenerKontroler extends KlijentKontroler {
    private static TrenerKontroler instanca;

    private TrenerKontroler() {
    }
    
    public static TrenerKontroler getInstanca(){
        if(instanca==null) return new TrenerKontroler();
        return instanca;               
    }

    public Trener prijaviTrenera(Trener tr) throws Exception {
        return (Trener) posaljiZahtev(Operacija.PrijaviSe, tr);
    }
    public List<Trener> ucitajSveTrenera() throws Exception {
        return (List<Trener>) posaljiZahtev(Operacija.PretraziTrenera, null);
    }
}
