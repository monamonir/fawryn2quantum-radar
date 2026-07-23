package org.example;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        radar radar = new radar(new Rule[]{
                new SeatbeltRule(),new SpeedingRule()
        });
        radar.observe(new CarObservation("ABC1234", new Date(), "Private", 94, false));
        radar.observe(new CarObservation("MON2864", new Date(), "Truck", 55, true));
        radar.observe(new CarObservation("MAS458", new Date(), "Truck", 75, true));

        System.out.println(radar.getAllPossibleFines());
        System.out.println(radar.getAllViolatedRules());



    }
}