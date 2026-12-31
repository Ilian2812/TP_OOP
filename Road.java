import java.util.*;

/**
 * Une route du quartier : elle relie deux intersections et contient les vehicules qui y roulent.
 *
 * BINOME : tu peux ajouter ce que tu veux, mais ne change pas les signatures ci-dessous : ma partie les appelle.
 * Il te reste a creer ses classes derivees : la rue urbaine, qu'on peut fermer aux poids lourds,
 * et le troncon d'autoroute, avec une vitesse minimale.
 *
 * @author Harbili Farouk
 */
public abstract class Road {

    private String code;
    private String name;
    private Intersection start;     // ou elle commence
    private Intersection end;       // ou elle se termine
    private double length;          // metres
    private double speedLimit;      // km/h

    public Road(String code, String name, Intersection start, Intersection end,
                double length, double speedLimit) {
        this.code = code;
        this.name = name;
        this.start = start;
        this.end = end;
        this.length = length;
        this.speedLimit = speedLimit;
    }

    /**
     * BINOME : a ecrire dans tes classes derivees. Vrai si v a le droit de rouler ici.
     * Rue urbaine : refuse un HeavyVehicle si elle est fermee aux poids lourds.
     * Autoroute : refuse si getMaxSpeed() ou legalSpeed(this) est sous la vitesse minimale.
     * Appelee par enterNextRoad() et par mon agent de controle.
     */
    public abstract boolean isAllowed(Vehicle v);

    /**
     * BINOME : range le vehicule qui entre sur la route, dans l'ordre d'entree.
     * C'est enterNextRoad() qui l'appelle, pas toi.
     */
    public void addVehicle(Vehicle v) { }

    /**
     * BINOME : appelee par Simulation a chaque seconde. Fais avancer avec move(time) ceux qui roulent,
     * pas ceux qui attendent, dans l'ordre d'entree. Au bout de la route (getPosition()) :
     * le vehicule sort du quartier si hasLeft(), sinon il entre dans la file.
     * Une urgence (isEmergency()) passe devant, mais derriere les urgences deja la.
     */
    public void moveVehicles(int time) {

        
     }

    /**
     * BINOME : ceux qui ont roule ici pendant cette seconde, meme s'ils ont ensuite traverse ou quitte
     * le quartier. Vide cette liste au debut de chaque moveVehicles, pas au moment de la traversee :
     * mes radars et mes agents la lisent apres la traversee.
     */
    public List<Vehicle> getMovedVehicles() { return new ArrayList<>(); }

    /**
     * BINOME : le vehicule qui a traverse depuis cette route a la seconde time, ou null.
     * Utilisee par ma camera.
     */
    public Vehicle getLastCrossed(int time) { return null; }

    /** BINOME : vide la route, la file et tout ce que tu as memorise. Appelee par District.reset(). */
    public void reset() { }

    public String getCode() { return code; }
    public String getName() { return name; }
    public Intersection getStart() { return start; }
    public Intersection getEnd() { return end; }
    public double getLength() { return length; }
    public double getSpeedLimit() { return speedLimit; }

    @Override
    public String toString() { return code; }
}
