import java.util.*;
/**
 * Une intersection reglee par des feux.
 *
 * @author Harbili Farouk
 */
public class TrafficLightIntersection extends Intersection {
    private TrafficLight light1 ;
    private TrafficLight light2;
    private Map<Road, TrafficLight> roadToLight ;
    public TrafficLightIntersection(String code, String name) {
        super(code, name);
        light1 = new TrafficLight(LightColor.GREEN);
        light2 = new TrafficLight(LightColor.RED);
        roadToLight = new HashMap<>();
    }
    @Override
    public void updateLights() {
        light1.updateColor();
        light2.updateColor();
    }

    /** Relie une route au premier feu (1) ou au second feu (2). */
    public void addRoad(Road road, int i) {
        if (i == 1) {
            roadToLight.put(road, light1);
        }
        else {if (i == 2) {
            roadToLight.put(road, light2);
        }
        else {
            throw new IllegalArgumentException("Invalid light index: " + i);
        }}
    }

    /** Le feu qui commande la route r. */
    public TrafficLight getLight(Road r) { return roadToLight.get(r); }
    @Override
    public void reset() {
        light1.reset();
        light2.reset();
    }

    /** Vrai si le feu est vert, si c'est une urgence, ou si le vehicule grille les feux. */
    @Override
    public boolean canCross(Road from) { 
        if(from.getFirstVehicle() != null) {
        if(roadToLight.get(from).getColor() == LightColor.GREEN ||
        (from.getFirstVehicle().isEmergency() || from.getFirstVehicle().runsRedLights())) {
            return true;
        }}
        return false;
     }

    /** Note l'infraction si le vehicule traverse au rouge. */
@Override
protected void beforeCrossing(Road road, Vehicle v) {
        if (getLight(road).getColor() == LightColor.RED) {
        v.commit(road, OffenceType.RED_LIGHT);
    }
      }

    /** Affiche la couleur des deux feux. */
    public void displayLights() {
        System.out.println("Lights of " + getCode() + ": " + light1.getColor() + " / " + light2.getColor());
    }
}
