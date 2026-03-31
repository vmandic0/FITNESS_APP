/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kokntroler;

import domen.*;
import java.util.List;
import komunikacija.*;

/**
 *
 * @author vuk
 */
public class PlanKontroler extends KlijentKontroler{
    private static PlanKontroler instanca;

    private PlanKontroler() {
    }
    
    public static PlanKontroler getInstanca(){
        if(instanca==null) return new PlanKontroler();
        return instanca;               
    }
    
    public boolean zapamtiPlan(Plan p) throws Exception {
        return (boolean) posaljiZahtev(Operacija.KreirajPlan, p);
    }
    
    public List<Plan> pretraziPlanove(Plan p) throws Exception {
        return (List<Plan>) posaljiZahtev(Operacija.PretraziPlan, p);
    }
    public boolean izmeniPlan(Plan p) throws Exception {
        return (boolean) posaljiZahtev(Operacija.PromeniPlan, p);
    }
}
