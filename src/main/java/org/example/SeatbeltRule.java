package org.example;

public class SeatbeltRule implements Rule{
    @Override
    public Voilation check(CarObservation CarObservation) {
        if (!CarObservation.Seatbeltfastened){
            return new Voilation("Seatbelt not fastned", 100);
        }
        return null;

    }
}
