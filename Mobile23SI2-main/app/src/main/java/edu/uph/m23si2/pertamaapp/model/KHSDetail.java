package edu.uph.m23si2.pertamaapp.model;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class KHSDetail extends RealmObject {
    @PrimaryKey
    private long id;
    private String kodeMatkul;
    private String namaMatkul;
    private int sks;
    private String nilai;

    public KHSDetail() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getKodeMatkul() { return kodeMatkul; }
    public void setKodeMatkul(String kodeMatkul) { this.kodeMatkul = kodeMatkul; }

    public String getNamaMatkul() { return namaMatkul; }
    public void setNamaMatkul(String namaMatkul) { this.namaMatkul = namaMatkul; }

    public int getSks() { return sks; }
    public void setSks(int sks) { this.sks = sks; }

    public String getNilai() { return nilai; }
    public void setNilai(String nilai) { this.nilai = nilai; }
}