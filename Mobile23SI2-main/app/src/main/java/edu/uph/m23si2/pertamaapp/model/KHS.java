package edu.uph.m23si2.pertamaapp.model;

import io.realm.RealmList;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class KHS extends RealmObject {
    @PrimaryKey
    private String nim;
    private String nama;
    private String semester;
    private RealmList<KHSDetail> details;

    public KHS() {}

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }

    public RealmList<KHSDetail> getDetails() { return details; }
    public void setDetails(RealmList<KHSDetail> details) { this.details = details; }
}