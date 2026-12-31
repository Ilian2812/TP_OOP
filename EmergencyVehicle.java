import java.util.*;

/**
 * Vehicule d'urgence : ambulance, camion de pompiers...
 *
 * @author Afgoun Mohamed Ilian
 */
public class EmergencyVehicle extends Vehicle {

    public EmergencyVehicle(String registration, double maxSpeed, double usualSpeed,
                            boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
    }

    /** 130 % de la vitesse limite de la route. */
    @Override
    public double legalSpeed(Road r) {
       return 1.3 * r.getSpeedLimit();
    }

    
    /** Vrai : c'est une urgence. */
    @Override
public boolean isEmergency() {
    return true;
}

/** Ne note rien : une urgence ne commet jamais d'infraction. */
@Override
public void commit(Road r, OffenceType t) {
}
}
