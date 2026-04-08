package com.desktop_app;

public class Milafat {
    private int raqm;
    private int year;
    private String talebkhedma;
    private String mentaraf;
    private String maaloumet;
    private String mawqaa;
    private String rasmaqari;
    private String mulahadhat;

    public Milafat() {}

    public Milafat(int raqm, int year, String talebkhedma, String mentaraf,
                   String maaloumet, String mawqaa, String rasmaqari, String mulahadhat) {
        this.raqm = raqm;
        this.year = year;
        this.talebkhedma = talebkhedma;
        this.mentaraf = mentaraf;
        this.maaloumet = maaloumet;
        this.mawqaa = mawqaa;
        this.rasmaqari = rasmaqari;
        this.mulahadhat = mulahadhat;
    }

    public int getRaqm() { return raqm; }
    public void setRaqm(int raqm) { this.raqm = raqm; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getTalebkhedma() { return talebkhedma; }
    public void setTalebkhedma(String talebkhedma) { this.talebkhedma = talebkhedma; }

    public String getMentaraf() { return mentaraf; }
    public void setMentaraf(String mentaraf) { this.mentaraf = mentaraf; }

    public String getMaaloumet() { return maaloumet; }
    public void setMaaloumet(String maaloumet) { this.maaloumet = maaloumet; }

    public String getMawqaa() { return mawqaa; }
    public void setMawqaa(String mawqaa) { this.mawqaa = mawqaa; }

    public String getRasmaqari() { return rasmaqari; }
    public void setRasmaqari(String rasmaqari) { this.rasmaqari = rasmaqari; }

    public String getMulahadhat() { return mulahadhat; }
    public void setMulahadhat(String mulahadhat) { this.mulahadhat = mulahadhat; }
}
