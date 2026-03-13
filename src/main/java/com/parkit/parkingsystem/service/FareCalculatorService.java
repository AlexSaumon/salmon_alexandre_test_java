package com.parkit.parkingsystem.service;

import com.parkit.parkingsystem.constants.Fare;
import com.parkit.parkingsystem.model.Ticket;

public class FareCalculatorService {
    /**
     * logique métier prix
     * */

    public void calculateFare(Ticket ticket, boolean isRecurring){

        /** calcul de prix */

        if( (ticket.getOutTime() == null) || (ticket.getOutTime().before(ticket.getInTime())) ){
            throw new IllegalArgumentException("Out time provided is incorrect:"+ticket.getOutTime().toString());
        }

        /** vérification date  > entrée sortie*/

        long diff = ticket.getOutTime().getTime() - ticket.getInTime().getTime();

        double duration = diff / (1000.0 * 60 * 60); // durée en heures (décimales)

        if (duration <= 0.5) {
            ticket.setPrice(0);
            return;
        }




        switch (ticket.getParkingSpot().getParkingType()){
            case CAR: {
                ticket.setPrice(duration * Fare.CAR_RATE_PER_HOUR);
                break;
            }
            case BIKE: {
                ticket.setPrice(duration * Fare.BIKE_RATE_PER_HOUR);
                break;
            }
            default: throw new IllegalArgumentException("Unkown Parking Type");

                /** Selon le véhicule */
        }
        if (isRecurring && ticket.getPrice() > 0) {
            double discountedPrice = ticket.getPrice() * 0.95;
            ticket.setPrice(discountedPrice);
        }


    }

}