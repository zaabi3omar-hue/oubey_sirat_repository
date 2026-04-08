package com.desktop_app;

public class Designation {
    private String designation;
    private int qte;
    private double puht;

    public Designation() {}

    public Designation(String designation, int qte, double puht) {
        this.designation = designation;
        this.qte = qte;
        this.puht = puht;
    }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public int getQte() { return qte; }
    public void setQte(int qte) { this.qte = qte; }

    public double getPuht() { return puht; }
    public void setPuht(double puht) { this.puht = puht; }
}
