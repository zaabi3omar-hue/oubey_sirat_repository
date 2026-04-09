package com.desktop_app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Fawatir {
    private final int id;
    private final String nomduclient;
    private final String matricule;
    private final String facture;
    private final String date;
    private final List<Designation> designations;
    private final double tvaRate;
    private final double timbre;
    private final String pdfPath;

    public Fawatir(String nomduclient, String matricule, String facture, String date,
                   List<Designation> designations, double tvaRate, double timbre, String pdfPath) {
        this(0, nomduclient, matricule, facture, date, designations, tvaRate, timbre, pdfPath);
    }

    public Fawatir(int id, String nomduclient, String matricule, String facture, String date,
                   List<Designation> designations, double tvaRate, double timbre, String pdfPath) {
        this.id = id;
        this.nomduclient = nomduclient;
        this.matricule = matricule;
        this.facture = facture;
        this.date = date;
        this.designations = designations == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList<>(designations));
        this.tvaRate = tvaRate;
        this.timbre = timbre;
        this.pdfPath = pdfPath;
    }

    public int getId() {
        return id;
    }

    public String getNomduclient() {
        return nomduclient;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getFacture() {
        return facture;
    }

    public String getDate() {
        return date;
    }

    public List<Designation> getDesignations() {
        return designations;
    }

    public String getDesignationText() {
        List<String> lines = new ArrayList<>();
        for (Designation designation : designations) {
            lines.add(designation.getDesignation());
        }
        return joinLines(lines);
    }

    public String getQuantityText() {
        List<String> lines = new ArrayList<>();
        for (Designation designation : designations) {
            lines.add(formatLineNumber(designation.getQte()));
        }
        return joinLines(lines);
    }

    public String getPuhtText() {
        List<String> lines = new ArrayList<>();
        for (Designation designation : designations) {
            lines.add(formatMoney(designation.getPuht()));
        }
        return joinLines(lines);
    }

    public String getPthtText() {
        List<String> lines = new ArrayList<>();
        for (Designation designation : designations) {
            lines.add(formatMoney(designation.getPtht()));
        }
        return joinLines(lines);
    }

    public String getTvaRateText() {
        List<String> rates = new ArrayList<>();
        for (int i = 0; i < designations.size(); i++) {
            rates.add(formatLineNumber(tvaRate) + "%");
        }
        return joinLines(rates);
    }

    public double getQuantity() {
        double total = 0;
        for (Designation designation : designations) {
            total += designation.getQte();
        }
        return round3(total);
    }

    public double getPuht() {
        if (designations.isEmpty()) return 0;
        return designations.get(0).getPuht();
    }

    public double getTvaRate() {
        return tvaRate;
    }

    public double getTimbre() {
        return timbre;
    }

    public double getAssiette() {
        double total = 0;
        for (Designation designation : designations) {
            total += designation.getPtht();
        }
        return round3(total);
    }

    public double getMontantTva() {
        return round3(getAssiette() * (tvaRate / 100.0));
    }

    public double getTotalTtc() {
        return round3(getAssiette() + getMontantTva());
    }

    public double getNetAPayer() {
        return round3(getTotalTtc() + timbre);
    }

    public String getPdfPath() {
        return pdfPath;
    }

    private static double round3(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }

    private static String formatMoney(double value) {
        return String.format(java.util.Locale.US, "%.3f", round3(value));
    }

    private static String formatLineNumber(double value) {
        double rounded = round3(value);
        if (Math.abs(rounded - Math.rint(rounded)) < 0.0001) {
            return String.valueOf((int) Math.rint(rounded));
        }
        return formatMoney(rounded);
    }

    private static String joinLines(List<String> lines) {
        return String.join("\n", lines);
    }
}
