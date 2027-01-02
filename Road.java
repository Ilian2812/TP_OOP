import java.util.*;

/**
 * Une route du quartier : elle relie deux intersections et contient les vehicules qui y roulent.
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

    /** Vrai si le vehicule v a le droit de rouler sur cette route. */
    public abstract boolean isAllowed(Vehicle v);

    /** Le premier de la file d'attente, ou null si elle est vide. */
    public Vehicle getFirstVehicle() { if(!fill.isEmpty()){return fill.get(0);}
     else{return null;} }

    /** Ajoute un vehicule qui entre sur la route. */
    public void addVehicle(Vehicle v) {
       drivinVehicles.add(v);
     }

    /** Fait avancer d'une seconde les vehicules qui roulent, puis range dans la file ceux qui arrivent au bout. */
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

    /** Les vehicules qui ont roule ici pendant cette seconde, meme s'ils ont ensuite traverse. */
    public List<Vehicle> getMovedVehicles() { return movedVehicles; }

    /** Retire le premier de la file et retient qu'il a traverse a la seconde time. */
    public Vehicle removeFirstVehicle(int time) {
        if(!fill.isEmpty()) {
            Vehicle v = fill.remove(0);
            lastCrossed = v;
            timecrossed=time;
            return v;
        }
        return null;
    }

    /** Le vehicule qui a traverse depuis cette route a la seconde time, ou null. */
    public Vehicle getLastCrossed(int time) {if(time == timecrossed) return lastCrossed;
    else return null;}
     

    /** Vide la route et sa file d'attente. */
    public void reset() { 
        fill.clear();
        movedVehicles.clear();
        lastCrossed = null;
        timecrossed = 0;
        drivinVehicles.clear();
    }

    /** Affiche les vehicules de la route : ceux qui roulent, puis ceux qui attendent au bout. */
    public void displayVehicles() {
        System.out.println("Vehicles on " + code + ":");
        for (Vehicle v : drivinVehicles) {
            System.out.println("  " + v + " | " + String.format(Locale.US, "%.1f", v.getPosition()) + " m | "
                    + v.getUsualSpeed() + " km/h");
        }
        for (Vehicle v : fill) {
            System.out.println("  " + v + " | " + String.format(Locale.US, "%.1f", v.getPosition()) + " m | 0.0 km/h (waiting)");
        }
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
