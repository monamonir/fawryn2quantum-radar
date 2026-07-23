package org.example;

import java.util.*;

public class radar {
    Rule[] rules;
    List<Fine> fines=new ArrayList<>();

    public radar(Rule[] rules){
        this.rules=rules;
    }
    public void observe(CarObservation carObservation){
        List<Voilation> voilations=new ArrayList<>();

        for (Rule rule: rules) {
            Voilation v = rule.check(carObservation);
            if(v!=null){
                v.ruleName=rule.getClass().getSimpleName();
                voilations.add(v);
            }

        }
        if (voilations.isEmpty()) return;

        int total = 0;
        for (Voilation v : voilations)
            total += v.fee;

        System.out.println("Traffic for car " + carObservation.PlateNumber);
        System.out.println("Total amount: " + total + " EGP");
        System.out.println("Violations:");
        for (Voilation v : voilations)
            System.out.println("- " + v.descritpion + " : " + v.fee + " EGP");

        fines.add(new Fine(carObservation.PlateNumber, total, voilations));


    }
    public Map<String, Integer> getAllPossibleFines() {
        Map<String, Integer> result = new HashMap<>();
        for (Fine f : fines)
            result.put(f.PlateNumber, f.total);
        return result;
    }
    public Map<String, Integer> getAllViolatedRules() {
        Map<String, Integer> result = new HashMap<>();
        for (Fine f : fines) {
            for (Voilation v : f.Voilations)
                result.put(v.ruleName, result.getOrDefault(v.ruleName, 0) + 1);
        }
        return result;
    }


}
