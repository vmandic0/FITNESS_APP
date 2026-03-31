/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.trener;

import domen.ApstraktniDomenskiObjekat;
import domen.Trener;
import java.util.List;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOPrijaviSe extends SistemskaOperacija {
    
    private Trener tr = null;

    public Trener getTr() {
        return tr;
    }
    
    
    
    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
        if(ado instanceof Trener){
            return true;
        }
        return false;
    }

    @Override
    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
        try {
            Trener prijavljen = (Trener) ado;
            List<ApstraktniDomenskiObjekat> listaTrenera = broker.vratiSve(ado);
            for(ApstraktniDomenskiObjekat a : listaTrenera){
                Trener t = (Trener) a;
                if((t.getEmail() == null ? prijavljen.getEmail() == null : t.getEmail().equals(prijavljen.getEmail())) && 
                (t.getPassword() == null ? prijavljen.getPassword() == null : t.getPassword().equals(prijavljen.getPassword()))){
                    tr = t;
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
}
