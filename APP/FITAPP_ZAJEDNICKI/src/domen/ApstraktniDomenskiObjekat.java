/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author vuk
 */
public interface ApstraktniDomenskiObjekat extends Serializable {
    
    public String vratiNazivTabele();

    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception;

    public String vratiKoloneZaInsert();

    public String vratiVrednostiZaInsert();

    public String vratiGenerisaniKljuc();

    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception;

    public String vratiVrednostiZaUpdate();

    public String vratiUslov();
    
    public Object[] vratiNizObjekata();
    
    public String vratiJoin();

    public String[] vratiNaziveKolona();
    
    public String vratiUslovRB();
}
