package com.desktop_app;

public class Rousoum {
    private int raqm;
    private String rasmaqari;
    private String wilaya;
    private String mentaqa;

    public Rousoum() {}

    public Rousoum(int raqm, String rasmaqari, String wilaya, String mentaqa) {
        this.raqm = raqm;
        this.rasmaqari = rasmaqari;
        this.wilaya = wilaya;
        this.mentaqa = mentaqa;
    }

    public int getRaqm() { return raqm; }
    public void setRaqm(int raqm) { this.raqm = raqm; }

    public String getRasmaqari() { return rasmaqari; }
    public void setRasmaqari(String rasmaqari) { this.rasmaqari = rasmaqari; }

    public String getWilaya() { return wilaya; }
    public void setWilaya(String wilaya) { this.wilaya = wilaya; }

    public String getMentaqa() { return mentaqa; }
    public void setMentaqa(String mentaqa) { this.mentaqa = mentaqa; }
}
