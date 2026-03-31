package domen;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author vuk
 */
public class PlanTreninga implements Serializable, ApstraktniDomenskiObjekat {

    private int id;
    private Plan plan;
    private SesijaTreninga sesijaTreninga;
    private String Naziv;

    public PlanTreninga() {
    }

    public PlanTreninga(int id, Plan plan, SesijaTreninga sesijaTreninga, String Naziv) {
        this.id = id;
        this.plan = plan;
        this.sesijaTreninga = sesijaTreninga;
        this.Naziv = Naziv;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public SesijaTreninga getSesijaTreninga() {
        return sesijaTreninga;
    }

    public void setSesijaTreninga(SesijaTreninga sesijaTreninga) {
        this.sesijaTreninga = sesijaTreninga;
    }

    public String getNaziv() {
        return Naziv;
    }

    public void setNaziv(String Naziv) {
        this.Naziv = Naziv;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final PlanTreninga other = (PlanTreninga) obj;
        return this.id == other.id;
    }

    @Override
    public String vratiNazivTabele() {
        return "PlanTreninga";
    }

    @Override
    public String vratiJoin() {
        return " JOIN Plan p ON PlanTreninga.idPlan = p.idPlan "
             + " JOIN SesijaTreninga s ON PlanTreninga.idSesijaTreninga = s.idSesijaTreninga ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Plan p = new Plan();
            p.setId(rs.getInt("idPlan"));

            SesijaTreninga s = new SesijaTreninga();
            s.setId(rs.getInt("idSesijaTreninga"));
            s.setNaziv(rs.getString("Naziv"));

            PlanTreninga pt = new PlanTreninga();
            pt.setId(rs.getInt("idPlanTreninga"));
            pt.setPlan(p);
            pt.setSesijaTreninga(s);
            pt.setNaziv(rs.getString("Naziv"));
            
            lista.add(pt);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return "idPlan, idSesijaTreninga, Naziv";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return plan.getId() + ", " + sesijaTreninga.getId() + ", '" + Naziv + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        return "idPlanTreninga";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
             Plan p = new Plan();
             p.setId(rs.getInt("p.idPlan"));

             SesijaTreninga s = new SesijaTreninga();
             s.setId(rs.getInt("s.idSesijaTreninga"));
             s.setNaziv(rs.getString("s.Naziv"));

            return new PlanTreninga(
                    rs.getInt("PlanTreninga.idPlanTreninga"),
                    p,
                    s,
                    rs.getString("PlanTreninga.Naziv")
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " idPlan = " + plan.getId() + ", idSesijaTreninga = " + sesijaTreninga.getId() + ", Naziv = '" + Naziv + "'";
    }

    @Override
    public String vratiUslov() {
        return "";
    }
    
    @Override
    public String vratiUslovRB() {
        return " idPlanTreninga = " + id;
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, plan, sesijaTreninga, Naziv};
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idPlanTreninga", "idPlan", "idSesijaTreninga", "Naziv"};
    }
}