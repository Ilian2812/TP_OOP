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
    private List<Vehicle> fill = new ArrayList<>();//la fill d attente de voiture sur cet route 
    private List<Vehicle> movedVehicles = new ArrayList<>();//la fill de voiture qui a bouge sur cet route;
    private Vehicle lastCrossed ; //le dernier vehicule qui a traverse sur cet route
    private int timecrossed; //la seconde ou le dernier vehicule a traverse sur cet route
    private List<Vehicle> drivinVehicles= new ArrayList<>(); //les vehicules qui sont toujours en train de rouler sur cet route
    public Road(String code, String name, Intersection start, Intersection end,
                double length, double speedLimit) {
        this.code = code;
        this.name = name;
        this.start = start;
        this.end = end;
        this.length = length;
        this.speedLimit = speedLimit;
        this.lastCrossed = null;
        this.timecrossed = 0;
    }

    /**
     * BINOME : a ecrire dans tes classes derivees. Vrai si v a le droit de rouler ici.
     * Rue urbaine : refuse un HeavyVehicle si elle est fermee aux poids lourds.
     * Autoroute : refuse si getMaxSpeed() ou legalSpeed(this) est sous la vitesse minimale.
     * Appelee par enterNextRoad() et par mon agent de controle.
     */
    public abstract boolean isAllowed(Vehicle v);

    public Vehicle getFirstVehicle() { if(!fill.isEmpty()){return fill.get(0);}
     else{return null;} }
    /**
     * BINOME : range le vehicule qui entre sur la route, dans l'ordre d'entree.
     * C'est enterNextRoad() qui l'appelle, pas toi.
     */
    public void addVehicle(Vehicle v) {
       drivinVehicles.add(v);
     }

    /**
     * BINOME : appelee par Simulation a chaque seconde. Fais avancer avec move(time) ceux qui roulent,
     * pas ceux qui attendent, dans l'ordre d'entree. Au bout de la route (getPosition()) :
     * le vehicule sort du quartier si hasLeft(), sinon il entre dans la file.
     * Une urgence (isEmergency()) passe devant, mais derriere les urgences deja la.
     */
    public void moveVehicles(int time) {
        movedVehicles.clear();
        List<Vehicle> tempList = new ArrayList<>();
        for(Vehicle v : drivinVehicles) {
            movedVehicles.add(v);
        v.move(time);
      if(v.getPosition() >= getLength()) {
        if(!(v.hasLeft())) {
        if(!v.isEmergency()) {
            fill.add(v);
        }
        else {
            boolean inserted = false;
            for(int i = 0; i < fill.size(); i++) {
                if( !fill.get(i).isEmergency()) {
                    fill.add(i, v);
                    inserted = true;
                    break;
                }
            }
            if(!inserted) {
                fill.add(v);
            }
        }
     }}
        else {
            tempList.add(v);
        }
        
     }drivinVehicles=tempList;
    }

    /**
     * BINOME : ceux qui ont roule ici pendant cette seconde, meme s'ils ont ensuite traverse ou quitte
     * le quartier. Vide cette liste au debut de chaque moveVehicles, pas au moment de la traversee :
     * mes radars et mes agents la lisent apres la traversee.
     */
    public List<Vehicle> getMovedVehicles() { return movedVehicles; }
    public Vehicle removeFirstVehicle(int time) {
        if(!fill.isEmpty()) {
            Vehicle v = fill.remove(0);
            lastCrossed = v;
            timecrossed=time;
            return v;
        }
        return null;
    }
    /**
     * BINOME : le vehicule qui a traverse depuis cette route a la seconde time, ou null.
     * Utilisee par ma camera.
     */
    public Vehicle getLastCrossed(int time) {if(time == timecrossed) return lastCrossed;
    else return null;}
     

    /** BINOME : vide la route, la file et tout ce que tu as memorise. Appelee par District.reset(). */
    public void reset() { 
        fill.clear();
        movedVehicles.clear();
        lastCrossed = null;
        timecrossed = 0;
        drivinVehicles.clear();
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public Intersection getStart() { return start; }
    public Intersection getEnd() { return end; }
    public double getLength() { return length; }
    public double getSpeedLimit() { return speedLimit; }

    @Override
    public String toString() { return code; }
}
