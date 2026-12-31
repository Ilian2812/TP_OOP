import java.util.*;

/**
 * Un placement : les controles choisis par l'operateur.
 *
 * @author Afgoun Mohamed Ilian
 */
public class Placement {

    private List<EnforcementUnit> units = new ArrayList<>();

    /** Ajoute un agent de controle. */
    public void addOfficer(EnforcementOfficer o) {
        units.add(o);
    }

    /** Ajoute un radar. */
    public void addRadar(Radar r) {
        units.add(r);
    }

    /** Ajoute une camera, ou la refuse si sa route n'arrive pas a une intersection a feux. */
    public void addCamera(RedLightCamera c) throws InvalidPlacementException {
        if (!(c.getRoad().getEnd() instanceof TrafficLightIntersection)) {
        throw new InvalidPlacementException("Camera refusee : pas de feu au bout de " + c.getRoad());
    }
    units.add(c);
        
    }

    public List<EnforcementUnit> getUnits() { return units; }
}
