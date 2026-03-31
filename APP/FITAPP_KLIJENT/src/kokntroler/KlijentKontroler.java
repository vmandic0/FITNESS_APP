/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kokntroler;

import java.net.Socket;
import komunikacija.*;

/**
 *
 * @author vuk
 */
public class KlijentKontroler {
    private Socket s;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private int PORT = 9000;

    public KlijentKontroler() {
        try {
            s = new Socket("localhost", PORT);
            
            posiljalac = new Posiljalac(s);
            primalac = new Primalac(s);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
    }
    
    protected Object posaljiZahtev(Operacija operacija, Object argument) throws Exception{
        posiljalac.posalji(new Zahtev(operacija, argument));
        Odgovor odg = (Odgovor)primalac.primi();
        
        if(odg.getIzuzetak() != null){
            throw odg.getIzuzetak();
        }
        
        return odg.getRezultat();
    }
    
    
}
