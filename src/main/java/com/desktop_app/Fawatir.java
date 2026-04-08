package com.desktop_app;

import java.util.List;

public class Fawatir {
    private String nomduclient;
    private String fatricule;
    private int facture;
    private String date;
    private List<Designation> designationtable;

    public Fawatir() {}

    public Fawatir(String nomduclient, String fatricule, int facture, String date) {
        this.nomduclient = nomduclient;
        this.fatricule = fatricule;
        this.facture = facture;
        this.date = date;
    }

    public String getNomduclient() { return nomduclient; }
    public void setNomduclient(String nomduclient) { this.nomduclient = nomduclient; }

    public String getFatricule() { return fatricule; }
    public void setFatricule(String fatricule) { this.fatricule = fatricule; }

    public int getFacture() { return facture; }
    public void setFacture(int facture) { this.facture = facture; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public List<Designation> getDesignationtable() { return designationtable; }
    public void setDesignationtable(List<Designation> designationtable) {
        this.designationtable = designationtable;
    }
}
