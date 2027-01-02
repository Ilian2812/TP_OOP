/**
 * Represents a priority intersection in the traffic simulation.
* @author Harbili Farouk
 */
public class PriorityIntersection extends Intersection {
    private Road priorityRoad;
    public PriorityIntersection(String code, String name) {
        super(code, name);
    }
    public void setPriorityRoad(Road road) {
        this.priorityRoad = road;
    }
    @Override 
    public boolean canCross(Road r) {
        if(r.getFirstVehicle()==null) {
            return false;
        }
        if(r == priorityRoad|| priorityRoad==null||r.getFirstVehicle().isEmergency()||priorityRoad.getFirstVehicle()==null) {
            return true;
        } else {
            return false;
        }
    }
    
}
