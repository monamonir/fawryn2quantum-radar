package org.example;

public class SpeedingRule implements Rule{

    @Override
    public Voilation check(CarObservation CarObservation) {
        switch (CarObservation.CarType){
            case "Private":
                if (CarObservation.Speed> 80)
                    return new Voilation("speed of "+CarObservation.Speed + " exceeded max allowed 80", 300 );
                break;

            case "Truck":
                if (CarObservation.Speed> 60)
                    return new Voilation("speed of "+CarObservation.Speed + " exceeded max allowed 60", 300 );
                break;


        }
        return null;
    }
}
