package com.piero2607.historitacleventsrecycle;

public class EvenModel {
    public String evenName;
    public String evenDate;
    public String evenLocation;

    public EvenModel(String evenName, String evenDate, String evenLocation) {
        this.evenName = evenName;
        this.evenDate = evenDate;
        this.evenLocation = evenLocation;
    }

    public String getEvenName() {
        return evenName;
    }

    public String getEvenDate() {
        return evenDate;
    }

    public String getEvenLocation() {
        return evenLocation;
    }
}
