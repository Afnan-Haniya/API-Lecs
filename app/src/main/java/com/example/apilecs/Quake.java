package com.example.apilecs;

import androidx.annotation.NonNull;

public class Quake {
    private double mag;
    private String place;
    private double time;
    private String url;

    public Quake(double mag, String place, double time, String url) {
        this.mag = mag;
        this.place = place;
        this.time = time;
        this.url = url;
    }

    public double getMag() {
        return mag;
    }

    public void setMag(double mag) {
        this.mag = mag;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return "Quake{" +
                "mag=" + mag +
                ", place='" + place + '\'' +
                ", time=" + time +
                ", url='" + url + '\'' +
                '}'+"\n";
    }
}
