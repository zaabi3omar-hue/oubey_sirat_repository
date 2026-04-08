package com.desktop_app;

public class khadamatukhra {
    private String nawakhedma;
    private String name;
    private String mawqaa;
    private String raqemhatef;
    private double se3r;

    public khadamatukhra() {}

    public khadamatukhra(String nawakhedma, String name, String mawqaa,
                         String raqemhatef, double se3r) {
        this.nawakhedma = nawakhedma;
        this.name = name;
        this.mawqaa = mawqaa;
        this.raqemhatef = raqemhatef;
        this.se3r = se3r;
    }

    public String getNawakhedma() { return nawakhedma; }
    public void setNawakhedma(String nawakhedma) { this.nawakhedma = nawakhedma; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMawqaa() { return mawqaa; }
    public void setMawqaa(String mawqaa) { this.mawqaa = mawqaa; }

    public String getRaqemhatef() { return raqemhatef; }
    public void setRaqemhatef(String raqemhatef) { this.raqemhatef = raqemhatef; }

    public double getSe3r() { return se3r; }
    public void setSe3r(double se3r) { this.se3r = se3r; }
}
