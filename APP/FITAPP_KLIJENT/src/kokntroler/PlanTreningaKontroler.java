/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kokntroler;

import domen.PlanTreninga;
import komunikacija.Operacija;

/**
 *
 * @author vuk
 */
public class PlanTreningaKontroler extends KlijentKontroler {
    private static PlanTreningaKontroler instanca;

    private PlanTreningaKontroler() {
    }
    
    public static PlanTreningaKontroler getInstanca(){
        if(instanca==null) return new PlanTreningaKontroler();
        return instanca;               
    }

    public boolean ubaciPlanTreninga(PlanTreninga pt) throws Exception {
        return (boolean) posaljiZahtev(Operacija.UbaciPlanTreninga, pt);
    }
}
