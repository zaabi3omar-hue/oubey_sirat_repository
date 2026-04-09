package com.desktop_app;

public class Milafat {
    private int code;
    private int annee;
    private String nomPrenom;
    private String telephone;
    private String mentaraf;
    private String gouvernat;
    private String localisation;
    private String rasmaqari;

    public Milafat() {}

    public Milafat(int code, int annee, String nomPrenom, String telephone,
                   String mentaraf, String gouvernat, String localisation, String rasmaqari) {
        this.code = code;
        this.annee = annee;
        this.nomPrenom = nomPrenom;
        this.telephone = telephone;
        this.mentaraf = mentaraf;
        this.gouvernat = gouvernat;
        this.localisation = localisation;
        this.rasmaqari = rasmaqari;
    }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public int getAnnee() { return annee; }
    public void setAnnee(int annee) { this.annee = annee; }

    public String getNomPrenom() { return nomPrenom; }
    public void setNomPrenom(String nomPrenom) { this.nomPrenom = nomPrenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getMentaraf() { return mentaraf; }
    public void setMentaraf(String mentaraf) { this.mentaraf = mentaraf; }

    public String getGouvernat() { return gouvernat; }
    public void setGouvernat(String gouvernat) { this.gouvernat = gouvernat; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }

    public String getRasmaqari() { return rasmaqari; }
    public void setRasmaqari(String rasmaqari) { this.rasmaqari = rasmaqari; }
}
