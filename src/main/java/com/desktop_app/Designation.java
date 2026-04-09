package com.desktop_app;

public class Designation {
    private final String designation;
    private final double qte;
    private final double puht;

    public Designation(String designation, double qte, double puht) {
        this.designation = designation;
        this.qte = qte;
        this.puht = puht;
    }

    public String getDesignation() {
        return designation;
    }

    public double getQte() {
        return qte;
    }

    public double getPuht() {
        return puht;
    }

    public double getPtht() {
        return round3(qte * puht);
    }

    private static double round3(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }
}
