/**
 * Represents an agent-controlled intersection in the traffic simulation.
* @author Harbili Farouk
 */
public class AgentIntersection extends Intersection {
    private TrafficOfficer officer;
    private boolean hadAllowed;
    public AgentIntersection(String code, String name, TrafficOfficer officer) {
        super(code, name);
        this.officer = officer;
        this.hadAllowed = false;
    }
    @Override
    public boolean canCross(Road r) {
        if(r.getFirstVehicle()==null) {
            return false;
        }
        if(r.getFirstVehicle().isEmergency() ) {
            return true;
        }
        if(hadAllowed) {
             return false;}
        for(Road road : getIncomingRoads()) {
            if(road != r ) {
            if(road.getFirstVehicle()!=null && road.getFirstVehicle().getArrivalTime() < r.getFirstVehicle().getArrivalTime()) { 
                return false;
            }
            if(road.getFirstVehicle()!=null && road.getFirstVehicle().getArrivalTime() == r.getFirstVehicle().getArrivalTime()) {
                if(getIncomingRoads().indexOf(road) <getIncomingRoads().indexOf(r)) {
                    return false;
                }
            }
            }
        }
        return true;
    }
    @Override
    public void reset() {
        hadAllowed = false;
    }
    @Override
    public void crossVehicles(int time){
        hadAllowed = false;
        super.crossVehicles(time);
    }
    @Override
    protected void beforeCrossing(Road road, Vehicle v) {
        hadAllowed = true;
    }
}

