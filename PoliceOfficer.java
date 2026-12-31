/**
 * Un policier : ce que l'agent de controle et l'agent de circulation ont en commun.
 *
 * @author Afgoun Mohamed Ilian
 */
public abstract class PoliceOfficer {

    private int badge;       // matricule
    private String name;

    public PoliceOfficer(int badge, String name) {
        this.badge = badge;
        this.name = name;
    }

    public int getBadge() { return badge; }
    public String getName() { return name; }
}
