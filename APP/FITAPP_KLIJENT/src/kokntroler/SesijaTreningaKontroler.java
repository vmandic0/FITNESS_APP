/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kokntroler;

import domen.*;
import java.util.List;
import komunikacija.Operacija;

/**
 *
 * @author vuk
 */
public class SesijaTreningaKontroler extends KlijentKontroler{
    private static SesijaTreningaKontroler instanca;

    private SesijaTreningaKontroler() {
    }
    
    public static SesijaTreningaKontroler getInstanca(){
        if(instanca==null) return new SesijaTreningaKontroler();
        return instanca;               
    }

    public List<SesijaTreninga> ucitajSveSesije() throws Exception {
       return (List<SesijaTreninga>) posaljiZahtev(Operacija.PretraziSesijuTreninga, null);
    }

    
}
