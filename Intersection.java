import java.util.*;
/**
 * Une intersection du quartier : elle decide quels vehicules peuvent traverser.
 *
 * BINOME : tu peux ajouter ce que tu veux, mais ne change pas les signatures ci-dessous : ma partie les appelle.
 * Il te reste a creer ses autres classes derivees : l'intersection a priorite, avec une route principale,
 * et l'intersection reglee par un agent de circulation (cet agent herite de PoliceOfficer).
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

    /**
     * BINOME : vrai si le premier de la file de from peut traverser. Une urgence (isEmergency()) passe toujours.
     * Feux : vert, ou runsRedLights().
     * Priorite : si from n'est pas la route principale, personne ne doit attendre au bout de la principale.
     * Agent : un seul par seconde, le premier arrive (getArrivalTime()), a egalite la route examinee en premier.
     */
    public abstract boolean canCross(Road from);
    public void addIncomingRoad(Road road) {
        roads.add(road);
    }
    /**
     * BINOME : appelee par Simulation a chaque seconde.
     * Ne fait rien ici : redefinis-la seulement dans l'intersection a feux.
     */
    public void updateLights() { }

    /**
     * BINOME : appelee par Simulation a chaque seconde. Pour chaque route qui arrive ici, dans l'ordre d'ajout
     * au quartier, le premier de la file traverse avec enterNextRoad() si canCross est vrai : un seul par route.
     * Si le feu est RED (pas ORANGE), appelle commit(route, RED_LIGHT) avant enterNextRoad() : apres, la route a change.
     * N'appelle pas addVehicle : enterNextRoad() le fait deja, sinon le vehicule est ajoute deux fois.
     */
     protected void beforeCrossing(Road road, Vehicle v){ };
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

    /** BINOME : remet l'intersection dans son etat de depart. Appelee par District.reset(). */
    public void reset() {};
    public TrafficLight getLight(Road r){ return null; };
    public String getCode() { return code; }
    public String getName() { return name; }
    public List<Road> getIncomingRoads() { return roads; }
}
