package org.example;

import java.util.List;

public class Fine {
    String PlateNumber;
    List<Voilation> Voilations;
    int total;

    public Fine(String plateNumber, int total, List<Voilation> voilations) {
        PlateNumber = plateNumber;
        this.total = total;
        Voilations = voilations;
    }
}
