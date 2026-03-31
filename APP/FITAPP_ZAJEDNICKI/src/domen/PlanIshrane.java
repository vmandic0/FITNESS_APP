package domen;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class PlanIshrane implements Serializable, ApstraktniDomenskiObjekat {

    private int id;
    private Plan plan;
    private PlanTreninga planTreninga;
    private DnevneKalorije dnevneKalorije;
    private String Naziv, ListaDozvoljenihObroka;

    public PlanIshrane() {
    }

    public PlanIshrane(int id, Plan plan, PlanTreninga planTreninga, DnevneKalorije dnevneKalorije, String Naziv, String ListaDozvoljenihObroka) {
        this.id = id;
        this.plan = plan;
        this.planTreninga = planTreninga;
        this.dnevneKalorije = dnevneKalorije;
        this.Naziv = Naziv;
        this.ListaDozvoljenihObroka = ListaDozvoljenihObroka;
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

    public PlanTreninga getPlanTreninga() {
        return planTreninga;
    }

    public void setPlanTreninga(PlanTreninga planTreninga) {
        this.planTreninga = planTreninga;
    }

    public DnevneKalorije getDnevneKalorije() {
        return dnevneKalorije;
    }

    public void setDnevneKalorije(DnevneKalorije dnevneKalorije) {
        this.dnevneKalorije = dnevneKalorije;
    }

    public String getNaziv() {
        return Naziv;
    }

    public void setNaziv(String Naziv) {
        this.Naziv = Naziv;
    }

    public String getListaDozvoljenihObroka() {
        return ListaDozvoljenihObroka;
    }

    public void setListaDozvoljenihObroka(String ListaDozvoljenihObroka) {
        this.ListaDozvoljenihObroka = ListaDozvoljenihObroka;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        final PlanIshrane other = (PlanIshrane) obj;
        return this.id == other.id;
    }

    @Override
    public String vratiNazivTabele() {
        return "PlanIshrane";
    }

    @Override
    public String vratiJoin() {
        return " JOIN Plan p ON PlanIshrane.idPlan = p.idPlan "
             + " JOIN PlanTreninga pt ON PlanIshrane.idPlanTreninga = pt.idPlanTreninga "
             + " JOIN DnevneKalorije dk ON PlanIshrane.idDnevneKalorije = dk.idDnevneKalorije ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Plan p = new Plan();
            p.setId(rs.getInt("p.idPlan"));

            PlanTreninga pt = new PlanTreninga();
            pt.setId(rs.getInt("pt.idPlanTreninga"));
            
            DnevneKalorije dk = new DnevneKalorije();
            dk.setId(rs.getInt("dk.idDnevneKalorije"));

            PlanIshrane pi = new PlanIshrane(
                rs.getInt("PlanIshrane.idPlanIshrane"),
                p,
                pt,
                dk,
                rs.getString("PlanIshrane.Naziv"),
                rs.getString("PlanIshrane.ListaDozvoljenihObroka")
            );
            lista.add(pi);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaInsert() {
        return "idPlan, idPlanTreninga, idDnevneKalorije, Naziv, ListaDozvoljenihObroka";
    }

    @Override
    public String vratiVrednostiZaInsert() {
        return plan.getId() + ", " + planTreninga.getId() + ", " + dnevneKalorije.getId() + ", '" + Naziv + "', '" + ListaDozvoljenihObroka + "'";
    }

    @Override
    public String vratiGenerisaniKljuc() {
        return "idPlanIshrane";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekat(ResultSet rs) throws Exception {
        if (rs.next()) {
            Plan p = new Plan();
            p.setId(rs.getInt("p.idPlan"));
            PlanTreninga pt = new PlanTreninga();
            pt.setId(rs.getInt("pt.idPlanTreninga"));
            DnevneKalorije dk = new DnevneKalorije();
            dk.setId(rs.getInt("dk.idDnevneKalorije"));

            return new PlanIshrane(
                    rs.getInt("PlanIshrane.idPlanIshrane"),
                    p,
                    pt,
                    dk,
                    rs.getString("PlanIshrane.Naziv"),
                    rs.getString("PlanIshrane.ListaDozvoljenihObroka")
            );
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaUpdate() {
        return " idPlan = " + plan.getId() + ", idPlanTreninga = " + planTreninga.getId() + ", idDnevneKalorije = " + dnevneKalorije.getId() + ", Naziv = '" + Naziv + "', ListaDozvoljenihObroka = '" + ListaDozvoljenihObroka + "'";
    }

    @Override
    public String vratiUslov() {
        return "";
    }

    @Override
    public String vratiUslovRB() {
        return "idPlanIshrane = " + id;
    }

    @Override
    public Object[] vratiNizObjekata() {
        return new Object[]{id, plan, planTreninga, dnevneKalorije, Naziv, ListaDozvoljenihObroka};
    }

    @Override
    public String[] vratiNaziveKolona() {
        return new String[]{"idPlanIshrane", "idPlan", "idPlanTreninga", "idDnevneKalorije", "Naziv", "ListaDozvoljenihObroka"};
    }
}