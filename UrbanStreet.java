/**
 * Represents an urban street that extends the Road class.
 * An urban street may have restrictions on heavy vehicles.
* @author Harbili Farouk
 */
public class UrbanStreet extends Road {
    private boolean allowheavyVehicles; 
    public UrbanStreet(String code, String name, Intersection start, Intersection end, double length, double speedLimit, boolean allowheavyVehicles) {
        super(code, name, start, end, length, speedLimit);
        this.allowheavyVehicles = allowheavyVehicles;
    }
public void setAllowheavyVehicles(boolean allowheavyVehicles) {
        this.allowheavyVehicles = allowheavyVehicles;
    }
    @Override
    public boolean isAllowed(Vehicle v) {
        return (!(v instanceof HeavyVehicle) || allowheavyVehicles);
    }
    
}
