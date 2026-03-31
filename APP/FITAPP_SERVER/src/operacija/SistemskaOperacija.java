/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;

import bazapodataka.BrokerBP;
import domen.ApstraktniDomenskiObjekat;


/**
 *
 * @author vuk
 */
public abstract class SistemskaOperacija {
    protected BrokerBP broker = new BrokerBP();
    
    public boolean izvrsiSO(ApstraktniDomenskiObjekat ado) throws Exception{
        try{
            boolean uspelo=false;
            broker.poveziSe();
            if(proveriOgranicenja(ado) && izvrsi(ado)){
                uspelo=true;
            }
            if(uspelo){
                broker.commit();
            }
            return uspelo;
        }catch(Exception e){
             
            e.printStackTrace();
            broker.rollback();
        }finally{
            broker.odveziSe();
        }
        return false;
    }
    
    abstract public boolean proveriOgranicenja(ApstraktniDomenskiObjekat ado);

    abstract  public boolean izvrsi(ApstraktniDomenskiObjekat ado);
}
