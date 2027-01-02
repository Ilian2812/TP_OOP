/**
 * Une intersection reglee par un agent de circulation.
 *
 * @author Harbili Farouk
 */
public class OfficerIntersection extends Intersection {

    private TrafficOfficer officer;
    private Vehicle allowed;     // le vehicule autorise pendant cette seconde

    public OfficerIntersection(String code, String name, TrafficOfficer officer) {
        super(code, name);
        this.officer = officer;
    }

    /** Vrai pour une urgence, ou pour le vehicule choisi par l'agent. */
    @Override
    public boolean canCross(Road from) {
        Vehicle v = from.getFirstVehicle();
        if (v == null) {
            return false;
        }
        return v.isEmergency() || v == allowed;
    }

    /** L'agent choisit une seule fois par seconde, avant les traversees. */
    @Override
    public void crossVehicles(int time) {
        allowed = officer.authorize(getIncomingRoads());
        super.crossVehicles(time);
    }

    @Override
    public void reset() {
        allowed = null;
    }
}
