import java.util.*;

/**
 * Poids lourd : camion, citerne...
 *
 * @author Afgoun Mohamed Ilian
 */
public class HeavyVehicle extends Vehicle {

    public HeavyVehicle(String registration, double maxSpeed, double usualSpeed,
                        boolean runsRedLights, List<Road> itinerary) {
        super(registration, maxSpeed, usualSpeed, runsRedLights, itinerary);
    }

    /** 80 % de la vitesse limite de la route. */
    @Override
    public double legalSpeed(Road r) {
        return 0.8 * r.getSpeedLimit();
    }
}
