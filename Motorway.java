public class Motorway extends Road {
    private  final double minspeed ; // vitesse minimale autorisée sur l'autoroute en km/h 
    public Motorway(String code, String name, Intersection start, Intersection end, double length, double speedLimit,double minspeed) {
        super(code, name, start, end, length, speedLimit);
        this.minspeed = minspeed;

    }

    @Override
    public boolean isAllowed(Vehicle v) {
        return !(v.getMaxSpeed() < minspeed || v.legalSpeed(this) < minspeed);
    }
    
}
