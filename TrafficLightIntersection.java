import java.util.*;
/**
 * Une intersection reglee par des feux.
 *
 * BINOME : redefinis aussi updateLights(), qui fait avancer les deux feux avec updateColor(), et reset().
 * Dans reset(), remets la couleur de depart sur les memes objets TrafficLight, sans new :
 * ma camera garde une reference vers son feu, elle regarderait l'ancien.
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
    /** BINOME : le feu qui commande la route r. Utilisee par le constructor de ma camera. */
    public TrafficLight getLight(Road r) { return roadToLight.get(r); }
    @Override
    public void reset() {
        light1.reset();
        light2.reset();
    }
    /**
     * BINOME : vrai si le feu de from est vert, ou si le premier de la file est une urgence (isEmergency())
     * ou grille les feux (runsRedLights()).
     */
    @Override
    public boolean canCross(Road from) { 
        if(from.getFirstVehicle() != null) {
        if(roadToLight.get(from).getColor() == LightColor.GREEN ||
        (from.getFirstVehicle().isEmergency() || from.getFirstVehicle().runsRedLights())) {
            return true;
        }}
        return false;
     }

@Override
protected void beforeCrossing(Road road, Vehicle v) {
        if (getLight(road).getColor() == LightColor.RED) {
        v.commit(road, OffenceType.RED_LIGHT);
    }
      }
}
