package org.example;

import java.util.Date;

public class CarObservation {
    String PlateNumber;
    Date Date;
    String CarType;
    int Speed;
    boolean Seatbeltfastened;

    public CarObservation(String plateNumber, Date date, String carType, int speed, boolean seatbeltfastened) {
        this.PlateNumber = plateNumber;
        this.Date = date;
        this.CarType = carType;
        this.Speed = speed;
        this.Seatbeltfastened = seatbeltfastened;
    }
}
