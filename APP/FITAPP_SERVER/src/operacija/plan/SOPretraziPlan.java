/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.plan;

import domen.ApstraktniDomenskiObjekat;
import domen.Plan;
import java.util.ArrayList;
import java.util.List;
import operacija.SistemskaOperacija;

/**
 *
 * @author vuk
 */
public class SOPretraziPlan extends SistemskaOperacija {
    
    private List<Plan> lista = new ArrayList<>();

    @Override
    public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado) {
      return ado instanceof Plan;
    }

    @Override
    public boolean izvrsi(ApstraktniDomenskiObjekat ado) {
        try {
            List<ApstraktniDomenskiObjekat> rezultati = broker.vratiSveSaJoinom(ado);
            lista = new ArrayList<>();
            for (ApstraktniDomenskiObjekat obj : rezultati) {
                lista.add((Plan) obj);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
        
    }
    
    public List<Plan> getLista() {
        return lista;
    }
    
}
