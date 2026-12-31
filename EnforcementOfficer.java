/**
 * Un agent de controle : un policier place a une position sur une route.
 *
 * @author Afgoun Mohamed Ilian
 */
public class EnforcementOfficer extends PoliceOfficer implements EnforcementUnit {

    private Road road;
    private double position;     // metres depuis le debut de la route

    public EnforcementOfficer(int badge, String name, Road road, double position) {
        super(badge, name);
        this.road = road;
        this.position = position;
    }

    /** Signale les exces de vitesse, sans tolerance, et les routes interdites, sauf pour les urgences. */
    @Override
    public void detect(int time, OffenceRegister register) {
          for (Vehicle v : road.getMovedVehicles()) {
        if (v.passed(position) && !v.isEmergency()) {
            double speed = v.getActualSpeed();
            if (speed > v.legalSpeed(road) + Vehicle.EPSILON) {
                register.add(new Offence(v, road, time, OffenceType.SPEEDING, this, speed));
            }
            if (!road.isAllowed(v)) {
                register.add(new Offence(v, road, time, OffenceType.PROHIBITED_ROAD, this));
            }
        }
    }
    }

    /** Le nom affiche dans le registre, par exemple : Officer Benali (R4 at 100 m) */
    @Override
    public String toString() {
            return "Officer " + getName() + " (" + road.getCode() + " at " + (int) position + " m)";
    }

    public Road getRoad() { return road; }
    public double getPosition() { return position; }
}
