import java.util.Locale;

/**
 * Une infraction signalee : qui, ou, quand, quel type, et par quel controle.
 *
 * @author Afgoun Mohamed Ilian
 */
public class Offence {

    private Vehicle vehicle;
    private Road road;
    private int time;                 // seconde du signalement
    private OffenceType type;
    private EnforcementUnit author;   // un agent, un radar ou une camera
    private double measuredSpeed;     // km/h, utile seulement pour SPEEDING

    public Offence(Vehicle vehicle, Road road, int time, OffenceType type, EnforcementUnit author) {
        this.vehicle = vehicle;
        this.road = road;
        this.time = time;
        this.type = type;
        this.author = author;
    }

    public Offence(Vehicle vehicle, Road road, int time, OffenceType type, EnforcementUnit author,
                   double measuredSpeed) {
        this.vehicle = vehicle;
        this.road = road;
        this.time = time;
        this.type = type;
        this.author = author;
        this.measuredSpeed = measuredSpeed;
    }

    /** Une ligne du registre, avec la vitesse seulement pour un exces de vitesse. */
    @Override
    public String toString() {
         String s = time + " | " + vehicle + " | " + road + " | " + type + " | " + author;
    if (type == OffenceType.SPEEDING) {
        s = s + " | " + String.format(Locale.US, "%.1f", measuredSpeed) + " km/h";
    }
    return s;
    }

    public Vehicle getVehicle() { return vehicle; }
    public Road getRoad() { return road; }
    public int getTime() { return time; }
    public OffenceType getType() { return type; }
    public EnforcementUnit getAuthor() { return author; }
    public double getMeasuredSpeed() { return measuredSpeed; }
}
