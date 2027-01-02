import java.util.*;

/**
 * Un agent de circulation : il choisit le vehicule qui traverse.
 *
 * @author Harbili Farouk
 */
public class TrafficOfficer extends PoliceOfficer {

    public TrafficOfficer(int badge, String name) {
        super(badge, name);
    }

    /** Le vehicule autorise : le premier arrive parmi les tetes de file, ou null si personne n'attend. */
    public Vehicle authorize(List<Road> incoming) {
        Vehicle first = null;
        for (Road road : incoming) {
            Vehicle v = road.getFirstVehicle();
            if (v != null && (first == null || v.getArrivalTime() < first.getArrivalTime())) {
                first = v;
            }
        }
        return first;
    }
}
