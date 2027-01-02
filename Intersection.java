import java.util.*;
/**
 * Une intersection du quartier : elle decide quels vehicules peuvent traverser.
 *
 * @author Harbili Farouk
 */
public abstract class Intersection {

    private String code;
    private String name;
    private List<Road> roads = new ArrayList<>();
    public Intersection(String code, String name) {
        this.code = code;
        this.name = name;
    }

    /** Vrai si le premier de la file de from peut traverser. Chaque type d'intersection a sa regle. */
    public abstract boolean canCross(Road from);

    /** Ajoute une route qui arrive ici. L'ordre d'ajout est l'ordre d'examen. */
    public void addIncomingRoad(Road road) {
        roads.add(road);
    }

    /** Fait avancer les feux d'une seconde. Ne fait rien s'il n'y a pas de feux. */
    public void updateLights() { }

    /** Appelee juste avant une traversee. Ne fait rien par defaut. */
     protected void beforeCrossing(Road road, Vehicle v){ };

    /** Fait traverser au plus un vehicule par route, dans l'ordre d'ajout des routes. */
    public void crossVehicles(int time) { 
        for(Road road : roads) {
            Vehicle v = road.getFirstVehicle();
            if(v != null && canCross(road)) {
                beforeCrossing(road, v);
                v.enterNextRoad();
                road.removeFirstVehicle(time);
            }
        }
    }

    /** Remet l'intersection dans son etat de depart. */
    public void reset() {};
    public String getCode() { return code; }
    public String getName() { return name; }
    public List<Road> getIncomingRoads() { return roads; }
}
