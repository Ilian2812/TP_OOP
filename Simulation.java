import java.util.*;

/**
 * Une simulation : fait tourner un scenario seconde par seconde, puis calcule le taux de detection.
 *
 * @author Afgoun Mohamed Ilian
 */
public class Simulation {

    private District district;
    private Scenario scenario;
    private Placement placement;
    private int time;                    // la seconde actuelle
    private OffenceRegister register;
    private int displayTime = 0;         // seconde ou on affiche le quartier, 0 pour jamais

    public Simulation(District district, Scenario scenario, Placement placement) {
        this.district = district;
        this.scenario = scenario;
        this.placement = placement;
        this.register = new OffenceRegister();
    }

    /** Vrai si tous les vehicules ont quitte le quartier. */
    private boolean allVehiclesLeft() {
        for (Vehicle v : scenario.getVehicles()) {
        if (!v.hasLeft()) {
            return false;
        }
    }
    return true;
    }

    /** Lance la simulation du debut a la fin. */
    public void run() {
          List<Vehicle> vehicles = scenario.getVehicles();
    time = 0;
    register = new OffenceRegister();
    district.reset();
    for (Vehicle v : vehicles) {
        v.reset();
    }

    while (!allVehiclesLeft()) {
        time++;
        for (Intersection i : district.getIntersections()) {   // a. feux
            i.updateLights();
        }
        if (time <= vehicles.size()) {                         // b. un depart par seconde
            vehicles.get(time - 1).enterNextRoad();
        }
        for (Road r : district.getRoads()) {                   // c. deplacements
            r.moveVehicles(time);
        }
        for (Intersection i : district.getIntersections()) {   // d. traversees
            i.crossVehicles(time);
        }
        for (EnforcementUnit u : placement.getUnits()) {       // e. detection
            u.detect(time, register);
        }
        if (time == displayTime) {
            displayState();
        }
    }
    register.removeEmergency();
    }

    /** Choisit la seconde ou on affiche l'etat du quartier. */
    public void setDisplayTime(int t) {
        displayTime = t;
    }

    /** Affiche les feux et les vehicules de chaque route, a la seconde actuelle. */
    private void displayState() {
        System.out.println("=== SECOND " + time + " ===");
        for (Intersection i : district.getIntersections()) {
            if (i instanceof TrafficLightIntersection) {
                ((TrafficLightIntersection) i).displayLights();
            }
        }
        for (Road r : district.getRoads()) {
            r.displayVehicles();
        }
    }

    /** Nombre d'infractions commises par tous les vehicules. */
    public int countCommitted() {
        int cpt = 0;
    for (Vehicle v : scenario.getVehicles()) {
        for (Road r : v.getCommitted().keySet()) {
            cpt = cpt + v.getCommitted().get(r).size();
        }
    }
    return cpt;
    }

    /** Nombre d'infractions commises qui ont ete signalees. */
    public int countDetected() {
         int cpt = 0;
    for (Vehicle v : scenario.getVehicles()) {
        for (Road r : v.getCommitted().keySet()) {
            for (OffenceType t : v.getCommitted().get(r)) {
                if (register.contains(v, r, t)) {
                    cpt++;
                }
            }
        }
    }
    return cpt;
    }

    /** Taux de detection, entre 0 et 1 (0 si aucune infraction n'est commise). */
    public double detectionRate() {
         int committed = countCommitted();
    if (committed == 0) {
        return 0;
    }
    return (double) countDetected() / committed;
    }

    /** Les infractions commises mais non signalees, une ligne par infraction. */
    public List<String> unreported() {
        List<String> result = new ArrayList<>();
    for (Vehicle v : scenario.getVehicles()) {
        for (Road r : v.getCommitted().keySet()) {
            for (OffenceType t : v.getCommitted().get(r)) {
                if (!register.contains(v, r, t)) {
                    result.add(v + " | " + r + " | " + t);
                }
            }
        }
    }
    return result;
    }

    /** Le texte du rapport final, en quatre blocs. */
    public String report() {
        StringBuilder sb = new StringBuilder();
    sb.append("=== REGISTER ===\n");
    for (Offence o : register.getOffences()) {
        sb.append(o).append("\n");
    }

    sb.append("=== OFFENCES PER TYPE ===\n");
    String line = "";
    for (OffenceType t : OffenceType.values()) {
        if (!line.isEmpty()) {
            line = line + " | ";
        }
        line = line + t + ": " + register.byType(t).size();
    }
    sb.append(line).append("\n");

    sb.append("=== COMMITTED OFFENCES NOT REPORTED ===\n");
    for (String s : unreported()) {
        sb.append(s).append("\n");
    }

    sb.append("=== DETECTION RATE ===\n");
    sb.append(countDetected()).append("/").append(countCommitted()).append(" = ");
    sb.append(String.format(Locale.US, "%.2f", detectionRate())).append("\n");
    return sb.toString();
    }

    public int getTime() { return time; }
    public OffenceRegister getRegister() { return register; }
}
