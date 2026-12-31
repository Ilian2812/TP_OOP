import java.util.*;

/**
 * Le registre : toutes les infractions signalees, dans l'ordre des signalements.
 *
 * @author Afgoun Mohamed Ilian
 */
public class OffenceRegister {

    private List<Offence> offences = new ArrayList<>();

    /** Ajoute une infraction a la fin du registre. */
    public void add(Offence o) {
            offences.add(o);

    }

    /** Nombre d'infractions signalees. */
    public int size() {
            return offences.size();
    }

    /** Les infractions signalees pour le vehicule v, dans l'ordre. */
    public List<Offence> byVehicle(Vehicle v) {
        List<Offence> result = new ArrayList<>();
    for (Offence o : offences) {
        if (o.getVehicle() == v) {
            result.add(o);
        }
    }
    return result;
    }

    /** Les infractions signalees du type t, dans l'ordre. */
    public List<Offence> byType(OffenceType t) {
        List<Offence> result = new ArrayList<>();
    for (Offence o : offences) {
        if (o.getType() == t) {
            result.add(o);
        }
    }
    return result;
    }

    /** Nombre d'infractions signalees par le controle u. */
    public int countBy(EnforcementUnit u) {
       int count = 0;
    for (Offence o : offences) {
        if (o.getAuthor() == u) {
            count++;
        }
    }
    return count;
    }

    /** Vrai si une infraction avec ce vehicule, cette route et ce type a ete signalee. */
    public boolean contains(Vehicle v, Road r, OffenceType t) {
        for (Offence o : offences) {
        if (o.getVehicle() == v && o.getRoad() == r && o.getType() == t) {
            return true;
        }
    }
    return false;
    }

    /** Retire les infractions signalees pour des vehicules d'urgence. */
    public void removeEmergency() {
        Iterator<Offence> it = offences.iterator();
    while (it.hasNext()) {
        Offence o = it.next();
        if (o.getVehicle().isEmergency()) {
            it.remove();
        }
    }
    }

    public List<Offence> getOffences() { return offences; }
}
