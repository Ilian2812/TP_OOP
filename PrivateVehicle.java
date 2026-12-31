import java.util.*;

/**
 * Vehicule particulier : voiture, moto, scooter...
 *
 * @author Afgoun Mohamed Ilian
 */
public class PrivateVehicle extends Vehicle {

    public PrivateVehicle(String registration, double maxSpeed, double usualSpeed,
                          boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
    }

    /** La vitesse limite de la route, sans changement. */
    @Override
    public double legalSpeed(Road r) {
            return r.getSpeedLimit();
    }
}
