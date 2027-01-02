/**
 * Une camera de feu rouge, placee au bout d'une route qui arrive a une intersection a feux.
 *
 * @author Afgoun Mohamed Ilian
 */
public class RedLightCamera implements EnforcementUnit {

    private Road road;
    private TrafficLight light;     // le feu surveille, null s'il n'y en a pas

    /** Place la camera et cherche le feu a surveiller. */
    public RedLightCamera(Road road) {
        this.road = road;
        if (road.getEnd() instanceof TrafficLightIntersection) {
        TrafficLightIntersection i = (TrafficLightIntersection) road.getEnd();//question:a quoi sert le cast?
        light = i.getLight(road);
    }
    }

    /** Signale le vehicule qui vient de traverser, si le feu est rouge. */
    @Override
    public void detect(int time, OffenceRegister register) {

        Vehicle v = road.getLastCrossed(time);
    if (v != null && light != null && light.getColor() == LightColor.RED) {
        register.add(new Offence(v, road, time, OffenceType.RED_LIGHT, this));
    }
    }

    /** Le nom affiche dans le registre, par exemple : Camera at the end of R2 */
    @Override
    public String toString() {
            return "Camera at the end of " + road.getCode();
    }

    public Road getRoad() { return road; }
    public TrafficLight getLight() { return light; }
}
