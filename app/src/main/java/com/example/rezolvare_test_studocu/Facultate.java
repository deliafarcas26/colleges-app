package com.example.rezolvare_test_studocu;

public class Facultate {
    String nume;
    int nrSali;
    boolean aAvutDeschiderea;
    int nrSpecializari;
    float rating;

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public int getNrSali() {
        return nrSali;
    }

    public void setNrSali(int nrSali) {
        this.nrSali = nrSali;
    }

    public boolean isaAvutDeschiderea() {
        return aAvutDeschiderea;
    }

    public void setaAvutDeschiderea(boolean aAvutDeschiderea) {
        this.aAvutDeschiderea = aAvutDeschiderea;
    }

    public int getNrSpecializari() {
        return nrSpecializari;
    }

    public void setNrSpecializari(int nrSpecializari) {
        this.nrSpecializari = nrSpecializari;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public Facultate(String nume, int nrSali, boolean aAvutDeschiderea, int nrSpecializari, float rating) {
        this.nume = nume;
        this.nrSali = nrSali;
        this.aAvutDeschiderea = aAvutDeschiderea;
        this.nrSpecializari = nrSpecializari;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Facultate{" +
                "nume='" + nume + '\'' +
                ", nrSali=" + nrSali +
                ", aAvutDeschiderea=" + aAvutDeschiderea +
                ", nrSpecializari=" + nrSpecializari +
                ", rating=" + rating +
                '}';
    }
}
