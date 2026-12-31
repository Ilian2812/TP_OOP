import java.util.*;

/**
 * Un scenario : les vehicules, dans l'ordre de depart.
 *
 * @author Afgoun Mohamed Ilian
 */
public class Scenario {

    private List<Vehicle> vehicles = new ArrayList<>();

    /** Ajoute un vehicule, ou le refuse si sa vitesse ou son itineraire est invalide. */
    public void addVehicle(Vehicle v) throws InvalidItineraryException, InvalidSpeedException {
         if (v.getUsualSpeed() <= 0 || v.getUsualSpeed() > v.getMaxSpeed()) {
        throw new InvalidSpeedException("Vitesse refusee pour " + v + " : " + v.getUsualSpeed()
                + " km/h (max " + v.getMaxSpeed() + ")");
    }
    List<Road> roads = v.getItinerary();
    if (roads.isEmpty()) {
        throw new InvalidItineraryException("Itineraire vide pour " + v);
    }
    for (int i = 1; i < roads.size(); i++) {
        if (roads.get(i).getStart() != roads.get(i - 1).getEnd()) {
            throw new InvalidItineraryException("Itineraire refuse pour " + v + " : "
                    + roads.get(i) + " ne suit pas " + roads.get(i - 1));
        }
    }
    vehicles.add(v);
    }

    public List<Vehicle> getVehicles() { return vehicles; }
}
