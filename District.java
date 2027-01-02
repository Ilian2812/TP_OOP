import java.util.*;

/**
 * Le quartier : toutes ses routes et toutes ses intersections.
 *
 * @author Harbili Farouk
 */
public class District {

    private List<Road> roads = new ArrayList<>();
    private List<Intersection> intersections = new ArrayList<>();

    /** Ajoute une route. L'ordre d'ajout est l'ordre d'examen aux intersections. */
    public void addRoad(Road r) { roads.add(r); 
         r.getEnd().addIncomingRoad(r);
    }

    /** Ajoute une intersection. */
    public void addIntersection(Intersection i) { intersections.add(i); }

    /** Vide les routes et remet les intersections dans leur etat de depart. */
    public void reset() {
        for (Road road : roads) {
            road.reset();
        }
        for (Intersection intersection : intersections) {
            intersection.reset();
        }
    }

    /** Ferme une rue urbaine aux poids lourds. */
    public void closeToHeavy(UrbanStreet s) {
        s.setAllowheavyVehicles(false);
    }

    /** Affiche le reseau : les intersections, puis les routes. */
    public void display() {
        System.out.println("=== NETWORK ===");
        for (Intersection i : intersections) {
            System.out.println(i.getCode() + " | " + i.getName());
        }
        for (Road r : roads) {
            System.out.println(r.getCode() + " | " + r.getName() + " | " + r.getStart().getCode() + " -> "
                    + r.getEnd().getCode() + " | " + r.getLength() + " m | " + r.getSpeedLimit() + " km/h");
        }
    }

    public List<Road> getRoads() { return roads; }
    public List<Intersection> getIntersections() { return intersections; }
}
