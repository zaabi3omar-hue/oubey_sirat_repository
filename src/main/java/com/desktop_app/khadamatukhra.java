package com.desktop_app;

public class Khadamatukhra {
    private int id;
    private String nawakhedma;  // نوع الخدمة
    private String name;        // الاسم
    private String mawqaa;      // الموقع
    private String raqemhatef;  // رقم الهاتف
    private double se3r;       // السعر

    public Khadamatukhra() {
    }

    public Khadamatukhra(int id, String nawakhedma, String name, String mawqaa, String raqemhatef, double se3r) {
        this.id = id;
        this.nawakhedma = nawakhedma;
        this.name = name;
        this.mawqaa = mawqaa;
        this.raqemhatef = raqemhatef;
        this.se3r = se3r;
    }

    public Khadamatukhra(String nawakhedma, String name, String mawqaa, String raqemhatef, double se3r) {
        this(0, nawakhedma, name, mawqaa, raqemhatef, se3r);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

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
