/**
 * Un radar : place a une position sur une route, avec une tolerance.
 *
 * @author Afgoun Mohamed Ilian
 */
public class Radar implements EnforcementUnit {

    private Road road;
    private double position;     // metres depuis le debut de la route
    private double tolerance;    // km/h

    public Radar(Road road, double position, double tolerance) {
        this.road = road;
        this.position = position;
        this.tolerance = tolerance;
    }

    /** Signale les vehicules qui passent trop vite devant le radar, meme les urgences. */
    @Override
    public void detect(int time, OffenceRegister register) {
        for (Vehicle v : road.getMovedVehicles()) {
        double speed = v.getActualSpeed();
        if (v.passed(position) && speed > v.legalSpeed(road) + tolerance + Vehicle.EPSILON) {
            register.add(new Offence(v, road, time, OffenceType.SPEEDING, this, speed));
        }
    }

    }

    /** Le nom affiche dans le registre, par exemple : Radar R1 at 155 m */
    @Override
    public String toString() {
          return "Radar " + road.getCode() + " at " + (int) position + " m";
    }

    public Road getRoad() { return road; }
    public double getPosition() { return position; }
    public double getTolerance() { return tolerance; }
}
