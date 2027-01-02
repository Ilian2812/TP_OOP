/**
 * Un troncon d'autoroute, avec une vitesse minimale.
 *
 * @author Harbili Farouk
 */
public class MotorwaySection extends Road {
    private  final double minspeed ; // vitesse minimale autorisee sur l'autoroute en km/h 
    public MotorwaySection(String code, String name, Intersection start, Intersection end, double length, double speedLimit,double minspeed) {
        super(code, name, start, end, length, speedLimit);
        this.minspeed = minspeed;

    }

    @Override
    public boolean isAllowed(Vehicle v) {
        return !(v.getMaxSpeed() < minspeed || v.legalSpeed(this) < minspeed);
    }
    
}
