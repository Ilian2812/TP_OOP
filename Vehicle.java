import java.util.*;

/**
 * Un vehicule : sa facon de conduire, son itineraire, sa position et les infractions qu'il commet.
 *
 * @author Afgoun Mohamed Ilian
 */
public abstract class Vehicle {

    /** Petite marge contre les erreurs d'arrondi des double. */
    public static final double EPSILON = 0.000001;

    // Donne par l'operateur : ne change jamais
    private String registration;
    private double maxSpeed;          // km/h
    private double usualSpeed;        // km/h : il roule toujours a cette vitesse
    private boolean runsRedLights;    // vrai s'il grille les feux
    private List<Road> itinerary;     // les routes a suivre, dans l'ordre

    // Etat pendant la simulation : remis a zero par reset()
    private int roadIndex;            // numero de la route actuelle, -1 avant le depart
    private double position;          // metres depuis le debut de la route
    private int arrivalTime;          // seconde d'arrivee au bout de la route
    private double lastStart;         // metres, debut du dernier deplacement
    private double lastEnd;           // metres, fin du dernier deplacement

    /** Les infractions commises : pour chaque route, les types deja notes. */
    private Map<Road, Set<OffenceType>> committed;

    public Vehicle(String registration, double maxSpeed, double usualSpeed,
                   boolean runsRedLights, List<Road> itinerary) {
         this.registration = registration;
         this.maxSpeed = maxSpeed;
         this.usualSpeed = usualSpeed;
         this.runsRedLights = runsRedLights;
         this.itinerary = itinerary;
      reset();
    }

    /** Remet le vehicule dans son etat de depart, sans aucune infraction. */
    public void reset() {
    roadIndex = -1;
    position = 0;
    arrivalTime = 0;
    lastStart = 0;
    lastEnd = 0;
    committed = new HashMap<>();
    }

    /** La route actuelle, ou null si le vehicule n'est pas encore parti. */
    public Road getCurrentRoad() {
       if (roadIndex == -1) {
        return null;
    }
    return itinerary.get(roadIndex);   
    }

    /** Vitesse la plus elevee autorisee pour ce vehicule sur la route r, en km/h. */
    public abstract double legalSpeed(Road r);

    /** Vrai pour un vehicule d'urgence, faux par defaut. */
    public boolean isEmergency() {
        return false;
    }

    /** Note une infraction commise, une seule fois par route et par type. */
    public void commit(Road r, OffenceType t) {
         if (!committed.containsKey(r)) {
        committed.put(r, new HashSet<OffenceType>());
    }
    committed.get(r).add(t);
    }

    /** Met le vehicule sur sa route suivante et note les infractions qu'il y commet. */
    public void enterNextRoad() {
        roadIndex++;
    position = 0;
    Road road = getCurrentRoad();
    road.addVehicle(this);
    if (usualSpeed > legalSpeed(road)) {
        commit(road, OffenceType.SPEEDING);
    }
    if (!road.isAllowed(this)) {
        commit(road, OffenceType.PROHIBITED_ROAD);
    }
    }

    /*
     * BINOME : mes methodes et mes classes dont tu as besoin, avec l'endroit ou t'en servir.
     * - enterNextRoad() : passe a la route suivante, appelle addVehicle, note vitesse et route interdite (crossVehicles)
     * - commit(route, type) : note une infraction, ne fait rien pour une urgence (crossVehicles)
     * - getCurrentRoad() : la route actuelle, null avant le depart (move)
     * - hasLeft() : vrai au bout de la derniere route (moveVehicles)
     * - isEmergency() : vrai pour une urgence (file d'attente et canCross)
     * - runsRedLights() : vrai s'il grille les feux (canCross de l'intersection a feux)
     * - getArrivalTime() : seconde d'arrivee au bout de la route (intersection avec agent)
     * - getPosition() : position sur la route, en metres (moveVehicles)
     * - getMaxSpeed() et legalSpeed(route) : vitesse maximale et vitesse legale, en km/h (isAllowed de l'autoroute)
     * - HeavyVehicle : la classe des poids lourds (isAllowed d'une rue fermee aux poids lourds)
     * - PoliceOfficer : matricule et nom, superclass de ton agent de circulation
     */

    /**
     * BINOME : a ecrire. Un deplacement d'une seconde : usualSpeed * 1000 / 3600 metres, sans depasser
     * le bout de getCurrentRoad(). Mets a jour lastStart, lastEnd et position ; au bout, arrivalTime = time.
     * Mes methodes passed et getActualSpeed lisent lastStart et lastEnd. C'est moveVehicles qui appelle move.
     */
    public void move(int time) {
        lastStart = position;
        position +=Math.min(usualSpeed * 1000 / 3600, getCurrentRoad().getLength()-position);
        lastEnd = position;
          if( getCurrentRoad().getLength() <= position) {
            arrivalTime = time;
        }
    }

    /** Vrai quand le vehicule est au bout de la derniere route de son itineraire. */
    public boolean hasLeft() {
        return roadIndex == itinerary.size() - 1
            && position >= getCurrentRoad().getLength();
    }

    /** Vrai si le dernier deplacement est passe devant la position p de la route. */
    public boolean passed(double p) {
            return lastStart <= p && lastEnd >= p;//j ai pas compris 
   
    }

    /** Vitesse reelle du dernier deplacement, en km/h. */
    public double getActualSpeed() {
            return (lastEnd - lastStart) * 3.6;
    }

    public String getRegistration() { return registration; }
    public double getMaxSpeed() { return maxSpeed; }
    public double getUsualSpeed() { return usualSpeed; }
    public boolean runsRedLights() { return runsRedLights; }
    public List<Road> getItinerary() { return itinerary; }
    public double getPosition() { return position; }
    public int getArrivalTime() { return arrivalTime; }
    public Map<Road, Set<OffenceType>> getCommitted() { return committed; }

    /** Le vehicule s'affiche avec son immatriculation. */
    @Override
    public String toString() { return registration; }
}
