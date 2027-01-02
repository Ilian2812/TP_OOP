import java.util.*;

/**
 * Le quartier : toutes ses routes et toutes ses intersections.
 *
 * BINOME : tu peux ajouter ce que tu veux, mais ne change pas les signatures ci-dessous : ma partie les appelle.
 * Il te reste a ajouter de quoi fermer une rue urbaine aux poids lourds et afficher le reseau.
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

    /**
     * BINOME : appelle reset() sur toutes les routes et toutes les intersections.
     * Appelee par Simulation avant la premiere seconde.
     */
    public void reset() { //pourquoi on utilise pas clear?
        for (Road road : roads) {
            road.reset();
        }
        for (Intersection intersection : intersections) {
            intersection.reset();
        }
    }

    public List<Road> getRoads() { return roads; }
    public List<Intersection> getIntersections() { return intersections; }
}
